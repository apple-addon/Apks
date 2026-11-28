package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.util.DynamiteApi
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.AbstractBinderC4651n0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Re.R0 f54212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.C1093a f54213g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Re.H1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.gms.internal.measurement.InterfaceC4699u0 f54214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService f54215b;

        public a(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.InterfaceC4699u0 r2) {
                r0 = this;
                r0.<init>()
                r0.f54215b = r1
                r0.f54214a = r2
                return
        }

        @Override // Re.H1
        public final void a(long r7, android.os.Bundle r9, java.lang.String r10, java.lang.String r11) {
                r6 = this;
                com.google.android.gms.internal.measurement.u0 r0 = r6.f54214a     // Catch: android.os.RemoteException -> La
                r1 = r7
                r3 = r9
                r4 = r10
                r5 = r11
                r0.m1(r1, r3, r4, r5)     // Catch: android.os.RemoteException -> La
                return
            La:
                r0 = move-exception
                r7 = r0
                com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r6 = r6.f54215b
                Re.R0 r6 = r6.f54212f
                if (r6 == 0) goto L1e
                Re.m0 r6 = r6.f17600j
                Re.R0.h(r6)
                java.lang.String r8 = "Event listener threw exception"
                Re.o0 r6 = r6.f17994j
                r6.a(r7, r8)
            L1e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Re.E1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.gms.internal.measurement.InterfaceC4699u0 f54216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService f54217b;

        public b(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.InterfaceC4699u0 r2) {
                r0 = this;
                r0.<init>()
                r0.f54217b = r1
                r0.f54216a = r2
                return
        }
    }

    public static void $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.InterfaceC4672q0 r2) {
            r2.k1()     // Catch: android.os.RemoteException -> L4
            return
        L4:
            r2 = move-exception
            Re.R0 r1 = r1.f54212f
            p283ne.C5538m.h(r1)
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            java.lang.String r0 = "Failed to call IDynamiteUploadBatchesCallback"
            Re.o0 r1 = r1.f17994j
            r1.a(r2, r0)
            return
    }

    public AppMeasurementDynamiteService() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f54212f = r0
            F.a r0 = new F.a
            r0.<init>()
            r1.f54213g = r0
            return
    }

    public final void A() {
            r1 = this;
            Re.R0 r1 = r1.f54212f
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Attempting to perform action before initialize."
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void beginAdUnitExposure(java.lang.String r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r0 = r0.f54212f
            Re.w r0 = r0.f17575Q
            Re.R0.d(r0)
            r0.o(r2, r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void clearConditionalUserProperty(java.lang.String r1, java.lang.String r2, android.os.Bundle r3) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.z(r1, r2, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void clearMeasurementEnabled(long r2) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r1 = r1.f54212f
            Re.I1 r1 = r1.f17574M
            Re.R0.e(r1)
            r1.n()
            Re.O0 r2 = r1.k()
            Re.o2 r3 = new Re.o2
            r0 = 0
            r3.<init>(r1, r0)
            r2.r(r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void endAdUnitExposure(java.lang.String r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r0 = r0.f54212f
            Re.w r0 = r0.f17575Q
            Re.R0.d(r0)
            r0.r(r2, r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void generateEventId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r0 = r2.f54212f
            Re.o4 r0 = r0.f17602x
            Re.R0.g(r0)
            long r0 = r0.r0()
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.o4 r2 = r2.f17602x
            Re.R0.g(r2)
            r2.G(r3, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getAppInstanceId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r4) throws android.os.RemoteException {
            r3 = this;
            r3.A()
            Re.R0 r0 = r3.f54212f
            Re.O0 r0 = r0.f17601k
            Re.R0.h(r0)
            Re.C1 r1 = new Re.C1
            r2 = 0
            r1.<init>(r3, r2, r4)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r0 = r1.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r0 = r0.f17429g
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getConditionalUserProperties(java.lang.String r3, java.lang.String r4, com.google.android.gms.internal.measurement.InterfaceC4665p0 r5) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r0 = r2.f54212f
            Re.O0 r0 = r0.f17601k
            Re.R0.h(r0)
            Re.s3 r1 = new Re.s3
            r1.<init>(r2, r5, r3, r4)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r0 = r1.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            Re.R0 r0 = r0.f18141a
            Re.F2 r0 = r0.f17573L
            Re.R0.e(r0)
            Re.D2 r0 = r0.f17247c
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.f17226b
            goto L19
        L18:
            r0 = 0
        L19:
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r0 = r1.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            Re.R0 r0 = r0.f18141a
            Re.F2 r0 = r0.f17573L
            Re.R0.e(r0)
            Re.D2 r0 = r0.f17247c
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.f17225a
            goto L19
        L18:
            r0 = 0
        L19:
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getGmpAppId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r8) throws android.os.RemoteException {
            r7 = this;
            r7.A()
            Re.R0 r0 = r7.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            Re.R0 r0 = r0.f18141a
            java.lang.String r1 = r0.f17585b
            if (r1 == 0) goto L11
            goto L46
        L11:
            r1 = 0
            android.content.Context r2 = r0.f17583a     // Catch: java.lang.IllegalStateException -> L39
            java.lang.String r3 = r0.f17577U     // Catch: java.lang.IllegalStateException -> L39
            java.lang.String r4 = "google_app_id"
            p283ne.C5538m.h(r2)     // Catch: java.lang.IllegalStateException -> L39
            android.content.res.Resources r5 = r2.getResources()     // Catch: java.lang.IllegalStateException -> L39
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.IllegalStateException -> L39
            if (r6 != 0) goto L26
            goto L2a
        L26:
            java.lang.String r3 = Re.M0.a(r2)     // Catch: java.lang.IllegalStateException -> L39
        L2a:
            java.lang.String r2 = "string"
            int r2 = r5.getIdentifier(r4, r2, r3)     // Catch: java.lang.IllegalStateException -> L39
            if (r2 != 0) goto L33
            goto L46
        L33:
            java.lang.String r0 = r5.getString(r2)     // Catch: java.lang.IllegalStateException -> L39 android.content.res.Resources.NotFoundException -> L46
            r1 = r0
            goto L46
        L39:
            r2 = move-exception
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            java.lang.String r3 = "getGoogleAppId failed with exception"
            Re.o0 r0 = r0.f17991f
            r0.a(r2, r3)
        L46:
            r7.j1(r1, r8)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getMaxUserProperties(java.lang.String r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r0 = r1.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            p283ne.C5538m.e(r2)
            r1.A()
            Re.R0 r1 = r1.f54212f
            Re.o4 r1 = r1.f17602x
            Re.R0.g(r1)
            r2 = 25
            r1.F(r3, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getSessionId(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            Re.O0 r0 = r2.k()
            Re.l2 r1 = new Re.l2
            r1.<init>(r2, r3)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getTestFlag(com.google.android.gms.internal.measurement.InterfaceC4665p0 r7, int r8) throws android.os.RemoteException {
            r6 = this;
            r6.A()
            if (r8 == 0) goto Le7
            r0 = 1
            if (r8 == r0) goto Lb8
            r0 = 2
            if (r8 == r0) goto L6f
            r0 = 3
            if (r8 == r0) goto L41
            r0 = 4
            if (r8 == r0) goto L12
            return
        L12:
            Re.R0 r8 = r6.f54212f
            Re.o4 r8 = r8.f17602x
            Re.R0.g(r8)
            Re.R0 r6 = r6.f54212f
            Re.I1 r6 = r6.f17574M
            Re.R0.e(r6)
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            Re.O0 r0 = r6.k()
            Re.T1 r5 = new Re.T1
            r2 = 0
            r5.<init>(r6, r2, r1)
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.String r4 = "boolean test flag value"
            java.lang.Object r6 = r0.n(r1, r2, r4, r5)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r8.J(r7, r6)
            return
        L41:
            Re.R0 r8 = r6.f54212f
            Re.o4 r8 = r8.f17602x
            Re.R0.g(r8)
            Re.R0 r6 = r6.f54212f
            Re.I1 r6 = r6.f17574M
            Re.R0.e(r6)
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            Re.O0 r0 = r6.k()
            Re.n2 r5 = new Re.n2
            r5.<init>(r6, r1)
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.String r4 = "int test flag value"
            java.lang.Object r6 = r0.n(r1, r2, r4, r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r8.F(r7, r6)
            return
        L6f:
            Re.R0 r8 = r6.f54212f
            Re.o4 r8 = r8.f17602x
            Re.R0.g(r8)
            Re.R0 r6 = r6.f54212f
            Re.I1 r6 = r6.f17574M
            Re.R0.e(r6)
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            Re.O0 r0 = r6.k()
            Nj.I0 r5 = new Nj.I0
            r5.<init>(r6, r1)
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.String r4 = "double test flag value"
            java.lang.Object r6 = r0.n(r1, r2, r4, r5)
            java.lang.Double r6 = (java.lang.Double) r6
            double r0 = r6.doubleValue()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r2 = "r"
            r6.putDouble(r2, r0)
            r7.o(r6)     // Catch: android.os.RemoteException -> La7
            return
        La7:
            r0 = move-exception
            r6 = r0
            Re.R0 r7 = r8.f18141a
            Re.m0 r7 = r7.f17600j
            Re.R0.h(r7)
            java.lang.String r8 = "Error returning double value to wrapper"
            Re.o0 r7 = r7.f17994j
            r7.a(r6, r8)
            return
        Lb8:
            Re.R0 r8 = r6.f54212f
            Re.o4 r8 = r8.f17602x
            Re.R0.g(r8)
            Re.R0 r6 = r6.f54212f
            Re.I1 r6 = r6.f17574M
            Re.R0.e(r6)
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            Re.O0 r0 = r6.k()
            Re.T0 r5 = new Re.T0
            r2 = 1
            r5.<init>(r6, r1, r2)
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.String r4 = "long test flag value"
            java.lang.Object r6 = r0.n(r1, r2, r4, r5)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r8.G(r7, r0)
            return
        Le7:
            Re.R0 r8 = r6.f54212f
            Re.o4 r8 = r8.f17602x
            Re.R0.g(r8)
            Re.R0 r6 = r6.f54212f
            Re.I1 r6 = r6.f17574M
            Re.R0.e(r6)
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            Re.O0 r0 = r6.k()
            Re.e2 r5 = new Re.e2
            r5.<init>(r6, r1)
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.String r4 = "String test flag value"
            java.lang.Object r6 = r0.n(r1, r2, r4, r5)
            java.lang.String r6 = (java.lang.String) r6
            r8.M(r6, r7)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getUserProperties(java.lang.String r8, java.lang.String r9, boolean r10, com.google.android.gms.internal.measurement.InterfaceC4665p0 r11) throws android.os.RemoteException {
            r7 = this;
            r7.A()
            Re.R0 r0 = r7.f54212f
            Re.O0 r0 = r0.f17601k
            Re.R0.h(r0)
            Re.v2 r1 = new Re.v2
            r2 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r3 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void initForTests(java.util.Map r1) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void initialize(p441ve.a r2, com.google.android.gms.internal.measurement.C4720x0 r3, long r4) throws android.os.RemoteException {
            r1 = this;
            Re.R0 r0 = r1.f54212f
            if (r0 != 0) goto L18
            java.lang.Object r2 = p441ve.b.j1(r2)
            android.content.Context r2 = (android.content.Context) r2
            p283ne.C5538m.h(r2)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            Re.R0 r2 = Re.R0.c(r2, r3, r4)
            r1.f54212f = r2
            return
        L18:
            Re.m0 r1 = r0.f17600j
            Re.R0.h(r1)
            java.lang.String r2 = "Attempting to initialize multiple times"
            Re.o0 r1 = r1.f17994j
            r1.b(r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r0 = r2.f54212f
            Re.O0 r0 = r0.f17601k
            Re.R0.h(r0)
            Re.U2 r1 = new Re.U2
            r1.<init>(r2, r3)
            r0.r(r1)
            return
    }

    public final void j1(java.lang.String r1, com.google.android.gms.internal.measurement.InterfaceC4665p0 r2) {
            r0 = this;
            r0.A()
            Re.R0 r0 = r0.f54212f
            Re.o4 r0 = r0.f17602x
            Re.R0.g(r0)
            r0.M(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void logEvent(java.lang.String r9, java.lang.String r10, android.os.Bundle r11, boolean r12, boolean r13, long r14) throws android.os.RemoteException {
            r8 = this;
            r8.A()
            Re.R0 r8 = r8.f54212f
            Re.I1 r0 = r8.f17574M
            Re.R0.e(r0)
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.A(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void logEventAndBundle(java.lang.String r9, java.lang.String r10, android.os.Bundle r11, com.google.android.gms.internal.measurement.InterfaceC4665p0 r12, long r13) throws android.os.RemoteException {
            r8 = this;
            r8.A()
            p283ne.C5538m.e(r10)
            android.os.Bundle r0 = new android.os.Bundle
            if (r11 == 0) goto Le
            r0.<init>(r11)
            goto L11
        Le:
            r0.<init>()
        L11:
            java.lang.String r1 = "_o"
            java.lang.String r5 = "app"
            r0.putString(r1, r5)
            Re.G r2 = new Re.G
            Re.F r4 = new Re.F
            r4.<init>(r11)
            r3 = r10
            r6 = r13
            r2.<init>(r3, r4, r5, r6)
            Re.R0 r10 = r8.f54212f
            Re.O0 r10 = r10.f17601k
            Re.R0.h(r10)
            Re.d1 r11 = new Re.d1
            r11.<init>(r8, r12, r2, r9)
            r10.r(r11)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void logHealthData(int r10, java.lang.String r11, p441ve.a r12, p441ve.a r13, p441ve.a r14) throws android.os.RemoteException {
            r9 = this;
            r9.A()
            r0 = 0
            if (r12 != 0) goto L8
            r6 = r0
            goto Ld
        L8:
            java.lang.Object r12 = p441ve.b.j1(r12)
            r6 = r12
        Ld:
            if (r13 != 0) goto L11
            r7 = r0
            goto L16
        L11:
            java.lang.Object r12 = p441ve.b.j1(r13)
            r7 = r12
        L16:
            if (r14 != 0) goto L1a
        L18:
            r8 = r0
            goto L1f
        L1a:
            java.lang.Object r0 = p441ve.b.j1(r14)
            goto L18
        L1f:
            Re.R0 r9 = r9.f54212f
            Re.m0 r1 = r9.f17600j
            Re.R0.h(r1)
            r3 = 1
            r4 = 0
            r2 = r10
            r5 = r11
            r1.p(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityCreated(p441ve.a r1, android.os.Bundle r2, long r3) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivityCreatedByScionActivityInfo(r1, r2, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r1, android.os.Bundle r2, long r3) {
            r0 = this;
            r0.A()
            Re.R0 r3 = r0.f54212f
            Re.I1 r3 = r3.f17574M
            Re.R0.e(r3)
            Re.r2 r3 = r3.f17425c
            if (r3 == 0) goto L1b
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
            r3.b(r1, r2)
        L1b:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityDestroyed(p441ve.a r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivityDestroyedByScionActivityInfo(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r2 = r0.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            Re.r2 r2 = r2.f17425c
            if (r2 == 0) goto L1b
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
            r2.a(r1)
        L1b:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityPaused(p441ve.a r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivityPausedByScionActivityInfo(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r2 = r0.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            Re.r2 r2 = r2.f17425c
            if (r2 == 0) goto L1b
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
            r2.c(r1)
        L1b:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityResumed(p441ve.a r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivityResumedByScionActivityInfo(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r2 = r0.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            Re.r2 r2 = r2.f17425c
            if (r2 == 0) goto L1b
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
            r2.e(r1)
        L1b:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivitySaveInstanceState(p441ve.a r1, com.google.android.gms.internal.measurement.InterfaceC4665p0 r2, long r3) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivitySaveInstanceStateByScionActivityInfo(r1, r2, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3, long r4) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r4 = r1.f54212f
            Re.I1 r4 = r4.f17574M
            Re.R0.e(r4)
            Re.r2 r4 = r4.f17425c
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            if (r4 == 0) goto L20
            Re.R0 r0 = r1.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
            r4.d(r2, r5)
        L20:
            r3.o(r5)     // Catch: android.os.RemoteException -> L24
            return
        L24:
            r2 = move-exception
            Re.R0 r1 = r1.f54212f
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            java.lang.String r3 = "Error returning bundle value to wrapper"
            Re.o0 r1 = r1.f17994j
            r1.a(r2, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStarted(p441ve.a r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivityStartedByScionActivityInfo(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r1 = r0.f54212f
            Re.I1 r1 = r1.f17574M
            Re.R0.e(r1)
            Re.r2 r1 = r1.f17425c
            if (r1 == 0) goto L18
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
        L18:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStopped(p441ve.a r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            r0.onActivityStoppedByScionActivityInfo(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r1 = r0.f54212f
            Re.I1 r1 = r1.f17574M
            Re.R0.e(r1)
            Re.r2 r1 = r1.f17425c
            if (r1 == 0) goto L18
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.E()
        L18:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void performAction(android.os.Bundle r1, com.google.android.gms.internal.measurement.InterfaceC4665p0 r2, long r3) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            r0 = 0
            r2.o(r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.InterfaceC4699u0 r4) throws android.os.RemoteException {
            r3 = this;
            r3.A()
            F.a r0 = r3.f54213g
            monitor-enter(r0)
            F.a r1 = r3.f54213g     // Catch: java.lang.Throwable -> L2b
            int r2 = r4.a()     // Catch: java.lang.Throwable -> L2b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L2b
            Re.H1 r1 = (Re.H1) r1     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L2d
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a r1 = new com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a     // Catch: java.lang.Throwable -> L2b
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L2b
            F.a r2 = r3.f54213g     // Catch: java.lang.Throwable -> L2b
            int r4 = r4.a()     // Catch: java.lang.Throwable -> L2b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L2b
            r2.put(r4, r1)     // Catch: java.lang.Throwable -> L2b
            goto L2d
        L2b:
            r3 = move-exception
            goto L4c
        L2d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            Re.R0 r3 = r3.f54212f
            Re.I1 r3 = r3.f17574M
            Re.R0.e(r3)
            r3.n()
            java.util.concurrent.CopyOnWriteArraySet r4 = r3.f17427e
            boolean r4 = r4.add(r1)
            if (r4 != 0) goto L4b
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "OnEventListener already registered"
            Re.o0 r3 = r3.f17994j
            r3.b(r4)
        L4b:
            return
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r3
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void resetAnalyticsData(long r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            r0 = 0
            r2.J(r0)
            Re.O0 r0 = r2.k()
            Re.i2 r1 = new Re.i2
            r1.<init>(r2, r3)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void retrieveAndUploadBatches(com.google.android.gms.internal.measurement.InterfaceC4672q0 r17) {
            r16 = this;
            r1 = r16
            r1.A()
            Re.R0 r0 = r1.f54212f
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17329Q0
            r3 = 0
            boolean r0 = r0.r(r3, r2)
            if (r0 != 0) goto L14
            goto L214
        L14:
            Re.R0 r0 = r1.f54212f
            Re.I1 r4 = r0.f17574M
            Re.R0.e(r4)
            Re.R0 r0 = r4.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.r(r3, r2)
            if (r0 != 0) goto L27
            goto L214
        L27:
            r4.n()
            Re.O0 r0 = r4.k()
            boolean r0 = r0.t()
            if (r0 == 0) goto L40
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17991f
            java.lang.String r1 = "Cannot retrieve and upload batches from analytics worker thread"
            r0.b(r1)
            return
        L40:
            Re.O0 r0 = r4.k()
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            Re.S0 r0 = r0.f17491d
            if (r2 != r0) goto L58
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17991f
            java.lang.String r1 = "Cannot retrieve and upload batches from analytics network thread"
            r0.b(r1)
            return
        L58:
            boolean r0 = Re.C1906e.g()
            if (r0 == 0) goto L6a
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17991f
            java.lang.String r1 = "Cannot retrieve and upload batches from main thread"
            r0.b(r1)
            return
        L6a:
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17987H
            java.lang.String r2 = "[sgtm] Started client-side batch upload work."
            r0.b(r2)
            r0 = 0
            r2 = r0
            r3 = r2
        L78:
            if (r2 != 0) goto L1fe
            Re.m0 r5 = r4.j()
            Re.o0 r5 = r5.f17987H
            java.lang.String r6 = "[sgtm] Getting upload batches from service (FE)"
            r5.b(r6)
            java.util.concurrent.atomic.AtomicReference r8 = new java.util.concurrent.atomic.AtomicReference
            r8.<init>()
            Re.O0 r7 = r4.k()
            java.lang.String r11 = "[sgtm] Getting upload batches"
            Re.Q1 r12 = new Re.Q1
            r12.<init>()
            r12.f17565b = r4
            r12.f17566c = r8
            r9 = 10000(0x2710, double:4.9407E-320)
            r7.n(r8, r9, r11, r12)
            java.lang.Object r5 = r8.get()
            Re.W3 r5 = (Re.W3) r5
            if (r5 == 0) goto L1fe
            java.util.List<Re.R3> r6 = r5.f17669a
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L1fe
            Re.m0 r6 = r4.j()
            Re.o0 r6 = r6.f17987H
            java.lang.String r7 = "[sgtm] Retrieved upload batches. count"
            java.util.List<Re.R3> r8 = r5.f17669a
            int r8 = r8.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.a(r8, r7)
            java.util.List<Re.R3> r6 = r5.f17669a
            int r6 = r6.size()
            int r6 = r6 + r0
            java.util.List<Re.R3> r0 = r5.f17669a
            java.util.Iterator r5 = r0.iterator()
        Ld0:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L1fb
            java.lang.Object r0 = r5.next()
            r7 = r0
            Re.R3 r7 = (Re.R3) r7
            java.net.URI r0 = new java.net.URI     // Catch: java.lang.Throwable -> L1d8
            java.lang.String r8 = r7.f17611c     // Catch: java.lang.Throwable -> L1d8
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L1d8
            java.net.URL r12 = r0.toURL()     // Catch: java.lang.Throwable -> L1d8
            java.util.concurrent.atomic.AtomicReference r8 = new java.util.concurrent.atomic.AtomicReference
            r8.<init>()
            Re.R0 r0 = r4.f18141a
            Re.b0 r0 = r0.o()
            r0.n()
            java.lang.String r9 = r0.f17719g
            p283ne.C5538m.h(r9)
            java.lang.String r11 = r0.f17719g
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17987H
            java.lang.String r9 = "[sgtm] Uploading data from app. row_id, url, uncompressed size"
            long r13 = r7.f17609a
            java.lang.Long r10 = java.lang.Long.valueOf(r13)
            java.lang.String r13 = r7.f17611c
            byte[] r14 = r7.f17610b
            int r14 = r14.length
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r0.d(r9, r10, r13, r14)
            java.lang.String r0 = r7.f17615g
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L132
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17987H
            java.lang.String r9 = "[sgtm] Uploading data from app. row_id"
            long r13 = r7.f17609a
            java.lang.Long r10 = java.lang.Long.valueOf(r13)
            java.lang.String r13 = r7.f17615g
            r0.c(r9, r10, r13)
        L132:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            android.os.Bundle r0 = r7.f17612d
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L141:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L15d
            java.lang.Object r9 = r0.next()
            java.lang.String r9 = (java.lang.String) r9
            android.os.Bundle r10 = r7.f17612d
            java.lang.String r10 = r10.getString(r9)
            boolean r13 = android.text.TextUtils.isEmpty(r10)
            if (r13 != 0) goto L141
            r14.put(r9, r10)
            goto L141
        L15d:
            Re.R0 r0 = r4.f18141a
            Re.w2 r10 = r0.f17576T
            Re.R0.h(r10)
            byte[] r13 = r7.f17610b
            Re.S1 r15 = new Re.S1
            r15.<init>()
            r15.f17626a = r4
            r15.f17627b = r8
            r15.f17628c = r7
            r10.h()
            p283ne.C5538m.h(r12)
            p283ne.C5538m.h(r13)
            Re.O0 r0 = r10.k()
            Re.y2 r9 = new Re.y2
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r0.p(r9)
            Re.o4 r0 = r4.e()     // Catch: java.lang.InterruptedException -> L1bd
            Re.R0 r7 = r0.f18141a     // Catch: java.lang.InterruptedException -> L1bd
            se.a r7 = r7.f17572H     // Catch: java.lang.InterruptedException -> L1bd
            r7.getClass()     // Catch: java.lang.InterruptedException -> L1bd
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.InterruptedException -> L1bd
            r11 = 60000(0xea60, double:2.9644E-319)
            long r9 = r9 + r11
            monitor-enter(r8)     // Catch: java.lang.InterruptedException -> L1bd
        L19a:
            java.lang.Object r7 = r8.get()     // Catch: java.lang.Throwable -> L1b7
            if (r7 != 0) goto L1b9
            r13 = 0
            int r7 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r7 <= 0) goto L1b9
            r8.wait(r11)     // Catch: java.lang.Throwable -> L1b7
            Re.R0 r7 = r0.f18141a     // Catch: java.lang.Throwable -> L1b7
            se.a r7 = r7.f17572H     // Catch: java.lang.Throwable -> L1b7
            r7.getClass()     // Catch: java.lang.Throwable -> L1b7
            long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1b7
            long r11 = r9 - r11
            goto L19a
        L1b7:
            r0 = move-exception
            goto L1bb
        L1b9:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L1b7
            goto L1c8
        L1bb:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L1b7
            throw r0     // Catch: java.lang.InterruptedException -> L1bd
        L1bd:
            Re.m0 r0 = r4.j()
            Re.o0 r0 = r0.f17994j
            java.lang.String r7 = "[sgtm] Interrupted waiting for uploading batch"
            r0.b(r7)
        L1c8:
            java.lang.Object r0 = r8.get()
            if (r0 != 0) goto L1d1
            Re.C2 r0 = Re.C2.zza
            goto L1ee
        L1d1:
            java.lang.Object r0 = r8.get()
            Re.C2 r0 = (Re.C2) r0
            goto L1ee
        L1d8:
            r0 = move-exception
            Re.m0 r8 = r4.j()
            Re.o0 r8 = r8.f17991f
            java.lang.String r9 = "[sgtm] Bad upload url for row_id"
            java.lang.String r10 = r7.f17611c
            long r11 = r7.f17609a
            java.lang.Long r7 = java.lang.Long.valueOf(r11)
            r8.d(r9, r10, r7, r0)
            Re.C2 r0 = Re.C2.zzc
        L1ee:
            Re.C2 r7 = Re.C2.zzb
            if (r0 != r7) goto L1f6
            int r3 = r3 + 1
            goto Ld0
        L1f6:
            Re.C2 r7 = Re.C2.zzd
            if (r0 != r7) goto Ld0
            r2 = 1
        L1fb:
            r0 = r6
            goto L78
        L1fe:
            Re.m0 r2 = r4.j()
            Re.o0 r2 = r2.f17987H
            java.lang.String r4 = "[sgtm] Completed client-side batch upload work. total, success"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.c(r4, r0, r3)
            $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(r16, r17)
        L214:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setConditionalUserProperty(android.os.Bundle r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            if (r1 != 0) goto L14
            Re.R0 r0 = r0.f54212f
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            java.lang.String r1 = "Conditional user property must not be null"
            Re.o0 r0 = r0.f17991f
            r0.b(r1)
            return
        L14:
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.w(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setConsent(android.os.Bundle r3, long r4) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            Re.O0 r0 = r2.k()
            Re.P1 r1 = new Re.P1
            r1.<init>()
            r1.f17555a = r2
            r1.f17556b = r3
            r1.f17557c = r4
            r0.s(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setConsentThirdParty(android.os.Bundle r2, long r3) throws android.os.RemoteException {
            r1 = this;
            r1.A()
            Re.R0 r1 = r1.f54212f
            Re.I1 r1 = r1.f17574M
            Re.R0.e(r1)
            r0 = -20
            r1.v(r2, r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setCurrentScreen(p441ve.a r7, java.lang.String r8, java.lang.String r9, long r10) throws android.os.RemoteException {
            r6 = this;
            r6.A()
            java.lang.Object r7 = p441ve.b.j1(r7)
            android.app.Activity r7 = (android.app.Activity) r7
            p283ne.C5538m.h(r7)
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r7)
            r0 = r6
            r2 = r8
            r3 = r9
            r4 = r10
            r0.setCurrentScreenByScionActivityInfo(r1, r2, r3, r4)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r3, java.lang.String r4, java.lang.String r5, long r6) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.F2 r2 = r2.f17573L
            Re.R0.e(r2)
            Re.R0 r6 = r2.f18141a
            Re.j r6 = r6.f17595g
            boolean r6 = r6.t()
            if (r6 != 0) goto L20
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.l
            java.lang.String r3 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r2.b(r3)
            return
        L20:
            Re.D2 r6 = r2.f17247c
            if (r6 != 0) goto L30
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.l
            java.lang.String r3 = "setCurrentScreen cannot be called while no activity active"
            r2.b(r3)
            return
        L30:
            java.util.concurrent.ConcurrentHashMap r7 = r2.f17250f
            int r0 = r3.f53383a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r7 = r7.get(r0)
            if (r7 != 0) goto L4a
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.l
            java.lang.String r3 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r2.b(r3)
            return
        L4a:
            if (r5 != 0) goto L52
            java.lang.String r5 = r3.f53384b
            java.lang.String r5 = r2.u(r5)
        L52:
            java.lang.String r7 = r6.f17226b
            boolean r7 = java.util.Objects.equals(r7, r5)
            java.lang.String r6 = r6.f17225a
            boolean r6 = java.util.Objects.equals(r6, r4)
            if (r7 == 0) goto L6e
            if (r6 == 0) goto L6e
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.l
            java.lang.String r3 = "setCurrentScreen cannot be called with the same class and name"
            r2.b(r3)
            return
        L6e:
            r6 = 500(0x1f4, float:7.0E-43)
            if (r4 == 0) goto L99
            int r7 = r4.length()
            if (r7 <= 0) goto L85
            int r7 = r4.length()
            Re.R0 r0 = r2.f18141a
            Re.j r0 = r0.f17595g
            r0.getClass()
            if (r7 <= r6) goto L99
        L85:
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.l
            int r3 = r4.length()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "Invalid screen name length in setCurrentScreen. Length"
            r2.a(r3, r4)
            return
        L99:
            if (r5 == 0) goto Lc2
            int r7 = r5.length()
            if (r7 <= 0) goto Lae
            int r7 = r5.length()
            Re.R0 r0 = r2.f18141a
            Re.j r0 = r0.f17595g
            r0.getClass()
            if (r7 <= r6) goto Lc2
        Lae:
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.l
            int r3 = r5.length()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "Invalid class name length in setCurrentScreen. Length"
            r2.a(r3, r4)
            return
        Lc2:
            Re.m0 r6 = r2.j()
            Re.o0 r6 = r6.f17987H
            if (r4 != 0) goto Lcd
            java.lang.String r7 = "null"
            goto Lce
        Lcd:
            r7 = r4
        Lce:
            java.lang.String r0 = "Setting current screen to name, class"
            r6.c(r0, r7, r5)
            Re.D2 r6 = new Re.D2
            Re.o4 r7 = r2.e()
            long r0 = r7.r0()
            r6.<init>(r4, r5, r0)
            java.util.concurrent.ConcurrentHashMap r4 = r2.f17250f
            int r5 = r3.f53383a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r5, r6)
            java.lang.String r3 = r3.f53384b
            r4 = 1
            r2.t(r3, r6, r4)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setDataCollectionEnabled(boolean r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            r2.n()
            Re.O0 r0 = r2.k()
            Re.Z1 r1 = new Re.Z1
            r1.<init>(r2, r3)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setDefaultEventParameters(android.os.Bundle r3) {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            if (r3 != 0) goto L12
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            goto L18
        L12:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r3)
            r3 = r0
        L18:
            Re.O0 r0 = r2.k()
            Re.N1 r1 = new Re.N1
            r1.<init>()
            r1.f17487b = r2
            r1.f17488c = r3
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setEventInterceptor(com.google.android.gms.internal.measurement.InterfaceC4699u0 r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b r0 = new com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b
            r0.<init>(r2, r3)
            Re.R0 r3 = r2.f54212f
            Re.O0 r3 = r3.f17601k
            Re.R0.h(r3)
            boolean r3 = r3.t()
            if (r3 == 0) goto L33
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            r2.g()
            r2.n()
            Re.E1 r3 = r2.f17426d
            if (r0 == r3) goto L30
            if (r3 != 0) goto L2a
            r3 = 1
            goto L2b
        L2a:
            r3 = 0
        L2b:
            java.lang.String r1 = "EventInterceptor already set."
            p283ne.C5538m.j(r1, r3)
        L30:
            r2.f17426d = r0
            return
        L33:
            Re.R0 r3 = r2.f54212f
            Re.O0 r3 = r3.f17601k
            Re.R0.h(r3)
            com.google.android.gms.measurement.internal.a r1 = new com.google.android.gms.measurement.internal.a
            r1.<init>(r2, r0)
            r3.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.InterfaceC4706v0 r1) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setMeasurementEnabled(boolean r1, long r2) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.n()
            Re.O0 r2 = r0.k()
            Re.o2 r3 = new Re.o2
            r3.<init>(r0, r1)
            r2.r(r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setMinimumSessionDuration(long r1) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setSessionTimeoutDuration(long r3) throws android.os.RemoteException {
            r2 = this;
            r2.A()
            Re.R0 r2 = r2.f54212f
            Re.I1 r2 = r2.f17574M
            Re.R0.e(r2)
            Re.O0 r0 = r2.k()
            Re.b2 r1 = new Re.b2
            r1.<init>(r2, r3)
            r0.r(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setSgtmDebugInfo(android.content.Intent r4) throws android.os.RemoteException {
            r3 = this;
            r3.A()
            Re.R0 r3 = r3.f54212f
            Re.I1 r3 = r3.f17574M
            Re.R0.e(r3)
            android.net.Uri r4 = r4.getData()
            if (r4 != 0) goto L1c
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "Activity intent has no data. Preview Mode was not enabled."
            Re.o0 r3 = r3.f17996x
            r3.b(r4)
            return
        L1c:
            java.lang.String r0 = "sgtm_debug_enable"
            java.lang.String r0 = r4.getQueryParameter(r0)
            Re.R0 r1 = r3.f18141a
            if (r0 == 0) goto L4b
            java.lang.String r2 = "1"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2f
            goto L4b
        L2f:
            java.lang.String r0 = "sgtm_preview_key"
            java.lang.String r4 = r4.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L4a
            Re.m0 r3 = r3.j()
            java.lang.String r0 = "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: "
            Re.o0 r3 = r3.f17996x
            r3.a(r4, r0)
            Re.j r3 = r1.f17595g
            r3.f17897c = r4
        L4a:
            return
        L4b:
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "[sgtm] Preview Mode was not enabled."
            Re.o0 r3 = r3.f17996x
            r3.b(r4)
            Re.j r3 = r1.f17595g
            r4 = 0
            r3.f17897c = r4
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setUserId(java.lang.String r8, long r9) throws android.os.RemoteException {
            r7 = this;
            r7.A()
            Re.R0 r7 = r7.f54212f
            Re.I1 r0 = r7.f17574M
            Re.R0.e(r0)
            if (r8 == 0) goto L21
            boolean r7 = android.text.TextUtils.isEmpty(r8)
            if (r7 == 0) goto L21
            Re.R0 r7 = r0.f18141a
            Re.m0 r7 = r7.f17600j
            Re.R0.h(r7)
            java.lang.String r8 = "User ID must be non-empty or null"
            Re.o0 r7 = r7.f17994j
            r7.b(r8)
            return
        L21:
            Re.O0 r7 = r0.k()
            Re.M1 r1 = new Re.M1
            r1.<init>()
            r1.f17477a = r0
            r1.f17478b = r8
            r7.r(r1)
            r4 = 1
            r1 = 0
            java.lang.String r2 = "_id"
            r3 = r8
            r5 = r9
            r0.B(r1, r2, r3, r4, r5)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setUserProperty(java.lang.String r1, java.lang.String r2, p441ve.a r3, boolean r4, long r5) throws android.os.RemoteException {
            r0 = this;
            r0.A()
            java.lang.Object r3 = p441ve.b.j1(r3)
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.B(r1, r2, r3, r4, r5)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.InterfaceC4699u0 r4) throws android.os.RemoteException {
            r3 = this;
            r3.A()
            F.a r0 = r3.f54213g
            monitor-enter(r0)
            F.a r1 = r3.f54213g     // Catch: java.lang.Throwable -> L3c
            int r2 = r4.a()     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r1 = r1.remove(r2)     // Catch: java.lang.Throwable -> L3c
            Re.H1 r1 = (Re.H1) r1     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            if (r1 != 0) goto L1e
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a r1 = new com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a
            r1.<init>(r3, r4)
        L1e:
            Re.R0 r3 = r3.f54212f
            Re.I1 r3 = r3.f17574M
            Re.R0.e(r3)
            r3.n()
            java.util.concurrent.CopyOnWriteArraySet r4 = r3.f17427e
            boolean r4 = r4.remove(r1)
            if (r4 != 0) goto L3b
            Re.m0 r3 = r3.j()
            java.lang.String r4 = "OnEventListener had not been registered"
            Re.o0 r3 = r3.f17994j
            r3.b(r4)
        L3b:
            return
        L3c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r3
    }
}
