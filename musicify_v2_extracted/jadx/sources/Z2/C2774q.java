package Z2;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {BR.menuItem}, m = "waitForReady", v = 1)
public final class C2774q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2764l.d f27866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2764l f27868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2774q(C2764l c2764l, p150gi.c cVar) {
        super(cVar);
        this.f27868c = c2764l;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27867b = obj;
        this.f27869d |= Integer.MIN_VALUE;
        return this.f27868c.m(this);
    }
}
