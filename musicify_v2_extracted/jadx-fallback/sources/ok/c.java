package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ok.c.a f67431a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String[] f67432b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.text.DateFormat[] f67433c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.ThreadLocal<java.text.DateFormat> {
        @Override // java.lang.ThreadLocal
        public final java.text.DateFormat initialValue() {
                r2 = this;
                java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
                java.lang.String r0 = "EEE, dd MMM yyyy HH:mm:ss 'GMT'"
                java.util.Locale r1 = java.util.Locale.US
                r2.<init>(r0, r1)
                r0 = 0
                r2.setLenient(r0)
                java.util.TimeZone r0 = kk.b.f62961e
                r2.setTimeZone(r0)
                return r2
        }
    }

    static {
            ok.c$a r0 = new ok.c$a
            r0.<init>()
            ok.c.f67431a = r0
            java.lang.String r14 = "EEE, dd-MM-yyyy HH:mm:ss z"
            java.lang.String r15 = "EEE MMM d yyyy HH:mm:ss z"
            java.lang.String r1 = "EEE, dd MMM yyyy HH:mm:ss zzz"
            java.lang.String r2 = "EEEE, dd-MMM-yy HH:mm:ss zzz"
            java.lang.String r3 = "EEE MMM d HH:mm:ss yyyy"
            java.lang.String r4 = "EEE, dd-MMM-yyyy HH:mm:ss z"
            java.lang.String r5 = "EEE, dd-MMM-yyyy HH-mm-ss z"
            java.lang.String r6 = "EEE, dd MMM yy HH:mm:ss z"
            java.lang.String r7 = "EEE dd-MMM-yyyy HH:mm:ss z"
            java.lang.String r8 = "EEE dd MMM yyyy HH:mm:ss z"
            java.lang.String r9 = "EEE dd-MMM-yyyy HH-mm-ss z"
            java.lang.String r10 = "EEE dd-MMM-yy HH:mm:ss z"
            java.lang.String r11 = "EEE dd MMM yy HH:mm:ss z"
            java.lang.String r12 = "EEE,dd-MMM-yy HH:mm:ss z"
            java.lang.String r13 = "EEE,dd-MMM-yyyy HH:mm:ss z"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            ok.c.f67432b = r0
            int r0 = r0.length
            java.text.DateFormat[] r0 = new java.text.DateFormat[r0]
            ok.c.f67433c = r0
            return
    }

    public static final java.util.Date a(java.lang.String r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r10.length()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.text.ParsePosition r0 = new java.text.ParsePosition
            r2 = 0
            r0.<init>(r2)
            ok.c$a r3 = ok.c.f67431a
            java.lang.Object r3 = r3.get()
            java.text.DateFormat r3 = (java.text.DateFormat) r3
            java.util.Date r3 = r3.parse(r10, r0)
            int r4 = r0.getIndex()
            int r5 = r10.length()
            if (r4 != r5) goto L2a
            return r3
        L2a:
            java.lang.String[] r3 = ok.c.f67432b
            monitor-enter(r3)
            int r4 = r3.length     // Catch: java.lang.Throwable -> L4a
            r5 = r2
        L2f:
            if (r5 >= r4) goto L5e
            java.text.DateFormat[] r6 = ok.c.f67433c     // Catch: java.lang.Throwable -> L4a
            r7 = r6[r5]     // Catch: java.lang.Throwable -> L4a
            if (r7 != 0) goto L4c
            java.text.SimpleDateFormat r7 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L4a
            java.lang.String[] r8 = ok.c.f67432b     // Catch: java.lang.Throwable -> L4a
            r8 = r8[r5]     // Catch: java.lang.Throwable -> L4a
            java.util.Locale r9 = java.util.Locale.US     // Catch: java.lang.Throwable -> L4a
            r7.<init>(r8, r9)     // Catch: java.lang.Throwable -> L4a
            java.util.TimeZone r8 = kk.b.f62961e     // Catch: java.lang.Throwable -> L4a
            r7.setTimeZone(r8)     // Catch: java.lang.Throwable -> L4a
            r6[r5] = r7     // Catch: java.lang.Throwable -> L4a
            goto L4c
        L4a:
            r10 = move-exception
            goto L62
        L4c:
            r0.setIndex(r2)     // Catch: java.lang.Throwable -> L4a
            java.util.Date r6 = r7.parse(r10, r0)     // Catch: java.lang.Throwable -> L4a
            int r7 = r0.getIndex()     // Catch: java.lang.Throwable -> L4a
            if (r7 == 0) goto L5b
            monitor-exit(r3)
            return r6
        L5b:
            int r5 = r5 + 1
            goto L2f
        L5e:
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r3)
            return r1
        L62:
            monitor-exit(r3)
            throw r10
    }
}
