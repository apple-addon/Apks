package J4;

/* JADX INFO: renamed from: J4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1384d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final android.net.Uri f8466g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f8467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A3.a f8468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.Executor f8469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.C1384d.a f8470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f8471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f8472f;

    /* JADX INFO: renamed from: J4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.C1384d f8473a;

        public a(J4.C1384d r1) {
                r0 = this;
                r0.f8473a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r2, android.content.Intent r3) {
                r1 = this;
                J4.d r1 = r1.f8473a
                java.util.concurrent.Executor r2 = r1.f8469c
                J4.c r3 = new J4.c
                r0 = 0
                r3.<init>(r1, r0)
                r2.execute(r3)
                return
        }
    }

    static {
            java.lang.String r0 = "content://androidx.car.app.connection"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            J4.C1384d.f8466g = r0
            return
    }

    public C1384d(android.content.Context r2, A3.a r3) {
            r1 = this;
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.f8467a = r2
            r1.f8468b = r3
            java.util.concurrent.Executor r2 = C3.C0984b.e()
            r1.f8469c = r2
            J4.d$a r3 = new J4.d$a
            r3.<init>(r1)
            r1.f8470d = r3
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r3.<init>()
            r1.f8471e = r3
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r3.<init>()
            r1.f8472f = r3
            J4.b r3 = new J4.b
            r0 = 0
            r3.<init>(r1, r0)
            r2.execute(r3)
            return
    }

    public final void a() {
            r11 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r11.f8471e
            boolean r2 = r1.get()
            java.lang.String r0 = "CarConnectionState"
            r3 = 0
            android.content.Context r4 = r11.f8467a     // Catch: java.lang.Exception -> L4c
            android.content.ContentResolver r5 = r4.getContentResolver()     // Catch: java.lang.Exception -> L4c
            android.net.Uri r6 = J4.C1384d.f8466g     // Catch: java.lang.Exception -> L4c
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L4c
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L4c
            if (r4 != 0) goto L24
            if (r4 == 0) goto L4c
        L20:
            r4.close()     // Catch: java.lang.Exception -> L4c
            goto L4c
        L24:
            int r0 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L41
            r5 = -1
            if (r0 != r5) goto L2c
            goto L20
        L2c:
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> L41
            if (r5 != 0) goto L33
            goto L20
        L33:
            int r0 = r4.getInt(r0)     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L3b
            r0 = 1
            goto L3c
        L3b:
            r0 = r3
        L3c:
            r4.close()     // Catch: java.lang.Exception -> L4c
            r3 = r0
            goto L4c
        L41:
            r0 = move-exception
            r5 = r0
            r4.close()     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch: java.lang.Exception -> L4c
        L4b:
            throw r5     // Catch: java.lang.Exception -> L4c
        L4c:
            r1.set(r3)
            if (r2 == r3) goto L5e
            java.util.concurrent.atomic.AtomicBoolean r0 = r11.f8472f
            boolean r0 = r0.get()
            if (r0 != 0) goto L5e
            A3.a r11 = r11.f8468b
            r11.run()
        L5e:
            return
    }
}
