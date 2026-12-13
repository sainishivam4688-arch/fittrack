package com.example.fittrack.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction

@Entity(tableName = "routines")
data class RoutineEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "routine_exercises")
data class RoutineExerciseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val routineId: Int,
    val name: String,
    val position: Int
)

@Entity(tableName = "exercise_sets")
data class ExerciseSetEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val exerciseId: Int,
    val setNumber: Int,
    val weight: String,
    val reps: String
)

@Dao
abstract class RoutineDao {

    @Insert
    abstract suspend fun insertRoutine(
        routine: RoutineEntity
    ): Long

    @Insert
    abstract suspend fun insertExercise(
        exercise: RoutineExerciseEntity
    ): Long

    @Insert
    abstract suspend fun insertSets(
        sets: List<ExerciseSetEntity>
    )

    @Query("SELECT * FROM routines ORDER BY createdAt DESC")
    abstract suspend fun getAllRoutines(): List<RoutineEntity>

    @Query("SELECT * FROM routines WHERE id = :routineId LIMIT 1")
    abstract suspend fun getRoutineById(
        routineId: Int
    ): RoutineEntity?

    @Query("""
        SELECT * FROM routine_exercises
        WHERE routineId = :routineId
        ORDER BY position ASC
    """)
    abstract suspend fun getExercises(
        routineId: Int
    ): List<RoutineExerciseEntity>

    @Query("""
        SELECT * FROM exercise_sets
        WHERE exerciseId = :exerciseId
        ORDER BY setNumber ASC
    """)
    abstract suspend fun getSets(
        exerciseId: Int
    ): List<ExerciseSetEntity>

    @Query("UPDATE routines SET title = :title WHERE id = :routineId")
    abstract suspend fun updateRoutineTitle(
        routineId: Int,
        title: String
    )

    @Query("""
        DELETE FROM exercise_sets
        WHERE exerciseId IN (
            SELECT id FROM routine_exercises
            WHERE routineId = :routineId
        )
    """)
    abstract suspend fun deleteSetsForRoutine(
        routineId: Int
    )

    @Query("DELETE FROM routine_exercises WHERE routineId = :routineId")
    abstract suspend fun deleteExercisesForRoutine(
        routineId: Int
    )
    @Query("DELETE FROM routines WHERE id = :routineId")
    abstract suspend fun deleteRoutineRecord(
        routineId: Int
    )

    @Transaction
    open suspend fun deleteCompleteRoutine(
        routineId: Int
    ) {
        deleteSetsForRoutine(routineId)
        deleteExercisesForRoutine(routineId)
        deleteRoutineRecord(routineId)
    }

    @Transaction
    open suspend fun saveCompleteRoutine(
        title: String,
        exercises: List<ExerciseToSave>
    ) {

        val routineId = insertRoutine(
            RoutineEntity(title = title)
        ).toInt()

        insertExercisesAndSets(routineId, exercises)
    }

    @Transaction
    open suspend fun updateCompleteRoutine(
        routineId: Int,
        title: String,
        exercises: List<ExerciseToSave>
    ) {

        updateRoutineTitle(routineId, title)


        deleteSetsForRoutine(routineId)
        deleteExercisesForRoutine(routineId)


        insertExercisesAndSets(routineId, exercises)
    }

    private suspend fun insertExercisesAndSets(
        routineId: Int,
        exercises: List<ExerciseToSave>
    ) {

        exercises.forEachIndexed { index, exercise ->

            val exerciseId = insertExercise(
                RoutineExerciseEntity(
                    routineId = routineId,
                    name = exercise.name,
                    position = index
                )
            ).toInt()

            val sets = exercise.sets.mapIndexed { setIndex, set ->

                ExerciseSetEntity(
                    exerciseId = exerciseId,
                    setNumber = setIndex + 1,
                    weight = set.weight,
                    reps = set.reps
                )
            }

            if (sets.isNotEmpty()) {
                insertSets(sets)
            }
        }
    }

    suspend fun getRoutineForEditing(
        routineId: Int
    ): RoutineToEdit? {

        val routine = getRoutineById(routineId) ?: return null

        val exerciseList = getExercises(routineId)

        val exercisesWithSets = exerciseList.map { exercise ->

            ExerciseToSave(
                name = exercise.name,
                sets = getSets(exercise.id).map { set ->

                    SetToSave(
                        weight = set.weight,
                        reps = set.reps
                    )
                }
            )
        }

        return RoutineToEdit(
            id = routine.id,
            title = routine.title,
            exercises = exercisesWithSets
        )
    }
}

data class ExerciseToSave(
    val name: String,
    val sets: List<SetToSave>
)

data class SetToSave(
    val weight: String,
    val reps: String
)

data class RoutineToEdit(
    val id: Int,
    val title: String,
    val exercises: List<ExerciseToSave>
)

@Database(
    entities = [
        RoutineEntity::class,
        RoutineExerciseEntity::class,
        ExerciseSetEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class RoutineDatabase : RoomDatabase() {

    abstract fun routineDao(): RoutineDao

    companion object {

        @Volatile
        private var INSTANCE: RoutineDatabase? = null

        fun getDatabase(context: Context): RoutineDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RoutineDatabase::class.java,
                    "fittrack_routines"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}