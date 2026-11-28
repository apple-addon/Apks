package J4;

/* JADX INFO: renamed from: J4.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1401g1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8584c;

    public /* synthetic */ RunnableC1401g1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8582a = r2
            r0.f8583b = r1
            r0.f8584c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            r0 = 1
            int r1 = r5.f8582a
            switch(r1) {
                case 0: goto L7f;
                case 1: goto L63;
                case 2: goto L4e;
                default: goto L6;
            }
        L6:
            java.lang.Object r1 = r5.f8583b
            vg.z r1 = (p443vg.z) r1
            java.lang.Object r5 = r5.f8584c
            java.lang.String r5 = (java.lang.String) r5
            vg.u r1 = r1.f77872h
            xg.o r1 = r1.f77841d
            r1.getClass()
            r2 = 1024(0x400, float:1.435E-42)
            java.lang.String r5 = p481xg.e.a(r2, r5)
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r2 = r1.f83904g
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r3 = r1.f83904g     // Catch: java.lang.Throwable -> L36
            java.lang.Object r3 = r3.getReference()     // Catch: java.lang.Throwable -> L36
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L36
            if (r5 != 0) goto L2e
            if (r3 != 0) goto L2c
            r3 = r0
            goto L32
        L2c:
            r3 = 0
            goto L32
        L2e:
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> L36
        L32:
            if (r3 == 0) goto L38
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            goto L4b
        L36:
            r5 = move-exception
            goto L4c
        L38:
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r3 = r1.f83904g     // Catch: java.lang.Throwable -> L36
            r3.set(r5, r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            wg.i r5 = r1.f83899b
            wg.b r5 = r5.f82339b
            J4.m0 r0 = new J4.m0
            r2 = 3
            r0.<init>(r1, r2)
            r5.a(r0)
        L4b:
            return
        L4c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
            throw r5
        L4e:
            java.lang.Object r0 = r5.f8583b
            e.i r0 = (p089e.i) r0
            java.lang.Object r5 = r5.f8584c
            e.y r5 = (p089e.y) r5
            int r1 = p089e.i.f56998V
            e.h r1 = new e.h
            r1.<init>(r5, r0)
            androidx.lifecycle.D r5 = r0.f61764a
            r5.a(r1)
            return
        L63:
            java.lang.Object r1 = r5.f8583b
            K3.x$b r1 = (K3.C1620x.b) r1
            r1.getClass()
            java.lang.Object r5 = r5.f8584c
            android.media.AudioRouting r5 = (android.media.AudioRouting) r5
            android.media.AudioDeviceInfo r5 = r5.getRoutedDevice()
            if (r5 == 0) goto L7e
            android.os.Handler r2 = r1.f10462c
            J4.V2 r3 = new J4.V2
            r3.<init>(r1, r0, r5)
            r2.post(r3)
        L7e:
            return
        L7f:
            java.lang.Object r0 = r5.f8583b
            J4.o1 r0 = (J4.C1441o1) r0
            java.lang.Object r5 = r5.f8584c
            K4.A$h r5 = (K4.A.h) r5
            K4.x r1 = new K4.x
            android.content.Context r2 = r0.f8842a
            r1.<init>(r2, r5)
            r0.f8850i = r1
            J4.o1$b r5 = r0.f8846e
            J4.B r0 = r0.h()
            android.os.Handler r0 = r0.f7998e
            java.util.Set<K4.x$a> r2 = r1.f10651b
            boolean r2 = r2.add(r5)
            if (r2 != 0) goto La6
            java.lang.String r5 = "the callback has already been registered"
            C3.C1005x.g(r5)
            goto Lee
        La6:
            if (r0 != 0) goto Lad
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
        Lad:
            r5.n(r0)
            K4.x$c r1 = r1.f10650a
            android.media.session.MediaController r2 = r1.f10659a
            K4.x$a$b r3 = r5.f10652a
            r3.getClass()
            r2.registerCallback(r3, r0)
            java.lang.Object r0 = r1.f10660b
            monitor-enter(r0)
            K4.A$h r2 = r1.f10663e     // Catch: java.lang.Throwable -> Ldd
            K4.b r2 = r2.a()     // Catch: java.lang.Throwable -> Ldd
            r3 = 0
            if (r2 == 0) goto Le6
            K4.x$a$a r4 = new K4.x$a$a     // Catch: java.lang.Throwable -> Ldd
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Ldd
            java.util.HashMap<K4.x$a, K4.x$a$a> r1 = r1.f10662d     // Catch: java.lang.Throwable -> Ldd
            r1.put(r5, r4)     // Catch: java.lang.Throwable -> Ldd
            r5.f10654c = r4     // Catch: java.lang.Throwable -> Ldd
            r2.O1(r4)     // Catch: java.lang.Throwable -> Ldd java.lang.Throwable -> Ldf
            r1 = 13
            r5.m(r1, r3)     // Catch: java.lang.Throwable -> Ldd java.lang.Throwable -> Ldf
            goto Led
        Ldd:
            r5 = move-exception
            goto Lef
        Ldf:
            r5 = move-exception
            java.lang.String r1 = "Dead object in registerCallback."
            C3.C1005x.e(r1, r5)     // Catch: java.lang.Throwable -> Ldd
            goto Led
        Le6:
            r5.f10654c = r3     // Catch: java.lang.Throwable -> Ldd
            java.util.ArrayList r1 = r1.f10661c     // Catch: java.lang.Throwable -> Ldd
            r1.add(r5)     // Catch: java.lang.Throwable -> Ldd
        Led:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ldd
        Lee:
            return
        Lef:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ldd
            throw r5
    }
}
