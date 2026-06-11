package com.vampa.bloqtime;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0019J\u0016\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u001dJ\u000e\u0010\'\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010(\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010)\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010*\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010+\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010,\u001a\u00020\u0019J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0010\u00100\u001a\u00020\u00192\b\b\u0002\u00101\u001a\u00020#J\u000e\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u001dJ\u0006\u00104\u001a\u00020\u0019J\u0006\u00105\u001a\u00020\u0019J\b\u00106\u001a\u000207H\u0002J\u0006\u00108\u001a\u00020\u001dJ\u000e\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020\u0019J\u0006\u0010=\u001a\u00020\u0019J\b\u0010>\u001a\u00020\u0019H\u0014J\u001a\u0010?\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010&\u001a\u00020\u001dH\u0002J\u000e\u0010@\u001a\u00020\u00192\u0006\u0010A\u001a\u000207J\u0016\u0010B\u001a\u00020\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0016\u0010D\u001a\u00020\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0.H\u0002J\u000e\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020HJ\u000e\u0010I\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u001dJ\u000e\u0010K\u001a\u00020\u00192\u0006\u0010J\u001a\u000207J\u000e\u0010L\u001a\u00020\u00192\u0006\u0010J\u001a\u000207J\u000e\u0010M\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u001dJ\u000e\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u000207J\u0006\u0010P\u001a\u00020\u0019J\u000e\u0010Q\u001a\u00020\u00192\u0006\u0010:\u001a\u00020;J\u000e\u0010R\u001a\u00020\u00192\u0006\u0010S\u001a\u00020/J\u000e\u0010T\u001a\u00020\u00192\u0006\u0010S\u001a\u00020/J\u000e\u0010U\u001a\u00020\u00192\u0006\u0010V\u001a\u00020WR\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\r\u00a8\u0006X"}, d2 = {"Lcom/vampa/bloqtime/MainViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_doneTally", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vampa/bloqtime/data/DoneTally;", "_state", "Lcom/vampa/bloqtime/UiState;", "doneTally", "Lkotlinx/coroutines/flow/StateFlow;", "getDoneTally", "()Lkotlinx/coroutines/flow/StateFlow;", "localRepo", "Lcom/vampa/bloqtime/data/Repository;", "runState", "Lcom/vampa/bloqtime/data/RunState;", "getRunState", "saveActJob", "Lkotlinx/coroutines/Job;", "saveRegJob", "state", "getState", "addActividad", "", "addBloqueARutina", "cargarDiaPreset", "id", "", "cargarEjemplo", "cargarFranjaEnRutina", "franja", "Lcom/vampa/bloqtime/data/Franja;", "expandir", "", "cargarRutina", "confirmarBloque", "outcome", "cycleColor", "deleteActividad", "eliminarDiaPreset", "eliminarFranja", "eliminarRutina", "empezarRun", "flattenBiblioteca", "", "Lcom/vampa/bloqtime/data/Actividad;", "generarHoy", "fresh", "guardarDiaPreset", "nombre", "guardarFranja", "guardarRutina", "horaActualSeg", "", "hoyStr", "isPinned", "bloque", "Lcom/vampa/bloqtime/data/Bloque;", "limpiarBiblioteca", "listoAntes", "onCleared", "registrar", "removeRutinaItem", "index", "saveActividadesAsync", "list", "saveRegistroAsync", "Lcom/vampa/bloqtime/data/RegistroEntry;", "setBibliotecaMode", "mode", "Lcom/vampa/bloqtime/data/BibliotecaMode;", "setFranjaNombre", "v", "setFranjaWEnd", "setFranjaWStart", "setRutinaNombre", "setTab", "tab", "togglePause", "togglePin", "updateActividad", "updated", "updateBloqueEnRutina", "updateSettings", "s", "Lcom/vampa/bloqtime/data/Settings;", "app_debug"})
public final class MainViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.vampa.bloqtime.data.Repository localRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vampa.bloqtime.UiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vampa.bloqtime.UiState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vampa.bloqtime.data.RunState> runState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vampa.bloqtime.data.DoneTally> _doneTally = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vampa.bloqtime.data.DoneTally> doneTally = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job saveActJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job saveRegJob;
    
    public MainViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vampa.bloqtime.UiState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vampa.bloqtime.data.RunState> getRunState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vampa.bloqtime.data.DoneTally> getDoneTally() {
        return null;
    }
    
    public final void addActividad() {
    }
    
    public final void updateActividad(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Actividad updated) {
    }
    
    public final void deleteActividad(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void cycleColor(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void cargarEjemplo() {
    }
    
    private final void saveActividadesAsync(java.util.List<com.vampa.bloqtime.data.Actividad> list) {
    }
    
    public final void setBibliotecaMode(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.BibliotecaMode mode) {
    }
    
    public final void setFranjaNombre(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setFranjaWStart(int v) {
    }
    
    public final void setFranjaWEnd(int v) {
    }
    
    public final void setRutinaNombre(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void limpiarBiblioteca() {
    }
    
    public final void guardarFranja() {
    }
    
    public final void eliminarFranja(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void guardarRutina() {
    }
    
    public final void cargarRutina(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void eliminarRutina(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void cargarFranjaEnRutina(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Franja franja, boolean expandir) {
    }
    
    public final void addBloqueARutina() {
    }
    
    public final void removeRutinaItem(int index) {
    }
    
    public final void updateBloqueEnRutina(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Actividad updated) {
    }
    
    private final java.util.List<com.vampa.bloqtime.data.Actividad> flattenBiblioteca() {
        return null;
    }
    
    public final void generarHoy(boolean fresh) {
    }
    
    public final void togglePin(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Bloque bloque) {
    }
    
    public final boolean isPinned(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Bloque bloque) {
        return false;
    }
    
    public final void guardarDiaPreset(@org.jetbrains.annotations.NotNull()
    java.lang.String nombre) {
    }
    
    public final void cargarDiaPreset(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void eliminarDiaPreset(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void empezarRun() {
    }
    
    public final void listoAntes() {
    }
    
    public final void confirmarBloque(@org.jetbrains.annotations.NotNull()
    java.lang.String outcome) {
    }
    
    public final void togglePause() {
    }
    
    public final void updateSettings(@org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Settings s) {
    }
    
    public final void setTab(int tab) {
    }
    
    private final void registrar(com.vampa.bloqtime.data.Bloque bloque, java.lang.String outcome) {
    }
    
    private final void saveRegistroAsync(java.util.List<com.vampa.bloqtime.data.RegistroEntry> list) {
    }
    
    private final int horaActualSeg() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String hoyStr() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
}