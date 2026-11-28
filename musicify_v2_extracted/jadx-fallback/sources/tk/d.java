package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends java.util.logging.Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tk.d f76320a = null;

    static {
            tk.d r0 = new tk.d
            r0.<init>()
            tk.d.f76320a = r0
            return
    }

    @Override // java.util.logging.Handler
    public final void close() {
            r0 = this;
            return
    }

    @Override // java.util.logging.Handler
    public final void flush() {
            r0 = this;
            return
    }

    @Override // java.util.logging.Handler
    public final void publish(java.util.logging.LogRecord r9) {
            r8 = this;
            java.lang.String r8 = "record"
            kotlin.jvm.internal.l.g(r9, r8)
            java.util.concurrent.CopyOnWriteArraySet<java.util.logging.Logger> r8 = tk.c.f76318a
            java.lang.String r8 = r9.getLoggerName()
            java.lang.String r0 = "record.loggerName"
            kotlin.jvm.internal.l.f(r8, r0)
            java.util.logging.Level r0 = r9.getLevel()
            int r0 = r0.intValue()
            java.util.logging.Level r1 = java.util.logging.Level.INFO
            int r2 = r1.intValue()
            r3 = 4
            if (r0 <= r2) goto L23
            r0 = 5
            goto L34
        L23:
            java.util.logging.Level r0 = r9.getLevel()
            int r0 = r0.intValue()
            int r1 = r1.intValue()
            if (r0 != r1) goto L33
            r0 = r3
            goto L34
        L33:
            r0 = 3
        L34:
            java.lang.String r1 = r9.getMessage()
            java.lang.String r2 = "record.message"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Throwable r9 = r9.getThrown()
            java.util.Map<java.lang.String, java.lang.String> r2 = tk.c.f76319b
            java.lang.Object r2 = r2.get(r8)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L51
            r2 = 23
            java.lang.String r2 = Gj.B.q0(r2, r8)
        L51:
            boolean r8 = android.util.Log.isLoggable(r2, r0)
            if (r8 == 0) goto L9a
            r8 = 10
            if (r9 == 0) goto L71
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            r4.append(r8)
            java.lang.String r9 = android.util.Log.getStackTraceString(r9)
            r4.append(r9)
            java.lang.String r1 = r4.toString()
        L71:
            int r9 = r1.length()
            r4 = 0
        L76:
            if (r4 >= r9) goto L9a
            int r5 = Gj.A.N(r1, r8, r4, r3)
            r6 = -1
            if (r5 == r6) goto L80
            goto L81
        L80:
            r5 = r9
        L81:
            int r6 = r4 + 4000
            int r6 = java.lang.Math.min(r5, r6)
            java.lang.String r4 = r1.substring(r4, r6)
            java.lang.String r7 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r4, r7)
            android.util.Log.println(r0, r2, r4)
            if (r6 < r5) goto L98
            int r4 = r6 + 1
            goto L76
        L98:
            r4 = r6
            goto L81
        L9a:
            return
    }
}
