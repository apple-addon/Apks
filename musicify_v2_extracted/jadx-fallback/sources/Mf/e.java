package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Re.Q, jk.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Mf.c f12487b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12488a;

    public /* synthetic */ e(int r1) {
            r0 = this;
            r0.f12488a = r1
            r0.<init>()
            return
    }

    public static float d(float r4) {
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 1051372203(0x3eaaaaab, float:0.33333334)
            if (r0 < 0) goto L10
            double r2 = (double) r4
            double r0 = (double) r1
            double r0 = java.lang.Math.pow(r2, r0)
            float r4 = (float) r0
            return r4
        L10:
            float r4 = -r4
            double r2 = (double) r4
            double r0 = (double) r1
            double r0 = java.lang.Math.pow(r2, r0)
            float r4 = (float) r0
            float r4 = -r4
            return r4
    }

    public static androidx.lifecycle.b0 e(java.lang.Class r4) {
            java.lang.String r0 = "Cannot create an instance of "
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L41
            java.lang.reflect.Constructor r2 = r4.getDeclaredConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L41
            int r3 = r2.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isPublic(r3)
            if (r3 == 0) goto L37
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.IllegalAccessException -> L1f java.lang.InstantiationException -> L21
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.IllegalAccessException -> L1f java.lang.InstantiationException -> L21
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.IllegalAccessException -> L1f java.lang.InstantiationException -> L21
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1     // Catch: java.lang.IllegalAccessException -> L1f java.lang.InstantiationException -> L21
            return r1
        L1f:
            r1 = move-exception
            goto L23
        L21:
            r1 = move-exception
            goto L2d
        L23:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r4 = Hd.a.c(r4, r0)
            r2.<init>(r4, r1)
            throw r2
        L2d:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r4 = Hd.a.c(r4, r0)
            r2.<init>(r4, r1)
            throw r2
        L37:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r4 = Hd.a.c(r4, r0)
            r1.<init>(r4)
            throw r1
        L41:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r4 = Hd.a.c(r4, r0)
            r2.<init>(r4, r1)
            throw r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f12488a
            switch(r2) {
                case 2: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.g()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.C4 r2 = com.google.android.gms.internal.measurement.C4.f53421b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.F4 r2 = (com.google.android.gms.internal.measurement.F4) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // jk.m
    public java.util.List b(jk.u r1) {
            r0 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // jk.m
    public void c(jk.u r1, java.util.List r2) {
            r0 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
