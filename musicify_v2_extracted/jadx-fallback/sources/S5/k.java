package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends android.net.ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S5.l f19134a;

    public k(S5.l r1) {
            r0 = this;
            r0.f19134a = r1
            r0.<init>()
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(android.net.Network r8, boolean r9) {
            r7 = this;
            java.lang.String r0 = "network"
            kotlin.jvm.internal.l.g(r8, r0)
            S5.l r0 = r7.f19134a
            android.net.ConnectivityManager r0 = r0.f19135f
            android.net.Network r0 = r0.getActiveNetwork()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L50
            M5.r r8 = M5.r.a()
            int r0 = S5.m.f19139a
            r8.getClass()
            S5.l r8 = r7.f19134a
            T r0 = r8.f19132e
            if (r0 != 0) goto L26
            java.lang.Object r0 = r8.a()
        L26:
            Q5.f r0 = (Q5.f) r0
            S5.l r8 = r7.f19134a
            java.lang.Object r1 = r8.f19136g
            monitor-enter(r1)
            boolean r2 = r8.f19137h     // Catch: java.lang.Throwable -> L4c
            if (r2 != r9) goto L33
            monitor-exit(r1)
            return
        L33:
            r8.f19137h = r9     // Catch: java.lang.Throwable -> L4c
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r1)
            S5.l r7 = r7.f19134a
            boolean r2 = r0.f15671a
            boolean r3 = r0.f15672b
            boolean r4 = r0.f15673c
            boolean r5 = r0.f15674d
            Q5.f r1 = new Q5.f
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.b(r1)
            return
        L4c:
            r0 = move-exception
            r7 = r0
            monitor-exit(r1)
            throw r7
        L50:
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(android.net.Network r2, android.net.NetworkCapabilities r3) {
            r1 = this;
            java.lang.String r0 = "network"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "capabilities"
            kotlin.jvm.internal.l.g(r3, r2)
            M5.r r2 = M5.r.a()
            int r0 = S5.m.f19139a
            r3.toString()
            r2.getClass()
            S5.l r1 = r1.f19134a
            boolean r2 = r1.f19137h
            Q5.f r2 = S5.m.a(r3, r2)
            r1.b(r2)
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(android.net.Network r8) {
            r7 = this;
            java.lang.String r0 = "network"
            kotlin.jvm.internal.l.g(r8, r0)
            M5.r r8 = M5.r.a()
            int r0 = S5.m.f19139a
            r8.getClass()
            Q5.f r1 = new Q5.f
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            S5.l r7 = r7.f19134a
            r7.b(r1)
            return
    }
}
