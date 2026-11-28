package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p203jb.n f61073a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p020ai.t f61074b = null;

    static {
            jb.n r0 = new jb.n
            r0.<init>()
            p203jb.n.f61073a = r0
            Vb.O r0 = new Vb.O
            r1 = 5
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            p203jb.n.f61074b = r0
            return
    }

    public n() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a(java.io.File r3, java.io.File r4) {
            java.nio.file.Path r3 = r3.toPath()
            java.nio.file.Path r4 = r4.toPath()
            r0 = 2
            java.nio.file.CopyOption[] r0 = new java.nio.file.CopyOption[r0]
            java.nio.file.StandardCopyOption r1 = java.nio.file.StandardCopyOption.REPLACE_EXISTING
            r2 = 0
            r0[r2] = r1
            java.nio.file.StandardCopyOption r1 = java.nio.file.StandardCopyOption.ATOMIC_MOVE
            r2 = 1
            r0[r2] = r1
            java.nio.file.Files.move(r3, r4, r0)
            return
    }

    public static void b(java.io.File r3, java.io.File r4) {
            java.nio.file.Path r3 = r3.toPath()
            java.nio.file.Path r4 = r4.toPath()
            r0 = 1
            java.nio.file.CopyOption[] r0 = new java.nio.file.CopyOption[r0]
            java.nio.file.StandardCopyOption r1 = java.nio.file.StandardCopyOption.REPLACE_EXISTING
            r2 = 0
            r0[r2] = r1
            java.nio.file.Files.copy(r3, r4, r0)
            return
    }

    public static com.google.gson.Gson c() {
            ai.t r0 = p203jb.n.f61074b
            java.lang.Object r0 = r0.getValue()
            com.google.gson.Gson r0 = (com.google.gson.Gson) r0
            return r0
    }

    public static void d(java.lang.String r5, java.lang.Exception r6, java.io.File r7, boolean r8, java.lang.String r9) {
            java.lang.String r0 = "..."
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r2 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r2 = "json_prefs_operation"
            r1.setCustomKey(r2, r5)     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r2 = "json_prefs_file"
            java.lang.String r3 = r7.getName()     // Catch: java.lang.IllegalStateException -> L60
            r1.setCustomKey(r2, r3)     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r2 = "json_prefs_file_exists"
            boolean r3 = r7.exists()     // Catch: java.lang.IllegalStateException -> L60
            r1.setCustomKey(r2, r3)     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r2 = "json_prefs_file_size"
            boolean r3 = r7.exists()     // Catch: java.lang.IllegalStateException -> L60
            if (r3 == 0) goto L2f
            long r3 = r7.length()     // Catch: java.lang.IllegalStateException -> L60
            goto L31
        L2f:
            r3 = -1
        L31:
            r1.setCustomKey(r2, r3)     // Catch: java.lang.IllegalStateException -> L60
            if (r9 == 0) goto L4d
            int r7 = r9.length()     // Catch: java.lang.IllegalStateException -> L60
            r2 = 1024(0x400, float:1.435E-42)
            if (r7 <= r2) goto L48
            r7 = 1021(0x3fd, float:1.431E-42)
            java.lang.String r7 = Gj.B.q0(r7, r9)     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r9 = r7.concat(r0)     // Catch: java.lang.IllegalStateException -> L60
        L48:
            java.lang.String r7 = "json_prefs_content"
            r1.setCustomKey(r7, r9)     // Catch: java.lang.IllegalStateException -> L60
        L4d:
            java.lang.String r7 = "JsonPreferences: "
            java.lang.RuntimeException r9 = new java.lang.RuntimeException     // Catch: java.lang.IllegalStateException -> L60
            java.lang.String r5 = r7.concat(r5)     // Catch: java.lang.IllegalStateException -> L60
            r9.<init>(r5, r6)     // Catch: java.lang.IllegalStateException -> L60
            r1.recordException(r9)     // Catch: java.lang.IllegalStateException -> L60
            if (r8 == 0) goto L60
            r1.sendUnsentReports()     // Catch: java.lang.IllegalStateException -> L60
        L60:
            return
    }

    public static /* synthetic */ void e(p203jb.n r0, java.lang.String r1, java.lang.Exception r2, java.io.File r3, int r4) {
            r4 = r4 & 8
            if (r4 == 0) goto L6
            r4 = 0
            goto L7
        L6:
            r4 = 1
        L7:
            r0.getClass()
            r0 = 0
            d(r1, r2, r3, r4, r0)
            return
    }
}
