package I6;

/* JADX INFO: renamed from: I6.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1323t implements G6.k, J4.C1391e1.c, Dh.g, Dh.e, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7344b;

    public /* synthetic */ C1323t(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7343a = r2
            r0.f7344b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7343a
            switch(r0) {
                case 3: goto L3d;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r0 = r2 instanceof com.apple.android.music.model.ServerException
            java.lang.Object r1 = r1.f7344b
            com.apple.android.music.utils.y r1 = (com.apple.android.music.utils.C4184y) r1
            if (r0 == 0) goto L37
            com.apple.android.music.model.ServerException r2 = (com.apple.android.music.model.ServerException) r2
            int r2 = r2.getErrorCode()
            r0 = -50000(0xffffffffffff3cb0, float:NaN)
            if (r0 != r2) goto L28
            int r0 = r1.f51471i
            if (r0 != 0) goto L28
            r1.c()
            int r2 = r1.f51471i
            int r2 = r2 + 1
            r1.f51471i = r2
            goto L3c
        L28:
            if (r2 == 0) goto L2f
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L31
        L2f:
            java.lang.String r2 = ""
        L31:
            com.apple.android.music.utils.y$c r0 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r1.e(r0, r2)
            goto L3c
        L37:
            com.apple.android.music.utils.y$c r2 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r1.d(r2)
        L3c:
            return
        L3d:
            java.lang.Object r1 = r1.f7344b
            com.apple.android.music.connect.activity.UserFollowViewModel r1 = (com.apple.android.music.connect.activity.UserFollowViewModel) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            com.apple.android.music.connect.activity.UserFollowViewModel.b(r1, r2)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r10) {
            r9 = this;
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r9 = r9.f7344b
            r1 = r9
            com.apple.android.music.common.N r1 = (com.apple.android.music.common.N) r1
            r1.getClass()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.util.Iterator r0 = r10.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L49
            java.lang.Object r2 = r0.next()
            com.apple.android.music.common.K r2 = (com.apple.android.music.common.K) r2
            int r3 = r2.f40489c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r9.containsKey(r3)
            if (r3 != 0) goto L39
            int r3 = r2.f40489c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r9.put(r3, r4)
        L39:
            int r3 = r2.f40489c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r9.get(r3)
            java.util.List r3 = (java.util.List) r3
            r3.add(r2)
            goto L13
        L49:
            java.util.concurrent.CountDownLatch r5 = new java.util.concurrent.CountDownLatch
            int r0 = r9.size()
            r5.<init>(r0)
            java.util.Set r0 = r9.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L5a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r3 = r0.iterator()
        L7f:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L95
            java.lang.Object r7 = r3.next()
            com.apple.android.music.common.K r7 = (com.apple.android.music.common.K) r7
            long r7 = r7.f40487a
            M6.d r7 = F9.o.h(r2, r7)
            r4.add(r7)
            goto L7f
        L95:
            r10.size()
            r9.size()
            boolean r3 = F9.o.t()
            r2 = r0
            com.apple.android.music.common.L r0 = new com.apple.android.music.common.L
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.common.K r2 = (com.apple.android.music.common.K) r2
            boolean r2 = r2.f40491e
            zh.m r2 = com.apple.android.music.common.N.z(r4, r2)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            Ea.l r7 = new Ea.l
            r8 = 1
            r7.<init>(r4, r8, r5)
            r3.f40435a = r7
            com.apple.android.music.common.D0$a r3 = r3.a()
            r2.j(r0, r3)
            goto L5a
        Lc7:
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> Lcf
            r0 = 10
            r5.await(r0, r9)     // Catch: java.lang.InterruptedException -> Lcf
            goto Ld4
        Lcf:
            r0 = move-exception
            r9 = r0
            r9.printStackTrace()
        Ld4:
            java.util.List r10 = (java.util.List) r10
            Ih.j r9 = new Ih.j
            java.util.List r10 = (java.util.List) r10
            r9.<init>(r10)
            return r9
    }

    @Override // G6.k
    public void b(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3) {
            r2 = this;
            java.lang.Object r2 = r2.f7344b
            I6.u r2 = (I6.C1324u) r2
            r2.getClass()
            r0 = r3
            y6.b r0 = (p492y6.b) r0
            double r0 = r0.f84880d
            r2.x(r3)
            return
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            java.lang.Object r0 = r0.f7344b
            c8.b r0 = (p054c8.b) r0
            com.apple.android.music.listennow.ListenNowEpoxyController.v(r0, r1, r2)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f7344b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.e0(r0, r2)
            return
    }
}
