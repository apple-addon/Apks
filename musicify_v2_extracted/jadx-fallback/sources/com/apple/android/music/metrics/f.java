package com.apple.android.music.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends N8.j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static com.apple.android.music.metrics.f f45423s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f45424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.lang.String f45425r;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.c<java.util.Map<java.lang.String, java.lang.Object>, java.util.Map<java.lang.String, java.lang.Object>, java.util.Map<java.lang.String, java.lang.Object>> {
        @Override // Dh.c
        public final java.util.Map<java.lang.String, java.lang.Object> apply(java.util.Map<java.lang.String, java.lang.Object> r1, java.util.Map<java.lang.String, java.lang.Object> r2) throws java.lang.Throwable {
                r0 = this;
                java.util.Map r1 = (java.util.Map) r1
                java.util.Map r2 = (java.util.Map) r2
                r1.putAll(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.g<java.util.Map<java.lang.String, java.lang.Object>, p522zh.m<java.util.Map<java.lang.String, java.lang.Object>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.metrics.f f45426a;

        public b(com.apple.android.music.metrics.f r1) {
                r0 = this;
                r0.<init>()
                r0.f45426a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final p522zh.m<java.util.Map<java.lang.String, java.lang.Object>> mo3apply(java.util.Map<java.lang.String, java.lang.Object> r4) throws java.lang.Throwable {
                r3 = this;
                java.util.Map r4 = (java.util.Map) r4
                java.lang.String r0 = "dsId"
                boolean r1 = r4.containsKey(r0)
                if (r1 == 0) goto Ld
                r4.remove(r0)
            Ld:
                com.apple.android.music.metrics.f r3 = r3.f45426a
                r3.getClass()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                N8.m r3 = r3.f13279c
                java.util.Map r3 = r3.f13298d
                java.lang.String r1 = "samplingPercentageUsers"
                java.lang.Object r1 = r3.get(r1)
                java.lang.String r2 = "xpSamplingPercentageUsers"
                r0.put(r2, r1)
                java.lang.String r1 = "sessionDuration"
                java.lang.Object r3 = r3.get(r1)
                java.lang.String r1 = "xpSessionDuration"
                r0.put(r1, r3)
                lb.a r3 = Oc.c.h()
                Ck.b0 r3 = r3.a()
                java.lang.Object r3 = r3.f2301a
                android.content.Context r3 = (android.content.Context) r3
                android.content.SharedPreferences r3 = O8.a.C0148a.a(r3)
                java.lang.String r1 = "key_force_performance_metrics"
                r2 = 0
                boolean r3 = r3.getBoolean(r1, r2)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.lang.String r1 = "xpSamplingForced"
                r0.put(r1, r3)
                r4.putAll(r0)
                Mh.k r3 = p522zh.m.g(r4)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.music.metrics.f.c> {
        private static final /* synthetic */ com.apple.android.music.metrics.f.c[] $VALUES = null;
        public static final com.apple.android.music.metrics.f.c CHARGING = null;
        public static final com.apple.android.music.metrics.f.c DISCHARGING = null;
        public static final com.apple.android.music.metrics.f.c FULL = null;
        public static final com.apple.android.music.metrics.f.c NOT_CHARGING = null;
        public static final com.apple.android.music.metrics.f.c UNKNOWN = null;
        private java.lang.String name;

        static {
                com.apple.android.music.metrics.f$c r0 = new com.apple.android.music.metrics.f$c
                java.lang.String r1 = "Charging"
                java.lang.String r2 = "CHARGING"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.metrics.f.c.CHARGING = r0
                com.apple.android.music.metrics.f$c r1 = new com.apple.android.music.metrics.f$c
                java.lang.String r2 = "Discharging"
                java.lang.String r3 = "DISCHARGING"
                r4 = 1
                r1.<init>(r3, r4, r2)
                com.apple.android.music.metrics.f.c.DISCHARGING = r1
                com.apple.android.music.metrics.f$c r2 = new com.apple.android.music.metrics.f$c
                java.lang.String r3 = "Full"
                java.lang.String r4 = "FULL"
                r5 = 2
                r2.<init>(r4, r5, r3)
                com.apple.android.music.metrics.f.c.FULL = r2
                com.apple.android.music.metrics.f$c r3 = new com.apple.android.music.metrics.f$c
                java.lang.String r4 = "Not Charging"
                java.lang.String r5 = "NOT_CHARGING"
                r6 = 3
                r3.<init>(r5, r6, r4)
                com.apple.android.music.metrics.f.c.NOT_CHARGING = r3
                com.apple.android.music.metrics.f$c r4 = new com.apple.android.music.metrics.f$c
                java.lang.String r5 = "Unknown"
                java.lang.String r6 = "UNKNOWN"
                r7 = 4
                r4.<init>(r6, r7, r5)
                com.apple.android.music.metrics.f.c.UNKNOWN = r4
                com.apple.android.music.metrics.f$c[] r0 = new com.apple.android.music.metrics.f.c[]{r0, r1, r2, r3, r4}
                com.apple.android.music.metrics.f.c.$VALUES = r0
                return
        }

        public c(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.name = r3
                return
        }

        public static com.apple.android.music.metrics.f.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.metrics.f$c> r0 = com.apple.android.music.metrics.f.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.metrics.f$c r1 = (com.apple.android.music.metrics.f.c) r1
                return r1
        }

        public static com.apple.android.music.metrics.f.c[] values() {
                com.apple.android.music.metrics.f$c[] r0 = com.apple.android.music.metrics.f.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.metrics.f$c[] r0 = (com.apple.android.music.metrics.f.c[]) r0
                return r0
        }

        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.apple.android.music.metrics.f.d> {
        private static final /* synthetic */ com.apple.android.music.metrics.f.d[] $VALUES = null;
        public static final com.apple.android.music.metrics.f.d IWLAN = null;
        public static final com.apple.android.music.metrics.f.d LTE = null;
        public static final com.apple.android.music.metrics.f.d NR = null;
        public static final com.apple.android.music.metrics.f.d RAT_2G = null;
        public static final com.apple.android.music.metrics.f.d RAT_3G = null;
        public static final com.apple.android.music.metrics.f.d UNKNOWN = null;
        java.lang.String value;

        static {
                com.apple.android.music.metrics.f$d r0 = new com.apple.android.music.metrics.f$d
                java.lang.String r1 = "2G"
                java.lang.String r2 = "RAT_2G"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.metrics.f.d.RAT_2G = r0
                com.apple.android.music.metrics.f$d r1 = new com.apple.android.music.metrics.f$d
                java.lang.String r2 = "3G"
                java.lang.String r3 = "RAT_3G"
                r4 = 1
                r1.<init>(r3, r4, r2)
                com.apple.android.music.metrics.f.d.RAT_3G = r1
                com.apple.android.music.metrics.f$d r2 = new com.apple.android.music.metrics.f$d
                java.lang.String r3 = "LTE"
                r4 = 2
                r2.<init>(r3, r4, r3)
                com.apple.android.music.metrics.f.d.LTE = r2
                com.apple.android.music.metrics.f$d r3 = new com.apple.android.music.metrics.f$d
                java.lang.String r4 = "IWLAN"
                r5 = 3
                r3.<init>(r4, r5, r4)
                com.apple.android.music.metrics.f.d.IWLAN = r3
                com.apple.android.music.metrics.f$d r4 = new com.apple.android.music.metrics.f$d
                java.lang.String r5 = "5G"
                java.lang.String r6 = "NR"
                r7 = 4
                r4.<init>(r6, r7, r5)
                com.apple.android.music.metrics.f.d.NR = r4
                com.apple.android.music.metrics.f$d r5 = new com.apple.android.music.metrics.f$d
                java.lang.String r6 = "UNKNOWN"
                r7 = 5
                r5.<init>(r6, r7, r6)
                com.apple.android.music.metrics.f.d.UNKNOWN = r5
                com.apple.android.music.metrics.f$d[] r0 = new com.apple.android.music.metrics.f.d[]{r0, r1, r2, r3, r4, r5}
                com.apple.android.music.metrics.f.d.$VALUES = r0
                return
        }

        public d(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.metrics.f.d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.metrics.f$d> r0 = com.apple.android.music.metrics.f.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.metrics.f$d r1 = (com.apple.android.music.metrics.f.d) r1
                return r1
        }

        public static com.apple.android.music.metrics.f.d[] values() {
                com.apple.android.music.metrics.f$d[] r0 = com.apple.android.music.metrics.f.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.metrics.f$d[] r0 = (com.apple.android.music.metrics.f.d[]) r0
                return r0
        }

        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<com.apple.android.music.metrics.f.e> {
        private static final /* synthetic */ com.apple.android.music.metrics.f.e[] $VALUES = null;
        public static final com.apple.android.music.metrics.f.e GOOD = null;
        public static final com.apple.android.music.metrics.f.e GREAT = null;
        public static final com.apple.android.music.metrics.f.e MODERATE = null;
        public static final com.apple.android.music.metrics.f.e NONE = null;
        public static final com.apple.android.music.metrics.f.e POOR = null;
        private static final java.util.Map<java.lang.String, com.apple.android.music.metrics.f.e> map = null;
        private java.lang.String value;

        static {
                com.apple.android.music.metrics.f$e r0 = new com.apple.android.music.metrics.f$e
                java.lang.String r1 = "NONE"
                r2 = 0
                java.lang.String r3 = "0"
                r0.<init>(r1, r2, r3)
                com.apple.android.music.metrics.f.e.NONE = r0
                com.apple.android.music.metrics.f$e r1 = new com.apple.android.music.metrics.f$e
                java.lang.String r3 = "1"
                java.lang.String r4 = "POOR"
                r5 = 1
                r1.<init>(r4, r5, r3)
                com.apple.android.music.metrics.f.e.POOR = r1
                com.apple.android.music.metrics.f$e r3 = new com.apple.android.music.metrics.f$e
                java.lang.String r4 = "2"
                java.lang.String r5 = "MODERATE"
                r6 = 2
                r3.<init>(r5, r6, r4)
                com.apple.android.music.metrics.f.e.MODERATE = r3
                com.apple.android.music.metrics.f$e r4 = new com.apple.android.music.metrics.f$e
                java.lang.String r5 = "3"
                java.lang.String r6 = "GOOD"
                r7 = 3
                r4.<init>(r6, r7, r5)
                com.apple.android.music.metrics.f.e.GOOD = r4
                com.apple.android.music.metrics.f$e r5 = new com.apple.android.music.metrics.f$e
                java.lang.String r6 = "4"
                java.lang.String r7 = "GREAT"
                r8 = 4
                r5.<init>(r7, r8, r6)
                com.apple.android.music.metrics.f.e.GREAT = r5
                com.apple.android.music.metrics.f$e[] r0 = new com.apple.android.music.metrics.f.e[]{r0, r1, r3, r4, r5}
                com.apple.android.music.metrics.f.e.$VALUES = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                com.apple.android.music.metrics.f.e.map = r0
                com.apple.android.music.metrics.f$e[] r0 = values()
                int r1 = r0.length
            L4e:
                if (r2 >= r1) goto L5c
                r3 = r0[r2]
                java.util.Map<java.lang.String, com.apple.android.music.metrics.f$e> r4 = com.apple.android.music.metrics.f.e.map
                java.lang.String r5 = r3.value
                r4.put(r5, r3)
                int r2 = r2 + 1
                goto L4e
            L5c:
                return
        }

        public e(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.metrics.f.e a(java.lang.String r1) {
                java.util.Map<java.lang.String, com.apple.android.music.metrics.f$e> r0 = com.apple.android.music.metrics.f.e.map
                java.lang.Object r1 = r0.get(r1)
                com.apple.android.music.metrics.f$e r1 = (com.apple.android.music.metrics.f.e) r1
                return r1
        }

        public static com.apple.android.music.metrics.f.e valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.metrics.f$e> r0 = com.apple.android.music.metrics.f.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.metrics.f$e r1 = (com.apple.android.music.metrics.f.e) r1
                return r1
        }

        public static com.apple.android.music.metrics.f.e[] values() {
                com.apple.android.music.metrics.f$e[] r0 = com.apple.android.music.metrics.f.e.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.metrics.f$e[] r0 = (com.apple.android.music.metrics.f.e[]) r0
                return r0
        }
    }

    public f() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.f45424q = r0
            r0 = 0
            r2.f45425r = r0
            return
    }

    public static synchronized com.apple.android.music.metrics.f f() {
            java.lang.Class<com.apple.android.music.metrics.f> r0 = com.apple.android.music.metrics.f.class
            monitor-enter(r0)
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f45423s     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            com.apple.android.music.metrics.f r1 = new com.apple.android.music.metrics.f     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.metrics.f.f45423s = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f45423s     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public static java.util.HashMap g(android.telephony.SignalStrength r13) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "[{}:]"
            java.lang.String r3 = ""
            java.lang.String r13 = r13.replaceAll(r2, r3)
            java.lang.String r2 = "SignalStrength"
            java.lang.String r13 = r13.replaceFirst(r2, r3)
            java.lang.String r2 = " = "
            java.lang.String r4 = "="
            java.lang.String r13 = r13.replace(r2, r4)
            java.lang.String r2 = ","
            java.lang.String[] r13 = r13.split(r2)
            int r2 = r13.length
            r5 = 0
            r6 = r5
        L2d:
            if (r6 >= r2) goto L77
            r7 = r13[r6]
            java.lang.String r8 = "SignalBarInfo"
            boolean r9 = r7.contains(r8)
            if (r9 == 0) goto L43
            java.lang.String r9 = "signalBarInfo"
            java.lang.String r7 = r7.replace(r8, r3)
            r0.put(r9, r7)
            goto L74
        L43:
            boolean r8 = r7.contains(r4)
            if (r8 == 0) goto L74
            java.lang.String r8 = "Invalid"
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto L74
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r9 = " "
            java.lang.String[] r7 = r7.split(r9)
            r9 = r5
        L5d:
            int r10 = r7.length
            if (r9 >= r10) goto L71
            r10 = r7[r9]
            java.lang.String[] r10 = r10.split(r4)
            r11 = r10[r5]
            r12 = 1
            r10 = r10[r12]
            r8.put(r11, r10)
            int r9 = r9 + 1
            goto L5d
        L71:
            r1.add(r8)
        L74:
            int r6 = r6 + 1
            goto L2d
        L77:
            java.lang.String r13 = "signalStrength"
            r0.put(r13, r1)
            r0.toString()
            return r0
    }

    @Override // N8.j
    public final p522zh.m<java.util.Map<java.lang.String, java.lang.Object>> b(com.apple.android.music.figarometrics.events.Event.EventType r13) {
            r12 = this;
            r0 = 2
            r1 = 3
            r2 = 1
            r3 = 0
            zh.m r4 = super.b(r13)
            com.apple.android.music.metrics.f$b r5 = new com.apple.android.music.metrics.f$b
            r5.<init>(r12)
            Mh.i r4 = r4.f(r5)
            Oh.f r5 = Wh.a.f25062c
            Mh.m r4 = r4.i(r5)
            com.apple.android.music.figarometrics.events.Event$EventType r5 = com.apple.android.music.figarometrics.events.Event.EventType.loadUrl
            boolean r5 = r13.equals(r5)
            if (r5 == 0) goto L27
            java.util.Map r12 = java.util.Collections.EMPTY_MAP
            Mh.k r12 = p522zh.m.g(r12)
            goto L2a5
        L27:
            r13.toString()
            com.apple.android.music.AppleMusicApplication r13 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r13 = com.apple.android.music.AppleMusicApplication.a.a()
            android.telephony.TelephonyManager r5 = p262mb.a.c(r13)
            if (r5 == 0) goto L5a
            android.telephony.TelephonyManager r5 = p262mb.a.c(r13)
            java.lang.String r5 = r5.toString()
            r6 = r3
        L3f:
            int r7 = r5.length()
            int r7 = r7 / 1000
            if (r6 > r7) goto L5a
            int r7 = r6 * 1000
            int r6 = r6 + r2
            int r8 = r6 * 1000
            int r9 = r5.length()
            if (r8 <= r9) goto L56
            int r8 = r5.length()
        L56:
            r5.substring(r7, r8)
            goto L3f
        L5a:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r6 = "batterymanager"
            java.lang.Object r6 = r13.getSystemService(r6)
            android.os.BatteryManager r6 = (android.os.BatteryManager) r6
            r7 = 4
            int r6 = r6.getIntProperty(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r8 = "battery_level"
            r5.put(r8, r6)
            android.content.IntentFilter r6 = new android.content.IntentFilter
            java.lang.String r8 = "android.intent.action.BATTERY_CHANGED"
            r6.<init>(r8)
            r9 = 0
            android.content.Intent r6 = r13.registerReceiver(r9, r6)
            r10 = -1
            if (r6 != 0) goto L87
            com.apple.android.music.metrics.f$c r6 = com.apple.android.music.metrics.f.c.UNKNOWN
            goto La4
        L87:
            java.lang.String r11 = "status"
            int r6 = r6.getIntExtra(r11, r10)
            if (r6 == r0) goto La2
            if (r6 == r1) goto L9f
            if (r6 == r7) goto L9c
            r7 = 5
            if (r6 == r7) goto L99
            com.apple.android.music.metrics.f$c r6 = com.apple.android.music.metrics.f.c.UNKNOWN
            goto La4
        L99:
            com.apple.android.music.metrics.f$c r6 = com.apple.android.music.metrics.f.c.FULL
            goto La4
        L9c:
            com.apple.android.music.metrics.f$c r6 = com.apple.android.music.metrics.f.c.NOT_CHARGING
            goto La4
        L9f:
            com.apple.android.music.metrics.f$c r6 = com.apple.android.music.metrics.f.c.DISCHARGING
            goto La4
        La2:
            com.apple.android.music.metrics.f$c r6 = com.apple.android.music.metrics.f.c.CHARGING
        La4:
            java.lang.String r6 = r6.a()
            java.lang.String r7 = "battery_status"
            r5.put(r7, r6)
            android.content.IntentFilter r6 = new android.content.IntentFilter
            r6.<init>(r8)
            android.content.Intent r6 = r13.registerReceiver(r9, r6)
            if (r6 != 0) goto Lba
            r6 = r10
            goto Lc0
        Lba:
            java.lang.String r7 = "temperature"
            int r6 = r6.getIntExtra(r7, r10)
        Lc0:
            if (r6 <= r10) goto Lcb
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r7 = "battery_temperature"
            r5.put(r7, r6)
        Lcb:
            gc.d r6 = p144gc.d.d()
            r6.getClass()
            mb.a r6 = p262mb.a.f()
            mb.b r6 = (p262mb.b) r6
            boolean r6 = r6.a(r13)
            if (r6 == 0) goto L15e
            android.net.wifi.WifiInfo r12 = p144gc.d.b(r13)
            if (r12 == 0) goto Le9
            int r12 = r12.getFrequency()
            goto Lea
        Le9:
            r12 = r3
        Lea:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "wifi_frequency"
            r5.put(r0, r12)
            android.net.wifi.WifiInfo r12 = p144gc.d.b(r13)
            if (r12 == 0) goto Lfe
            int r12 = r12.getRssi()
            goto Lff
        Lfe:
            r12 = r3
        Lff:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "wifi_rssi"
            r5.put(r0, r12)
            android.net.wifi.WifiInfo r12 = p144gc.d.b(r13)
            if (r12 == 0) goto L113
            int r12 = r12.getLinkSpeed()
            goto L114
        L113:
            r12 = r10
        L114:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "wifi_link_speed"
            r5.put(r0, r12)
            android.net.wifi.WifiInfo r12 = p144gc.d.b(r13)
            if (r12 == 0) goto L128
            int r12 = r12.getRxLinkSpeedMbps()
            goto L129
        L128:
            r12 = r10
        L129:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "wifi_rx_link_speed"
            r5.put(r0, r12)
            android.net.wifi.WifiInfo r12 = p144gc.d.b(r13)
            if (r12 == 0) goto L13c
            int r10 = r12.getTxLinkSpeedMbps()
        L13c:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            java.lang.String r0 = "wifi_tx_link_speed"
            r5.put(r0, r12)
            android.net.wifi.WifiInfo r12 = p144gc.d.b(r13)
            if (r12 == 0) goto L14f
            int r3 = r12.getWifiStandard()
        L14f:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.String r13 = "wifi_standard"
            r5.put(r13, r12)
            Mh.k r12 = p522zh.m.g(r5)
            goto L2a5
        L15e:
            java.lang.String r6 = "phone"
            java.lang.Object r6 = r13.getSystemService(r6)
            android.telephony.TelephonyManager r6 = (android.telephony.TelephonyManager) r6
            java.lang.String r6 = r6.getSimOperator()
            if (r6 == 0) goto L2a1
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L2a1
            gc.d r6 = p144gc.d.d()
            r6.getClass()
            mb.a r6 = p262mb.a.f()
            mb.b r6 = (p262mb.b) r6
            boolean r6 = r6.e(r13)
            if (r6 == 0) goto L2a1
            java.lang.String r6 = p144gc.d.a(r13)
            if (r6 == 0) goto L194
            java.lang.String r6 = p144gc.d.a(r13)
            java.lang.String r6 = r6.substring(r3, r1)
            goto L195
        L194:
            r6 = r9
        L195:
            java.lang.String r7 = "mcc"
            r5.put(r7, r6)
            java.lang.String r6 = p144gc.d.a(r13)
            if (r6 == 0) goto L1a9
            java.lang.String r6 = p144gc.d.a(r13)
            java.lang.String r6 = r6.substring(r1)
            goto L1aa
        L1a9:
            r6 = r9
        L1aa:
            java.lang.String r7 = "mnc"
            r5.put(r7, r6)
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            if (r6 == 0) goto L1dd
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getSimOperator()
            if (r6 == 0) goto L1dd
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getSimOperator()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L1dd
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            r6.getSimOperator()
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getSimOperator()
            goto L1de
        L1dd:
            r6 = r9
        L1de:
            java.lang.String r7 = "sim_mcc_mnc"
            r5.put(r7, r6)
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            if (r6 == 0) goto L211
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getSimOperatorName()
            if (r6 == 0) goto L211
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getSimOperatorName()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L211
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            r6.getSimOperatorName()
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getSimOperatorName()
            goto L212
        L211:
            r6 = r9
        L212:
            java.lang.String r7 = "sim_operatorname"
            r5.put(r7, r6)
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            if (r6 == 0) goto L245
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getNetworkOperatorName()
            if (r6 == 0) goto L245
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getNetworkOperatorName()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L245
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            r6.getNetworkOperatorName()
            android.telephony.TelephonyManager r6 = p262mb.a.c(r13)
            java.lang.String r6 = r6.getNetworkOperatorName()
            goto L246
        L245:
            r6 = r9
        L246:
            java.lang.String r7 = "network_operatorname"
            r5.put(r7, r6)
            android.telephony.TelephonyManager r13 = p262mb.a.c(r13)
            boolean r13 = r13.isNetworkRoaming()
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            java.lang.String r6 = "is_roaming"
            r5.put(r6, r13)
            ec.b r13 = p102ec.b.INSTANCE
            boolean r6 = r13.p()
            if (r6 != 0) goto L267
            r13.s()
        L267:
            zh.i r6 = r13.q()
            zh.i r7 = r13.o()
            zh.i r13 = r13.r()
            com.apple.android.music.metrics.e r8 = new com.apple.android.music.metrics.e
            r8.<init>(r12, r5)
            java.lang.String r12 = "source3 is null"
            java.util.Objects.requireNonNull(r13, r12)
            Fh.a$b r12 = new Fh.a$b
            r12.<init>(r8)
            int r5 = p522zh.c.f87519a
            zh.j[] r1 = new p522zh.j[r1]
            r1[r3] = r6
            r1[r2] = r7
            r1[r0] = r13
            java.lang.String r13 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r5, r13)
            Kh.z r13 = new Kh.z
            r13.<init>(r1, r12, r5)
            java.lang.String r12 = "observable is null"
            java.util.Objects.requireNonNull(r13, r12)
            Kh.t r12 = new Kh.t
            r12.<init>(r13, r9)
            goto L2a5
        L2a1:
            Mh.k r12 = p522zh.m.g(r5)
        L2a5:
            com.apple.android.music.metrics.f$a r13 = new com.apple.android.music.metrics.f$a
            r13.<init>()
            zh.m r12 = p522zh.m.m(r4, r12, r13)
            return r12
    }

    @Override // N8.j
    public final boolean e(com.apple.android.music.figarometrics.events.Event r8) {
            r7 = this;
            boolean r0 = super.e(r8)
            r1 = 0
            if (r0 == 0) goto La0
            boolean r0 = p202ja.C5107c.g()
            if (r0 != 0) goto Lf
            goto La0
        Lf:
            com.apple.android.music.figarometrics.events.Event$EventType r8 = r8.getEventType()
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.pageRender
            boolean r8 = r8.equals(r0)
            N8.m r7 = r7.f13279c
            java.util.Map r7 = r7.f13298d
            if (r8 == 0) goto L22
            java.lang.String r0 = "sessionDurationPageRender"
            goto L24
        L22:
            java.lang.String r0 = "sessionDuration"
        L24:
            java.lang.Object r0 = r7.get(r0)
            java.lang.Double r0 = (java.lang.Double) r0
            long r2 = r0.longValue()
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            long r4 = java.lang.System.currentTimeMillis()
            float r4 = (float) r4
            float r2 = (float) r2
            android.content.SharedPreferences r3 = O8.a.C0148a.a(r0)
            r5 = 0
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r6 = "key_performance_metrics_session_start_time"
            java.lang.String r3 = r3.getString(r6, r5)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.String r5 = "valueOf(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            float r3 = r3.floatValue()
            float r3 = r3 + r2
            int r2 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            r3 = 1
            if (r2 >= 0) goto L63
            return r3
        L63:
            android.content.SharedPreferences r2 = O8.a.C0148a.a(r0)
            java.lang.String r4 = "key_force_performance_metrics"
            boolean r2 = r2.getBoolean(r4, r1)
            if (r2 == 0) goto L78
            long r7 = java.lang.System.currentTimeMillis()
            float r7 = (float) r7
            O8.a.c(r7, r0)
            return r3
        L78:
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            float r2 = r2.nextFloat()
            double r4 = (double) r2
            if (r8 == 0) goto L87
            java.lang.String r8 = "samplingPercentageUsersPageRender"
            goto L89
        L87:
            java.lang.String r8 = "samplingPercentageUsers"
        L89:
            java.lang.Object r7 = r7.get(r8)
            java.lang.Double r7 = (java.lang.Double) r7
            double r7 = r7.doubleValue()
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 >= 0) goto La0
            long r7 = java.lang.System.currentTimeMillis()
            float r7 = (float) r7
            O8.a.c(r7, r0)
            return r3
        La0:
            return r1
    }
}
