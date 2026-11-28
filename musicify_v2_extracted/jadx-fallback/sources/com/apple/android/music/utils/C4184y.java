package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4184y {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f51462s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.fragment.app.ComponentCallbacksC2867o f51463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.commerce.WebViewModel.b.a f51464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.commerce.WebViewModel.b.C0474b f51465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f51466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus f51467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.Handler f51468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f51469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f51470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f51471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.net.ConnectivityManager f51472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f51473k;
    public com.apple.android.music.utils.C4184y.b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.apple.android.music.utils.C4184y.e f51474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f51475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.lang.String f51476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f51477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.lang.String f51478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.apple.android.music.utils.A f51479r;

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.utils.C4184y.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4184y.a[] $VALUES = null;
        public static final com.apple.android.music.utils.C4184y.a FUSE_HEADER_ENRICHMENT = null;
        public static final com.apple.android.music.utils.C4184y.a FUSE_HEADER_ENRICHMENT_RESPONSE = null;

        static {
                com.apple.android.music.utils.y$a r0 = new com.apple.android.music.utils.y$a
                java.lang.String r1 = "FUSE_HEADER_ENRICHMENT_RESPONSE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4184y.a.FUSE_HEADER_ENRICHMENT_RESPONSE = r0
                com.apple.android.music.utils.y$a r1 = new com.apple.android.music.utils.y$a
                java.lang.String r2 = "FUSE_HEADER_ENRICHMENT"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4184y.a.FUSE_HEADER_ENRICHMENT = r1
                com.apple.android.music.utils.y$a[] r0 = new com.apple.android.music.utils.C4184y.a[]{r0, r1}
                com.apple.android.music.utils.C4184y.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4184y.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4184y.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.y$a> r0 = com.apple.android.music.utils.C4184y.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.y$a r1 = (com.apple.android.music.utils.C4184y.a) r1
                return r1
        }

        public static com.apple.android.music.utils.C4184y.a[] values() {
                com.apple.android.music.utils.y$a[] r0 = com.apple.android.music.utils.C4184y.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.y$a[] r0 = (com.apple.android.music.utils.C4184y.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.commerce.WebViewModel.b.C0474b f51480a;

        public b(com.apple.android.music.commerce.WebViewModel.b.C0474b r1) {
                r0 = this;
                r0.<init>()
                r0.f51480a = r1
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r2, android.content.Intent r3) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "intent"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = r3.getAction()
                java.lang.String r0 = "com.google.android.gms.auth.api.phone.SMS_RETRIEVED"
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L5e
                android.os.Bundle r2 = r3.getExtras()
                kotlin.jvm.internal.l.d(r2)
                java.lang.String r3 = "com.google.android.gms.auth.api.phone.EXTRA_STATUS"
                java.lang.Object r3 = r2.get(r3)
                com.google.android.gms.common.api.Status r3 = (com.google.android.gms.common.api.Status) r3
                kotlin.jvm.internal.l.d(r3)
                int r3 = r3.f52827a
                if (r3 == 0) goto L2d
                goto L5e
            L2d:
                java.lang.String r3 = "com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE"
                java.lang.Object r2 = r2.get(r3)
                java.lang.String r2 = (java.lang.String) r2
                com.apple.android.music.commerce.WebViewModel$b$b r1 = r1.f51480a
                if (r2 == 0) goto L58
                int r3 = r2.length()
                if (r3 != 0) goto L40
                goto L58
            L40:
                java.lang.String r3 = "(\\d+)"
                java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
                java.util.regex.Matcher r2 = r3.matcher(r2)
                r2.find()
                r3 = 1
                java.lang.String r2 = r2.group(r3)
                if (r1 == 0) goto L5e
                r1.b(r2)
                return
            L58:
                if (r1 == 0) goto L5e
                r2 = 0
                r1.b(r2)
            L5e:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.music.utils.C4184y.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4184y.c[] $VALUES = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_CANCEL = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_DISABLED = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_ELIGIBLE = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_NEEDS_CARRIER_VERIFICATION = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_NEEDS_MANUAL_VERIFICATION = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_UNKNOWN = null;
        public static final com.apple.android.music.utils.C4184y.c STATUS_UNLINKED = null;

        static {
                com.apple.android.music.utils.y$c r0 = new com.apple.android.music.utils.y$c
                java.lang.String r1 = "STATUS_NEEDS_MANUAL_VERIFICATION"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4184y.c.STATUS_NEEDS_MANUAL_VERIFICATION = r0
                com.apple.android.music.utils.y$c r1 = new com.apple.android.music.utils.y$c
                java.lang.String r2 = "STATUS_NEEDS_CARRIER_VERIFICATION"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4184y.c.STATUS_NEEDS_CARRIER_VERIFICATION = r1
                com.apple.android.music.utils.y$c r2 = new com.apple.android.music.utils.y$c
                java.lang.String r3 = "STATUS_UNLINKED"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.C4184y.c.STATUS_UNLINKED = r2
                com.apple.android.music.utils.y$c r3 = new com.apple.android.music.utils.y$c
                java.lang.String r4 = "STATUS_ELIGIBLE"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.utils.C4184y.c.STATUS_ELIGIBLE = r3
                com.apple.android.music.utils.y$c r4 = new com.apple.android.music.utils.y$c
                java.lang.String r5 = "STATUS_DISABLED"
                r6 = 4
                r4.<init>(r5, r6)
                com.apple.android.music.utils.C4184y.c.STATUS_DISABLED = r4
                com.apple.android.music.utils.y$c r5 = new com.apple.android.music.utils.y$c
                java.lang.String r6 = "STATUS_UNKNOWN"
                r7 = 5
                r5.<init>(r6, r7)
                com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN = r5
                com.apple.android.music.utils.y$c r6 = new com.apple.android.music.utils.y$c
                java.lang.String r7 = "STATUS_CANCEL"
                r8 = 6
                r6.<init>(r7, r8)
                com.apple.android.music.utils.C4184y.c.STATUS_CANCEL = r6
                com.apple.android.music.utils.y$c[] r0 = new com.apple.android.music.utils.C4184y.c[]{r0, r1, r2, r3, r4, r5, r6}
                com.apple.android.music.utils.C4184y.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4184y.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4184y.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.y$c> r0 = com.apple.android.music.utils.C4184y.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.y$c r1 = (com.apple.android.music.utils.C4184y.c) r1
                return r1
        }

        public static com.apple.android.music.utils.C4184y.c[] values() {
                com.apple.android.music.utils.y$c[] r0 = com.apple.android.music.utils.C4184y.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.y$c[] r0 = (com.apple.android.music.utils.C4184y.c[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        public static java.lang.String a(android.content.Context r2) {
                b(r2)
                android.telephony.TelephonyManager r0 = b(r2)
                java.lang.String r0 = r0.getSimOperator()
                if (r0 == 0) goto L38
                android.telephony.TelephonyManager r0 = b(r2)
                java.lang.String r0 = r0.getSimOperator()
                java.lang.String r1 = "getSimOperator(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                int r0 = r0.length()
                if (r0 != 0) goto L21
                goto L38
            L21:
                android.telephony.TelephonyManager r0 = b(r2)
                r0.getSimOperator()
                android.telephony.TelephonyManager r0 = b(r2)
                r0.getNetworkOperator()
                android.telephony.TelephonyManager r2 = b(r2)
                java.lang.String r2 = r2.getSimOperator()
                return r2
            L38:
                r2 = 0
                return r2
        }

        public static android.telephony.TelephonyManager b(android.content.Context r1) {
                kotlin.jvm.internal.l.d(r1)
                java.lang.String r0 = "phone"
                java.lang.Object r1 = r1.getSystemService(r0)
                java.lang.String r0 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
                kotlin.jvm.internal.l.e(r1, r0)
                android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
                return r1
        }

        public static boolean c() {
                com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = p202ja.a1.c()
                com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.LAUNCHED
                if (r0 == r1) goto Lf
                com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.IN_PILOT
                if (r0 != r1) goto Ld
                goto Lf
            Ld:
                r0 = 0
                return r0
            Lf:
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends android.net.ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f51481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4184y f51483c;

        public e(com.apple.android.music.utils.C4184y r1) {
                r0 = this;
                r0.f51483c = r1
                r0.<init>()
                return
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(android.net.Network r5) {
                r4 = this;
                java.lang.String r0 = "network"
                kotlin.jvm.internal.l.g(r5, r0)
                com.apple.android.music.utils.y r0 = r4.f51483c
                boolean r1 = r0.f51475n
                if (r1 != 0) goto L25
                r1 = 1
                r0.f51475n = r1
                r5.toString()
                android.os.Handler r1 = r0.f51468f
                com.apple.android.music.utils.A r2 = r0.f51479r
                r1.removeCallbacks(r2)
                java.lang.String r2 = r4.f51481a
                int r4 = r4.f51482b
                com.apple.android.music.utils.D r3 = new com.apple.android.music.utils.D
                r3.<init>(r0, r2, r5)
                long r4 = (long) r4
                r1.postDelayed(r3, r4)
            L25:
                return
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(android.net.Network r2, android.net.NetworkCapabilities r3) {
                r1 = this;
                java.lang.String r0 = "network"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "networkCapabilities"
                kotlin.jvm.internal.l.g(r3, r0)
                super.onCapabilitiesChanged(r2, r3)
                r3.toString()
                return
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(android.net.Network r1) {
                r0 = this;
                java.lang.String r0 = "network"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
                r1 = this;
                r0 = 400(0x190, float:5.6E-43)
                com.apple.android.music.utils.y r1 = r1.f51483c
                r1.f51477p = r0
                r1.c()
                android.os.Handler r1 = r1.f51468f
                r0 = 0
                r1.removeCallbacksAndMessages(r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4184y f51484a;

        public f(com.apple.android.music.utils.C4184y r1) {
                r0 = this;
                r0.<init>()
                r0.f51484a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                com.apple.android.music.utils.y r6 = r6.f51484a
                android.content.Context r1 = r6.f51466d     // Catch: java.lang.Exception -> L51
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L51
                Fe.a r0 = new Fe.a     // Catch: java.lang.Exception -> L51
                ke.a$d$c r4 = ke.a.d.f62857G     // Catch: java.lang.Exception -> L51
                ke.f$a r5 = ke.f.a.f62878c     // Catch: java.lang.Exception -> L51
                ke.a r3 = Yd.a.l     // Catch: java.lang.Exception -> L51
                r2 = 0
                r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L51
                le.p$a r1 = p245le.AbstractC5411p.a()     // Catch: java.lang.Exception -> L51
                k8.V r2 = new k8.V     // Catch: java.lang.Exception -> L51
                r2.<init>(r0)     // Catch: java.lang.Exception -> L51
                r1.f64446a = r2     // Catch: java.lang.Exception -> L51
                je.d r2 = Fe.b.f4398a     // Catch: java.lang.Exception -> L51
                je.d[] r2 = new p206je.C5157d[]{r2}     // Catch: java.lang.Exception -> L51
                r1.f64448c = r2     // Catch: java.lang.Exception -> L51
                r2 = 1567(0x61f, float:2.196E-42)
                r1.f64449d = r2     // Catch: java.lang.Exception -> L51
                le.P r1 = r1.a()     // Catch: java.lang.Exception -> L51
                r2 = 1
                Ve.F r0 = r0.d(r2, r1)     // Catch: java.lang.Exception -> L51
                java.lang.String r1 = "startSmsRetriever(...)"
                kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Exception -> L51
                K.y0 r1 = new K.y0     // Catch: java.lang.Exception -> L51
                r2 = 4
                r1.<init>(r2)     // Catch: java.lang.Exception -> L51
                I3.z r2 = new I3.z     // Catch: java.lang.Exception -> L51
                r2.<init>(r1)     // Catch: java.lang.Exception -> L51
                r0.f(r2)     // Catch: java.lang.Exception -> L51
                J4.R2 r1 = new J4.R2     // Catch: java.lang.Exception -> L51
                r1.<init>(r6)     // Catch: java.lang.Exception -> L51
                Ve.E r2 = Ve.m.f24188a     // Catch: java.lang.Exception -> L51
                r0.e(r2, r1)     // Catch: java.lang.Exception -> L51
                return
            L51:
                com.apple.android.music.commerce.WebViewModel$b$b r6 = r6.f51465c
                if (r6 == 0) goto L59
                r0 = 0
                r6.b(r0)
            L59:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51485a = null;

        static {
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.CONFIRMED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.DENIED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.FAILED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.HEADER_ENRICHEMENT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.MANUAL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.REPEAT     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.utils.C4184y.g.f51485a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4184y f51486a;

        public h(com.apple.android.music.utils.C4184y r1) {
                r0 = this;
                r0.<init>()
                r0.f51486a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r2 = (com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse) r2
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.utils.y r1 = r1.f51486a
                com.apple.android.music.utils.y$a r0 = com.apple.android.music.utils.C4184y.a.FUSE_HEADER_ENRICHMENT_RESPONSE
                com.apple.android.music.utils.C4184y.a(r1, r2, r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4184y f51487a;

        public i(com.apple.android.music.utils.C4184y r1) {
                r0 = this;
                r0.<init>()
                r0.f51487a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r2 = (com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse) r2
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.utils.y r1 = r1.f51487a
                com.apple.android.music.utils.y$a r0 = com.apple.android.music.utils.C4184y.a.FUSE_HEADER_ENRICHMENT
                com.apple.android.music.utils.C4184y.a(r1, r2, r0)
                return
        }
    }

    static {
            return
    }

    public C4184y(androidx.fragment.app.ComponentCallbacksC2867o r1, com.apple.android.music.commerce.WebViewModel.b.a r2, com.apple.android.music.commerce.WebViewModel.b.C0474b r3) {
            r0 = this;
            r0.<init>()
            r0.f51463a = r1
            r0.f51464b = r2
            r0.f51465c = r3
            if (r1 == 0) goto L10
            android.content.Context r1 = r1.requireContext()
            goto L11
        L10:
            r1 = 0
        L11:
            r0.f51466d = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r0.f51468f = r1
            com.apple.android.music.utils.y$e r1 = new com.apple.android.music.utils.y$e
            r1.<init>(r0)
            r0.f51474m = r1
            com.apple.android.music.utils.A r1 = new com.apple.android.music.utils.A
            r1.<init>(r0)
            r0.f51479r = r1
            return
    }

    public static final void a(com.apple.android.music.utils.C4184y r10, com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r11, com.apple.android.music.utils.C4184y.a r12) {
            r10.getClass()
            if (r11 == 0) goto L208
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r11.getFuseCarrierBundleStatus()
            if (r0 == 0) goto L208
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r11.getFuseCarrierBundleStatus()
            java.util.Objects.toString(r0)
            java.lang.String r0 = r11.getFuseHeaderEnrichmentSessionId()
            if (r0 == 0) goto L1e
            java.lang.String r0 = r11.getFuseHeaderEnrichmentSessionId()
            r10.f51470h = r0
        L1e:
            boolean r0 = r11.isFamily()
            r10.f51473k = r0
            java.lang.String r0 = r11.getMsisdn()
            r10.f51476o = r0
            if (r0 == 0) goto L3c
            int r0 = r0.length()
            if (r0 != 0) goto L33
            goto L3c
        L33:
            com.apple.android.music.commerce.WebViewModel$b$b r0 = r10.f51465c
            if (r0 == 0) goto L3c
            java.lang.String r1 = r10.f51476o
            r0.a(r1)
        L3c:
            int r0 = r11.getErrorCode()
            if (r0 == 0) goto L48
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L46:
            r5 = r0
            goto L4b
        L48:
            java.lang.String r0 = ""
            goto L46
        L4b:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r11.getFuseCarrierBundleStatus()
            if (r0 != 0) goto L53
            r0 = -1
            goto L5b
        L53:
            int[] r1 = com.apple.android.music.utils.C4184y.g.f51485a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L5b:
            android.os.Handler r1 = r10.f51468f
            r2 = 0
            r3 = 0
            android.content.Context r4 = r10.f51466d
            switch(r0) {
                case 1: goto L202;
                case 2: goto L1e7;
                case 3: goto L1d5;
                case 4: goto Lfa;
                case 5: goto L7a;
                case 6: goto L6c;
                default: goto L64;
            }
        L64:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r10 = r11.getFuseCarrierBundleStatus()
            java.util.Objects.toString(r10)
            return
        L6c:
            com.apple.android.music.utils.B r0 = new com.apple.android.music.utils.B
            r0.<init>(r10, r12)
            int r10 = r11.getWaitTime()
            long r10 = (long) r10
            r1.postDelayed(r0, r10)
            return
        L7a:
            com.apple.android.music.commerce.WebViewModel$b$b r11 = r10.f51465c
            if (r11 == 0) goto Lf4
            com.apple.android.music.commerce.WebViewModel r11 = r11.f39910a
            java.lang.String r12 = "javascript:Android.carrierPhoneNumberRequestStarted();"
            r11.postJs(r12)
            je.e r11 = p206je.C5158e.f61153d
            kotlin.jvm.internal.l.d(r4)
            int r12 = p206je.C5159f.f61154a
            int r11 = r11.b(r4, r12)
            if (r11 != 0) goto Led
            androidx.fragment.app.o r11 = r10.f51463a
            boolean r12 = r11 instanceof com.apple.android.music.commerce.fragments.StorePageFragment
            if (r12 == 0) goto L9b
            com.apple.android.music.commerce.fragments.StorePageFragment r11 = (com.apple.android.music.commerce.fragments.StorePageFragment) r11
            goto L9c
        L9b:
            r11 = r2
        L9c:
            if (r11 == 0) goto La0
            h.c<h.j> r2 = r11.f40135H
        La0:
            Xd.c r11 = new Xd.c
            r11.<init>(r3)
            Ee.l r12 = new Ee.l
            Xd.s r0 = new Xd.s
            r0.<init>()
            r12.<init>(r4, r0)
            le.p$a r0 = p245le.AbstractC5411p.a()
            je.d r1 = Ee.n.f3381c
            je.d[] r1 = new p206je.C5157d[]{r1}
            r0.f64448c = r1
            Ee.e r1 = new Ee.e
            r1.<init>(r12, r11)
            r0.f64446a = r1
            r11 = 1653(0x675, float:2.316E-42)
            r0.f64449d = r11
            le.P r11 = r0.a()
            Ve.F r11 = r12.d(r3, r11)
            I.y0 r12 = new I.y0
            r0 = 3
            r12.<init>(r2, r0, r10)
            I3.v r0 = new I3.v
            r1 = 9
            r0.<init>(r12, r1)
            r11.getClass()
            Ve.E r12 = Ve.m.f24188a
            r11.g(r12, r0)
            I3.w r0 = new I3.w
            r1 = 4
            r0.<init>(r10, r1)
            r11.e(r12, r0)
            goto Lf4
        Led:
            com.apple.android.music.commerce.WebViewModel$b$b r11 = r10.f51465c
            if (r11 == 0) goto Lf4
            r11.a(r2)
        Lf4:
            com.apple.android.music.utils.y$c r11 = com.apple.android.music.utils.C4184y.c.STATUS_NEEDS_MANUAL_VERIFICATION
            r10.d(r11)
            return
        Lfa:
            r10.f51475n = r3
            java.lang.String r12 = r11.getFuseHeaderEnrichmentUrl()
            java.lang.String r0 = r11.getFuseHeaderEnrichmentMessage()
            r10.f51478q = r0
            java.lang.String r0 = r11.getFuseHeaderEnrichmentSessionId()
            r10.f51470h = r0
            if (r12 == 0) goto L1d4
            kotlin.jvm.internal.l.d(r4)
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r4.getSystemService(r0)
            java.lang.String r5 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            kotlin.jvm.internal.l.e(r0, r5)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            int r0 = r0.getSimState()
            java.lang.String r5 = "connectivity"
            java.lang.Object r6 = r4.getSystemService(r5)
            java.lang.String r7 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            kotlin.jvm.internal.l.e(r6, r7)
            android.net.ConnectivityManager r6 = (android.net.ConnectivityManager) r6
            android.net.NetworkInfo r6 = r6.getNetworkInfo(r3)
            java.util.Objects.toString(r6)
            r8 = 5
            r9 = 400(0x190, float:5.6E-43)
            if (r0 != r8) goto L1cf
            if (r6 == 0) goto L1cf
            boolean r0 = r6.isAvailable()
            if (r0 == 0) goto L1cf
            java.lang.Object r0 = r4.getSystemService(r5)
            kotlin.jvm.internal.l.e(r0, r7)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            r6 = 1
            android.net.NetworkInfo r0 = r0.getNetworkInfo(r6)
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L19e
            boolean r0 = r0.isConnectedOrConnecting()
            if (r0 == 0) goto L19e
            int r11 = r11.getWaitTime()
            android.content.Context r0 = r4.getApplicationContext()
            if (r0 == 0) goto L16b
            java.lang.Object r0 = r0.getSystemService(r5)
            goto L16c
        L16b:
            r0 = r2
        L16c:
            boolean r4 = r0 instanceof android.net.ConnectivityManager
            if (r4 == 0) goto L173
            r2 = r0
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
        L173:
            r10.f51472j = r2
            android.net.NetworkRequest$Builder r0 = new android.net.NetworkRequest$Builder
            r0.<init>()
            r2 = 12
            android.net.NetworkRequest$Builder r0 = r0.addCapability(r2)
            r2 = 13
            android.net.NetworkRequest$Builder r0 = r0.addCapability(r2)
            android.net.NetworkRequest$Builder r0 = r0.addTransportType(r3)
            android.net.NetworkRequest r0 = r0.build()
            com.apple.android.music.utils.y$e r2 = r10.f51474m
            r2.f51481a = r12
            r2.f51482b = r11
            android.net.ConnectivityManager r10 = r10.f51472j
            if (r10 == 0) goto L1d4
            r11 = 4000(0xfa0, float:5.605E-42)
            r10.requestNetwork(r0, r2, r1, r11)
            return
        L19e:
            java.lang.Object r0 = r4.getSystemService(r5)
            kotlin.jvm.internal.l.e(r0, r7)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkInfo r0 = r0.getNetworkInfo(r3)
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L1b3
            r0.isConnectedOrConnecting()
        L1b3:
            if (r0 == 0) goto L1c9
            boolean r0 = r0.isConnectedOrConnecting()
            if (r0 == 0) goto L1c9
            int r11 = r11.getWaitTime()
            com.apple.android.music.utils.D r0 = new com.apple.android.music.utils.D
            r0.<init>(r10, r12, r2)
            long r10 = (long) r11
            r1.postDelayed(r0, r10)
            return
        L1c9:
            r10.f51477p = r9
            r10.c()
            return
        L1cf:
            r10.f51477p = r9
            r10.c()
        L1d4:
            return
        L1d5:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r11 = r10.f51467e
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r12 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.LAUNCHED
            if (r11 != r12) goto L1e1
            com.apple.android.music.utils.y$c r11 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r10.e(r11, r5)
            return
        L1e1:
            com.apple.android.music.utils.y$c r11 = com.apple.android.music.utils.C4184y.c.STATUS_DISABLED
            r10.e(r11, r5)
            return
        L1e7:
            java.lang.String r6 = r11.getFuseCarrierSubscribeUrl()
            com.apple.android.music.utils.y$c r2 = com.apple.android.music.utils.C4184y.c.STATUS_DISABLED
            java.lang.String r11 = "state"
            kotlin.jvm.internal.l.g(r2, r11)
            r2.toString()
            com.apple.android.music.commerce.WebViewModel$b$a r1 = r10.f51464b
            java.util.Objects.toString(r1)
            java.lang.String r3 = r10.f51470h
            boolean r4 = r10.f51473k
            r1.a(r2, r3, r4, r5, r6)
            return
        L202:
            com.apple.android.music.utils.y$c r11 = com.apple.android.music.utils.C4184y.c.STATUS_UNLINKED
            r10.d(r11)
            return
        L208:
            kotlin.jvm.internal.l.d(r11)
            java.lang.String r12 = r11.getErrorMessageKey()
            if (r12 == 0) goto L226
            java.lang.String r11 = r11.getErrorMessageKey()
            java.lang.String r12 = "MZCommerce.FuseSmsSendingFailed"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto L226
            r10.g()
            com.apple.android.music.utils.y$c r11 = com.apple.android.music.utils.C4184y.c.STATUS_NEEDS_MANUAL_VERIFICATION
            r10.d(r11)
            return
        L226:
            com.apple.android.music.utils.y$c r11 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r10.d(r11)
            return
    }

    public final void b() {
            r2 = this;
            android.content.Context r0 = r2.f51466d
            kotlin.jvm.internal.l.d(r0)
            java.lang.String r1 = "phone"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            kotlin.jvm.internal.l.e(r0, r1)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.lang.String r0 = r0.getSimOperator()
            if (r0 == 0) goto L23
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            goto L23
        L1f:
            r2.f()
            return
        L23:
            com.apple.android.music.utils.y$c r0 = com.apple.android.music.utils.C4184y.c.STATUS_CANCEL
            r2.d(r0)
            return
    }

    @android.annotation.SuppressLint({"CheckResult"})
    public final void c() {
            r3 = this;
            android.net.ConnectivityManager r0 = r3.f51472j     // Catch: java.lang.Exception -> Lf
            if (r0 == 0) goto Lf
            com.apple.android.music.utils.y$e r1 = r3.f51474m     // Catch: java.lang.Exception -> Lf
            r0.unregisterNetworkCallback(r1)     // Catch: java.lang.Exception -> Lf
            android.os.Handler r0 = r3.f51468f     // Catch: java.lang.Exception -> Lf
            r1 = 0
            r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.Exception -> Lf
        Lf:
            java.lang.Thread r0 = new java.lang.Thread
            Sb.h5 r1 = new Sb.h5
            r2 = 3
            r1.<init>(r3, r2)
            r0.<init>(r1)
            r0.start()
            return
    }

    public final void d(com.apple.android.music.utils.C4184y.c r8) {
            r7 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r8, r0)
            r8.toString()
            com.apple.android.music.commerce.WebViewModel$b$a r1 = r7.f51464b
            java.util.Objects.toString(r1)
            java.lang.String r3 = r7.f51470h
            boolean r4 = r7.f51473k
            r6 = 0
            java.lang.String r5 = ""
            r2 = r8
            r1.a(r2, r3, r4, r5, r6)
            return
    }

    public final void e(com.apple.android.music.utils.C4184y.c r8, java.lang.String r9) {
            r7 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r8, r0)
            r8.toString()
            com.apple.android.music.commerce.WebViewModel$b$a r1 = r7.f51464b
            java.util.Objects.toString(r1)
            java.lang.String r3 = r7.f51470h
            boolean r4 = r7.f51473k
            r6 = 0
            r2 = r8
            r5 = r9
            r1.a(r2, r3, r4, r5, r6)
            return
    }

    @android.annotation.SuppressLint({"CheckResult"})
    public final void f() {
            r5 = this;
            com.apple.android.music.commerce.WebViewModel$b$b r0 = r5.f51465c
            if (r0 == 0) goto Lb
            java.lang.String r1 = "javascript:Android.carrierHeaderEnrichmentStart();"
            com.apple.android.music.commerce.WebViewModel r0 = r0.f39910a
            r0.postJs(r1)
        Lb:
            android.content.Context r0 = r5.f51466d
            java.lang.String r1 = com.apple.android.music.utils.C4184y.d.a(r0)
            r2 = 0
            r3 = 3
            if (r1 == 0) goto L27
            java.lang.String r0 = com.apple.android.music.utils.C4184y.d.a(r0)
            kotlin.jvm.internal.l.d(r0)
            r1 = 0
            java.lang.String r0 = r0.substring(r1, r3)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            goto L28
        L27:
            r0 = r2
        L28:
            android.content.Context r1 = r5.f51466d
            java.lang.String r4 = com.apple.android.music.utils.C4184y.d.a(r1)
            if (r4 == 0) goto L40
            java.lang.String r1 = com.apple.android.music.utils.C4184y.d.a(r1)
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r2 = r1.substring(r3)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r1)
        L40:
            if (r0 == 0) goto Ldf
            if (r2 != 0) goto L46
            goto Ldf
        L46:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = r5.f51467e
            if (r1 != 0) goto L50
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = p202ja.a1.c()
            r5.f51467e = r1
        L50:
            P8.a r1 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r1 = r1.a()
            java.lang.String r1 = r1.a()
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld9
            r3.<init>()     // Catch: org.json.JSONException -> Ld9
            java.lang.String r4 = "MCC"
            r3.put(r4, r0)     // Catch: org.json.JSONException -> Ld9
            java.lang.String r0 = "MNC"
            r3.put(r0, r2)     // Catch: org.json.JSONException -> Ld9
            java.lang.String r0 = "guid"
            r3.put(r0, r1)     // Catch: org.json.JSONException -> Ld9
            boolean r0 = r5.f51469g     // Catch: org.json.JSONException -> Ld9
            if (r0 == 0) goto L7b
            java.lang.String r0 = "deepLink"
            java.lang.String r1 = "true"
            r3.put(r0, r1)     // Catch: org.json.JSONException -> Ld9
        L7b:
            java.lang.String r0 = p202ja.C5107c.f60727W     // Catch: org.json.JSONException -> Ld9
            if (r0 == 0) goto L80
            goto L9c
        L80:
            ja.c r0 = p202ja.C5107c.f60731a     // Catch: org.json.JSONException -> Ld9
            monitor-enter(r0)     // Catch: org.json.JSONException -> Ld9
            java.lang.String r1 = p202ja.C5107c.f60727W     // Catch: java.lang.Throwable -> Ld6
            if (r1 == 0) goto L8a
            monitor-exit(r0)     // Catch: org.json.JSONException -> Ld9
        L88:
            r0 = r1
            goto L9c
        L8a:
            ja.E0 r1 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> Ld6
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60753p     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r4 = ""
            java.lang.Object r1 = r1.d(r2, r4)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Ld6
            p202ja.C5107c.f60727W = r1     // Catch: java.lang.Throwable -> Ld6
            monitor-exit(r0)     // Catch: org.json.JSONException -> Ld9
            goto L88
        L9c:
            int r0 = r0.length()     // Catch: org.json.JSONException -> Ld9
            if (r0 <= 0) goto La9
            java.lang.String r0 = "highConfidence"
            java.lang.String r1 = "true"
            r3.put(r0, r1)     // Catch: org.json.JSONException -> Ld9
        La9:
            java.lang.String r0 = r3.toString()     // Catch: org.json.JSONException -> Ld9
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: org.json.JSONException -> Ld9
            H7.d r1 = new H7.d     // Catch: org.json.JSONException -> Ld9
            r1.<init>(r0)     // Catch: org.json.JSONException -> Ld9
            Mh.a r0 = new Mh.a     // Catch: org.json.JSONException -> Ld9
            r0.<init>(r1)     // Catch: org.json.JSONException -> Ld9
            com.apple.android.music.utils.y$i r1 = new com.apple.android.music.utils.y$i     // Catch: org.json.JSONException -> Ld9
            r1.<init>(r5)     // Catch: org.json.JSONException -> Ld9
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0     // Catch: org.json.JSONException -> Ld9
            r2.<init>()     // Catch: org.json.JSONException -> Ld9
            G8.t r3 = new G8.t     // Catch: org.json.JSONException -> Ld9
            r4 = 6
            r3.<init>(r5, r4)     // Catch: org.json.JSONException -> Ld9
            r2.f40435a = r3     // Catch: org.json.JSONException -> Ld9
            com.apple.android.music.common.D0$a r2 = r2.a()     // Catch: org.json.JSONException -> Ld9
            r0.j(r1, r2)     // Catch: org.json.JSONException -> Ld9
            return
        Ld6:
            r1 = move-exception
            monitor-exit(r0)     // Catch: org.json.JSONException -> Ld9
            throw r1     // Catch: org.json.JSONException -> Ld9
        Ld9:
            com.apple.android.music.utils.y$c r0 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r5.d(r0)
            return
        Ldf:
            com.apple.android.music.utils.y$c r0 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r5.d(r0)
            return
    }

    public final void g() {
            r5 = this;
            r0 = 0
            android.content.Context r1 = r5.f51466d
            if (r1 != 0) goto Ld
            com.apple.android.music.commerce.WebViewModel$b$b r5 = r5.f51465c
            if (r5 == 0) goto Lc
            r5.b(r0)
        Lc:
            return
        Ld:
            android.content.IntentFilter r2 = new android.content.IntentFilter
            java.lang.String r3 = "android.net.conn.CONNECTIVITY_CHANGE"
            r2.<init>(r3)
            java.lang.String r3 = "com.google.android.gms.auth.api.phone.SMS_RETRIEVED"
            r2.addAction(r3)
            com.apple.android.music.utils.y$b r3 = r5.l
            if (r3 != 0) goto L27
            com.apple.android.music.utils.y$b r3 = new com.apple.android.music.utils.y$b
            com.apple.android.music.commerce.WebViewModel$b$b r4 = r5.f51465c
            r3.<init>(r4)
            r5.l = r3
            goto L2c
        L27:
            r1.unregisterReceiver(r3)     // Catch: java.lang.IllegalArgumentException -> L2c
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.IllegalArgumentException -> L2c
        L2c:
            com.apple.android.music.utils.y$b r3 = r5.l
            r4 = 4
            p235l2.a.c(r1, r3, r2, r0, r4)
            com.apple.android.music.commerce.WebViewModel$b$b r0 = r5.f51465c
            if (r0 == 0) goto L3d
            com.apple.android.music.commerce.WebViewModel r0 = r0.f39910a
            java.lang.String r1 = "javascript:Android.carrierSMSListenerStarted();"
            r0.postJs(r1)
        L3d:
            java.lang.Thread r0 = new java.lang.Thread
            com.apple.android.music.utils.y$f r1 = new com.apple.android.music.utils.y$f
            r1.<init>(r5)
            r0.<init>(r1)
            r0.start()
            return
    }
}
