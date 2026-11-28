package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4770h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.C4770h1 f54109d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.V1 f54110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54112c;

    static {
            com.google.android.gms.internal.play_billing.h1 r0 = new com.google.android.gms.internal.play_billing.h1
            r1 = 0
            r0.<init>(r1)
            com.google.android.gms.internal.play_billing.C4770h1.f54109d = r0
            return
    }

    public C4770h1() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.V1 r0 = new com.google.android.gms.internal.play_billing.V1
            r0.<init>()
            r1.f54110a = r0
            return
    }

    public C4770h1(int r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.V1 r1 = new com.google.android.gms.internal.play_billing.V1
            r1.<init>()
            r0.<init>()
            r0.f54110a = r1
            r0.c()
            r0.c()
            return
    }

    public static int a(com.google.android.gms.internal.play_billing.EnumC4810r2 r4, int r5, java.lang.Object r6) {
            int r5 = r5 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            com.google.android.gms.internal.play_billing.r2 r0 = com.google.android.gms.internal.play_billing.EnumC4810r2.zzj
            if (r4 != r0) goto Lb
            int r5 = r5 + r5
        Lb:
            com.google.android.gms.internal.play_billing.r2 r0 = com.google.android.gms.internal.play_billing.EnumC4810r2.zza
            com.google.android.gms.internal.play_billing.s2 r0 = com.google.android.gms.internal.play_billing.EnumC4814s2.zza
            int r4 = r4.ordinal()
            r0 = 4
            r1 = 8
            switch(r4) {
                case 0: goto L11d;
                case 1: goto L117;
                case 2: goto L10c;
                case 3: goto L101;
                case 4: goto Lf5;
                case 5: goto Lee;
                case 6: goto Le8;
                case 7: goto Le1;
                case 8: goto Lc5;
                case 9: goto Lbe;
                case 10: goto L97;
                case 11: goto L7d;
                case 12: goto L71;
                case 13: goto L53;
                case 14: goto L4c;
                case 15: goto L44;
                case 16: goto L33;
                case 17: goto L21;
                default: goto L19;
            }
        L19:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "There is no way to get here, but the compiler thinks otherwise."
            r4.<init>(r5)
            throw r4
        L21:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            long r2 = r0 + r0
            r4 = 63
            long r0 = r0 >> r4
            long r0 = r0 ^ r2
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            goto L124
        L33:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r6 = r4 + r4
            int r4 = r4 >> 31
            r4 = r4 ^ r6
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L124
        L44:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.getClass()
        L49:
            r0 = r1
            goto L124
        L4c:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            goto L124
        L53:
            boolean r4 = r6 instanceof com.google.android.gms.internal.play_billing.InterfaceC4809r1
            if (r4 == 0) goto L64
            com.google.android.gms.internal.play_billing.r1 r6 = (com.google.android.gms.internal.play_billing.InterfaceC4809r1) r6
            int r4 = r6.a()
            long r0 = (long) r4
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            goto L124
        L64:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            long r0 = (long) r4
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            goto L124
        L71:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L124
        L7d:
            boolean r4 = r6 instanceof com.google.android.gms.internal.play_billing.U0
            if (r4 == 0) goto L8f
            com.google.android.gms.internal.play_billing.U0 r6 = (com.google.android.gms.internal.play_billing.U0) r6
            int r4 = r6.f()
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r4)
        L8b:
            int r0 = r6 + r4
            goto L124
        L8f:
            byte[] r6 = (byte[]) r6
            int r4 = r6.length
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L8b
        L97:
            boolean r4 = r6 instanceof com.google.android.gms.internal.play_billing.C4837y1
            if (r4 == 0) goto Lb3
            com.google.android.gms.internal.play_billing.y1 r6 = (com.google.android.gms.internal.play_billing.C4837y1) r6
            com.google.android.gms.internal.play_billing.U0 r4 = r6.f54180c
            if (r4 == 0) goto La8
            com.google.android.gms.internal.play_billing.U0 r4 = r6.f54180c
            int r4 = r4.f()
            goto Lae
        La8:
            com.google.android.gms.internal.play_billing.L1 r4 = r6.f54181d
            int r4 = r4.p()
        Lae:
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L8b
        Lb3:
            com.google.android.gms.internal.play_billing.L1 r6 = (com.google.android.gms.internal.play_billing.L1) r6
            int r4 = r6.p()
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L8b
        Lbe:
            com.google.android.gms.internal.play_billing.L1 r6 = (com.google.android.gms.internal.play_billing.L1) r6
            int r0 = r6.p()
            goto L124
        Lc5:
            boolean r4 = r6 instanceof com.google.android.gms.internal.play_billing.U0
            if (r4 == 0) goto Ld4
            com.google.android.gms.internal.play_billing.U0 r6 = (com.google.android.gms.internal.play_billing.U0) r6
            int r4 = r6.f()
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L8b
        Ld4:
            java.lang.String r6 = (java.lang.String) r6
            int r4 = com.google.android.gms.internal.play_billing.C4799o2.f54154a
            int r4 = com.google.android.gms.internal.play_billing.C4787l2.a(r6)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r4)
            goto L8b
        Le1:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            r0 = 1
            goto L124
        Le8:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            goto L124
        Lee:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.getClass()
            goto L49
        Lf5:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            long r0 = (long) r4
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            goto L124
        L101:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            goto L124
        L10c:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            goto L124
        L117:
            java.lang.Float r6 = (java.lang.Float) r6
            r6.getClass()
            goto L124
        L11d:
            java.lang.Double r6 = (java.lang.Double) r6
            r6.getClass()
            goto L49
        L124:
            int r0 = r0 + r5
            return r0
    }

    public static void d(com.google.android.gms.internal.play_billing.W0 r2, com.google.android.gms.internal.play_billing.EnumC4810r2 r3, int r4, java.lang.Object r5) throws java.io.IOException {
            com.google.android.gms.internal.play_billing.r2 r0 = com.google.android.gms.internal.play_billing.EnumC4810r2.zzj
            if (r3 == r0) goto Lf3
            int r0 = r3.a()
            r2.q(r4, r0)
            com.google.android.gms.internal.play_billing.s2 r4 = com.google.android.gms.internal.play_billing.EnumC4814s2.zza
            int r3 = r3.ordinal()
            switch(r3) {
                case 0: goto Le5;
                case 1: goto Ld7;
                case 2: goto Lcd;
                case 3: goto Lc3;
                case 4: goto Lb9;
                case 5: goto Laf;
                case 6: goto La5;
                case 7: goto L9b;
                case 8: goto L8b;
                case 9: goto L85;
                case 10: goto L7f;
                case 11: goto L6a;
                case 12: goto L60;
                case 13: goto L48;
                case 14: goto L3e;
                case 15: goto L34;
                case 16: goto L25;
                case 17: goto L15;
                default: goto L14;
            }
        L14:
            return
        L15:
            java.lang.Long r5 = (java.lang.Long) r5
            long r3 = r5.longValue()
            long r0 = r3 + r3
            r5 = 63
            long r3 = r3 >> r5
            long r3 = r3 ^ r0
            r2.u(r3)
            return
        L25:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            int r4 = r3 + r3
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            r2.s(r3)
            return
        L34:
            java.lang.Long r5 = (java.lang.Long) r5
            long r3 = r5.longValue()
            r2.k(r3)
            return
        L3e:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r2.i(r3)
            return
        L48:
            boolean r3 = r5 instanceof com.google.android.gms.internal.play_billing.InterfaceC4809r1
            if (r3 == 0) goto L56
            com.google.android.gms.internal.play_billing.r1 r5 = (com.google.android.gms.internal.play_billing.InterfaceC4809r1) r5
            int r3 = r5.a()
            r2.m(r3)
            return
        L56:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r2.m(r3)
            return
        L60:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r2.s(r3)
            return
        L6a:
            boolean r3 = r5 instanceof com.google.android.gms.internal.play_billing.U0
            if (r3 == 0) goto L74
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            r2.g(r5)
            return
        L74:
            byte[] r5 = (byte[]) r5
            int r3 = r5.length
            r2.s(r3)
            r4 = 0
            r2.d(r5, r4, r3)
            return
        L7f:
            com.google.android.gms.internal.play_billing.L1 r5 = (com.google.android.gms.internal.play_billing.L1) r5
            r2.n(r5)
            return
        L85:
            com.google.android.gms.internal.play_billing.L1 r5 = (com.google.android.gms.internal.play_billing.L1) r5
            r5.a(r2)
            return
        L8b:
            boolean r3 = r5 instanceof com.google.android.gms.internal.play_billing.U0
            if (r3 == 0) goto L95
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            r2.g(r5)
            return
        L95:
            java.lang.String r5 = (java.lang.String) r5
            r2.p(r5)
            return
        L9b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r3 = r5.booleanValue()
            r2.c(r3)
            return
        La5:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r2.i(r3)
            return
        Laf:
            java.lang.Long r5 = (java.lang.Long) r5
            long r3 = r5.longValue()
            r2.k(r3)
            return
        Lb9:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r2.m(r3)
            return
        Lc3:
            java.lang.Long r5 = (java.lang.Long) r5
            long r3 = r5.longValue()
            r2.u(r3)
            return
        Lcd:
            java.lang.Long r5 = (java.lang.Long) r5
            long r3 = r5.longValue()
            r2.u(r3)
            return
        Ld7:
            java.lang.Float r5 = (java.lang.Float) r5
            float r3 = r5.floatValue()
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r2.i(r3)
            return
        Le5:
            java.lang.Double r5 = (java.lang.Double) r5
            double r3 = r5.doubleValue()
            long r3 = java.lang.Double.doubleToRawLongBits(r3)
            r2.k(r3)
            return
        Lf3:
            com.google.android.gms.internal.play_billing.L1 r5 = (com.google.android.gms.internal.play_billing.L1) r5
            r3 = 3
            r2.q(r4, r3)
            r5.a(r2)
            r3 = 4
            r2.q(r4, r3)
            return
    }

    public static boolean f(java.util.Map.Entry r0) {
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.play_billing.g1 r0 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r0
            r0.c()
            r0 = 0
            throw r0
    }

    public static final int g(java.util.Map.Entry r1) {
            java.lang.Object r0 = r1.getKey()
            com.google.android.gms.internal.play_billing.g1 r0 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r0
            r1.getValue()
            r0.c()
            r1 = 0
            throw r1
    }

    public final java.util.Iterator b() {
            r2 = this;
            com.google.android.gms.internal.play_billing.V1 r0 = r2.f54110a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ld
            java.util.Iterator r2 = java.util.Collections.emptyIterator()
            return r2
        Ld:
            boolean r2 = r2.f54112c
            if (r2 == 0) goto L21
            com.google.android.gms.internal.play_billing.x1 r2 = new com.google.android.gms.internal.play_billing.x1
            java.util.Set r0 = r0.entrySet()
            com.google.android.gms.internal.play_billing.Y1 r0 = (com.google.android.gms.internal.play_billing.Y1) r0
            java.util.Iterator r0 = r0.iterator()
            r2.<init>(r0)
            return r2
        L21:
            java.util.Set r2 = r0.entrySet()
            com.google.android.gms.internal.play_billing.Y1 r2 = (com.google.android.gms.internal.play_billing.Y1) r2
            java.util.Iterator r2 = r2.iterator()
            return r2
    }

    public final void c() {
            r5 = this;
            boolean r0 = r5.f54111b
            if (r0 == 0) goto L5
            return
        L5:
            com.google.android.gms.internal.play_billing.V1 r0 = r5.f54110a
            int r1 = r0.f54066b
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            com.google.android.gms.internal.play_billing.W1 r3 = r0.d(r2)
            java.lang.Object r3 = r3.f54053b
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.AbstractC4802p1
            if (r4 == 0) goto L1b
            com.google.android.gms.internal.play_billing.p1 r3 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r3
            r3.s()
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            java.util.Set r1 = r0.b()
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            boolean r3 = r2 instanceof com.google.android.gms.internal.play_billing.AbstractC4802p1
            if (r3 == 0) goto L26
            com.google.android.gms.internal.play_billing.p1 r2 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r2
            r2.s()
            goto L26
        L40:
            r0.a()
            r0 = 1
            r5.f54111b = r0
            return
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r4 = this;
            com.google.android.gms.internal.play_billing.h1 r0 = new com.google.android.gms.internal.play_billing.h1
            r0.<init>()
            com.google.android.gms.internal.play_billing.V1 r1 = r4.f54110a
            int r2 = r1.f54066b
            r3 = 0
            if (r2 > 0) goto L32
            java.util.Set r1 = r1.b()
            java.util.Iterator r1 = r1.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L1f
            boolean r4 = r4.f54112c
            r0.f54112c = r4
            return r0
        L1f:
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            com.google.android.gms.internal.play_billing.g1 r0 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r0
            r4.getValue()
            r0.d()
            throw r3
        L32:
            r4 = 0
            com.google.android.gms.internal.play_billing.W1 r4 = r1.d(r4)
            com.google.android.gms.internal.play_billing.g1 r0 = r4.f54052a
            java.lang.Object r4 = r4.f54053b
            r0.d()
            throw r3
    }

    public final boolean e() {
            r2 = this;
            com.google.android.gms.internal.play_billing.V1 r2 = r2.f54110a
            int r0 = r2.f54066b
            r1 = 0
            if (r0 > 0) goto L21
            java.util.Set r2 = r2.b()
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L17
            r2 = 1
            return r2
        L17:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            f(r2)
            throw r1
        L21:
            r0 = 0
            com.google.android.gms.internal.play_billing.W1 r2 = r2.d(r0)
            f(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L5
            goto L74
        L5:
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.C4770h1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L73
        Lc:
            com.google.android.gms.internal.play_billing.h1 r6 = (com.google.android.gms.internal.play_billing.C4770h1) r6
            com.google.android.gms.internal.play_billing.V1 r6 = r6.f54110a
            com.google.android.gms.internal.play_billing.V1 r5 = r5.f54110a
            int r1 = r5.size()
            int r3 = r6.size()
            if (r1 == r3) goto L1d
            goto L73
        L1d:
            java.util.Set r1 = r5.keySet()
            java.util.Set r3 = r6.keySet()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2c
            goto L73
        L2c:
            java.util.Set r5 = r5.entrySet()
            com.google.android.gms.internal.play_billing.Y1 r5 = (com.google.android.gms.internal.play_billing.Y1) r5
            java.util.Iterator r5 = r5.iterator()
        L36:
            r1 = r5
            com.google.android.gms.internal.play_billing.X1 r1 = (com.google.android.gms.internal.play_billing.X1) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L74
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.Object r3 = r6.get(r3)
            if (r1 != r3) goto L55
            r1 = r0
            goto L71
        L55:
            if (r1 == 0) goto L59
            if (r3 != 0) goto L5b
        L59:
            r1 = r2
            goto L71
        L5b:
            boolean r4 = r1 instanceof com.google.android.gms.internal.play_billing.C4837y1
            if (r4 == 0) goto L64
            boolean r1 = r1.equals(r3)
            goto L71
        L64:
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.C4837y1
            if (r4 == 0) goto L6d
            boolean r1 = r3.equals(r1)
            goto L71
        L6d:
            boolean r1 = r1.equals(r3)
        L71:
            if (r1 != 0) goto L36
        L73:
            return r2
        L74:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            com.google.android.gms.internal.play_billing.V1 r0 = r0.f54110a
            int r0 = r0.hashCode()
            return r0
    }
}
