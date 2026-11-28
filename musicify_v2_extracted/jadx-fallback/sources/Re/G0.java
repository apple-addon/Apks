package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0 extends Re.Y3 implements Re.InterfaceC1941l {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final F.C1093a f17263H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.C1093a f17264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.C1093a f17265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.C1093a f17266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.C1093a f17267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F.C1093a f17268h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final F.C1093a f17269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Re.J0 f17270k;
    public final Ji.d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final F.C1093a f17271x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final F.C1093a f17272y;

    public G0(Re.c4 r1) {
            r0 = this;
            r0.<init>(r1)
            F.a r1 = new F.a
            r1.<init>()
            r0.f17264d = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17265e = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17266f = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17267g = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17268h = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17271x = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17272y = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17263H = r1
            F.a r1 = new F.a
            r1.<init>()
            r0.f17269j = r1
            Re.J0 r1 = new Re.J0
            r1.<init>(r0)
            r0.f17270k = r1
            Ji.d r1 = new Ji.d
            r1.<init>(r0)
            r0.l = r1
            return
    }

    public static F.C1093a q(com.google.android.gms.internal.measurement.C4693t1 r3) {
            F.a r0 = new F.a
            r0.<init>()
            com.google.android.gms.internal.measurement.C3 r3 = r3.K()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            com.google.android.gms.internal.measurement.x1 r1 = (com.google.android.gms.internal.measurement.C4721x1) r1
            java.lang.String r2 = r1.t()
            java.lang.String r1 = r1.u()
            r0.put(r2, r1)
            goto Ld
        L25:
            return r0
    }

    public static Re.C2007y1.a r(com.google.android.gms.internal.measurement.C4673q1.e r1) {
            int[] r0 = Re.N0.f17484b
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L1f
            r0 = 2
            if (r1 == r0) goto L1c
            r0 = 3
            if (r1 == r0) goto L19
            r0 = 4
            if (r1 == r0) goto L16
            r1 = 0
            return r1
        L16:
            Re.y1$a r1 = Re.C2007y1.a.zzd
            return r1
        L19:
            Re.y1$a r1 = Re.C2007y1.a.zzc
            return r1
        L1c:
            Re.y1$a r1 = Re.C2007y1.a.zzb
            return r1
        L1f:
            Re.y1$a r1 = Re.C2007y1.a.zza
            return r1
    }

    public final boolean A(java.lang.String r2, Re.C2007y1.a r3) {
            r1 = this;
            r1.g()
            r1.G(r2)
            com.google.android.gms.internal.measurement.q1 r1 = r1.y(r2)
            if (r1 != 0) goto Ld
            goto L35
        Ld:
            java.util.List r1 = r1.v()
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.q1$a r2 = (com.google.android.gms.internal.measurement.C4673q1.a) r2
            com.google.android.gms.internal.measurement.q1$e r0 = r2.u()
            Re.y1$a r0 = r(r0)
            if (r3 != r0) goto L15
            com.google.android.gms.internal.measurement.q1$d r1 = r2.t()
            com.google.android.gms.internal.measurement.q1$d r2 = com.google.android.gms.internal.measurement.C4673q1.d.zzb
            if (r1 != r2) goto L35
            r1 = 1
            return r1
        L35:
            r1 = 0
            return r1
    }

    public final boolean B(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.g()
            r1.G(r2)
            java.lang.String r0 = "ecommerce_purchase"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Lf
            goto L3a
        Lf:
            java.lang.String r0 = "purchase"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L3a
            java.lang.String r0 = "refund"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L20
            goto L3a
        L20:
            F.a r1 = r1.f17267g
            java.lang.Object r1 = r1.get(r2)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L38
            java.lang.Object r1 = r1.get(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 != 0) goto L33
            goto L38
        L33:
            boolean r1 = r1.booleanValue()
            return r1
        L38:
            r1 = 0
            return r1
        L3a:
            r1 = 1
            return r1
    }

    public final boolean C(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            r2.g()
            r2.G(r3)
            java.lang.String r0 = "measurement.upload.blacklist_internal"
            java.lang.String r0 = r2.c(r3, r0)
            java.lang.String r1 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            boolean r0 = Re.o4.m0(r4)
            if (r0 == 0) goto L1b
            goto L2d
        L1b:
            java.lang.String r0 = "measurement.upload.blacklist_public"
            java.lang.String r0 = r2.c(r3, r0)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            boolean r0 = Re.o4.o0(r4)
            if (r0 == 0) goto L2f
        L2d:
            r2 = 1
            return r2
        L2f:
            F.a r2 = r2.f17266f
            java.lang.Object r2 = r2.get(r3)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L47
            java.lang.Object r2 = r2.get(r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 != 0) goto L42
            goto L47
        L42:
            boolean r2 = r2.booleanValue()
            return r2
        L47:
            r2 = 0
            return r2
    }

    public final java.lang.String D(java.lang.String r1) {
            r0 = this;
            r0.g()
            r0.G(r1)
            F.a r0 = r0.f17271x
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final boolean E(java.lang.String r2) {
            r1 = this;
            r1.g()
            r1.G(r2)
            F.a r1 = r1.f17265e
            java.lang.Object r0 = r1.get(r2)
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r1.get(r2)
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r2 = "app_instance_id"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    public final boolean F(java.lang.String r3) {
            r2 = this;
            r2.g()
            r2.G(r3)
            F.a r2 = r2.f17265e
            java.lang.Object r0 = r2.get(r3)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r2.get(r3)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r1 = "os_version"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L2a
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "device_info"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L2c
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }

    public final void G(java.lang.String r9) {
            r8 = this;
            r8.m()
            r8.g()
            p283ne.C5538m.e(r9)
            F.a r0 = r8.f17268h
            java.lang.Object r1 = r0.get(r9)
            if (r1 != 0) goto L8b
            Re.o r1 = r8.i()
            Re.q r1 = r1.i0(r9)
            F.a r2 = r8.f17263H
            F.a r3 = r8.f17272y
            F.a r4 = r8.f17271x
            F.a r5 = r8.f17264d
            if (r1 != 0) goto L48
            r1 = 0
            r5.put(r9, r1)
            F.a r5 = r8.f17266f
            r5.put(r9, r1)
            F.a r5 = r8.f17265e
            r5.put(r9, r1)
            F.a r5 = r8.f17267g
            r5.put(r9, r1)
            r0.put(r9, r1)
            r4.put(r9, r1)
            r3.put(r9, r1)
            r2.put(r9, r1)
            F.a r8 = r8.f17269j
            r8.put(r9, r1)
            return
        L48:
            byte[] r6 = r1.f18061a
            com.google.android.gms.internal.measurement.t1 r6 = r8.t(r9, r6)
            com.google.android.gms.internal.measurement.t3$b r6 = r6.p()
            com.google.android.gms.internal.measurement.t1$a r6 = (com.google.android.gms.internal.measurement.C4693t1.a) r6
            r8.u(r9, r6)
            com.google.android.gms.internal.measurement.t3 r7 = r6.i()
            com.google.android.gms.internal.measurement.t1 r7 = (com.google.android.gms.internal.measurement.C4693t1) r7
            F.a r7 = q(r7)
            r5.put(r9, r7)
            com.google.android.gms.internal.measurement.t3 r5 = r6.i()
            com.google.android.gms.internal.measurement.t1 r5 = (com.google.android.gms.internal.measurement.C4693t1) r5
            r0.put(r9, r5)
            com.google.android.gms.internal.measurement.t3 r0 = r6.i()
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            r8.v(r9, r0)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r6.f53885b
            com.google.android.gms.internal.measurement.t1 r8 = (com.google.android.gms.internal.measurement.C4693t1) r8
            java.lang.String r8 = r8.G()
            r4.put(r9, r8)
            java.lang.String r8 = r1.f18062b
            r3.put(r9, r8)
            java.lang.String r8 = r1.f18063c
            r2.put(r9, r8)
        L8b:
            return
    }

    @Override // Re.InterfaceC1941l
    public final java.lang.String c(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.g()
            r0.G(r1)
            F.a r0 = r0.f17264d
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L17
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L17:
            r0 = 0
            return r0
    }

    @Override // Re.Y3
    public final boolean o() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final long p(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "measurement.account.time_zone_offset_minutes"
            java.lang.String r0 = r2.c(r3, r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L21
            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L11
            return r2
        L11:
            r0 = move-exception
            Re.m0 r2 = r2.j()
            Re.n0 r3 = Re.C1947m0.m(r3)
            Re.o0 r2 = r2.f17994j
            java.lang.String r1 = "Unable to parse timezone offset. appId"
            r2.c(r1, r3, r0)
        L21:
            r2 = 0
            return r2
    }

    public final Re.A1 s(java.lang.String r2, Re.C2007y1.a r3) {
            r1 = this;
            r1.g()
            r1.G(r2)
            com.google.android.gms.internal.measurement.q1 r1 = r1.y(r2)
            if (r1 != 0) goto Lf
            Re.A1 r1 = Re.A1.zza
            return r1
        Lf:
            java.util.List r1 = r1.x()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L48
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.q1$a r2 = (com.google.android.gms.internal.measurement.C4673q1.a) r2
            com.google.android.gms.internal.measurement.q1$e r0 = r2.u()
            Re.y1$a r0 = r(r0)
            if (r0 != r3) goto L17
            int[] r1 = Re.N0.f17485c
            com.google.android.gms.internal.measurement.q1$d r2 = r2.t()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L45
            r2 = 2
            if (r1 == r2) goto L42
            Re.A1 r1 = Re.A1.zza
            return r1
        L42:
            Re.A1 r1 = Re.A1.zzd
            return r1
        L45:
            Re.A1 r1 = Re.A1.zzc
            return r1
        L48:
            Re.A1 r1 = Re.A1.zza
            return r1
    }

    public final com.google.android.gms.internal.measurement.C4693t1 t(java.lang.String r8, byte[] r9) {
            r7 = this;
            java.lang.String r0 = "Unable to merge remote config. appId"
            if (r9 != 0) goto L9
            com.google.android.gms.internal.measurement.t1 r7 = com.google.android.gms.internal.measurement.C4693t1.D()
            return r7
        L9:
            com.google.android.gms.internal.measurement.t1$a r1 = com.google.android.gms.internal.measurement.C4693t1.B()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            com.google.android.gms.internal.measurement.t3$b r9 = Re.j4.y(r1, r9)     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            com.google.android.gms.internal.measurement.t1$a r9 = (com.google.android.gms.internal.measurement.C4693t1.a) r9     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            com.google.android.gms.internal.measurement.t3 r9 = r9.i()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            com.google.android.gms.internal.measurement.t1 r9 = (com.google.android.gms.internal.measurement.C4693t1) r9     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            Re.m0 r1 = r7.j()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            Re.o0 r1 = r1.f17987H     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            java.lang.String r2 = "Parsed config. version, gmp_app_id"
            boolean r3 = r9.O()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            r4 = 0
            if (r3 == 0) goto L35
            long r5 = r9.z()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            goto L36
        L31:
            r9 = move-exception
            goto L44
        L33:
            r9 = move-exception
            goto L56
        L35:
            r3 = r4
        L36:
            boolean r5 = r9.M()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            if (r5 == 0) goto L40
            java.lang.String r4 = r9.F()     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
        L40:
            r1.c(r2, r3, r4)     // Catch: java.lang.RuntimeException -> L31 com.google.android.gms.internal.measurement.B3 -> L33
            return r9
        L44:
            Re.m0 r7 = r7.j()
            Re.n0 r8 = Re.C1947m0.m(r8)
            Re.o0 r7 = r7.f17994j
            r7.c(r0, r8, r9)
            com.google.android.gms.internal.measurement.t1 r7 = com.google.android.gms.internal.measurement.C4693t1.D()
            return r7
        L56:
            Re.m0 r7 = r7.j()
            Re.n0 r8 = Re.C1947m0.m(r8)
            Re.o0 r7 = r7.f17994j
            r7.c(r0, r8, r9)
            com.google.android.gms.internal.measurement.t1 r7 = com.google.android.gms.internal.measurement.C4693t1.D()
            return r7
    }

    public final void u(java.lang.String r11, com.google.android.gms.internal.measurement.C4693t1.a r12) {
            r10 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            F.a r1 = new F.a
            r1.<init>()
            F.a r2 = new F.a
            r2.<init>()
            F.a r3 = new F.a
            r3.<init>()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r12.f53885b
            com.google.android.gms.internal.measurement.t1 r4 = (com.google.android.gms.internal.measurement.C4693t1) r4
            com.google.android.gms.internal.measurement.C3 r4 = r4.I()
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)
            java.util.Iterator r4 = r4.iterator()
        L24:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L38
            java.lang.Object r5 = r4.next()
            com.google.android.gms.internal.measurement.r1 r5 = (com.google.android.gms.internal.measurement.C4679r1) r5
            java.lang.String r5 = r5.t()
            r0.add(r5)
            goto L24
        L38:
            r4 = 0
        L39:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r12.f53885b
            com.google.android.gms.internal.measurement.t1 r5 = (com.google.android.gms.internal.measurement.C4693t1) r5
            int r5 = r5.x()
            if (r4 >= r5) goto L124
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r12.f53885b
            com.google.android.gms.internal.measurement.t1 r5 = (com.google.android.gms.internal.measurement.C4693t1) r5
            com.google.android.gms.internal.measurement.s1 r5 = r5.u(r4)
            com.google.android.gms.internal.measurement.t3$b r5 = r5.p()
            com.google.android.gms.internal.measurement.s1$a r5 = (com.google.android.gms.internal.measurement.C4686s1.a) r5
            java.lang.String r6 = r5.m()
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L68
            Re.m0 r5 = r10.j()
            java.lang.String r6 = "EventConfig contained null event name"
            Re.o0 r5 = r5.f17994j
            r5.b(r6)
            goto L120
        L68:
            java.lang.String r6 = r5.m()
            java.lang.String r7 = r5.m()
            java.lang.String[] r8 = Re.D1.f17220b
            java.lang.String[] r9 = Re.D1.f17222d
            java.lang.String r7 = P0.o.q(r7, r8, r9)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L98
            r5.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r8 = (com.google.android.gms.internal.measurement.C4686s1) r8
            com.google.android.gms.internal.measurement.C4686s1.u(r8, r7)
            r12.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r12.f53885b
            com.google.android.gms.internal.measurement.t1 r7 = (com.google.android.gms.internal.measurement.C4693t1) r7
            com.google.android.gms.internal.measurement.t3 r8 = r5.i()
            com.google.android.gms.internal.measurement.s1 r8 = (com.google.android.gms.internal.measurement.C4686s1) r8
            com.google.android.gms.internal.measurement.C4693t1.w(r7, r4, r8)
        L98:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r7 = (com.google.android.gms.internal.measurement.C4686s1) r7
            boolean r7 = r7.z()
            if (r7 == 0) goto Lb1
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r7 = (com.google.android.gms.internal.measurement.C4686s1) r7
            boolean r7 = r7.x()
            if (r7 == 0) goto Lb1
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r1.put(r6, r7)
        Lb1:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r6 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r6 = (com.google.android.gms.internal.measurement.C4686s1) r6
            boolean r6 = r6.A()
            if (r6 == 0) goto Lce
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r6 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r6 = (com.google.android.gms.internal.measurement.C4686s1) r6
            boolean r6 = r6.y()
            if (r6 == 0) goto Lce
            java.lang.String r6 = r5.m()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r2.put(r6, r7)
        Lce:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r6 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r6 = (com.google.android.gms.internal.measurement.C4686s1) r6
            boolean r6 = r6.B()
            if (r6 == 0) goto L120
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r6 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r6 = (com.google.android.gms.internal.measurement.C4686s1) r6
            int r6 = r6.t()
            r7 = 2
            if (r6 < r7) goto L105
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r6 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r6 = (com.google.android.gms.internal.measurement.C4686s1) r6
            int r6 = r6.t()
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r6 <= r7) goto Lf1
            goto L105
        Lf1:
            java.lang.String r6 = r5.m()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r5 = (com.google.android.gms.internal.measurement.C4686s1) r5
            int r5 = r5.t()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.put(r6, r5)
            goto L120
        L105:
            Re.m0 r6 = r10.j()
            java.lang.String r7 = r5.m()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r5.f53885b
            com.google.android.gms.internal.measurement.s1 r5 = (com.google.android.gms.internal.measurement.C4686s1) r5
            int r5 = r5.t()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            Re.o0 r6 = r6.f17994j
            java.lang.String r8 = "Invalid sampling rate. Event name, sample rate"
            r6.c(r8, r7, r5)
        L120:
            int r4 = r4 + 1
            goto L39
        L124:
            F.a r12 = r10.f17265e
            r12.put(r11, r0)
            F.a r12 = r10.f17266f
            r12.put(r11, r1)
            F.a r12 = r10.f17267g
            r12.put(r11, r2)
            F.a r10 = r10.f17269j
            r10.put(r11, r3)
            return
    }

    public final void v(java.lang.String r7, com.google.android.gms.internal.measurement.C4693t1 r8) {
            r6 = this;
            int r0 = r8.t()
            Re.J0 r1 = r6.f17270k
            if (r0 != 0) goto Lc
            r1.e(r7)
            return
        Lc:
            Re.m0 r0 = r6.j()
            int r2 = r8.t()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Re.o0 r0 = r0.f17987H
            java.lang.String r3 = "EES programs found"
            r0.a(r2, r3)
            com.google.android.gms.internal.measurement.C3 r8 = r8.J()
            r0 = 0
            java.lang.Object r8 = r8.get(r0)
            com.google.android.gms.internal.measurement.d2 r8 = (com.google.android.gms.internal.measurement.C4583d2) r8
            com.google.android.gms.internal.measurement.A r0 = new com.google.android.gms.internal.measurement.A     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r0.<init>()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            com.google.android.gms.internal.measurement.U0 r2 = r0.f53379a     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.lang.String r3 = "internal.remoteConfig"
            Re.F0 r4 = new Re.F0     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.<init>()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.f17242a = r6     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.f17243b = r7     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            com.google.android.gms.internal.measurement.K3 r5 = r2.f53612d     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.util.HashMap r5 = r5.f53473a     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r5.put(r3, r4)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.lang.String r3 = "internal.appMetadata"
            Re.I0 r4 = new Re.I0     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.<init>()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.f17413a = r6     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.f17414b = r7     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            com.google.android.gms.internal.measurement.K3 r5 = r2.f53612d     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.util.HashMap r5 = r5.f53473a     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r5.put(r3, r4)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.lang.String r3 = "internal.logger"
            Re.H0 r4 = new Re.H0     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.<init>()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r4.f17286a = r6     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            com.google.android.gms.internal.measurement.K3 r2 = r2.f53612d     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.util.HashMap r2 = r2.f53473a     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r2.put(r3, r4)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r0.a(r8)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r1.d(r7, r0)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            Re.m0 r0 = r6.j()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            Re.o0 r0 = r0.f17987H     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.lang.String r1 = "EES program loaded for appId, activities"
            com.google.android.gms.internal.measurement.b2 r2 = r8.t()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            int r2 = r2.t()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r0.c(r1, r7, r2)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            com.google.android.gms.internal.measurement.b2 r8 = r8.t()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.util.List r8 = r8.v()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.util.Iterator r8 = r8.iterator()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
        L8e:
            boolean r0 = r8.hasNext()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r8.next()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            com.google.android.gms.internal.measurement.c2 r0 = (com.google.android.gms.internal.measurement.C4576c2) r0     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            Re.m0 r1 = r6.j()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            Re.o0 r1 = r1.f17987H     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            java.lang.String r2 = "EES program activity"
            java.lang.String r0 = r0.t()     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            r1.a(r0, r2)     // Catch: com.google.android.gms.internal.measurement.Y -> Lab
            goto L8e
        Laa:
            return
        Lab:
            Re.m0 r6 = r6.j()
            java.lang.String r8 = "Failed to load EES program. appId"
            Re.o0 r6 = r6.f17991f
            r6.a(r7, r8)
            return
    }

    public final void w(java.lang.String r22, java.lang.String r23, java.lang.String r24, byte[] r25) {
            r21 = this;
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r1.m()
            r1.g()
            p283ne.C5538m.e(r2)
            r5 = r25
            com.google.android.gms.internal.measurement.t1 r0 = r1.t(r2, r5)
            com.google.android.gms.internal.measurement.t3$b r0 = r0.p()
            r6 = r0
            com.google.android.gms.internal.measurement.t1$a r6 = (com.google.android.gms.internal.measurement.C4693t1.a) r6
            r1.u(r2, r6)
            com.google.android.gms.internal.measurement.t3 r0 = r6.i()
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            r1.v(r2, r0)
            F.a r7 = r1.f17268h
            com.google.android.gms.internal.measurement.t3 r0 = r6.i()
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            r7.put(r2, r0)
            F.a r0 = r1.f17271x
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r6.f53885b
            com.google.android.gms.internal.measurement.t1 r8 = (com.google.android.gms.internal.measurement.C4693t1) r8
            java.lang.String r8 = r8.G()
            r0.put(r2, r8)
            F.a r0 = r1.f17272y
            r0.put(r2, r3)
            F.a r0 = r1.f17263H
            r0.put(r2, r4)
            F.a r0 = r1.f17264d
            com.google.android.gms.internal.measurement.t3 r8 = r6.i()
            com.google.android.gms.internal.measurement.t1 r8 = (com.google.android.gms.internal.measurement.C4693t1) r8
            F.a r8 = q(r8)
            r0.put(r2, r8)
            Re.o r0 = r1.i()
            java.util.ArrayList r8 = new java.util.ArrayList
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r6.f53885b
            com.google.android.gms.internal.measurement.t1 r9 = (com.google.android.gms.internal.measurement.C4693t1) r9
            java.util.List r9 = r9.H()
            java.util.List r9 = java.util.Collections.unmodifiableList(r9)
            r8.<init>(r9)
            java.lang.String r9 = "app_id=? and audience_id=?"
            java.lang.String r10 = "event_filters"
            java.lang.String r11 = "app_id=?"
            java.lang.String r12 = "property_filters"
            r14 = 0
        L79:
            int r15 = r8.size()
            r16 = 1
            if (r14 >= r15) goto L1bd
            java.lang.Object r15 = r8.get(r14)
            com.google.android.gms.internal.measurement.i1 r15 = (com.google.android.gms.internal.measurement.C4617i1) r15
            com.google.android.gms.internal.measurement.t3$b r15 = r15.p()
            com.google.android.gms.internal.measurement.i1$a r15 = (com.google.android.gms.internal.measurement.C4617i1.a) r15
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r13 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r13 = (com.google.android.gms.internal.measurement.C4617i1) r13
            int r13 = r13.x()
            if (r13 == 0) goto L156
            r13 = 0
        L98:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r5 = (com.google.android.gms.internal.measurement.C4617i1) r5
            int r5 = r5.x()
            if (r13 >= r5) goto L156
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r5 = (com.google.android.gms.internal.measurement.C4617i1) r5
            com.google.android.gms.internal.measurement.j1 r5 = r5.u(r13)
            com.google.android.gms.internal.measurement.t3$b r5 = r5.p()
            com.google.android.gms.internal.measurement.j1$a r5 = (com.google.android.gms.internal.measurement.C4624j1.a) r5
            java.lang.Object r17 = r5.clone()
            com.google.android.gms.internal.measurement.t3$b r17 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r17
            r18 = r7
            r7 = r17
            com.google.android.gms.internal.measurement.j1$a r7 = (com.google.android.gms.internal.measurement.C4624j1.a) r7
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r5.f53885b
            com.google.android.gms.internal.measurement.j1 r1 = (com.google.android.gms.internal.measurement.C4624j1) r1
            java.lang.String r1 = r1.B()
            java.lang.String[] r4 = Re.D1.f17220b
            java.lang.String[] r3 = Re.D1.f17222d
            java.lang.String r1 = P0.o.q(r1, r4, r3)
            if (r1 == 0) goto Ldb
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r7.f53885b
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C4624j1) r3
            com.google.android.gms.internal.measurement.C4624j1.w(r3, r1)
            r1 = r16
            goto Ldc
        Ldb:
            r1 = 0
        Ldc:
            r3 = 0
        Ldd:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r5.f53885b
            com.google.android.gms.internal.measurement.j1 r4 = (com.google.android.gms.internal.measurement.C4624j1) r4
            int r4 = r4.t()
            if (r3 >= r4) goto L12d
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r5.f53885b
            com.google.android.gms.internal.measurement.j1 r4 = (com.google.android.gms.internal.measurement.C4624j1) r4
            com.google.android.gms.internal.measurement.k1 r4 = r4.u(r3)
            r17 = r1
            java.lang.String r1 = r4.y()
            r19 = r4
            java.lang.String[] r4 = Re.B1.f17185b
            r20 = r5
            java.lang.String[] r5 = Re.B1.f17186c
            java.lang.String r1 = P0.o.q(r1, r4, r5)
            if (r1 == 0) goto L126
            com.google.android.gms.internal.measurement.t3$b r4 = r19.p()
            com.google.android.gms.internal.measurement.k1$a r4 = (com.google.android.gms.internal.measurement.C4631k1.a) r4
            r4.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r4.f53885b
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C4631k1) r5
            com.google.android.gms.internal.measurement.C4631k1.u(r5, r1)
            com.google.android.gms.internal.measurement.t3 r1 = r4.i()
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C4631k1) r1
            r7.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r7.f53885b
            com.google.android.gms.internal.measurement.j1 r4 = (com.google.android.gms.internal.measurement.C4624j1) r4
            com.google.android.gms.internal.measurement.C4624j1.v(r4, r3, r1)
            r1 = r16
            goto L128
        L126:
            r1 = r17
        L128:
            int r3 = r3 + 1
            r5 = r20
            goto Ldd
        L12d:
            r17 = r1
            if (r17 == 0) goto L14a
            r15.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C4617i1) r1
            com.google.android.gms.internal.measurement.t3 r3 = r7.i()
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C4624j1) r3
            com.google.android.gms.internal.measurement.C4617i1.v(r1, r13, r3)
            com.google.android.gms.internal.measurement.t3 r1 = r15.i()
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C4617i1) r1
            r8.set(r14, r1)
        L14a:
            int r13 = r13 + 1
            r1 = r21
            r3 = r23
            r4 = r24
            r7 = r18
            goto L98
        L156:
            r18 = r7
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C4617i1) r1
            int r1 = r1.z()
            if (r1 == 0) goto L1af
            r1 = 0
        L163:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C4617i1) r3
            int r3 = r3.z()
            if (r1 >= r3) goto L1af
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C4617i1) r3
            com.google.android.gms.internal.measurement.m1 r3 = r3.y(r1)
            java.lang.String r4 = r3.y()
            java.lang.String[] r5 = Re.F1.f17244b
            java.lang.String[] r7 = Re.F1.f17245c
            java.lang.String r4 = P0.o.q(r4, r5, r7)
            if (r4 == 0) goto L1ac
            com.google.android.gms.internal.measurement.t3$b r3 = r3.p()
            com.google.android.gms.internal.measurement.m1$a r3 = (com.google.android.gms.internal.measurement.C4645m1.a) r3
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r3.f53885b
            com.google.android.gms.internal.measurement.m1 r5 = (com.google.android.gms.internal.measurement.C4645m1) r5
            com.google.android.gms.internal.measurement.C4645m1.u(r5, r4)
            r15.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r4 = r15.f53885b
            com.google.android.gms.internal.measurement.i1 r4 = (com.google.android.gms.internal.measurement.C4617i1) r4
            com.google.android.gms.internal.measurement.t3 r3 = r3.i()
            com.google.android.gms.internal.measurement.m1 r3 = (com.google.android.gms.internal.measurement.C4645m1) r3
            com.google.android.gms.internal.measurement.C4617i1.w(r4, r1, r3)
            com.google.android.gms.internal.measurement.t3 r3 = r15.i()
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C4617i1) r3
            r8.set(r14, r3)
        L1ac:
            int r1 = r1 + 1
            goto L163
        L1af:
            int r14 = r14 + 1
            r1 = r21
            r3 = r23
            r4 = r24
            r5 = r25
            r7 = r18
            goto L79
        L1bd:
            r18 = r7
            r0.m()
            r0.g()
            p283ne.C5538m.e(r2)
            android.database.sqlite.SQLiteDatabase r1 = r0.p()
            r1.beginTransaction()
            r0.m()     // Catch: java.lang.Throwable -> L21c
            r0.g()     // Catch: java.lang.Throwable -> L21c
            p283ne.C5538m.e(r2)     // Catch: java.lang.Throwable -> L21c
            android.database.sqlite.SQLiteDatabase r3 = r0.p()     // Catch: java.lang.Throwable -> L21c
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L21c
            r3.delete(r12, r11, r4)     // Catch: java.lang.Throwable -> L21c
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L21c
            r3.delete(r10, r11, r4)     // Catch: java.lang.Throwable -> L21c
            java.util.Iterator r3 = r8.iterator()     // Catch: java.lang.Throwable -> L21c
        L1ee:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L21c
            if (r4 == 0) goto L2e2
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L21c
            com.google.android.gms.internal.measurement.i1 r4 = (com.google.android.gms.internal.measurement.C4617i1) r4     // Catch: java.lang.Throwable -> L21c
            r0.m()     // Catch: java.lang.Throwable -> L21c
            r0.g()     // Catch: java.lang.Throwable -> L21c
            p283ne.C5538m.e(r2)     // Catch: java.lang.Throwable -> L21c
            p283ne.C5538m.h(r4)     // Catch: java.lang.Throwable -> L21c
            boolean r5 = r4.D()     // Catch: java.lang.Throwable -> L21c
            if (r5 != 0) goto L21f
            Re.m0 r4 = r0.j()     // Catch: java.lang.Throwable -> L21c
            Re.o0 r4 = r4.f17994j     // Catch: java.lang.Throwable -> L21c
            java.lang.String r5 = "Audience with no ID. appId"
            Re.n0 r7 = Re.C1947m0.m(r2)     // Catch: java.lang.Throwable -> L21c
            r4.a(r7, r5)     // Catch: java.lang.Throwable -> L21c
            goto L1ee
        L21c:
            r0 = move-exception
            goto L3bd
        L21f:
            int r5 = r4.t()     // Catch: java.lang.Throwable -> L21c
            java.util.List r7 = r4.B()     // Catch: java.lang.Throwable -> L21c
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L21c
        L22b:
            boolean r11 = r7.hasNext()     // Catch: java.lang.Throwable -> L21c
            if (r11 == 0) goto L251
            java.lang.Object r11 = r7.next()     // Catch: java.lang.Throwable -> L21c
            com.google.android.gms.internal.measurement.j1 r11 = (com.google.android.gms.internal.measurement.C4624j1) r11     // Catch: java.lang.Throwable -> L21c
            boolean r11 = r11.H()     // Catch: java.lang.Throwable -> L21c
            if (r11 != 0) goto L22b
            Re.m0 r4 = r0.j()     // Catch: java.lang.Throwable -> L21c
            Re.o0 r4 = r4.f17994j     // Catch: java.lang.Throwable -> L21c
            java.lang.String r7 = "Event filter with no ID. Audience definition ignored. appId, audienceId"
            Re.n0 r11 = Re.C1947m0.m(r2)     // Catch: java.lang.Throwable -> L21c
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L21c
            r4.c(r7, r11, r5)     // Catch: java.lang.Throwable -> L21c
            goto L1ee
        L251:
            java.util.List r7 = r4.C()     // Catch: java.lang.Throwable -> L21c
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L21c
        L259:
            boolean r11 = r7.hasNext()     // Catch: java.lang.Throwable -> L21c
            if (r11 == 0) goto L280
            java.lang.Object r11 = r7.next()     // Catch: java.lang.Throwable -> L21c
            com.google.android.gms.internal.measurement.m1 r11 = (com.google.android.gms.internal.measurement.C4645m1) r11     // Catch: java.lang.Throwable -> L21c
            boolean r11 = r11.C()     // Catch: java.lang.Throwable -> L21c
            if (r11 != 0) goto L259
            Re.m0 r4 = r0.j()     // Catch: java.lang.Throwable -> L21c
            Re.o0 r4 = r4.f17994j     // Catch: java.lang.Throwable -> L21c
            java.lang.String r7 = "Property filter with no ID. Audience definition ignored. appId, audienceId"
            Re.n0 r11 = Re.C1947m0.m(r2)     // Catch: java.lang.Throwable -> L21c
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L21c
            r4.c(r7, r11, r5)     // Catch: java.lang.Throwable -> L21c
            goto L1ee
        L280:
            java.util.List r7 = r4.B()     // Catch: java.lang.Throwable -> L21c
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L21c
        L288:
            boolean r11 = r7.hasNext()     // Catch: java.lang.Throwable -> L21c
            if (r11 == 0) goto L29c
            java.lang.Object r11 = r7.next()     // Catch: java.lang.Throwable -> L21c
            com.google.android.gms.internal.measurement.j1 r11 = (com.google.android.gms.internal.measurement.C4624j1) r11     // Catch: java.lang.Throwable -> L21c
            boolean r11 = r0.S(r2, r5, r11)     // Catch: java.lang.Throwable -> L21c
            if (r11 != 0) goto L288
            r7 = 0
            goto L29e
        L29c:
            r7 = r16
        L29e:
            if (r7 == 0) goto L2bb
            java.util.List r4 = r4.C()     // Catch: java.lang.Throwable -> L21c
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L21c
        L2a8:
            boolean r11 = r4.hasNext()     // Catch: java.lang.Throwable -> L21c
            if (r11 == 0) goto L2bb
            java.lang.Object r11 = r4.next()     // Catch: java.lang.Throwable -> L21c
            com.google.android.gms.internal.measurement.m1 r11 = (com.google.android.gms.internal.measurement.C4645m1) r11     // Catch: java.lang.Throwable -> L21c
            boolean r11 = r0.T(r2, r5, r11)     // Catch: java.lang.Throwable -> L21c
            if (r11 != 0) goto L2a8
            r7 = 0
        L2bb:
            if (r7 != 0) goto L1ee
            r0.m()     // Catch: java.lang.Throwable -> L21c
            r0.g()     // Catch: java.lang.Throwable -> L21c
            p283ne.C5538m.e(r2)     // Catch: java.lang.Throwable -> L21c
            android.database.sqlite.SQLiteDatabase r4 = r0.p()     // Catch: java.lang.Throwable -> L21c
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L21c
            java.lang.String[] r7 = new java.lang.String[]{r2, r7}     // Catch: java.lang.Throwable -> L21c
            r4.delete(r12, r9, r7)     // Catch: java.lang.Throwable -> L21c
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L21c
            java.lang.String[] r5 = new java.lang.String[]{r2, r5}     // Catch: java.lang.Throwable -> L21c
            r4.delete(r10, r9, r5)     // Catch: java.lang.Throwable -> L21c
            goto L1ee
        L2e2:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21c
            r3.<init>()     // Catch: java.lang.Throwable -> L21c
            java.util.Iterator r4 = r8.iterator()     // Catch: java.lang.Throwable -> L21c
        L2eb:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L21c
            r7 = 0
            if (r5 == 0) goto L30a
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L21c
            com.google.android.gms.internal.measurement.i1 r5 = (com.google.android.gms.internal.measurement.C4617i1) r5     // Catch: java.lang.Throwable -> L21c
            boolean r8 = r5.D()     // Catch: java.lang.Throwable -> L21c
            if (r8 == 0) goto L306
            int r5 = r5.t()     // Catch: java.lang.Throwable -> L21c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L21c
        L306:
            r3.add(r7)     // Catch: java.lang.Throwable -> L21c
            goto L2eb
        L30a:
            r0.d0(r2, r3)     // Catch: java.lang.Throwable -> L21c
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L21c
            r1.endTransaction()
            r6.k()     // Catch: java.lang.RuntimeException -> L328
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r6.f53885b     // Catch: java.lang.RuntimeException -> L328
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0     // Catch: java.lang.RuntimeException -> L328
            com.google.android.gms.internal.measurement.C4693t1.v(r0)     // Catch: java.lang.RuntimeException -> L328
            com.google.android.gms.internal.measurement.t3 r0 = r6.i()     // Catch: java.lang.RuntimeException -> L328
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0     // Catch: java.lang.RuntimeException -> L328
            byte[] r0 = r0.j()     // Catch: java.lang.RuntimeException -> L328
            goto L33a
        L328:
            r0 = move-exception
            Re.m0 r1 = r21.j()
            Re.n0 r3 = Re.C1947m0.m(r2)
            Re.o0 r1 = r1.f17994j
            java.lang.String r4 = "Unable to serialize reduced-size config. Storing full config instead. appId"
            r1.c(r4, r3, r0)
            r0 = r25
        L33a:
            Re.o r1 = r21.i()
            p283ne.C5538m.e(r2)
            r1.g()
            r1.m()
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = "remote_config"
            r3.put(r4, r0)
            java.lang.String r0 = "config_last_modified_time"
            r4 = r23
            r3.put(r0, r4)
            java.lang.String r0 = "e_tag"
            r4 = r24
            r3.put(r0, r4)
            android.database.sqlite.SQLiteDatabase r0 = r1.p()     // Catch: android.database.sqlite.SQLiteException -> L386
            java.lang.String r4 = "apps"
            java.lang.String r5 = "app_id = ?"
            java.lang.String[] r8 = new java.lang.String[]{r2}     // Catch: android.database.sqlite.SQLiteException -> L386
            int r0 = r0.update(r4, r3, r5, r8)     // Catch: android.database.sqlite.SQLiteException -> L386
            long r3 = (long) r0     // Catch: android.database.sqlite.SQLiteException -> L386
            r8 = 0
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 != 0) goto L388
            Re.m0 r0 = r1.j()     // Catch: android.database.sqlite.SQLiteException -> L386
            Re.o0 r0 = r0.f17991f     // Catch: android.database.sqlite.SQLiteException -> L386
            java.lang.String r3 = "Failed to update remote config (got 0). appId"
            Re.n0 r4 = Re.C1947m0.m(r2)     // Catch: android.database.sqlite.SQLiteException -> L386
            r0.a(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L386
            goto L388
        L386:
            r0 = move-exception
            goto L38b
        L388:
            r1 = r21
            goto L39b
        L38b:
            Re.m0 r1 = r1.j()
            Re.n0 r3 = Re.C1947m0.m(r2)
            Re.o0 r1 = r1.f17991f
            java.lang.String r4 = "Error storing remote config. appId"
            r1.c(r4, r3, r0)
            goto L388
        L39b:
            Re.R0 r0 = r1.f18141a
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r1 = Re.I.f17388n1
            boolean r0 = r0.r(r7, r1)
            if (r0 == 0) goto L3b1
            r6.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r6.f53885b
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            com.google.android.gms.internal.measurement.C4693t1.y(r0)
        L3b1:
            com.google.android.gms.internal.measurement.t3 r0 = r6.i()
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            r1 = r18
            r1.put(r2, r0)
            return
        L3bd:
            r1.endTransaction()
            throw r0
    }

    public final int x(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.g()
            r0.G(r1)
            F.a r0 = r0.f17269j
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L19
            goto L1e
        L19:
            int r0 = r0.intValue()
            return r0
        L1e:
            r0 = 1
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4673q1 y(java.lang.String r1) {
            r0 = this;
            r0.g()
            r0.G(r1)
            com.google.android.gms.internal.measurement.t1 r0 = r0.z(r1)
            if (r0 == 0) goto L18
            boolean r1 = r0.L()
            if (r1 != 0) goto L13
            goto L18
        L13:
            com.google.android.gms.internal.measurement.q1 r0 = r0.A()
            return r0
        L18:
            r0 = 0
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4693t1 z(java.lang.String r1) {
            r0 = this;
            r0.m()
            r0.g()
            p283ne.C5538m.e(r1)
            r0.G(r1)
            F.a r0 = r0.f17268h
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            return r0
    }
}
