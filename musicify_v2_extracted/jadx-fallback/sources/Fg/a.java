package Fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.nio.charset.Charset f4406d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f4407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fg.c f4408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bg.g f4409c;

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            Fg.a.f4406d = r0
            return
    }

    public a(android.content.Context r1, Fg.c r2, Bg.g r3) {
            r0 = this;
            r0.<init>()
            r0.f4407a = r1
            r0.f4408b = r2
            r0.f4409c = r3
            return
    }

    public static java.lang.String a(java.io.InputStream r4) throws java.io.IOException {
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 8192(0x2000, float:1.148E-41)
            byte[] r1 = new byte[r1]
        Ld:
            int r2 = r4.read(r1)
            r3 = -1
            if (r2 == r3) goto L19
            r3 = 0
            r0.write(r1, r3, r2)
            goto Ld
        L19:
            byte[] r4 = r0.toByteArray()
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.util.zip.GZIPOutputStream r1 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L40
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L40
            r1.write(r4)     // Catch: java.lang.Throwable -> L42
            r1.finish()     // Catch: java.lang.Throwable -> L42
            java.util.Base64$Encoder r4 = java.util.Base64.getEncoder()     // Catch: java.lang.Throwable -> L42
            byte[] r2 = r0.toByteArray()     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = r4.encodeToString(r2)     // Catch: java.lang.Throwable -> L42
            r1.close()     // Catch: java.lang.Throwable -> L40
            r0.close()
            return r4
        L40:
            r4 = move-exception
            goto L4c
        L42:
            r4 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r1 = move-exception
            r4.addSuppressed(r1)     // Catch: java.lang.Throwable -> L40
        L4b:
            throw r4     // Catch: java.lang.Throwable -> L40
        L4c:
            r0.close()     // Catch: java.lang.Throwable -> L50
            goto L54
        L50:
            r0 = move-exception
            r4.addSuppressed(r0)
        L54:
            throw r4
    }

    public static java.io.File c(java.io.File r4, java.lang.String r5) {
            java.io.File[] r4 = r4.listFiles()
            if (r4 != 0) goto L7
            goto L1b
        L7:
            int r0 = r4.length
            r1 = 0
        L9:
            if (r1 >= r0) goto L1b
            r2 = r4[r1]
            java.lang.String r3 = r2.getName()
            boolean r3 = r3.endsWith(r5)
            if (r3 == 0) goto L18
            return r2
        L18:
            int r1 = r1 + 1
            goto L9
        L1b:
            r4 = 0
            return r4
    }

    public static void g(Bg.g r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            java.io.File r3 = r3.b(r4)
            java.io.File r4 = new java.io.File
            r4.<init>(r3, r6)
            r3 = 0
            java.io.BufferedWriter r6 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            java.nio.charset.Charset r2 = Fg.a.f4406d     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L33
            r6.write(r5)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L27
            r4.toString()
            p443vg.C6353h.b(r6)
            return
        L25:
            r3 = move-exception
            goto L2c
        L27:
            r3 = r6
            goto L33
        L29:
            r5 = move-exception
            r6 = r3
            r3 = r5
        L2c:
            r4.toString()
            p443vg.C6353h.b(r6)
            throw r3
        L33:
            r4.toString()
            p443vg.C6353h.b(r3)
            return
    }

    public final Fg.d b(java.lang.String r13) {
            r12 = this;
            Bg.g r0 = r12.f4409c
            java.io.File r1 = r0.b(r13)
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "pending"
            r2.<init>(r1, r3)
            r2.getAbsolutePath()
            java.lang.String r3 = "FirebaseCrashlytics"
            r4 = 2
            android.util.Log.isLoggable(r3, r4)
            java.lang.String r5 = ".dmp"
            java.io.File r6 = c(r2, r5)
            if (r6 == 0) goto L22
            boolean r6 = r6.exists()
        L22:
            android.util.Log.isLoggable(r3, r4)
            Fg.d$a r3 = new Fg.d$a
            r3.<init>()
            boolean r6 = r1.exists()
            if (r6 == 0) goto L134
            boolean r6 = r2.exists()
            if (r6 == 0) goto L134
            java.io.File r2 = c(r2, r5)
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 31
            r7 = 0
            if (r5 < r6) goto L101
            android.content.Context r12 = r12.f4407a
            java.lang.String r5 = "activity"
            java.lang.Object r12 = r12.getSystemService(r5)
            android.app.ActivityManager r12 = (android.app.ActivityManager) r12
            r5 = 0
            java.util.List r12 = r12.getHistoricalProcessExitReasons(r7, r5, r5)
            java.lang.String r6 = "start-time"
            java.io.File r13 = r0.c(r13, r6)
            long r8 = r13.lastModified()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r12 = r12.iterator()
        L63:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r12.next()
            android.app.ApplicationExitInfo r0 = (android.app.ApplicationExitInfo) r0
            int r6 = r0.getReason()
            r10 = 5
            if (r6 != r10) goto L63
            long r10 = r0.getTimestamp()
            int r6 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r6 >= 0) goto L7f
            goto L63
        L7f:
            r13.add(r0)
            goto L63
        L83:
            boolean r12 = r13.isEmpty()
            if (r12 == 0) goto L8a
            goto L101
        L8a:
            java.lang.Object r12 = r13.get(r5)
            android.app.ApplicationExitInfo r12 = (android.app.ApplicationExitInfo) r12
            yg.c$a r13 = new yg.c$a
            r13.<init>()
            int r0 = r12.getImportance()
            r13.f85468d = r0
            byte r0 = r13.f85474j
            r0 = r0 | 4
            byte r0 = (byte) r0
            r13.f85474j = r0
            java.lang.String r0 = r12.getProcessName()
            if (r0 == 0) goto Lf9
            r13.f85466b = r0
            int r0 = r12.getReason()
            r13.f85467c = r0
            byte r0 = r13.f85474j
            r0 = r0 | r4
            byte r0 = (byte) r0
            r13.f85474j = r0
            long r4 = r12.getTimestamp()
            r13.f85471g = r4
            byte r0 = r13.f85474j
            r0 = r0 | 32
            byte r0 = (byte) r0
            r13.f85474j = r0
            int r0 = r12.getPid()
            r13.f85465a = r0
            byte r0 = r13.f85474j
            r0 = r0 | 1
            byte r0 = (byte) r0
            r13.f85474j = r0
            long r4 = r12.getPss()
            r13.f85469e = r4
            byte r0 = r13.f85474j
            r0 = r0 | 8
            byte r0 = (byte) r0
            r13.f85474j = r0
            long r4 = r12.getRss()
            r13.f85470f = r4
            byte r0 = r13.f85474j
            r0 = r0 | 16
            byte r0 = (byte) r0
            r13.f85474j = r0
            java.io.InputStream r12 = r12.getTraceInputStream()     // Catch: java.io.IOException -> Lf2
            java.lang.String r7 = a(r12)     // Catch: java.io.IOException -> Lf2
        Lf2:
            r13.f85472h = r7
            yg.c r7 = r13.a()
            goto L101
        Lf9:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r13 = "Null processName"
            r12.<init>(r13)
            throw r12
        L101:
            Fg.d$b r12 = new Fg.d$b
            r12.<init>(r2, r7)
            r3.f4419a = r12
            java.lang.String r12 = ".device_info"
            java.io.File r12 = c(r1, r12)
            r3.f4420b = r12
            java.io.File r12 = new java.io.File
            java.lang.String r13 = "session.json"
            r12.<init>(r1, r13)
            r3.f4421c = r12
            java.io.File r12 = new java.io.File
            java.lang.String r13 = "app.json"
            r12.<init>(r1, r13)
            r3.f4422d = r12
            java.io.File r12 = new java.io.File
            java.lang.String r13 = "device.json"
            r12.<init>(r1, r13)
            r3.f4423e = r12
            java.io.File r12 = new java.io.File
            java.lang.String r13 = "os.json"
            r12.<init>(r1, r13)
            r3.f4424f = r12
        L134:
            Fg.d r12 = new Fg.d
            r12.<init>(r3)
            return r12
    }

    public final void d(long r4, java.lang.String r6) {
            r3 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "session_id"
            r0.put(r1, r6)
            java.lang.String r1 = "generator"
            java.lang.String r2 = "Crashlytics Android SDK/19.4.1"
            r0.put(r1, r2)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "started_at_seconds"
            r0.put(r5, r4)
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>(r0)
            java.lang.String r4 = r4.toString()
            Bg.g r3 = r3.f4409c
            java.lang.String r5 = "session.json"
            g(r3, r6, r4, r5)
            return
    }

    public final void e(java.lang.String r9, yg.G.a r10) {
            r8 = this;
            java.lang.String r0 = r10.a()
            java.lang.String r1 = r10.e()
            java.lang.String r2 = r10.f()
            java.lang.String r3 = r10.d()
            int r4 = r10.b()
            sg.d r5 = r10.c()
            sg.d$a r5 = r5.a()
            java.lang.String r5 = r5.f75696a
            sg.d r10 = r10.c()
            sg.d$a r10 = r10.a()
            java.lang.String r10 = r10.f75697b
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r7 = "app_identifier"
            r6.put(r7, r0)
            java.lang.String r0 = "version_code"
            r6.put(r0, r1)
            java.lang.String r0 = "version_name"
            r6.put(r0, r2)
            java.lang.String r0 = "install_uuid"
            r6.put(r0, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r1 = "delivery_mechanism"
            r6.put(r1, r0)
            java.lang.String r0 = ""
            if (r5 != 0) goto L4f
            r5 = r0
        L4f:
            java.lang.String r1 = "development_platform"
            r6.put(r1, r5)
            if (r10 != 0) goto L57
            r10 = r0
        L57:
            java.lang.String r0 = "development_platform_version"
            r6.put(r0, r10)
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>(r6)
            java.lang.String r10 = r10.toString()
            Bg.g r8 = r8.f4409c
            java.lang.String r0 = "app.json"
            g(r8, r9, r10, r0)
            return
    }

    public final void f(java.lang.String r13, yg.G.b r14) {
            r12 = this;
            int r0 = r14.a()
            java.lang.String r1 = r14.f()
            int r2 = r14.b()
            long r3 = r14.i()
            long r5 = r14.c()
            boolean r7 = r14.d()
            int r8 = r14.h()
            java.lang.String r9 = r14.e()
            java.lang.String r14 = r14.g()
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r11 = "arch"
            r10.put(r11, r0)
            java.lang.String r0 = "build_model"
            r10.put(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.String r1 = "available_processors"
            r10.put(r1, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.String r1 = "total_ram"
            r10.put(r1, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            java.lang.String r1 = "disk_space"
            r10.put(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            java.lang.String r1 = "is_emulator"
            r10.put(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.String r1 = "state"
            r10.put(r1, r0)
            java.lang.String r0 = "build_manufacturer"
            r10.put(r0, r9)
            java.lang.String r0 = "build_product"
            r10.put(r0, r14)
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>(r10)
            java.lang.String r14 = r14.toString()
            Bg.g r12 = r12.f4409c
            java.lang.String r0 = "device.json"
            g(r12, r13, r14, r0)
            return
    }

    public final void h(java.lang.String r5, yg.G.c r6) {
            r4 = this;
            java.lang.String r0 = r6.c()
            java.lang.String r1 = r6.b()
            boolean r6 = r6.a()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "version"
            r2.put(r3, r0)
            java.lang.String r0 = "build_version"
            r2.put(r0, r1)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r0 = "is_rooted"
            r2.put(r0, r6)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>(r2)
            java.lang.String r6 = r6.toString()
            Bg.g r4 = r4.f4409c
            java.lang.String r0 = "os.json"
            g(r4, r5, r6, r0)
            return
    }
}
