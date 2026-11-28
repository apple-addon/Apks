package com.google.firebase.crashlytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsRegistrar implements com.google.firebase.components.ComponentRegistrar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f55550d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p326pg.u<java.util.concurrent.ExecutorService> f55551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p326pg.u<java.util.concurrent.ExecutorService> f55552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p326pg.u<java.util.concurrent.ExecutorService> f55553c;

    static {
            ah.c$a r0 = ah.c.a.CRASHLYTICS
            ah.a r1 = p019ah.a.f29075a
            java.lang.String r1 = "subscriberName"
            kotlin.jvm.internal.l.g(r0, r1)
            ah.c$a r1 = ah.c.a.PERFORMANCE
            if (r0 == r1) goto L2b
            java.util.Map<ah.c$a, ah.a$a> r1 = p019ah.a.f29076b
            boolean r2 = r1.containsKey(r0)
            if (r2 == 0) goto L19
            r0.toString()
            return
        L19:
            ah.a$a r2 = new ah.a$a
            Zj.c r3 = new Zj.c
            r4 = 1
            r3.<init>(r4)
            r2.<init>(r3)
            r1.put(r0, r2)
            r0.toString()
            return
        L2b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support."
            r0.<init>(r1)
            throw r0
    }

    public CrashlyticsRegistrar() {
            r3 = this;
            r3.<init>()
            pg.u r0 = new pg.u
            java.lang.Class<og.a> r1 = p306og.a.class
            java.lang.Class<java.util.concurrent.ExecutorService> r2 = java.util.concurrent.ExecutorService.class
            r0.<init>(r1, r2)
            r3.f55551a = r0
            pg.u r0 = new pg.u
            java.lang.Class<og.b> r1 = p306og.b.class
            r0.<init>(r1, r2)
            r3.f55552b = r0
            pg.u r0 = new pg.u
            java.lang.Class<og.c> r1 = p306og.c.class
            r0.<init>(r1, r2)
            r3.f55553c = r0
            return
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final java.util.List<p326pg.a<?>> getComponents() {
            r6 = this;
            java.lang.Class<com.google.firebase.crashlytics.FirebaseCrashlytics> r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.class
            pg.a$a r0 = p326pg.a.a(r0)
            java.lang.String r1 = "fire-cls"
            r0.f68562a = r1
            java.lang.Class<kg.f> r2 = p229kg.f.class
            pg.k r2 = p326pg.k.a(r2)
            r0.a(r2)
            java.lang.Class<Qg.g> r2 = Qg.g.class
            pg.k r2 = p326pg.k.a(r2)
            r0.a(r2)
            pg.u<java.util.concurrent.ExecutorService> r2 = r6.f55551a
            pg.k r3 = new pg.k
            r4 = 1
            r5 = 0
            r3.<init>(r2, r4, r5)
            r0.a(r3)
            pg.u<java.util.concurrent.ExecutorService> r2 = r6.f55552b
            pg.k r3 = new pg.k
            r3.<init>(r2, r4, r5)
            r0.a(r3)
            pg.u<java.util.concurrent.ExecutorService> r2 = r6.f55553c
            pg.k r3 = new pg.k
            r3.<init>(r2, r4, r5)
            r0.a(r3)
            pg.k r2 = new pg.k
            java.lang.Class<sg.a> r3 = p385sg.a.class
            r4 = 2
            r2.<init>(r5, r4, r3)
            r0.a(r2)
            pg.k r2 = new pg.k
            java.lang.Class<mg.a> r3 = p267mg.a.class
            r2.<init>(r5, r4, r3)
            r0.a(r2)
            pg.k r2 = new pg.k
            java.lang.Class<Yg.a> r3 = Yg.a.class
            r2.<init>(r5, r4, r3)
            r0.a(r2)
            G8.s r2 = new G8.s
            r3 = 5
            r2.<init>(r6, r3)
            r0.f68567f = r2
            r0.c(r4)
            pg.a r6 = r0.b()
            java.lang.String r0 = "19.4.1"
            pg.a r0 = Xg.f.a(r1, r0)
            pg.a[] r6 = new p326pg.a[]{r6, r0}
            java.util.List r6 = java.util.Arrays.asList(r6)
            return r6
    }
}
