package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f53433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f53434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53435g;

    public F0(com.google.android.gms.internal.measurement.C0 r1, android.content.Context r2, android.os.Bundle r3) {
            r0 = this;
            r0.f53433e = r2
            r0.f53434f = r3
            r0.f53435g = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() {
            r17 = this;
            r1 = r17
            java.lang.String r2 = "com.google.android.gms.measurement.dynamite"
            r3 = 1
            r4 = 0
            com.google.android.gms.internal.measurement.C0 r0 = r1.f53435g     // Catch: java.lang.Exception -> L3b
            r0.getClass()     // Catch: java.lang.Exception -> L3b
            android.content.Context r0 = r1.f53433e     // Catch: java.lang.Exception -> L3b
            p283ne.C5538m.h(r0)     // Catch: java.lang.Exception -> L3b
            com.google.android.gms.internal.measurement.C0 r5 = r1.f53435g     // Catch: java.lang.Exception -> L3b
            android.content.Context r0 = r1.f53433e     // Catch: java.lang.Exception -> L3b
            r5.getClass()     // Catch: java.lang.Exception -> L3b
            r12 = 0
            com.google.android.gms.dynamite.c r6 = com.google.android.gms.dynamite.DynamiteModule.f52845c     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L29 java.lang.Exception -> L3b
            com.google.android.gms.dynamite.DynamiteModule r0 = com.google.android.gms.dynamite.DynamiteModule.c(r0, r6, r2)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L29 java.lang.Exception -> L3b
            java.lang.String r6 = "com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"
            android.os.IBinder r0 = r0.b(r6)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L29 java.lang.Exception -> L3b
            com.google.android.gms.internal.measurement.k0 r0 = com.google.android.gms.internal.measurement.AbstractBinderC4651n0.asInterface(r0)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L29 java.lang.Exception -> L3b
            goto L2e
        L29:
            r0 = move-exception
            r5.c(r0, r3, r4)     // Catch: java.lang.Exception -> L3b
            r0 = r12
        L2e:
            r5.f53403h = r0     // Catch: java.lang.Exception -> L3b
            com.google.android.gms.internal.measurement.C0 r0 = r1.f53435g     // Catch: java.lang.Exception -> L3b
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h     // Catch: java.lang.Exception -> L3b
            if (r0 != 0) goto L3d
            com.google.android.gms.internal.measurement.C0 r0 = r1.f53435g     // Catch: java.lang.Exception -> L3b
            java.lang.String r0 = r0.f53396a     // Catch: java.lang.Exception -> L3b
            goto L7e
        L3b:
            r0 = move-exception
            goto L79
        L3d:
            android.content.Context r0 = r1.f53433e     // Catch: java.lang.Exception -> L3b
            int r0 = com.google.android.gms.dynamite.DynamiteModule.a(r0, r2)     // Catch: java.lang.Exception -> L3b
            android.content.Context r5 = r1.f53433e     // Catch: java.lang.Exception -> L3b
            int r2 = com.google.android.gms.dynamite.DynamiteModule.d(r5, r2, r4)     // Catch: java.lang.Exception -> L3b
            int r5 = java.lang.Math.max(r0, r2)     // Catch: java.lang.Exception -> L3b
            if (r2 >= r0) goto L51
            r11 = r3
            goto L52
        L51:
            r11 = r4
        L52:
            com.google.android.gms.internal.measurement.x0 r6 = new com.google.android.gms.internal.measurement.x0     // Catch: java.lang.Exception -> L3b
            long r9 = (long) r5     // Catch: java.lang.Exception -> L3b
            android.os.Bundle r15 = r1.f53434f     // Catch: java.lang.Exception -> L3b
            android.content.Context r0 = r1.f53433e     // Catch: java.lang.Exception -> L3b
            java.lang.String r16 = Re.M0.a(r0)     // Catch: java.lang.Exception -> L3b
            r7 = 118003(0x1ccf3, double:5.8301E-319)
            r14 = 0
            r13 = 0
            r6.<init>(r7, r9, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L3b
            com.google.android.gms.internal.measurement.C0 r0 = r1.f53435g     // Catch: java.lang.Exception -> L3b
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h     // Catch: java.lang.Exception -> L3b
            p283ne.C5538m.h(r0)     // Catch: java.lang.Exception -> L3b
            android.content.Context r2 = r1.f53433e     // Catch: java.lang.Exception -> L3b
            ve.b r5 = new ve.b     // Catch: java.lang.Exception -> L3b
            r5.<init>(r2)     // Catch: java.lang.Exception -> L3b
            long r7 = r1.f53404a     // Catch: java.lang.Exception -> L3b
            r0.initialize(r5, r6, r7)     // Catch: java.lang.Exception -> L3b
            goto L7e
        L79:
            com.google.android.gms.internal.measurement.C0 r1 = r1.f53435g
            r1.c(r0, r3, r4)
        L7e:
            return
    }
}
