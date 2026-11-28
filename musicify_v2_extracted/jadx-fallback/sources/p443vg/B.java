package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.HashMap f77745f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f77746g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f77747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p443vg.K f77748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p443vg.C6346a f77749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Eg.a f77750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Dg.h f77751e;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p443vg.B.f77745f = r0
            r1 = 5
            java.lang.String r2 = "armeabi"
            r3 = 6
            java.lang.String r4 = "armeabi-v7a"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 9
            java.lang.String r2 = "arm64-v8a"
            r3 = 0
            java.lang.String r4 = "x86"
            A.b.f(r1, r0, r2, r3, r4)
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "x86_64"
            r0.put(r2, r1)
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r0 = "Crashlytics Android SDK/19.4.1"
            p443vg.B.f77746g = r0
            return
    }

    public B(android.content.Context r1, p443vg.K r2, p443vg.C6346a r3, Eg.a r4, Dg.h r5) {
            r0 = this;
            r0.<init>()
            r0.f77747a = r1
            r0.f77748b = r2
            r0.f77749c = r3
            r0.f77750d = r4
            r0.f77751e = r5
            return
    }

    public static p501yg.p c(Eg.d r7, int r8) {
            java.lang.String r1 = r7.f3392b
            r0 = 0
            java.lang.StackTraceElement[] r2 = r7.f3393c
            if (r2 == 0) goto L8
            goto La
        L8:
            java.lang.StackTraceElement[] r2 = new java.lang.StackTraceElement[r0]
        La:
            r3 = 8
            Eg.d r4 = r7.f3394d
            if (r8 < r3) goto L18
            r3 = r4
        L11:
            if (r3 == 0) goto L18
            int r0 = r0 + 1
            Eg.d r3 = r3.f3394d
            goto L11
        L18:
            r5 = r0
            r0 = 4
            java.util.List r3 = d(r2, r0)
            if (r3 == 0) goto L53
            r0 = 0
            r2 = 1
            r0 = r0 | r2
            byte r0 = (byte) r0
            r6 = 0
            if (r4 == 0) goto L2e
            if (r5 != 0) goto L2e
            int r8 = r8 + r2
            yg.p r6 = c(r4, r8)
        L2e:
            r4 = r6
            if (r0 != r2) goto L39
            yg.p r0 = new yg.p
            java.lang.String r2 = r7.f3391a
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L39:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r0 & 1
            if (r8 != 0) goto L47
            java.lang.String r8 = " overflowCount"
            r7.append(r8)
        L47:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r7 = A3.f.d(r0, r7)
            r8.<init>(r7)
            throw r8
        L53:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "Null frames"
            r7.<init>(r8)
            throw r7
    }

    public static java.util.List d(java.lang.StackTraceElement[] r12, int r13) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r12.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L85
            r3 = r12[r2]
            yg.s$a r4 = new yg.s$a
            r4.<init>()
            r4.f85589e = r13
            byte r5 = r4.f85590f
            r5 = r5 | 4
            byte r5 = (byte) r5
            r4.f85590f = r5
            boolean r5 = r3.isNativeMethod()
            r6 = 0
            if (r5 == 0) goto L2b
            int r5 = r3.getLineNumber()
            long r8 = (long) r5
            long r8 = java.lang.Math.max(r8, r6)
            goto L2c
        L2b:
            r8 = r6
        L2c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r10 = r3.getClassName()
            r5.append(r10)
            java.lang.String r10 = "."
            r5.append(r10)
            java.lang.String r10 = r3.getMethodName()
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            java.lang.String r10 = r3.getFileName()
            boolean r11 = r3.isNativeMethod()
            if (r11 != 0) goto L5d
            int r11 = r3.getLineNumber()
            if (r11 <= 0) goto L5d
            int r3 = r3.getLineNumber()
            long r6 = (long) r3
        L5d:
            r4.f85585a = r8
            byte r3 = r4.f85590f
            r3 = r3 | 1
            byte r3 = (byte) r3
            r4.f85590f = r3
            if (r5 == 0) goto L7d
            r4.f85586b = r5
            r4.f85587c = r10
            r4.f85588d = r6
            r3 = r3 | 2
            byte r3 = (byte) r3
            r4.f85590f = r3
            yg.s r3 = r4.a()
            r0.add(r3)
            int r2 = r2 + 1
            goto L7
        L7d:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r13 = "Null symbol"
            r12.<init>(r13)
            throw r12
        L85:
            java.util.List r12 = java.util.Collections.unmodifiableList(r0)
            return r12
    }

    public static p501yg.q e() {
            r0 = 1
            byte r1 = (byte) r0
            if (r1 != r0) goto Le
            yg.q r0 = new yg.q
            r1 = 0
            java.lang.String r3 = "0"
            r0.<init>(r3, r3, r1)
            return r0
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r1 != 0) goto L1a
            java.lang.String r1 = " address"
            r0.append(r1)
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required properties:"
            java.lang.String r0 = A3.f.d(r2, r0)
            r1.<init>(r0)
            throw r1
    }

    public final java.util.List<yg.F.e.d.a.b.AbstractC0899a> a() {
            r8 = this;
            r0 = 0
            r0 = r0 | 1
            byte r0 = (byte) r0
            r0 = r0 | 2
            byte r0 = (byte) r0
            vg.a r8 = r8.f77749c
            java.lang.String r2 = r8.f77798e
            if (r2 == 0) goto L42
            r1 = 3
            if (r0 != r1) goto L1f
            yg.o r1 = new yg.o
            r3 = 0
            java.lang.String r7 = r8.f77795b
            r5 = r3
            r1.<init>(r2, r3, r5, r7)
            java.util.List r8 = java.util.Collections.singletonList(r1)
            return r8
        L1f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r1 = r0 & 1
            if (r1 != 0) goto L2d
            java.lang.String r1 = " baseAddress"
            r8.append(r1)
        L2d:
            r0 = r0 & 2
            if (r0 != 0) goto L36
            java.lang.String r0 = " size"
            r8.append(r0)
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties:"
            java.lang.String r8 = A3.f.d(r1, r8)
            r0.<init>(r8)
            throw r0
        L42:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r0 = "Null name"
            r8.<init>(r0)
            throw r8
    }

    public final p501yg.u b(int r17) {
            r16 = this;
            r0 = r16
            android.content.Context r0 = r0.f77747a
            r1 = 1
            r2 = 2
            r3 = 0
            r4 = 0
            android.content.IntentFilter r5 = new android.content.IntentFilter     // Catch: java.lang.IllegalStateException -> L3f
            java.lang.String r6 = "android.intent.action.BATTERY_CHANGED"
            r5.<init>(r6)     // Catch: java.lang.IllegalStateException -> L3f
            android.content.Intent r5 = r0.registerReceiver(r3, r5)     // Catch: java.lang.IllegalStateException -> L3f
            if (r5 == 0) goto L41
            java.lang.String r6 = "status"
            r7 = -1
            int r6 = r5.getIntExtra(r6, r7)     // Catch: java.lang.IllegalStateException -> L3f
            if (r6 != r7) goto L20
        L1e:
            r6 = r4
            goto L26
        L20:
            if (r6 == r2) goto L25
            r8 = 5
            if (r6 != r8) goto L1e
        L25:
            r6 = r1
        L26:
            java.lang.String r8 = "level"
            int r8 = r5.getIntExtra(r8, r7)     // Catch: java.lang.IllegalStateException -> L44
            java.lang.String r9 = "scale"
            int r5 = r5.getIntExtra(r9, r7)     // Catch: java.lang.IllegalStateException -> L44
            if (r8 == r7) goto L44
            if (r5 != r7) goto L37
            goto L44
        L37:
            float r7 = (float) r8     // Catch: java.lang.IllegalStateException -> L44
            float r5 = (float) r5     // Catch: java.lang.IllegalStateException -> L44
            float r7 = r7 / r5
            java.lang.Float r5 = java.lang.Float.valueOf(r7)     // Catch: java.lang.IllegalStateException -> L44
            goto L45
        L3f:
            r6 = r4
            goto L44
        L41:
            r5 = r3
            r6 = r4
            goto L45
        L44:
            r5 = r3
        L45:
            if (r5 == 0) goto L4f
            double r7 = r5.doubleValue()
            java.lang.Double r3 = java.lang.Double.valueOf(r7)
        L4f:
            if (r6 == 0) goto L66
            if (r5 != 0) goto L54
            goto L66
        L54:
            float r5 = r5.floatValue()
            double r5 = (double) r5
            r7 = 4607092346807469998(0x3fefae147ae147ae, double:0.99)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L64
            r5 = r2
            goto L67
        L64:
            r5 = 3
            goto L67
        L66:
            r5 = r1
        L67:
            boolean r6 = p443vg.C6353h.g()
            r7 = 8
            if (r6 == 0) goto L70
            goto L7f
        L70:
            java.lang.String r6 = "sensor"
            java.lang.Object r6 = r0.getSystemService(r6)
            android.hardware.SensorManager r6 = (android.hardware.SensorManager) r6
            android.hardware.Sensor r6 = r6.getDefaultSensor(r7)
            if (r6 == 0) goto L7f
            r4 = r1
        L7f:
            long r8 = p443vg.C6353h.a(r0)
            android.app.ActivityManager$MemoryInfo r6 = new android.app.ActivityManager$MemoryInfo
            r6.<init>()
            java.lang.String r10 = "activity"
            java.lang.Object r0 = r0.getSystemService(r10)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            r0.getMemoryInfo(r6)
            long r10 = r6.availMem
            long r8 = r8 - r10
            r10 = 0
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 <= 0) goto L9d
            goto L9e
        L9d:
            r8 = r10
        L9e:
            java.io.File r0 = android.os.Environment.getDataDirectory()
            java.lang.String r0 = r0.getPath()
            android.os.StatFs r6 = new android.os.StatFs
            r6.<init>(r0)
            int r0 = r6.getBlockSize()
            long r10 = (long) r0
            int r0 = r6.getBlockCount()
            long r12 = (long) r0
            long r12 = r12 * r10
            int r0 = r6.getAvailableBlocks()
            long r14 = (long) r0
            long r10 = r10 * r14
            long r12 = r12 - r10
            yg.u$a r0 = new yg.u$a
            r0.<init>()
            r0.f85606a = r3
            r0.f85607b = r5
            byte r3 = r0.f85612g
            r1 = r1 | r3
            byte r1 = (byte) r1
            r0.f85608c = r4
            r1 = r1 | r2
            byte r1 = (byte) r1
            r2 = r17
            r0.f85609d = r2
            r1 = r1 | 4
            byte r1 = (byte) r1
            r0.f85610e = r8
            r1 = r1 | r7
            byte r1 = (byte) r1
            r0.f85611f = r12
            r1 = r1 | 16
            byte r1 = (byte) r1
            r0.f85612g = r1
            yg.u r0 = r0.a()
            return r0
    }
}
