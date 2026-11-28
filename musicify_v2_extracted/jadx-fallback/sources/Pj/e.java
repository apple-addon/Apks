package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3117}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pj.c<java.lang.Object> f15520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15521c;

    public e(Pj.c r1, p150gi.c r2) {
            r0 = this;
            r0.f15520b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.f15519a = r7
            int r7 = r6.f15521c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.f15521c = r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = Pj.c.f15499b
            r2 = 0
            r3 = 0
            Pj.c<java.lang.Object> r0 = r6.f15520b
            r1 = 0
            r5 = r6
            java.lang.Object r6 = r0.E(r1, r2, r3, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L1b
            return r6
        L1b:
            Pj.l r7 = new Pj.l
            r7.<init>(r6)
            return r7
    }
}
