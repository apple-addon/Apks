package com.google.firebase.analytics.connector.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
public class AnalyticsConnectorRegistrar implements com.google.firebase.components.ComponentRegistrar {
    public AnalyticsConnectorRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p267mg.a lambda$getComponents$0(p326pg.b r6) {
            java.lang.Class<kg.f> r0 = p229kg.f.class
            java.lang.Object r0 = r6.a(r0)
            kg.f r0 = (p229kg.f) r0
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.Object r1 = r6.a(r1)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Class<Mg.d> r2 = Mg.d.class
            java.lang.Object r6 = r6.a(r2)
            Mg.d r6 = (Mg.d) r6
            p283ne.C5538m.h(r0)
            p283ne.C5538m.h(r1)
            p283ne.C5538m.h(r6)
            android.content.Context r2 = r1.getApplicationContext()
            p283ne.C5538m.h(r2)
            mg.b r2 = p267mg.b.f65473c
            if (r2 != 0) goto L70
            java.lang.Class<mg.b> r2 = p267mg.b.class
            monitor-enter(r2)
            mg.b r3 = p267mg.b.f65473c     // Catch: java.lang.Throwable -> L5d
            if (r3 != 0) goto L6c
            android.os.Bundle r3 = new android.os.Bundle     // Catch: java.lang.Throwable -> L5d
            r4 = 1
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5d
            r0.a()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r4 = "[DEFAULT]"
            java.lang.String r5 = r0.f62894b     // Catch: java.lang.Throwable -> L5d
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L5d
            if (r4 == 0) goto L5f
            mg.c r4 = new mg.c     // Catch: java.lang.Throwable -> L5d
            r4.<init>()     // Catch: java.lang.Throwable -> L5d
            mg.d r5 = new mg.d     // Catch: java.lang.Throwable -> L5d
            r5.<init>()     // Catch: java.lang.Throwable -> L5d
            r6.b(r4, r5)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = "dataCollectionDefaultEnabled"
            boolean r0 = r0.g()     // Catch: java.lang.Throwable -> L5d
            r3.putBoolean(r6, r0)     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r6 = move-exception
            goto L6e
        L5f:
            mg.b r6 = new mg.b     // Catch: java.lang.Throwable -> L5d
            com.google.android.gms.internal.measurement.C0 r0 = com.google.android.gms.internal.measurement.C0.a(r1, r3)     // Catch: java.lang.Throwable -> L5d
            Qe.a r0 = r0.f53399d     // Catch: java.lang.Throwable -> L5d
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5d
            p267mg.b.f65473c = r6     // Catch: java.lang.Throwable -> L5d
        L6c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5d
            goto L70
        L6e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5d
            throw r6
        L70:
            mg.b r6 = p267mg.b.f65473c
            return r6
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @androidx.annotation.Keep
    @android.annotation.SuppressLint({"MissingPermission"})
    public java.util.List<p326pg.a<?>> getComponents() {
            r2 = this;
            java.lang.Class<mg.a> r2 = p267mg.a.class
            pg.a$a r2 = p326pg.a.a(r2)
            java.lang.Class<kg.f> r0 = p229kg.f.class
            pg.k r0 = p326pg.k.a(r0)
            r2.a(r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            pg.k r0 = p326pg.k.a(r0)
            r2.a(r0)
            java.lang.Class<Mg.d> r0 = Mg.d.class
            pg.k r0 = p326pg.k.a(r0)
            r2.a(r0)
            com.apple.android.music.library3.librarypin.j r0 = new com.apple.android.music.library3.librarypin.j
            r1 = 7
            r0.<init>(r1)
            r2.f68567f = r0
            r0 = 2
            r2.c(r0)
            pg.a r2 = r2.b()
            java.lang.String r0 = "fire-analytics"
            java.lang.String r1 = "22.3.0"
            pg.a r0 = Xg.f.a(r0, r1)
            pg.a[] r2 = new p326pg.a[]{r2, r0}
            java.util.List r2 = java.util.Arrays.asList(r2)
            return r2
    }
}
