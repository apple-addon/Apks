package Z2;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetManager", f = "GlanceAppWidgetManager.kt", l = {132, BR.errorMode}, m = "getState", v = 1)
public final class C2769n0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2761j0 f27828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2761j0 f27830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2769n0(C2761j0 c2761j0, p150gi.c cVar) {
        super(cVar);
        this.f27830c = c2761j0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27829b = obj;
        this.f27831d |= Integer.MIN_VALUE;
        C2761j0.a aVar = C2761j0.f27778d;
        return this.f27830c.e(this);
    }
}
