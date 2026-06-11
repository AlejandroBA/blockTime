package com.vampa.bloqtime;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u000bH\u0016J\"\u0010\u001f\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020$H\u0002J&\u0010%\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0\'2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\u000bH\u0002J3\u0010-\u001a\u00020\u000b2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\'2\b\b\u0002\u0010.\u001a\u00020/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010 \u00a2\u0006\u0002\u00101J-\u00102\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(032\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010 H\u0002\u00a2\u0006\u0002\u00101J\u0006\u00104\u001a\u00020\u000bJ\b\u00105\u001a\u00020\u000bH\u0002J\u0006\u00106\u001a\u00020\u000bJ\"\u00107\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u00108\u001a\u00020 2\b\b\u0002\u00109\u001a\u00020/H\u0002J\b\u0010:\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0018\u00010\bR\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2 = {"Lcom/vampa/bloqtime/TimerService;", "Landroid/app/Service;", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "timerJob", "Lkotlinx/coroutines/Job;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "acquireWakeLock", "", "beep", "buildNotif", "Landroid/app/Notification;", "title", "", "text", "clearPersistedState", "createChannel", "finRun", "loadPersistedState", "Lcom/vampa/bloqtime/TimerService$PersistedState;", "notifyTimeUp", "nombre", "onBind", "", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "", "flags", "startId", "openAppIntent", "Landroid/app/PendingIntent;", "persistState", "cola", "", "Lcom/vampa/bloqtime/data/Bloque;", "actual", "blockEndTimeMs", "", "releaseWakeLock", "siguienteBloque", "primero", "", "restanteSeg", "(Ljava/util/List;ZLjava/lang/Integer;)V", "startBlock", "", "stop", "tick", "togglePause", "updateNotif", "restaSeg", "paused", "vibrate", "Companion", "PersistedState", "app_debug"})
public final class TimerService extends android.app.Service {
    @org.jetbrains.annotations.Nullable()
    private static com.vampa.bloqtime.TimerService instance;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.vampa.bloqtime.data.RunState> runState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> _runComplete = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.SharedFlow<kotlin.Unit> runComplete = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_ID = "bloqtime_timer";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_ID_ALERT = "bloqtime_alert";
    public static final int NOTIF_ID = 1001;
    public static final int NOTIF_ID_ALERT = 1002;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_QUEUE = "queue_json";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_OFFSET = "offset_seg";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "timer_state";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_STATE = "saved_state";
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job timerJob;
    @org.jetbrains.annotations.Nullable()
    private android.os.PowerManager.WakeLock wakeLock;
    @org.jetbrains.annotations.NotNull()
    public static final com.vampa.bloqtime.TimerService.Companion Companion = null;
    
    public TimerService() {
        super();
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Void onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    public final void siguienteBloque(@org.jetbrains.annotations.Nullable()
    java.util.List<com.vampa.bloqtime.data.Bloque> cola, boolean primero, @org.jetbrains.annotations.Nullable()
    java.lang.Integer restanteSeg) {
    }
    
    public final void togglePause() {
    }
    
    public final void stop() {
    }
    
    private final void startBlock(java.util.List<com.vampa.bloqtime.data.Bloque> cola, boolean primero, java.lang.Integer restanteSeg) {
    }
    
    private final void tick() {
    }
    
    private final void finRun() {
    }
    
    private final void persistState(java.util.List<com.vampa.bloqtime.data.Bloque> cola, com.vampa.bloqtime.data.Bloque actual, long blockEndTimeMs) {
    }
    
    private final com.vampa.bloqtime.TimerService.PersistedState loadPersistedState() {
        return null;
    }
    
    private final void clearPersistedState() {
    }
    
    private final void acquireWakeLock() {
    }
    
    private final void releaseWakeLock() {
    }
    
    private final void createChannel() {
    }
    
    private final android.app.PendingIntent openAppIntent() {
        return null;
    }
    
    private final android.app.Notification buildNotif(java.lang.String title, java.lang.String text) {
        return null;
    }
    
    private final void updateNotif(java.lang.String nombre, int restaSeg, boolean paused) {
    }
    
    private final void notifyTimeUp(java.lang.String nombre) {
    }
    
    private final void beep() {
    }
    
    @kotlin.Suppress(names = {"DEPRECATION"})
    private final void vibrate() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006\u001f"}, d2 = {"Lcom/vampa/bloqtime/TimerService$Companion;", "", "()V", "CHANNEL_ID", "", "CHANNEL_ID_ALERT", "EXTRA_OFFSET", "EXTRA_QUEUE", "KEY_STATE", "NOTIF_ID", "", "NOTIF_ID_ALERT", "PREFS_NAME", "_runComplete", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "instance", "Lcom/vampa/bloqtime/TimerService;", "getInstance", "()Lcom/vampa/bloqtime/TimerService;", "setInstance", "(Lcom/vampa/bloqtime/TimerService;)V", "runComplete", "Lkotlinx/coroutines/flow/SharedFlow;", "getRunComplete", "()Lkotlinx/coroutines/flow/SharedFlow;", "runState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vampa/bloqtime/data/RunState;", "getRunState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.vampa.bloqtime.TimerService getInstance() {
            return null;
        }
        
        public final void setInstance(@org.jetbrains.annotations.Nullable()
        com.vampa.bloqtime.TimerService p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.MutableStateFlow<com.vampa.bloqtime.data.RunState> getRunState() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.SharedFlow<kotlin.Unit> getRunComplete() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2 = {"Lcom/vampa/bloqtime/TimerService$PersistedState;", "", "cola", "", "Lcom/vampa/bloqtime/data/Bloque;", "actual", "blockEndTimeMs", "", "(Ljava/util/List;Lcom/vampa/bloqtime/data/Bloque;J)V", "getActual", "()Lcom/vampa/bloqtime/data/Bloque;", "getBlockEndTimeMs", "()J", "getCola", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    static final class PersistedState {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.vampa.bloqtime.data.Bloque> cola = null;
        @org.jetbrains.annotations.NotNull()
        private final com.vampa.bloqtime.data.Bloque actual = null;
        private final long blockEndTimeMs = 0L;
        
        public PersistedState(@org.jetbrains.annotations.NotNull()
        java.util.List<com.vampa.bloqtime.data.Bloque> cola, @org.jetbrains.annotations.NotNull()
        com.vampa.bloqtime.data.Bloque actual, long blockEndTimeMs) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.vampa.bloqtime.data.Bloque> getCola() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.vampa.bloqtime.data.Bloque getActual() {
            return null;
        }
        
        public final long getBlockEndTimeMs() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.vampa.bloqtime.data.Bloque> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.vampa.bloqtime.data.Bloque component2() {
            return null;
        }
        
        public final long component3() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.vampa.bloqtime.TimerService.PersistedState copy(@org.jetbrains.annotations.NotNull()
        java.util.List<com.vampa.bloqtime.data.Bloque> cola, @org.jetbrains.annotations.NotNull()
        com.vampa.bloqtime.data.Bloque actual, long blockEndTimeMs) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}