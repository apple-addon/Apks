package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2207c;

    public /* synthetic */ E(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2205a = r2
            r0.f2206b = r1
            r0.f2207c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f2205a
            switch(r0) {
                case 0: goto L75;
                case 1: goto L40;
                case 2: goto L30;
                case 3: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f2206b
            T0.A r0 = (T0.A) r0
            T0.A.a(r0)
            java.lang.Object r3 = r3.f2207c
            p1.a1 r3 = (p312p1.InterfaceC5645a1) r3
            if (r3 == 0) goto L15
            r3.a()
        L15:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L18:
            int r0 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
            java.lang.Object r0 = r3.f2206b
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r0 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment) r0
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r1 = r0.x1()
            com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.t1()
            java.lang.Object r3 = r3.f2207c
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r3 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b) r3
            r1.performAction(r0, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L30:
            java.lang.Object r0 = r3.f2207c
            Sa.Q r0 = (Sa.Q) r0
            java.io.Serializable r0 = r0.f19232a
            java.lang.Object r3 = r3.f2206b
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L40:
            java.lang.Object r0 = r3.f2206b
            Q5.c r0 = (Q5.c) r0
            java.lang.Object r3 = r3.f2207c
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3
            java.lang.Object r1 = Q5.h.f15677b
            monitor-enter(r1)
            java.util.LinkedHashMap r2 = Q5.h.f15678c     // Catch: java.lang.Throwable -> L6d
            r2.remove(r0)     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L6f
            M5.r r0 = M5.r.a()     // Catch: java.lang.Throwable -> L6d
            int r2 = Q5.k.f15694a     // Catch: java.lang.Throwable -> L6d
            r0.getClass()     // Catch: java.lang.Throwable -> L6d
            Q5.h r0 = Q5.h.f15676a     // Catch: java.lang.Throwable -> L6d
            r3.unregisterNetworkCallback(r0)     // Catch: java.lang.Throwable -> L6d
            r3 = 0
            Q5.h.f15681f = r3     // Catch: java.lang.Throwable -> L6d
            r0 = 0
            Q5.h.f15679d = r0     // Catch: java.lang.Throwable -> L6d
            Q5.h.f15680e = r3     // Catch: java.lang.Throwable -> L6d
            goto L6f
        L6d:
            r3 = move-exception
            goto L73
        L6f:
            monitor-exit(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L73:
            monitor-exit(r1)
            throw r3
        L75:
            java.lang.Object r0 = r3.f2207c
            Ck.K r0 = (Ck.K) r0
            z0.C0 r0 = r0.f2228k
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r3 = r3.f2206b
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
