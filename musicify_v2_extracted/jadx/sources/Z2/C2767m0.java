package Z2;

import Z2.AbstractC2753f0;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager", f = "GlanceAppWidgetManager.kt", l = {BR.extendGradientColor}, m = "getGlanceIds", v = 1)
public final class C2767m0<T extends AbstractC2753f0> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f27819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2761j0 f27821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27822d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2767m0(C2761j0 c2761j0, p150gi.c cVar) {
        super(cVar);
        this.f27821c = c2761j0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27820b = obj;
        this.f27822d |= Integer.MIN_VALUE;
        return this.f27821c.d(null, this);
    }
}
