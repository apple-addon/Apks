package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p146ge.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f58792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f58793b;

    public o(p146ge.q r1, p146ge.r r2) {
            r0 = this;
            r0.<init>()
            r0.f58792a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f58793b = r1
            return
    }

    public o(p308oi.l r1) {
            r0 = this;
            r0.<init>()
            r0.f58792a = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r0.f58793b = r1
            return
    }

    @Override // p146ge.r
    public void a(java.lang.String r5, long r6, int r8, G.b r9, long r10, long r12) {
            r4 = this;
            java.lang.Object r0 = r4.f58792a
            ge.r r0 = (p146ge.r) r0
            if (r0 == 0) goto L3e
            r1 = 2001(0x7d1, float:2.804E-42)
            if (r8 != r1) goto L3a
            java.lang.Object r4 = r4.f58793b
            ge.q r4 = (p146ge.q) r4
            int r8 = r4.f58799i
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            ge.b r2 = r4.f58823a
            java.lang.String r3 = "Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d"
            r2.c(r3, r8)
            de.F r4 = r4.f58798h
            de.h r4 = r4.f56751a
            java.util.concurrent.CopyOnWriteArrayList r4 = r4.f56840j
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L39
            java.lang.Object r8 = r4.next()
            de.h$a r8 = (p082de.C4929h.a) r8
            r8.zzh()
            goto L29
        L39:
            r8 = r1
        L3a:
            r4 = r0
            r4.a(r5, r6, r8, r9, r10, r12)
        L3e:
            return
    }

    @Override // p146ge.r
    public void b(java.lang.String r9, long r10, long r12, long r14) {
            r8 = this;
            java.lang.Object r8 = r8.f58792a
            r0 = r8
            ge.r r0 = (p146ge.r) r0
            if (r0 == 0) goto Le
            r1 = r9
            r2 = r10
            r4 = r12
            r6 = r14
            r0.b(r1, r2, r4, r6)
        Le:
            return
    }
}
