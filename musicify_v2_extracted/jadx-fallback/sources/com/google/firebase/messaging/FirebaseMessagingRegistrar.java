package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
public class FirebaseMessagingRegistrar implements com.google.firebase.components.ComponentRegistrar {
    private static final java.lang.String LIBRARY_NAME = "fire-fcm";

    public FirebaseMessagingRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.google.firebase.messaging.FirebaseMessaging a(p326pg.u r0, p326pg.v r1) {
            com.google.firebase.messaging.FirebaseMessaging r0 = lambda$getComponents$0(r0, r1)
            return r0
    }

    private static /* synthetic */ com.google.firebase.messaging.FirebaseMessaging lambda$getComponents$0(p326pg.u r8, p326pg.b r9) {
            com.google.firebase.messaging.FirebaseMessaging r0 = new com.google.firebase.messaging.FirebaseMessaging
            java.lang.Class<kg.f> r1 = p229kg.f.class
            java.lang.Object r1 = r9.a(r1)
            kg.f r1 = (p229kg.f) r1
            java.lang.Class<Og.a> r2 = Og.a.class
            java.lang.Object r2 = r9.a(r2)
            Og.a r2 = (Og.a) r2
            java.lang.Class<Xg.g> r3 = Xg.g.class
            Pg.b r3 = r9.f(r3)
            java.lang.Class<Ng.h> r4 = Ng.h.class
            Pg.b r4 = r9.f(r4)
            java.lang.Class<Qg.g> r5 = Qg.g.class
            java.lang.Object r5 = r9.a(r5)
            Qg.g r5 = (Qg.g) r5
            Pg.b r6 = r9.d(r8)
            java.lang.Class<Mg.d> r8 = Mg.d.class
            java.lang.Object r8 = r9.a(r8)
            r7 = r8
            Mg.d r7 = (Mg.d) r7
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @androidx.annotation.Keep
    public java.util.List<p326pg.a<?>> getComponents() {
            r6 = this;
            pg.u r6 = new pg.u
            java.lang.Class<Gg.b> r0 = Gg.b.class
            java.lang.Class<Ed.i> r1 = Ed.i.class
            r6.<init>(r0, r1)
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r0 = com.google.firebase.messaging.FirebaseMessaging.class
            pg.a$a r0 = p326pg.a.a(r0)
            java.lang.String r1 = "fire-fcm"
            r0.f68562a = r1
            java.lang.Class<kg.f> r2 = p229kg.f.class
            pg.k r2 = p326pg.k.a(r2)
            r0.a(r2)
            pg.k r2 = new pg.k
            java.lang.Class<Og.a> r3 = Og.a.class
            r4 = 0
            r2.<init>(r4, r4, r3)
            r0.a(r2)
            pg.k r2 = new pg.k
            java.lang.Class<Xg.g> r3 = Xg.g.class
            r5 = 1
            r2.<init>(r4, r5, r3)
            r0.a(r2)
            pg.k r2 = new pg.k
            java.lang.Class<Ng.h> r3 = Ng.h.class
            r2.<init>(r4, r5, r3)
            r0.a(r2)
            java.lang.Class<Qg.g> r2 = Qg.g.class
            pg.k r2 = p326pg.k.a(r2)
            r0.a(r2)
            pg.k r2 = new pg.k
            r2.<init>(r6, r4, r5)
            r0.a(r2)
            java.lang.Class<Mg.d> r2 = Mg.d.class
            pg.k r2 = p326pg.k.a(r2)
            r0.a(r2)
            D9.k r2 = new D9.k
            r3 = 5
            r2.<init>(r6, r3)
            r0.f68567f = r2
            r0.c(r5)
            pg.a r6 = r0.b()
            java.lang.String r0 = "24.1.0"
            pg.a r0 = Xg.f.a(r1, r0)
            pg.a[] r6 = new p326pg.a[]{r6, r0}
            java.util.List r6 = java.util.Arrays.asList(r6)
            return r6
    }
}
