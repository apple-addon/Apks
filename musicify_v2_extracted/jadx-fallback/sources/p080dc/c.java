package p080dc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements p380s9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.text.SimpleDateFormat f56730a = null;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss.z"
            r0.<init>(r1)
            p080dc.c.f56730a = r0
            return
    }

    public static void b(java.lang.String r2) {
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto L12
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>(r2)
            r0.recordException(r1)
        L12:
            return
    }

    public static void c(java.lang.Throwable r1) {
            r1.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto L10
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r1)
        L10:
            return
    }

    public static void d(java.lang.String r3, java.lang.String r4, boolean r5) {
            java.util.Date r0 = new java.util.Date
            long r1 = java.lang.System.currentTimeMillis()
            r0.<init>(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.text.SimpleDateFormat r2 = p080dc.c.f56730a
            java.lang.String r0 = r2.format(r0)
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            r1.append(r4)
            if (r5 == 0) goto L38
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " : "
            r4.<init>(r5)
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.String r5 = r5.getName()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            goto L3a
        L38:
            java.lang.String r4 = ""
        L3a:
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r5 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r5 == 0) goto L4e
            com.google.firebase.crashlytics.FirebaseCrashlytics r5 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r5.setCustomKey(r3, r4)
        L4e:
            return
    }

    public static void e(java.lang.String r2) {
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto L12
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>(r2)
            r0.recordException(r1)
        L12:
            return
    }

    @Override // p380s9.a
    public final void a(java.lang.String r1) {
            r0 = this;
            b(r1)
            return
    }
}
