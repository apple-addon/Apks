package Pb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lb.b.a f15359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p448w2.a<com.apple.android.music.storeapi.model.Bag> f15360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p448w2.a<java.lang.Throwable> f15361c;

    public final void a(java.lang.Throwable r1) {
            r0 = this;
            w2.a<java.lang.Throwable> r0 = r0.f15361c
            if (r0 == 0) goto L8
            r0.accept(r1)
            return
        L8:
            lb.a r0 = Oc.c.h()
            r0.a()
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r1, r0)
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Exception -> L1b
            r0.recordException(r1)     // Catch: java.lang.Exception -> L1b
        L1b:
            return
    }

    public final void b() {
            r6 = this;
            lb.b r0 = D1.v.e()     // Catch: java.lang.Exception -> L35
            lb.b$a r1 = r6.f15359a     // Catch: java.lang.Exception -> L35
            java.lang.String r2 = "cacheOptions"
            kotlin.jvm.internal.l.g(r1, r2)     // Catch: java.lang.Exception -> L35
            Xj.c r2 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L35
            Xj.b r2 = Xj.b.f26480b     // Catch: java.lang.Exception -> L35
            Uj.d r2 = Nj.H.a(r2)     // Catch: java.lang.Exception -> L35
            Nj.L0 r3 = Gj.p.c()     // Catch: java.lang.Exception -> L35
            lb.c r4 = new lb.c     // Catch: java.lang.Exception -> L35
            r5 = 0
            r4.<init>(r0, r1, r5)     // Catch: java.lang.Exception -> L35
            r0 = 2
            Nj.O r0 = Nj.C1699g.a(r2, r3, r5, r4, r0)     // Catch: java.lang.Exception -> L35
            r0.z()     // Catch: java.lang.Exception -> L35
            r0.isActive()     // Catch: java.lang.Exception -> L35
            r0.e0()     // Catch: java.lang.Exception -> L35
            I.T r1 = new I.T     // Catch: java.lang.Exception -> L35
            r2 = 1
            r1.<init>(r6, r2, r0)     // Catch: java.lang.Exception -> L35
            r0.G(r1)     // Catch: java.lang.Exception -> L35
            return
        L35:
            r0 = move-exception
            r6.a(r0)
            return
    }
}
