package com.vampa.bloqtime.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003\u001a\"\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000e\u0010\u000f\u001a.\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0016H\u0003\u001ab\u0010\u0017\u001a\u00020\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u0016\u0010\u001c\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003\u001a*\u0010\u001d\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b \u0010!\u001a\u0010\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u001aH\u0003\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006$"}, d2 = {"ActiveRunView", "", "run", "Lcom/vampa/bloqtime/data/RunState;", "settings", "Lcom/vampa/bloqtime/data/Settings;", "onListo", "Lkotlin/Function0;", "onPause", "AmbientBar", "progress", "", "color", "Landroidx/compose/ui/graphics/Color;", "AmbientBar-4WTKRHQ", "(FJ)V", "ConfirmacionView", "bloque", "Lcom/vampa/bloqtime/data/Bloque;", "nextNombre", "", "onConfirmar", "Lkotlin/Function1;", "CorrerScreen", "runState", "doneTally", "Lcom/vampa/bloqtime/data/DoneTally;", "onGoToDia", "EmptyRunView", "ProgressBar", "height", "Landroidx/compose/ui/unit/Dp;", "ProgressBar-Hht5A8o", "(FJF)V", "TallyView", "tally", "app_debug"})
public final class CorrerScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void CorrerScreen(@org.jetbrains.annotations.Nullable()
    com.vampa.bloqtime.data.RunState runState, @org.jetbrains.annotations.Nullable()
    com.vampa.bloqtime.data.DoneTally doneTally, @org.jetbrains.annotations.NotNull()
    com.vampa.bloqtime.data.Settings settings, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onListo, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onConfirmar, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onPause, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onGoToDia) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ActiveRunView(com.vampa.bloqtime.data.RunState run, com.vampa.bloqtime.data.Settings settings, kotlin.jvm.functions.Function0<kotlin.Unit> onListo, kotlin.jvm.functions.Function0<kotlin.Unit> onPause) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ConfirmacionView(com.vampa.bloqtime.data.Bloque bloque, java.lang.String nextNombre, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onConfirmar) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TallyView(com.vampa.bloqtime.data.DoneTally tally) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EmptyRunView(kotlin.jvm.functions.Function0<kotlin.Unit> onGoToDia) {
    }
}