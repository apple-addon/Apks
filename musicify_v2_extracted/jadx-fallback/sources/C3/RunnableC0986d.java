package C3;

/* JADX INFO: renamed from: C3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0986d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1719c;

    public /* synthetic */ RunnableC0986d(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1717a = r2
            r0.f1718b = r1
            r0.f1719c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f1717a
            switch(r0) {
                case 0: goto L7d;
                case 1: goto L62;
                case 2: goto L46;
                case 3: goto L3a;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f1718b
            e7.a r0 = (p097e7.a) r0
            java.lang.String r0 = r0.f57124a
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.getGuid()
            if (r0 != 0) goto L21
        L1f:
            java.lang.String r0 = ""
        L21:
            com.apple.mediaservices.amskit.accounts.AccountIdentity r1 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
            r1.<init>(r0)
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r2 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r3 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Removed
            r2.<init>(r3, r1)
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent r1 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$AccountChangedEvent
            r1.<init>(r0, r2)
            java.lang.Object r4 = r4.f1719c
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r4 = (com.apple.mediaservices.amskit.accounts.AccountChangedSubject) r4
            r4.notify2(r1)
            return
        L3a:
            java.lang.Object r0 = r4.f1718b
            com.google.firebase.messaging.ImageDownload r0 = (com.google.firebase.messaging.ImageDownload) r0
            java.lang.Object r4 = r4.f1719c
            Ve.l r4 = (Ve.l) r4
            com.google.firebase.messaging.ImageDownload.a(r0, r4)
            return
        L46:
            java.lang.Object r0 = r4.f1719c
            q8.Bb r0 = (p338q8.Bb) r0
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69641j0
            int r1 = r1.getLineCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r4 = r4.f1718b
            com.apple.android.music.listennow.ListenNowEpoxyController$C r4 = (com.apple.android.music.listennow.ListenNowEpoxyController.C) r4
            r4.f44876a = r1
            java.lang.Integer r1 = r4.f44877b
            if (r1 == 0) goto L61
            r4.a(r0)
        L61:
            return
        L62:
            java.lang.Object r0 = r4.f1718b
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r0 = r0.f8083g
            java.lang.Object r4 = r4.f1719c
            J4.q2$e r4 = (J4.C1452q2.e) r4
            H4.a r1 = new H4.a
            r1.<init>()
            D9.o r1 = J4.i4.R3(r1)
            r2 = 11
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.P3(r4, r3, r2, r1)
            return
        L7d:
            java.lang.Object r0 = r4.f1718b
            C3.f r0 = (C3.C0988f) r0
            T r1 = r0.f1745e
            java.lang.Object r4 = r4.f1719c
            I3.N r4 = (I3.N) r4
            java.lang.Object r4 = r4.apply(r1)
            r0.f1745e = r4
            C3.e r1 = new C3.e
            r2 = 0
            r1.<init>(r0, r2, r4)
            C3.t r4 = r0.f1742b
            android.os.Looper r0 = r4.getLooper()
            java.lang.Thread r0 = r0.getThread()
            boolean r0 = r0.isAlive()
            if (r0 != 0) goto La4
            goto La7
        La4:
            r4.post(r1)
        La7:
            return
    }
}
