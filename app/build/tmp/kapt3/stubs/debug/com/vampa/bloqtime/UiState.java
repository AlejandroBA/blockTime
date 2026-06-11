package com.vampa.bloqtime;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001B\u00c1\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0016\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0016H\u00c6\u0003J\t\u00107\u001a\u00020\fH\u00c6\u0003J\t\u00108\u001a\u00020\fH\u00c6\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0016H\u00c6\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010=\u001a\u00020\bH\u00c6\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H\u00c6\u0003J\t\u0010?\u001a\u00020\fH\u00c6\u0003J\t\u0010@\u001a\u00020\u000eH\u00c6\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u00c6\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u00c6\u0003J\t\u0010C\u001a\u00020\u0014H\u00c6\u0003J\u00c5\u0001\u0010D\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00162\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003H\u00c6\u0001J\u0013\u0010E\u001a\u00020\u000e2\b\u0010F\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010G\u001a\u00020\fH\u00d6\u0001J\t\u0010H\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u0011\u0010\u0018\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0017\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0011\u0010\u001b\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\'R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104\u00a8\u0006I"}, d2 = {"Lcom/vampa/bloqtime/UiState;", "", "actividades", "", "Lcom/vampa/bloqtime/data/Actividad;", "diaActual", "Lcom/vampa/bloqtime/data/DiaResult;", "settings", "Lcom/vampa/bloqtime/data/Settings;", "registro", "Lcom/vampa/bloqtime/data/RegistroEntry;", "selectedTab", "", "generando", "", "diaPresets", "Lcom/vampa/bloqtime/data/DiaPreset;", "franjas", "Lcom/vampa/bloqtime/data/Franja;", "bibliotecaMode", "Lcom/vampa/bloqtime/data/BibliotecaMode;", "franjaNombre", "", "franjaWStart", "franjaWEnd", "rutinaItems", "Lcom/vampa/bloqtime/data/RutinaItem;", "rutinaNombre", "rutinaPresets", "Lcom/vampa/bloqtime/data/RutinaPreset;", "(Ljava/util/List;Lcom/vampa/bloqtime/data/DiaResult;Lcom/vampa/bloqtime/data/Settings;Ljava/util/List;IZLjava/util/List;Ljava/util/List;Lcom/vampa/bloqtime/data/BibliotecaMode;Ljava/lang/String;IILjava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getActividades", "()Ljava/util/List;", "getBibliotecaMode", "()Lcom/vampa/bloqtime/data/BibliotecaMode;", "getDiaActual", "()Lcom/vampa/bloqtime/data/DiaResult;", "getDiaPresets", "getFranjaNombre", "()Ljava/lang/String;", "getFranjaWEnd", "()I", "getFranjaWStart", "getFranjas", "getGenerando", "()Z", "getRegistro", "getRutinaItems", "getRutinaNombre", "getRutinaPresets", "getSelectedTab", "getSettings", "()Lcom/vampa/bloqtime/data/Settings;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class UiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vampa.bloqtime.data.Actividad> actividades = null;
    @org.jetbrains.annotations.Nullable()
    private final com.vampa.bloqtime.data.DiaResult diaActual = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vampa.bloqtime.data.Settings settings = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vampa.bloqtime.data.RegistroEntry> registro = null;
    private final int selectedTab = 0;
    private final boolean generando = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vampa.bloqtime.data.DiaPreset> diaPresets = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vampa.bloqtime.data.Franja> franjas = null;
    @org.jetbrains.annotations.NotNull()
    private final com.vampa.bloqtime.data.BibliotecaMode bibliotecaMode = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String franjaNombre = null;
    private final int franjaWStart = 0;
    private final int franjaWEnd = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vampa.bloqtime.data.RutinaItem> rutinaItems = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rutinaNombre = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.vampa.bloqtime.data.RutinaPreset> rutinaPresets = null;
    
    public UiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.Actividad> actividades, @org.jetbrains.annotations.Nullable()
    com.vampa.bloqtime.data.DiaResult diaActual, @org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Settings settings, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.RegistroEntry> registro, int selectedTab, boolean generando, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.DiaPreset> diaPresets, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.Franja> franjas, @org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.BibliotecaMode bibliotecaMode, @org.jetbrains.annotations.NotNull()
    java.lang.String franjaNombre, int franjaWStart, int franjaWEnd, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.vampa.bloqtime.data.RutinaItem> rutinaItems, @org.jetbrains.annotations.NotNull()
    java.lang.String rutinaNombre, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.RutinaPreset> rutinaPresets) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.Actividad> getActividades() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.vampa.bloqtime.data.DiaResult getDiaActual() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vampa.bloqtime.data.Settings getSettings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.RegistroEntry> getRegistro() {
        return null;
    }
    
    public final int getSelectedTab() {
        return 0;
    }
    
    public final boolean getGenerando() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.DiaPreset> getDiaPresets() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.Franja> getFranjas() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vampa.bloqtime.data.BibliotecaMode getBibliotecaMode() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFranjaNombre() {
        return null;
    }
    
    public final int getFranjaWStart() {
        return 0;
    }
    
    public final int getFranjaWEnd() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.RutinaItem> getRutinaItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRutinaNombre() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.RutinaPreset> getRutinaPresets() {
        return null;
    }
    
    public UiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.Actividad> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    public final int component11() {
        return 0;
    }
    
    public final int component12() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.RutinaItem> component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.RutinaPreset> component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.vampa.bloqtime.data.DiaResult component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vampa.bloqtime.data.Settings component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.RegistroEntry> component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.DiaPreset> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.vampa.bloqtime.data.Franja> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vampa.bloqtime.data.BibliotecaMode component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.vampa.bloqtime.UiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.Actividad> actividades, @org.jetbrains.annotations.Nullable()
    com.vampa.bloqtime.data.DiaResult diaActual, @org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Settings settings, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.RegistroEntry> registro, int selectedTab, boolean generando, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.DiaPreset> diaPresets, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.Franja> franjas, @org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.BibliotecaMode bibliotecaMode, @org.jetbrains.annotations.NotNull()
    java.lang.String franjaNombre, int franjaWStart, int franjaWEnd, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.vampa.bloqtime.data.RutinaItem> rutinaItems, @org.jetbrains.annotations.NotNull()
    java.lang.String rutinaNombre, @org.jetbrains.annotations.NotNull()
    java.util.List<com.vampa.bloqtime.data.RutinaPreset> rutinaPresets) {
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