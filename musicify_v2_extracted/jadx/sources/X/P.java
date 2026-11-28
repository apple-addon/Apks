package X;

import I.InterfaceC1249l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", l = {663, 670}, m = "animateScrollToPage", v = 1)
public final class P extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1249l f25210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f25211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U f25212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(U u9, p150gi.c cVar) {
        super(cVar);
        this.f25212d = u9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f25211c = obj;
        this.f25213e |= Integer.MIN_VALUE;
        return this.f25212d.f(0, null, this);
    }
}
