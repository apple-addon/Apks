package E8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Dh.e, Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f3286b;

    public h() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f3285a = r0
            return
    }

    public h(int r3) {
            r2 = this;
            r2.<init>()
            kotlin.Pair r3 = new kotlin.Pair
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 0
            r3.<init>(r0, r1)
            Qj.y0 r3 = Qj.z0.a(r3)
            r2.f3285a = r3
            T4.q r0 = new T4.q
            r1 = 0
            r0.<init>(r3, r1)
            r2.f3286b = r0
            return
    }

    public /* synthetic */ h(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f3285a = r1
            r0.f3286b = r2
            r0.<init>()
            return
    }

    public synchronized java.util.Map a() {
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2.f3286b     // Catch: java.lang.Throwable -> L17
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r2.f3285a     // Catch: java.lang.Throwable -> L17
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L17
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L17
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)     // Catch: java.lang.Throwable -> L17
            r2.f3286b = r0     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L1f
        L19:
            java.lang.Object r0 = r2.f3286b     // Catch: java.lang.Throwable -> L17
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)
            return r0
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r3.f3285a
            E8.e r0 = (E8.e) r0
            s8.a r0 = r0.f3271d
            E8.i r1 = new E8.i
            java.lang.String r4 = r4.getMessage()
            java.lang.String r2 = "DownloadManagerV3"
            java.lang.String r4 = A.b.e(r2, r4)
            r1.<init>(r4)
            r0.getClass()
            r1.getMessage()
            p080dc.c.c(r1)
            java.lang.Object r4 = r3.f3285a
            E8.e r4 = (E8.e) r4
            G8.x r4 = r4.f3273f
            C8.b r0 = new C8.b
            java.lang.Object r1 = r3.f3286b
            H8.b r1 = (H8.b) r1
            r0.<init>(r1)
            r4.i(r0)
            java.lang.Object r4 = r3.f3285a
            E8.e r4 = (E8.e) r4
            java.util.LinkedHashMap r0 = r4.f3278x
            java.lang.Object r3 = r3.f3286b
            H8.b r3 = (H8.b) r3
            monitor-enter(r0)
            java.util.LinkedHashMap r4 = r4.f3278x     // Catch: java.lang.Throwable -> L51
            long r1 = r3.f6179a     // Catch: java.lang.Throwable -> L51
            java.lang.Long r3 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L51
            r4.remove(r3)     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L51
            monitor-exit(r0)
            return
        L51:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r2) {
            r1 = this;
            java.lang.Object r2 = r1.f3285a
            Rf.d r2 = (Rf.C2018d) r2
            java.lang.Object r1 = r1.f3286b
            Ve.l r1 = (Ve.l) r1
            java.lang.Object r0 = r2.f18264f
            monitor-enter(r0)
            java.util.HashSet r2 = r2.f18263e     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r1
    }

    public void c(java.lang.Object r3) {
            r2 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.Object r2 = r2.f3285a
            Qj.y0 r2 = (Qj.y0) r2
            java.lang.Object r1 = r2.getValue()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1, r3)
            r2.getClass()
            r3 = 0
            r2.j(r3, r0)
            return
    }
}
