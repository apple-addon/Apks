package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {422, 426}, m = "onSubscription")
public final class B0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Qj.C0 f15927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rj.w f15928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Qj.C0<java.lang.Object> f15930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15931e;

    public B0(Qj.C0 r1, p150gi.c r2) {
            r0 = this;
            r0.f15930d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f15929c = r2
            int r2 = r1.f15931e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f15931e = r2
            Qj.C0<java.lang.Object> r2 = r1.f15930d
            java.lang.Object r1 = r2.c(r1)
            return r1
    }
}
