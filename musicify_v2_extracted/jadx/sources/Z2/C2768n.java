package Z2;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {BR.isDividerVisible}, m = "processEvent$suspendImpl", v = 1)
public final class C2768n extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2764l f27824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2764l f27826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2768n(C2764l c2764l, p150gi.c cVar) {
        super(cVar);
        this.f27826c = c2764l;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27825b = obj;
        this.f27827d |= Integer.MIN_VALUE;
        return C2764l.k(this.f27826c, null, null, this);
    }
}
