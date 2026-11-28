package S6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p522zh.k<V6.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T6.a f19146a;

    public a(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            int r0 = T6.a.f21149e
            T6.a$a r0 = new T6.a$a
            r0.<init>()
            r0.f21157d = r4
            java.util.Date r4 = r0.f21154a
            if (r4 != 0) goto L17
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            r0.f21154a = r4
        L17:
            java.text.SimpleDateFormat r4 = r0.f21155b
            if (r4 != 0) goto L26
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd hh:mm:ss.SSS"
            java.util.Locale r2 = java.util.Locale.US
            r4.<init>(r1, r2)
            r0.f21155b = r4
        L26:
            U6.a r4 = r0.f21156c
            if (r4 != 0) goto L47
            android.os.HandlerThread r4 = new android.os.HandlerThread
            java.lang.String r1 = "FileLogger"
            r2 = 0
            r4.<init>(r1, r2)
            r4.start()
            U6.a$a r1 = new U6.a$a
            android.os.Looper r4 = r4.getLooper()
            android.content.Context r2 = r0.f21157d
            r1.<init>(r2, r4)
            U6.a r4 = new U6.a
            r4.<init>(r1)
            r0.f21156c = r4
        L47:
            T6.a r4 = new T6.a
            r4.<init>(r0)
            r3.f19146a = r4
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r1) {
            r0 = this;
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            return
    }

    @Override // p522zh.k
    public final void c(V6.a r5) {
            r4 = this;
            V6.a r5 = (V6.a) r5
            int r0 = r5.f23504a
            r1 = -1
            T6.a r4 = r4.f19146a
            if (r0 != r1) goto L15
            U6.a r4 = r4.f21150a
            U6.a$a r4 = r4.f22211a
            R6.a r4 = U6.a.HandlerC0231a.f22213e
            if (r4 == 0) goto L14
            r4.flush()     // Catch: java.io.IOException -> L14
        L14:
            return
        L15:
            r1 = -2
            if (r0 != r1) goto L20
            U6.a r4 = r4.f21150a
            U6.a$a r4 = r4.f22211a
            r4.b()
            return
        L20:
            r4.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = java.lang.System.currentTimeMillis()
            java.util.Date r3 = r4.f21152c
            r3.setTime(r1)
            java.text.SimpleDateFormat r1 = r4.f21151b
            java.lang.String r1 = r1.format(r3)
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            int r1 = r5.f23509f
            r0.append(r1)
            java.lang.String r1 = "-"
            r0.append(r1)
            int r1 = r5.f23508e
            r0.append(r1)
            java.lang.String r1 = "/"
            r0.append(r1)
            android.content.Context r1 = r4.f21153d
            if (r1 == 0) goto L5f
            java.lang.String r1 = r1.getPackageName()
            r0.append(r1)
            goto L64
        L5f:
            java.lang.String r1 = "NO CONTEXT"
            r0.append(r1)
        L64:
            int r1 = r5.f23504a
            switch(r1) {
                case 2: goto L7b;
                case 3: goto L78;
                case 4: goto L75;
                case 5: goto L72;
                case 6: goto L6f;
                case 7: goto L6c;
                default: goto L69;
            }
        L69:
            java.lang.String r1 = " Unknown"
            goto L7d
        L6c:
            java.lang.String r1 = " A/"
            goto L7d
        L6f:
            java.lang.String r1 = " E/"
            goto L7d
        L72:
            java.lang.String r1 = " W/"
            goto L7d
        L75:
            java.lang.String r1 = " I/"
            goto L7d
        L78:
            java.lang.String r1 = " D/"
            goto L7d
        L7b:
            java.lang.String r1 = " V/"
        L7d:
            r0.append(r1)
            java.lang.String r1 = r5.f23505b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r1 = r5.f23506c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            U6.a r4 = r4.f21150a
            r4.getClass()
            boolean r1 = U6.a.HandlerC0231a.f22212d
            U6.a$a r4 = r4.f22211a
            boolean r5 = r5.f23507d
            r4.a(r0, r5)
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            return
    }
}
