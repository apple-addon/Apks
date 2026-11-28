package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {387, 394, 397}, m = "collect$suspendImpl")
public final class p0<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Qj.o0 f16177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Qj.InterfaceC1833h f16178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Qj.r0 f16179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f16180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Qj.o0<T> f16182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16183g;

    public p0(Qj.o0<T> r1, kotlin.coroutines.Continuation<? super Qj.p0> r2) {
            r0 = this;
            r0.f16182f = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f16181e = r2
            int r2 = r1.f16183g
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f16183g = r2
            Qj.o0<T> r2 = r1.f16182f
            r0 = 0
            fi.a r1 = Qj.o0.l(r2, r0, r1)
            return r1
    }
}
