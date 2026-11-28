package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15834b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f15833a = r2
            r0.f15834b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            r0 = 1
            int r1 = r6.f15833a
            switch(r1) {
                case 0: goto L33;
                case 1: goto L12;
                default: goto L6;
            }
        L6:
            int r0 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r6 = r6.f15834b
            oi.l r6 = (p308oi.l) r6
            r6.invoke(r0)
            return
        L12:
            java.lang.Object r6 = r6.f15834b
            androidx.lifecycle.N r6 = (androidx.lifecycle.N) r6
            int r1 = r6.f31457b
            androidx.lifecycle.D r2 = r6.f31461f
            if (r1 != 0) goto L23
            r6.f31458c = r0
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
            r2.g(r1)
        L23:
            int r1 = r6.f31456a
            if (r1 != 0) goto L32
            boolean r1 = r6.f31458c
            if (r1 == 0) goto L32
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r2.g(r1)
            r6.f31459d = r0
        L32:
            return
        L33:
            java.lang.Object r6 = r6.f15834b
            Qg.f r6 = (Qg.f) r6
            r6.getClass()
            java.lang.Object r1 = Qg.f.f15835m
            monitor-enter(r1)
            kg.f r2 = r6.f15836a     // Catch: java.lang.Throwable -> L54
            r2.a()     // Catch: java.lang.Throwable -> L54
            android.content.Context r2 = r2.f62893a     // Catch: java.lang.Throwable -> L54
            Qg.b r2 = Qg.b.c(r2)     // Catch: java.lang.Throwable -> L54
            Sg.c r3 = r6.f15838c     // Catch: java.lang.Throwable -> L11a
            Sg.a r3 = r3.c()     // Catch: java.lang.Throwable -> L11a
            if (r2 == 0) goto L57
            r2.d()     // Catch: java.lang.Throwable -> L54
            goto L57
        L54:
            r6 = move-exception
            goto L121
        L57:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L54
            Sg.c$a r2 = r3.f()     // Catch: Qg.h -> L80
            Sg.c$a r4 = Sg.c.a.REGISTER_ERROR     // Catch: Qg.h -> L80
            r5 = 0
            if (r2 != r4) goto L63
            r2 = r0
            goto L64
        L63:
            r2 = r5
        L64:
            if (r2 != 0) goto L83
            Sg.c$a r2 = r3.f()     // Catch: Qg.h -> L80
            Sg.c$a r4 = Sg.c.a.UNREGISTERED     // Catch: Qg.h -> L80
            if (r2 != r4) goto L6f
            goto L70
        L6f:
            r0 = r5
        L70:
            if (r0 == 0) goto L73
            goto L83
        L73:
            Qg.n r0 = r6.f15839d     // Catch: Qg.h -> L80
            boolean r0 = r0.a(r3)     // Catch: Qg.h -> L80
            if (r0 == 0) goto L119
            Sg.a r0 = r6.b(r3)     // Catch: Qg.h -> L80
            goto L87
        L80:
            r0 = move-exception
            goto L116
        L83:
            Sg.a r0 = r6.e(r3)     // Catch: Qg.h -> L80
        L87:
            monitor-enter(r1)
            kg.f r2 = r6.f15836a     // Catch: java.lang.Throwable -> L9e
            r2.a()     // Catch: java.lang.Throwable -> L9e
            android.content.Context r2 = r2.f62893a     // Catch: java.lang.Throwable -> L9e
            Qg.b r2 = Qg.b.c(r2)     // Catch: java.lang.Throwable -> L9e
            Sg.c r4 = r6.f15838c     // Catch: java.lang.Throwable -> L10d
            r4.b(r0)     // Catch: java.lang.Throwable -> L10d
            if (r2 == 0) goto La1
            r2.d()     // Catch: java.lang.Throwable -> L9e
            goto La1
        L9e:
            r6 = move-exception
            goto L114
        La1:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9e
            monitor-enter(r6)
            java.util.HashSet r1 = r6.f15846k     // Catch: java.lang.Throwable -> Lcb
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lcb
            if (r1 == 0) goto Lcd
            java.lang.String r1 = r3.f20626b     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r2 = r0.f20626b     // Catch: java.lang.Throwable -> Lcb
            boolean r1 = android.text.TextUtils.equals(r1, r2)     // Catch: java.lang.Throwable -> Lcb
            if (r1 != 0) goto Lcd
            java.util.HashSet r1 = r6.f15846k     // Catch: java.lang.Throwable -> Lcb
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lcb
        Lbb:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lcb
            if (r2 == 0) goto Lcd
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lcb
            Rg.a r2 = (Rg.a) r2     // Catch: java.lang.Throwable -> Lcb
            r2.a()     // Catch: java.lang.Throwable -> Lcb
            goto Lbb
        Lcb:
            r0 = move-exception
            goto L10b
        Lcd:
            monitor-exit(r6)
            Sg.c$a r1 = r0.f()
            Sg.c$a r2 = Sg.c.a.REGISTERED
            if (r1 != r2) goto Le0
            java.lang.String r1 = r0.f20626b
            monitor-enter(r6)
            r6.f15845j = r1     // Catch: java.lang.Throwable -> Ldd
            monitor-exit(r6)
            goto Le0
        Ldd:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ldd
            throw r0
        Le0:
            Sg.c$a r1 = r0.f()
            Sg.c$a r2 = Sg.c.a.REGISTER_ERROR
            if (r1 != r2) goto Lf1
            Qg.h r0 = new Qg.h
            r0.<init>()
            r6.f(r0)
            goto L119
        Lf1:
            Sg.c$a r1 = Sg.c.a.NOT_GENERATED
            Sg.c$a r2 = r0.f20627c
            if (r2 == r1) goto L100
            Sg.c$a r1 = Sg.c.a.ATTEMPT_MIGRATION
            if (r2 != r1) goto Lfc
            goto L100
        Lfc:
            r6.g(r0)
            goto L119
        L100:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."
            r0.<init>(r1)
            r6.f(r0)
            goto L119
        L10b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lcb
            throw r0
        L10d:
            r6 = move-exception
            if (r2 == 0) goto L113
            r2.d()     // Catch: java.lang.Throwable -> L9e
        L113:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L114:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9e
            throw r6
        L116:
            r6.f(r0)
        L119:
            return
        L11a:
            r6 = move-exception
            if (r2 == 0) goto L120
            r2.d()     // Catch: java.lang.Throwable -> L54
        L120:
            throw r6     // Catch: java.lang.Throwable -> L54
        L121:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L54
            throw r6
    }
}
