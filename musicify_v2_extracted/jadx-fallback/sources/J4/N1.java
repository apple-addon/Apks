package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8199d;

    public /* synthetic */ N1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f8196a = r4
            r0.f8197b = r1
            r0.f8198c = r2
            r0.f8199d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r15 = this;
            java.lang.Object r0 = r15.f8197b
            java.lang.Object r1 = r15.f8199d
            java.lang.Object r2 = r15.f8198c
            int r15 = r15.f8196a
            switch(r15) {
                case 0: goto L110;
                case 1: goto L3e;
                case 2: goto L26;
                default: goto Lb;
            }
        Lb:
            T1.c$a r2 = (T1.c.a) r2
            oi.a r1 = (p308oi.a) r1
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            boolean r15 = r0.get()
            if (r15 == 0) goto L18
            goto L25
        L18:
            java.lang.Object r15 = r1.invoke()     // Catch: java.lang.Throwable -> L20
            r2.a(r15)     // Catch: java.lang.Throwable -> L20
            goto L25
        L20:
            r0 = move-exception
            r15 = r0
            r2.c(r15)
        L25:
            return
        L26:
            K3.q r0 = (K3.C1614q) r0
            r0.getClass()
            int r15 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r15 = r0.f10419b
            androidx.media3.exoplayer.c r15 = r15.f31752a
            r15.getClass()
            J3.a r15 = r15.f31743s
            z3.r r2 = (p509z3.r) r2
            I3.f r1 = (I3.C1285f) r1
            r15.z(r2, r1)
            return
        L3e:
            r4 = r0
            J6.q r4 = (J6.q) r4
            java.util.ArrayList<com.apple.android.medialibrary.results.l> r15 = r4.l
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            r15.add(r2)
            int r15 = r2.getItemCount()
            J6.c r0 = J6.c.f9178a
            boolean r3 = r4.f9221b
            r5 = 0
            J6.b r0 = r0.a(r2, r5, r3)
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            java.util.List<java.lang.String> r6 = r0.f9172a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L67:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L91
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = Gj.A.Q(r7)
            if (r8 != 0) goto L89
            J6.d r8 = r4.f9231m
            boolean r8 = r8.a(r7)
            if (r8 == 0) goto L85
            r2.add(r7)
            goto L67
        L85:
            r3.add(r7)
            goto L67
        L89:
            java.lang.RuntimeException r15 = new java.lang.RuntimeException
            java.lang.String r0 = "detectDuplicatesQueryResults Store id is cannot be null or blank"
            r15.<init>(r0)
            throw r15
        L91:
            r2.size()
            r3.size()
            kotlin.Pair r6 = new kotlin.Pair
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.<init>(r2, r3)
            java.lang.Object r2 = r6.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r6.getSecond()
            r6 = r3
            java.util.LinkedList r6 = (java.util.LinkedList) r6
            r8 = r1
            com.apple.android.music.model.CollectionItemView r8 = (com.apple.android.music.model.CollectionItemView) r8
            if (r2 <= 0) goto Le3
            java.util.concurrent.Semaphore r7 = new java.util.concurrent.Semaphore
            r7.<init>(r5)
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1 = new com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent
            int r2 = r6.size()
            J6.h r3 = new J6.h
            r5 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            r1.<init>(r2, r15, r3)
            java.lang.Thread r15 = java.lang.Thread.currentThread()
            r15.getName()
            Xh.b r15 = r4.f9227h
            r15.c(r1)
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r15 = r4.f9230k
            r15.postValue(r1)
            r7.acquire()
            goto L10f
        Le3:
            r5 = r0
            java.util.Iterator r15 = r6.iterator()
        Le8:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L10c
            java.lang.Object r0 = r15.next()
            r10 = r0
            java.lang.String r10 = (java.lang.String) r10
            J6.r r0 = r5.f9176e
            long r11 = r0.a(r10)
            if (r8 == 0) goto L103
            java.lang.String r0 = r8.getId()
        L101:
            r13 = r0
            goto L105
        L103:
            r0 = 0
            goto L101
        L105:
            J6.e r9 = r4.f9225f
            r14 = 0
            r9.b(r10, r11, r13, r14)
            goto Le8
        L10c:
            r4.e()
        L10f:
            return
        L110:
            J4.R1 r0 = (J4.R1) r0
            J4.k<K4.B$b> r15 = r0.l
            J4.q2$e r2 = (J4.C1452q2.e) r2
            r3 = 50002(0xc352, float:7.0068E-41)
            boolean r15 = r15.m(r2, r3)
            if (r15 != 0) goto L120
            goto L13d
        L120:
            J4.b2 r15 = r0.f8243x
            J4.q2$e r0 = r15.z(r2)
            J4.A1$b$b r3 = r15.f8440H
            J4.A1$b r4 = r15.f8439G
            java.lang.String r1 = (java.lang.String) r1
            Zf.o r0 = r3.q(r4, r0, r1)
            J4.Z1 r3 = new J4.Z1
            r3.<init>(r15, r2, r1)
            J4.U1 r1 = new J4.U1
            r1.<init>(r15)
            r0.o(r3, r1)
        L13d:
            return
    }
}
