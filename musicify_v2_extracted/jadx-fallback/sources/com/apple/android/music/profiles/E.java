package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47595c;

    public /* synthetic */ E(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f47593a = r2
            r0.f47594b = r1
            r0.f47595c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f47593a
            switch(r0) {
                case 0: goto L47;
                case 1: goto L32;
                case 2: goto L25;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f47594b
            U.L r0 = (U.L) r0
            boolean r1 = r0.d()
            if (r1 != 0) goto L11
            r3 = 0
            goto L20
        L11:
            w0.n1 r1 = new w0.n1
            r2 = 0
            r1.<init>(r0, r2)
            r0 = 3
            java.lang.Object r3 = r3.f47595c
            Nj.G r3 = (Nj.G) r3
            Nj.C1699g.c(r3, r2, r2, r1, r0)
            r3 = 1
        L20:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L25:
            java.lang.Object r0 = r3.f47594b
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r3 = r3.f47595c
            java.lang.String r3 = (java.lang.String) r3
            java.io.File r3 = Jc.a.d(r0, r3)
            return r3
        L32:
            j3.e$a r0 = new j3.e$a
            java.lang.Object r1 = r3.f47595c
            androidx.glance.session.SessionWorker$d$a r1 = (androidx.glance.session.SessionWorker.d.a) r1
            r2 = 0
            r0.<init>(r1, r2)
            r1 = 3
            java.lang.Object r3 = r3.f47594b
            Nj.G r3 = (Nj.G) r3
            Nj.C1699g.c(r3, r2, r2, r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L47:
            java.lang.Object r0 = r3.f47594b
            com.apple.android.music.profiles.W r0 = (com.apple.android.music.profiles.W) r0
            com.apple.android.music.profiles.W$d r0 = (com.apple.android.music.profiles.W.d) r0
            java.lang.String r0 = r0.f47680a
            java.lang.String r1 = "Profile ID mismatch: entity.id="
            java.lang.String r2 = ", expected="
            java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
            java.lang.Object r3 = r3.f47595c
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
