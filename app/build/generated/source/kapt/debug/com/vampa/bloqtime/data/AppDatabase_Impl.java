package com.vampa.bloqtime.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ActividadDao _actividadDao;

  private volatile DiaDao _diaDao;

  private volatile RegistroDao _registroDao;

  private volatile DiaPresetDao _diaPresetDao;

  private volatile FranjaDao _franjaDao;

  private volatile RutinaPresetDao _rutinaPresetDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(4) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `actividades` (`id` TEXT NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `dias` (`fecha` TEXT NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`fecha`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `registro` (`ts` INTEGER NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`ts`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `dia_presets` (`id` TEXT NOT NULL, `nombre` TEXT NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `franjas` (`id` TEXT NOT NULL, `nombre` TEXT NOT NULL, `wStart` INTEGER NOT NULL, `wEnd` INTEGER NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `rutina_presets` (`id` TEXT NOT NULL, `nombre` TEXT NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9e7bd3b102acae3016fcf971d914d9a1')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `actividades`");
        db.execSQL("DROP TABLE IF EXISTS `dias`");
        db.execSQL("DROP TABLE IF EXISTS `registro`");
        db.execSQL("DROP TABLE IF EXISTS `dia_presets`");
        db.execSQL("DROP TABLE IF EXISTS `franjas`");
        db.execSQL("DROP TABLE IF EXISTS `rutina_presets`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsActividades = new HashMap<String, TableInfo.Column>(2);
        _columnsActividades.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActividades.put("json", new TableInfo.Column("json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysActividades = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesActividades = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoActividades = new TableInfo("actividades", _columnsActividades, _foreignKeysActividades, _indicesActividades);
        final TableInfo _existingActividades = TableInfo.read(db, "actividades");
        if (!_infoActividades.equals(_existingActividades)) {
          return new RoomOpenHelper.ValidationResult(false, "actividades(com.vampa.bloqtime.data.ActividadEntity).\n"
                  + " Expected:\n" + _infoActividades + "\n"
                  + " Found:\n" + _existingActividades);
        }
        final HashMap<String, TableInfo.Column> _columnsDias = new HashMap<String, TableInfo.Column>(2);
        _columnsDias.put("fecha", new TableInfo.Column("fecha", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDias.put("json", new TableInfo.Column("json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDias = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDias = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDias = new TableInfo("dias", _columnsDias, _foreignKeysDias, _indicesDias);
        final TableInfo _existingDias = TableInfo.read(db, "dias");
        if (!_infoDias.equals(_existingDias)) {
          return new RoomOpenHelper.ValidationResult(false, "dias(com.vampa.bloqtime.data.DiaEntity).\n"
                  + " Expected:\n" + _infoDias + "\n"
                  + " Found:\n" + _existingDias);
        }
        final HashMap<String, TableInfo.Column> _columnsRegistro = new HashMap<String, TableInfo.Column>(2);
        _columnsRegistro.put("ts", new TableInfo.Column("ts", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRegistro.put("json", new TableInfo.Column("json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRegistro = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRegistro = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRegistro = new TableInfo("registro", _columnsRegistro, _foreignKeysRegistro, _indicesRegistro);
        final TableInfo _existingRegistro = TableInfo.read(db, "registro");
        if (!_infoRegistro.equals(_existingRegistro)) {
          return new RoomOpenHelper.ValidationResult(false, "registro(com.vampa.bloqtime.data.RegistroEntity).\n"
                  + " Expected:\n" + _infoRegistro + "\n"
                  + " Found:\n" + _existingRegistro);
        }
        final HashMap<String, TableInfo.Column> _columnsDiaPresets = new HashMap<String, TableInfo.Column>(3);
        _columnsDiaPresets.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiaPresets.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDiaPresets.put("json", new TableInfo.Column("json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDiaPresets = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDiaPresets = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDiaPresets = new TableInfo("dia_presets", _columnsDiaPresets, _foreignKeysDiaPresets, _indicesDiaPresets);
        final TableInfo _existingDiaPresets = TableInfo.read(db, "dia_presets");
        if (!_infoDiaPresets.equals(_existingDiaPresets)) {
          return new RoomOpenHelper.ValidationResult(false, "dia_presets(com.vampa.bloqtime.data.DiaPresetEntity).\n"
                  + " Expected:\n" + _infoDiaPresets + "\n"
                  + " Found:\n" + _existingDiaPresets);
        }
        final HashMap<String, TableInfo.Column> _columnsFranjas = new HashMap<String, TableInfo.Column>(5);
        _columnsFranjas.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFranjas.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFranjas.put("wStart", new TableInfo.Column("wStart", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFranjas.put("wEnd", new TableInfo.Column("wEnd", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFranjas.put("json", new TableInfo.Column("json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFranjas = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFranjas = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFranjas = new TableInfo("franjas", _columnsFranjas, _foreignKeysFranjas, _indicesFranjas);
        final TableInfo _existingFranjas = TableInfo.read(db, "franjas");
        if (!_infoFranjas.equals(_existingFranjas)) {
          return new RoomOpenHelper.ValidationResult(false, "franjas(com.vampa.bloqtime.data.FranjaEntity).\n"
                  + " Expected:\n" + _infoFranjas + "\n"
                  + " Found:\n" + _existingFranjas);
        }
        final HashMap<String, TableInfo.Column> _columnsRutinaPresets = new HashMap<String, TableInfo.Column>(3);
        _columnsRutinaPresets.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRutinaPresets.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRutinaPresets.put("json", new TableInfo.Column("json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRutinaPresets = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRutinaPresets = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRutinaPresets = new TableInfo("rutina_presets", _columnsRutinaPresets, _foreignKeysRutinaPresets, _indicesRutinaPresets);
        final TableInfo _existingRutinaPresets = TableInfo.read(db, "rutina_presets");
        if (!_infoRutinaPresets.equals(_existingRutinaPresets)) {
          return new RoomOpenHelper.ValidationResult(false, "rutina_presets(com.vampa.bloqtime.data.RutinaPresetEntity).\n"
                  + " Expected:\n" + _infoRutinaPresets + "\n"
                  + " Found:\n" + _existingRutinaPresets);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "9e7bd3b102acae3016fcf971d914d9a1", "ade880638da59aabbcb1166d89916c7d");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "actividades","dias","registro","dia_presets","franjas","rutina_presets");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `actividades`");
      _db.execSQL("DELETE FROM `dias`");
      _db.execSQL("DELETE FROM `registro`");
      _db.execSQL("DELETE FROM `dia_presets`");
      _db.execSQL("DELETE FROM `franjas`");
      _db.execSQL("DELETE FROM `rutina_presets`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ActividadDao.class, ActividadDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DiaDao.class, DiaDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(RegistroDao.class, RegistroDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DiaPresetDao.class, DiaPresetDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FranjaDao.class, FranjaDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(RutinaPresetDao.class, RutinaPresetDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ActividadDao actividadDao() {
    if (_actividadDao != null) {
      return _actividadDao;
    } else {
      synchronized(this) {
        if(_actividadDao == null) {
          _actividadDao = new ActividadDao_Impl(this);
        }
        return _actividadDao;
      }
    }
  }

  @Override
  public DiaDao diaDao() {
    if (_diaDao != null) {
      return _diaDao;
    } else {
      synchronized(this) {
        if(_diaDao == null) {
          _diaDao = new DiaDao_Impl(this);
        }
        return _diaDao;
      }
    }
  }

  @Override
  public RegistroDao registroDao() {
    if (_registroDao != null) {
      return _registroDao;
    } else {
      synchronized(this) {
        if(_registroDao == null) {
          _registroDao = new RegistroDao_Impl(this);
        }
        return _registroDao;
      }
    }
  }

  @Override
  public DiaPresetDao diaPresetDao() {
    if (_diaPresetDao != null) {
      return _diaPresetDao;
    } else {
      synchronized(this) {
        if(_diaPresetDao == null) {
          _diaPresetDao = new DiaPresetDao_Impl(this);
        }
        return _diaPresetDao;
      }
    }
  }

  @Override
  public FranjaDao franjaDao() {
    if (_franjaDao != null) {
      return _franjaDao;
    } else {
      synchronized(this) {
        if(_franjaDao == null) {
          _franjaDao = new FranjaDao_Impl(this);
        }
        return _franjaDao;
      }
    }
  }

  @Override
  public RutinaPresetDao rutinaPresetDao() {
    if (_rutinaPresetDao != null) {
      return _rutinaPresetDao;
    } else {
      synchronized(this) {
        if(_rutinaPresetDao == null) {
          _rutinaPresetDao = new RutinaPresetDao_Impl(this);
        }
        return _rutinaPresetDao;
      }
    }
  }
}
