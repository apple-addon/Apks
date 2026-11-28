package Ck;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.Scroller", f = "Scroller.kt", l = {BR.hideSeparator, BR.horizontalMargin, BR.inLibrary}, m = "scrollLoop")
public final class w0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f2431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u0.b f2432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u0.a f2433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.a f2434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u0 f2437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2438h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(u0 u0Var, p150gi.c cVar) {
        super(cVar);
        this.f2437g = u0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2436f = obj;
        this.f2438h |= Integer.MIN_VALUE;
        return u0.a(this.f2437g, this);
    }
}
