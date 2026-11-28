package Fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Id.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ck.q0 f4381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.net.ConnectivityManager f4382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f4383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.net.URL f4384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qd.a f4385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Qd.a f4386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4387g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.net.URL f4388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Gd.d f4389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f4390c;

        public a(java.net.URL r1, Gd.d r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f4388a = r1
                r0.f4389b = r2
                r0.f4390c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.net.URL f4392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4393c;

        public b(int r1, java.net.URL r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f4391a = r1
                r0.f4392b = r2
                r0.f4393c = r3
                return
        }
    }

    public c(android.content.Context r3, Qd.a r4, Qd.a r5) {
            r2 = this;
            r2.<init>()
            Kg.d r0 = new Kg.d
            r0.<init>()
            Gd.b r1 = Gd.b.f5299a
            r1.configure(r0)
            r1 = 1
            r0.f11017d = r1
            Ck.q0 r1 = new Ck.q0
            r1.<init>(r0)
            r2.f4381a = r1
            r2.f4383c = r3
            java.lang.String r0 = "connectivity"
            java.lang.Object r3 = r3.getSystemService(r0)
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3
            r2.f4382b = r3
            java.lang.String r3 = Fd.a.f4373c
            java.net.URL r3 = c(r3)
            r2.f4384d = r3
            r2.f4385e = r5
            r2.f4386f = r4
            r3 = 130000(0x1fbd0, float:1.82169E-40)
            r2.f4387g = r3
            return
    }

    public static java.net.URL c(java.lang.String r3) {
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> L6
            r0.<init>(r3)     // Catch: java.net.MalformedURLException -> L6
            return r0
        L6:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Invalid url: "
            java.lang.String r3 = A.b.e(r2, r3)
            r1.<init>(r3, r0)
            throw r1
    }

    @Override // Id.m
    public final Hd.j a(Hd.j r7) {
            r6 = this;
            android.net.ConnectivityManager r0 = r6.f4382b
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            Hd.j$a r7 = r7.m()
            int r1 = android.os.Build.VERSION.SDK_INT
            java.util.HashMap r2 = r7.f6263f
            java.lang.String r3 = "Property \"autoMetadata\" has not been set"
            if (r2 == 0) goto L123
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "sdk-version"
            r2.put(r4, r1)
            java.lang.String r1 = "model"
            java.lang.String r2 = android.os.Build.MODEL
            r7.a(r1, r2)
            java.lang.String r1 = "hardware"
            java.lang.String r2 = android.os.Build.HARDWARE
            r7.a(r1, r2)
            java.lang.String r1 = "device"
            java.lang.String r2 = android.os.Build.DEVICE
            r7.a(r1, r2)
            java.lang.String r1 = "product"
            java.lang.String r2 = android.os.Build.PRODUCT
            r7.a(r1, r2)
            java.lang.String r1 = "os-uild"
            java.lang.String r2 = android.os.Build.ID
            r7.a(r1, r2)
            java.lang.String r1 = "manufacturer"
            java.lang.String r2 = android.os.Build.MANUFACTURER
            r7.a(r1, r2)
            java.lang.String r1 = "fingerprint"
            java.lang.String r2 = android.os.Build.FINGERPRINT
            r7.a(r1, r2)
            java.util.Calendar.getInstance()
            java.util.TimeZone r1 = java.util.TimeZone.getDefault()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            long r4 = r2.getTimeInMillis()
            int r1 = r1.getOffset(r4)
            int r1 = r1 / 1000
            long r1 = (long) r1
            java.util.HashMap r4 = r7.f6263f
            if (r4 == 0) goto L11d
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "tz-offset"
            r4.put(r2, r1)
            if (r0 != 0) goto L78
            Gd.w$b r1 = Gd.w.b.NONE
            int r1 = r1.e()
            goto L7c
        L78:
            int r1 = r0.getType()
        L7c:
            java.util.HashMap r2 = r7.f6263f
            if (r2 == 0) goto L117
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "net-type"
            r2.put(r4, r1)
            r1 = 0
            r2 = -1
            if (r0 != 0) goto L94
            Gd.w$a r0 = Gd.w.a.UNKNOWN_MOBILE_SUBTYPE
            int r0 = r0.e()
            goto La9
        L94:
            int r0 = r0.getSubtype()
            if (r0 != r2) goto La1
            Gd.w$a r0 = Gd.w.a.COMBINED
            int r0 = r0.e()
            goto La9
        La1:
            Gd.w$a r4 = Gd.w.a.a(r0)
            if (r4 == 0) goto La8
            goto La9
        La8:
            r0 = r1
        La9:
            java.util.HashMap r4 = r7.f6263f
            if (r4 == 0) goto L111
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "mobile-subtype"
            r4.put(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getCountry()
            java.lang.String r3 = "country"
            r7.a(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getLanguage()
            java.lang.String r3 = "locale"
            r7.a(r3, r0)
            android.content.Context r6 = r6.f4383c
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r6.getSystemService(r0)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.lang.String r0 = r0.getSimOperator()
            if (r0 == 0) goto Le1
            goto Le3
        Le1:
            java.lang.String r0 = ""
        Le3:
            java.lang.String r3 = "mcc_mnc"
            r7.a(r3, r0)
            android.content.pm.PackageManager r0 = r6.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lf7
            java.lang.String r6 = r6.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lf7
            android.content.pm.PackageInfo r6 = r0.getPackageInfo(r6, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lf7
            int r2 = r6.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lf7
            goto L103
        Lf7:
            java.lang.String r6 = "TRuntime."
            java.lang.String r0 = "CctTransportBackend"
            java.lang.String r6 = r6.concat(r0)
            r0 = 6
            android.util.Log.isLoggable(r6, r0)
        L103:
            java.lang.String r6 = java.lang.Integer.toString(r2)
            java.lang.String r0 = "application_build"
            r7.a(r0, r6)
            Hd.j r6 = r7.b()
            return r6
        L111:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L117:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L11d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L123:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
    }

    @Override // Id.m
    public final Id.b b(Id.a r37) {
            r36 = this;
            r0 = r36
            r1 = r37
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.ArrayList r3 = r1.f7595a
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r3.next()
            Hd.p r4 = (Hd.p) r4
            java.lang.String r5 = r4.k()
            boolean r6 = r2.containsKey(r5)
            if (r6 != 0) goto L31
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r4)
            r2.put(r5, r6)
            goto Lf
        L31:
            java.lang.Object r5 = r2.get(r5)
            java.util.List r5 = (java.util.List) r5
            r5.add(r4)
            goto Lf
        L3b:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L48:
            boolean r4 = r2.hasNext()
            java.lang.String r6 = "TRuntime."
            java.lang.String r7 = "CctTransportBackend"
            if (r4 == 0) goto L277
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r9 = r4.getValue()
            java.util.List r9 = (java.util.List) r9
            r10 = 0
            java.lang.Object r9 = r9.get(r10)
            Hd.p r9 = (Hd.p) r9
            Gd.x r19 = Gd.x.DEFAULT
            Qd.a r10 = r0.f4386f
            long r11 = r10.b()
            Qd.a r10 = r0.f4385e
            long r13 = r10.b()
            Gd.o$a r10 = Gd.o.a.ANDROID_FIREBASE
            java.lang.String r15 = "sdk-version"
            int r15 = r9.h(r15)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r15)
            java.lang.String r15 = "model"
            java.lang.String r22 = r9.a(r15)
            java.lang.String r15 = "hardware"
            java.lang.String r23 = r9.a(r15)
            java.lang.String r15 = "device"
            java.lang.String r24 = r9.a(r15)
            java.lang.String r15 = "product"
            java.lang.String r25 = r9.a(r15)
            java.lang.String r15 = "os-uild"
            java.lang.String r26 = r9.a(r15)
            java.lang.String r15 = "manufacturer"
            java.lang.String r27 = r9.a(r15)
            java.lang.String r15 = "fingerprint"
            java.lang.String r28 = r9.a(r15)
            java.lang.String r15 = "country"
            java.lang.String r30 = r9.a(r15)
            java.lang.String r15 = "locale"
            java.lang.String r29 = r9.a(r15)
            java.lang.String r15 = "mcc_mnc"
            java.lang.String r31 = r9.a(r15)
            java.lang.String r15 = "application_build"
            java.lang.String r32 = r9.a(r15)
            Gd.c r20 = new Gd.c
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r9 = r20
            Gd.e r15 = new Gd.e
            r15.<init>(r10, r9)
            java.lang.Object r9 = r4.getKey()     // Catch: java.lang.NumberFormatException -> Le0
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.NumberFormatException -> Le0
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> Le0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.NumberFormatException -> Le0
            r16 = r9
            r17 = 0
            goto Lea
        Le0:
            java.lang.Object r9 = r4.getKey()
            java.lang.String r9 = (java.lang.String) r9
            r17 = r9
            r16 = 0
        Lea:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.util.Iterator r4 = r4.iterator()
        Lf9:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L267
            java.lang.Object r10 = r4.next()
            Hd.p r10 = (Hd.p) r10
            Hd.o r8 = r10.d()
            Ed.c r5 = r8.f6286a
            r21 = r2
            Ed.c r2 = new Ed.c
            r22 = r4
            java.lang.String r4 = "proto"
            r2.<init>(r4)
            boolean r2 = r5.equals(r2)
            byte[] r4 = r8.f6287b
            if (r2 == 0) goto L126
            Gd.j$a r2 = new Gd.j$a
            r2.<init>()
            r2.f5381e = r4
            goto L146
        L126:
            Ed.c r2 = new Ed.c
            java.lang.String r8 = "json"
            r2.<init>(r8)
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L251
            java.lang.String r2 = new java.lang.String
            java.lang.String r5 = "UTF-8"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r5)
            r2.<init>(r4, r5)
            Gd.j$a r4 = new Gd.j$a
            r4.<init>()
            r4.f5382f = r2
            r2 = r4
        L146:
            long r4 = r10.e()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r2.f5377a = r4
            long r4 = r10.l()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r2.f5380d = r4
            java.util.Map r4 = r10.b()
            java.lang.String r5 = "tz-offset"
            java.lang.Object r4 = r4.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L16b
            r4 = 0
            goto L173
        L16b:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r4 = r4.longValue()
        L173:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r2.f5383g = r4
            java.lang.String r4 = "net-type"
            int r4 = r10.h(r4)
            Gd.w$b r4 = Gd.w.b.a(r4)
            java.lang.String r5 = "mobile-subtype"
            int r5 = r10.h(r5)
            Gd.w$a r5 = Gd.w.a.a(r5)
            Gd.m r8 = new Gd.m
            r8.<init>(r4, r5)
            r2.f5384h = r8
            java.lang.Integer r4 = r10.c()
            if (r4 == 0) goto L1a0
            java.lang.Integer r4 = r10.c()
            r2.f5378b = r4
        L1a0:
            java.lang.Integer r4 = r10.i()
            if (r4 == 0) goto L1bd
            java.lang.Integer r4 = r10.i()
            Gd.h r5 = new Gd.h
            r5.<init>(r4)
            Gd.i r4 = new Gd.i
            r4.<init>(r5)
            Gd.p$a r5 = Gd.p.a.EVENT_OVERRIDE
            Gd.f r8 = new Gd.f
            r8.<init>(r4, r5)
            r2.f5379c = r8
        L1bd:
            byte[] r4 = r10.f()
            if (r4 != 0) goto L1c9
            byte[] r4 = r10.g()
            if (r4 == 0) goto L1e8
        L1c9:
            byte[] r4 = r10.f()
            if (r4 == 0) goto L1d4
            byte[] r4 = r10.f()
            goto L1d5
        L1d4:
            r4 = 0
        L1d5:
            byte[] r5 = r10.g()
            if (r5 == 0) goto L1e0
            byte[] r5 = r10.g()
            goto L1e1
        L1e0:
            r5 = 0
        L1e1:
            Gd.g r8 = new Gd.g
            r8.<init>(r4, r5)
            r2.f5385i = r8
        L1e8:
            java.lang.Long r4 = r2.f5377a
            if (r4 != 0) goto L1ef
            java.lang.String r4 = " eventTimeMs"
            goto L1f1
        L1ef:
            java.lang.String r4 = ""
        L1f1:
            java.lang.Long r5 = r2.f5380d
            if (r5 != 0) goto L1fb
            java.lang.String r5 = " eventUptimeMs"
            java.lang.String r4 = r4.concat(r5)
        L1fb:
            java.lang.Long r5 = r2.f5383g
            if (r5 != 0) goto L205
            java.lang.String r5 = " timezoneOffsetSeconds"
            java.lang.String r4 = A.c.d(r4, r5)
        L205:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L245
            Gd.j r23 = new Gd.j
            java.lang.Long r4 = r2.f5377a
            long r24 = r4.longValue()
            java.lang.Integer r4 = r2.f5378b
            Gd.f r5 = r2.f5379c
            java.lang.Long r8 = r2.f5380d
            long r28 = r8.longValue()
            byte[] r8 = r2.f5381e
            java.lang.String r10 = r2.f5382f
            r26 = r4
            java.lang.Long r4 = r2.f5383g
            long r32 = r4.longValue()
            Gd.m r4 = r2.f5384h
            Gd.g r2 = r2.f5385i
            r35 = r2
            r34 = r4
            r27 = r5
            r30 = r8
            r31 = r10
            r23.<init>(r24, r26, r27, r28, r30, r31, r32, r34, r35)
            r2 = r23
            r9.add(r2)
        L23f:
            r2 = r21
            r4 = r22
            goto Lf9
        L245:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties:"
            java.lang.String r1 = r1.concat(r4)
            r0.<init>(r1)
            throw r0
        L251:
            java.lang.String r2 = r6.concat(r7)
            r4 = 5
            boolean r2 = android.util.Log.isLoggable(r2, r4)
            if (r2 == 0) goto L23f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r8 = "Received event of unsupported encoding "
            r2.<init>(r8)
            r2.append(r5)
            goto L23f
        L267:
            r21 = r2
            Gd.k r10 = new Gd.k
            r18 = r9
            r10.<init>(r11, r13, r15, r16, r17, r18, r19)
            r3.add(r10)
            r2 = r21
            goto L48
        L277:
            r4 = 5
            Gd.d r2 = new Gd.d
            r2.<init>(r3)
            r8 = -1
            byte[] r1 = r1.f7596b
            java.net.URL r3 = r0.f4384d
            if (r1 == 0) goto L2a0
            Fd.a r1 = Fd.a.a(r1)     // Catch: java.lang.IllegalArgumentException -> L298
            java.lang.String r5 = r1.f4378b     // Catch: java.lang.IllegalArgumentException -> L298
            if (r5 == 0) goto L28e
            goto L28f
        L28e:
            r5 = 0
        L28f:
            java.lang.String r1 = r1.f4377a     // Catch: java.lang.IllegalArgumentException -> L298
            if (r1 == 0) goto L2a1
            java.net.URL r3 = c(r1)     // Catch: java.lang.IllegalArgumentException -> L298
            goto L2a1
        L298:
            Id.b r0 = new Id.b
            Id.g$a r1 = Id.g.a.FATAL_ERROR
            r0.<init>(r1, r8)
            return r0
        L2a0:
            r5 = 0
        L2a1:
            Fd.c$a r1 = new Fd.c$a     // Catch: java.io.IOException -> L302
            r1.<init>(r3, r2, r5)     // Catch: java.io.IOException -> L302
            Fd.b r2 = new Fd.b     // Catch: java.io.IOException -> L302
            r3 = 0
            r2.<init>(r0, r3)     // Catch: java.io.IOException -> L302
            r5 = r4
        L2ad:
            Fd.c$b r0 = r2.b(r1)     // Catch: java.io.IOException -> L302
            java.net.URL r3 = r0.f4392b     // Catch: java.io.IOException -> L302
            if (r3 == 0) goto L2c5
            java.lang.String r4 = "Following redirect to: %s"
            Ld.a.a(r7, r4, r3)     // Catch: java.io.IOException -> L302
            Fd.c$a r4 = new Fd.c$a     // Catch: java.io.IOException -> L302
            Gd.d r10 = r1.f4389b     // Catch: java.io.IOException -> L302
            java.lang.String r1 = r1.f4390c     // Catch: java.io.IOException -> L302
            r4.<init>(r3, r10, r1)     // Catch: java.io.IOException -> L302
            r1 = r4
            goto L2c6
        L2c5:
            r1 = 0
        L2c6:
            if (r1 == 0) goto L2cd
            int r5 = r5 + (-1)
            r3 = 1
            if (r5 >= r3) goto L2ad
        L2cd:
            int r1 = r0.f4391a     // Catch: java.io.IOException -> L302
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L2dd
            long r0 = r0.f4393c     // Catch: java.io.IOException -> L302
            Id.b r2 = new Id.b     // Catch: java.io.IOException -> L302
            Id.g$a r3 = Id.g.a.OK     // Catch: java.io.IOException -> L302
            r2.<init>(r3, r0)     // Catch: java.io.IOException -> L302
            return r2
        L2dd:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r1 >= r0) goto L2fa
            r0 = 404(0x194, float:5.66E-43)
            if (r1 != r0) goto L2e6
            goto L2fa
        L2e6:
            r0 = 400(0x190, float:5.6E-43)
            if (r1 != r0) goto L2f2
            Id.b r0 = new Id.b     // Catch: java.io.IOException -> L302
            Id.g$a r1 = Id.g.a.INVALID_PAYLOAD     // Catch: java.io.IOException -> L302
            r0.<init>(r1, r8)     // Catch: java.io.IOException -> L302
            return r0
        L2f2:
            Id.b r0 = new Id.b     // Catch: java.io.IOException -> L302
            Id.g$a r1 = Id.g.a.FATAL_ERROR     // Catch: java.io.IOException -> L302
            r0.<init>(r1, r8)     // Catch: java.io.IOException -> L302
            return r0
        L2fa:
            Id.b r0 = new Id.b     // Catch: java.io.IOException -> L302
            Id.g$a r1 = Id.g.a.TRANSIENT_ERROR     // Catch: java.io.IOException -> L302
            r0.<init>(r1, r8)     // Catch: java.io.IOException -> L302
            return r0
        L302:
            java.lang.String r0 = r6.concat(r7)
            r1 = 6
            android.util.Log.isLoggable(r0, r1)
            Id.b r0 = new Id.b
            Id.g$a r1 = Id.g.a.TRANSIENT_ERROR
            r0.<init>(r1, r8)
            return r0
    }
}
