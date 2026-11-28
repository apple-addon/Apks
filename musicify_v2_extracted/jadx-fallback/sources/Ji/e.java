package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9411a;

    public /* synthetic */ e(int r1) {
            r0 = this;
            r0.f9411a = r1
            r0.<init>()
            return
    }

    public static final long b(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final boolean c(java.lang.Object[] r4, int r5, int r6, java.util.List r7) {
            int r0 = r7.size()
            r1 = 0
            if (r6 == r0) goto L8
            goto L19
        L8:
            r0 = r1
        L9:
            if (r0 >= r6) goto L1d
            int r2 = r5 + r0
            r2 = r4[r2]
            java.lang.Object r3 = r7.get(r0)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L1a
        L19:
            return r1
        L1a:
            int r0 = r0 + 1
            goto L9
        L1d:
            r4 = 1
            return r4
    }

    public static final java.lang.String d(java.lang.Object[] r3, int r4, int r5, p042bi.AbstractC3143g r6) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5 * 3
            int r1 = r1 + 2
            r0.<init>(r1)
            java.lang.String r1 = "["
            r0.append(r1)
            r1 = 0
        Lf:
            if (r1 >= r5) goto L2a
            if (r1 <= 0) goto L18
            java.lang.String r2 = ", "
            r0.append(r2)
        L18:
            int r2 = r4 + r1
            r2 = r3[r2]
            if (r2 != r6) goto L24
            java.lang.String r2 = "(this Collection)"
            r0.append(r2)
            goto L27
        L24:
            r0.append(r2)
        L27:
            int r1 = r1 + 1
            goto Lf
        L2a:
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    public static final java.lang.Object e(Ve.k r2, p150gi.c r3) {
            boolean r0 = r2.n()
            if (r0 == 0) goto L31
            java.lang.Exception r3 = r2.j()
            if (r3 != 0) goto L30
            boolean r3 = r2.m()
            if (r3 != 0) goto L17
            java.lang.Object r2 = r2.k()
            return r2
        L17:
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Task "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " was cancelled normally."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L30:
            throw r3
        L31:
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            ak.a r3 = p022ak.a.f29183a
            Ji.d r1 = new Ji.d
            r1.<init>(r0)
            r2.c(r3, r1)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final int f(V.InterfaceC2523n r2, O.D0 r3) {
            O.D0 r0 = O.D0.Vertical
            if (r3 != r0) goto L10
            long r2 = r2.d()
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
        Le:
            int r2 = (int) r2
            return r2
        L10:
            long r2 = r2.d()
            r0 = 32
            long r2 = r2 >> r0
            goto Le
    }

    public static final void g(java.lang.Object[] r1, int r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
        L5:
            if (r2 >= r3) goto Ld
            r0 = 0
            r1[r2] = r0
            int r2 = r2 + 1
            goto L5
        Ld:
            return
    }

    public static final void h(int r4, int r5, p088dk.e r6) {
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r4 = ~r4
            r4 = r4 & r5
            r5 = 0
            r1 = r5
        Le:
            r2 = 32
            if (r1 >= r2) goto L22
            r2 = r4 & 1
            if (r2 == 0) goto L1d
            java.lang.String r2 = r6.e(r1)
            r0.add(r2)
        L1d:
            int r4 = r4 >>> 1
            int r1 = r1 + 1
            goto Le
        L22:
            bk.d r4 = new bk.d
            java.lang.String r6 = r6.h()
            java.lang.String r1 = "serialName"
            kotlin.jvm.internal.l.g(r6, r1)
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto L4a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Field '"
            r1.<init>(r2)
            java.lang.Object r5 = r0.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r2 = "' is required for type with serial name '"
            java.lang.String r3 = "', but it was missing"
            java.lang.String r5 = I3.C1283d.e(r1, r5, r2, r6, r3)
            goto L65
        L4a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "Fields "
            r5.<init>(r1)
            r5.append(r0)
            java.lang.String r1 = " are required for type with serial name '"
            r5.append(r1)
            r5.append(r6)
            java.lang.String r6 = "', but they were missing"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
        L65:
            r6 = 0
            r4.<init>(r0, r5, r6)
            throw r4
    }

    public static final java.lang.Class i(java.lang.ClassLoader r1, java.lang.String r2) {
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            java.lang.Class r1 = java.lang.Class.forName(r2, r0, r1)     // Catch: java.lang.ClassNotFoundException -> Lb
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public static void j(com.google.android.gms.internal.play_billing.A2 r2, com.android.billingclient.api.d r3, p377s6.T r4, int r5, int r6) {
            int r0 = p377s6.O.f75262a
            r0 = 0
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r2 = p377s6.O.b(r2, r5, r3, r0, r1)
            r4.b(r2, r6)
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f9411a
            switch(r2) {
                case 3: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.U()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.F5 r2 = com.google.android.gms.internal.measurement.F5.f53437b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.I5 r2 = (com.google.android.gms.internal.measurement.I5) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
