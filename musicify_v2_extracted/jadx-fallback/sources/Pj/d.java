package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {759}, m = "receiveCatching-JP2dKIU$suspendImpl")
public final class d<E> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pj.c<E> f15517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15518c;

    public d(Pj.c r1, p150gi.c r2) {
            r0 = this;
            r0.f15517b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f15516a = r2
            int r2 = r1.f15518c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f15518c = r2
            Pj.c<E> r2 = r1.f15517b
            java.lang.Object r1 = Pj.c.C(r2, r1)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L14
            return r1
        L14:
            Pj.l r2 = new Pj.l
            r2.<init>(r1)
            return r2
    }
}
