package com.google.firebase.installations;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
public class FirebaseInstallationsRegistrar implements com.google.firebase.components.ComponentRegistrar {
    private static final java.lang.String LIBRARY_NAME = "fire-installations";

    public FirebaseInstallationsRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ Qg.g a(p326pg.v r0) {
            Qg.g r0 = lambda$getComponents$0(r0)
            return r0
    }

    private static Qg.g lambda$getComponents$0(p326pg.b r7) {
            Qg.f r0 = new Qg.f
            java.lang.Class<kg.f> r1 = p229kg.f.class
            java.lang.Object r1 = r7.a(r1)
            kg.f r1 = (p229kg.f) r1
            java.lang.Class<Ng.g> r2 = Ng.g.class
            Pg.b r2 = r7.f(r2)
            pg.u r3 = new pg.u
            java.lang.Class<og.a> r4 = p306og.a.class
            java.lang.Class<java.util.concurrent.ExecutorService> r5 = java.util.concurrent.ExecutorService.class
            r3.<init>(r4, r5)
            java.lang.Object r3 = r7.e(r3)
            java.util.concurrent.ExecutorService r3 = (java.util.concurrent.ExecutorService) r3
            pg.u r4 = new pg.u
            java.lang.Class<og.b> r5 = p306og.b.class
            java.lang.Class<java.util.concurrent.Executor> r6 = java.util.concurrent.Executor.class
            r4.<init>(r5, r6)
            java.lang.Object r7 = r7.e(r4)
            java.util.concurrent.Executor r7 = (java.util.concurrent.Executor) r7
            qg.o r4 = new qg.o
            r4.<init>(r7)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public java.util.List<p326pg.a<?>> getComponents() {
            r6 = this;
            java.lang.Class<Qg.g> r6 = Qg.g.class
            pg.a$a r6 = p326pg.a.a(r6)
            java.lang.String r0 = "fire-installations"
            r6.f68562a = r0
            java.lang.Class<kg.f> r1 = p229kg.f.class
            pg.k r1 = p326pg.k.a(r1)
            r6.a(r1)
            pg.k r1 = new pg.k
            java.lang.Class<Ng.g> r2 = Ng.g.class
            r3 = 0
            r4 = 1
            r1.<init>(r3, r4, r2)
            r6.a(r1)
            pg.u r1 = new pg.u
            java.lang.Class<og.a> r2 = p306og.a.class
            java.lang.Class<java.util.concurrent.ExecutorService> r5 = java.util.concurrent.ExecutorService.class
            r1.<init>(r2, r5)
            pg.k r2 = new pg.k
            r2.<init>(r1, r4, r3)
            r6.a(r2)
            pg.u r1 = new pg.u
            java.lang.Class<og.b> r2 = p306og.b.class
            java.lang.Class<java.util.concurrent.Executor> r5 = java.util.concurrent.Executor.class
            r1.<init>(r2, r5)
            pg.k r2 = new pg.k
            r2.<init>(r1, r4, r3)
            r6.a(r2)
            A3.f r1 = new A3.f
            r2 = 2
            r1.<init>(r2)
            r6.f68567f = r1
            pg.a r6 = r6.b()
            F3.m r1 = new F3.m
            r2 = 1
            r1.<init>(r2)
            java.lang.Class<Ng.f> r2 = Ng.f.class
            pg.a$a r2 = p326pg.a.a(r2)
            r2.f68566e = r4
            J4.Y r3 = new J4.Y
            r4 = 9
            r3.<init>(r1, r4)
            r2.f68567f = r3
            pg.a r1 = r2.b()
            java.lang.String r2 = "18.0.0"
            pg.a r0 = Xg.f.a(r0, r2)
            pg.a[] r6 = new p326pg.a[]{r6, r1, r0}
            java.util.List r6 = java.util.Arrays.asList(r6)
            return r6
    }
}
