package com.google.firebase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCommonRegistrar implements com.google.firebase.components.ComponentRegistrar {
    public FirebaseCommonRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String a(java.lang.String r2) {
            r0 = 32
            r1 = 95
            java.lang.String r2 = r2.replace(r0, r1)
            r0 = 47
            java.lang.String r2 = r2.replace(r0, r1)
            return r2
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final java.util.List<p326pg.a<?>> getComponents() {
            r7 = this;
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.Class<Xg.g> r0 = Xg.g.class
            pg.a$a r1 = p326pg.a.a(r0)
            pg.k r2 = new pg.k
            java.lang.Class<Xg.d> r3 = Xg.d.class
            r4 = 2
            r5 = 0
            r2.<init>(r4, r5, r3)
            r1.a(r2)
            J3.z r2 = new J3.z
            r3 = 2
            r2.<init>(r3)
            r1.f68567f = r2
            pg.a r1 = r1.b()
            r7.add(r1)
            pg.u r1 = new pg.u
            java.lang.Class<og.a> r2 = p306og.a.class
            java.lang.Class<java.util.concurrent.Executor> r3 = java.util.concurrent.Executor.class
            r1.<init>(r2, r3)
            java.lang.Class<Ng.g> r2 = Ng.g.class
            java.lang.Class<Ng.h> r3 = Ng.h.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r3}
            pg.a$a r3 = new pg.a$a
            java.lang.Class<Ng.e> r6 = Ng.e.class
            r3.<init>(r6, r2)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            pg.k r2 = p326pg.k.a(r2)
            r3.a(r2)
            java.lang.Class<kg.f> r2 = p229kg.f.class
            pg.k r2 = p326pg.k.a(r2)
            r3.a(r2)
            pg.k r2 = new pg.k
            java.lang.Class<Ng.f> r6 = Ng.f.class
            r2.<init>(r4, r5, r6)
            r3.a(r2)
            pg.k r2 = new pg.k
            r4 = 1
            r2.<init>(r4, r4, r0)
            r3.a(r2)
            pg.k r0 = new pg.k
            r0.<init>(r1, r4, r5)
            r3.a(r0)
            J4.S r0 = new J4.S
            r2 = 3
            r0.<init>(r1, r2)
            r3.f68567f = r0
            pg.a r0 = r3.b()
            r7.add(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "fire-android"
            pg.a r0 = Xg.f.a(r1, r0)
            r7.add(r0)
            java.lang.String r0 = "fire-core"
            java.lang.String r1 = "21.0.0"
            pg.a r0 = Xg.f.a(r0, r1)
            r7.add(r0)
            java.lang.String r0 = android.os.Build.PRODUCT
            java.lang.String r0 = a(r0)
            java.lang.String r1 = "device-name"
            pg.a r0 = Xg.f.a(r1, r0)
            r7.add(r0)
            java.lang.String r0 = android.os.Build.DEVICE
            java.lang.String r0 = a(r0)
            java.lang.String r1 = "device-model"
            pg.a r0 = Xg.f.a(r1, r0)
            r7.add(r0)
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r0 = a(r0)
            java.lang.String r1 = "device-brand"
            pg.a r0 = Xg.f.a(r1, r0)
            r7.add(r0)
            H6.c r0 = new H6.c
            r0.<init>()
            java.lang.String r1 = "android-target-sdk"
            pg.a r0 = Xg.f.b(r1, r0)
            r7.add(r0)
            H6.d r0 = new H6.d
            r1 = 3
            r0.<init>(r1)
            java.lang.String r1 = "android-min-sdk"
            pg.a r0 = Xg.f.b(r1, r0)
            r7.add(r0)
            I6.P r0 = new I6.P
            r0.<init>()
            java.lang.String r1 = "android-platform"
            pg.a r0 = Xg.f.b(r1, r0)
            r7.add(r0)
            J3.x r0 = new J3.x
            r0.<init>()
            java.lang.String r1 = "android-installer"
            pg.a r0 = Xg.f.b(r1, r0)
            r7.add(r0)
            ai.j r0 = p020ai.j.f29105e     // Catch: java.lang.NoClassDefFoundError -> L101
            java.lang.String r0 = r0.toString()     // Catch: java.lang.NoClassDefFoundError -> L101
            goto L102
        L101:
            r0 = 0
        L102:
            if (r0 == 0) goto L10d
            java.lang.String r1 = "kotlin"
            pg.a r0 = Xg.f.a(r1, r0)
            r7.add(r0)
        L10d:
            return r7
    }
}
