package I;

/* JADX INFO: renamed from: I.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1275y0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6941c;

    public /* synthetic */ C1275y0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6939a = r2
            r0.f6940b = r1
            r0.f6941c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f6939a
            switch(r0) {
                case 0: goto L6e;
                case 1: goto L57;
                case 2: goto L48;
                case 3: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L16
            bi.x r5 = p042bi.x.f36258a
            java.lang.Object r0 = r4.f6940b
            xa.b r0 = (p475xa.b) r0
            java.lang.Object r4 = r4.f6941c
            androidx.paging.e0$c r4 = (androidx.paging.e0.c) r4
            r0.j(r4, r5)
        L16:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L19:
            android.app.PendingIntent r5 = (android.app.PendingIntent) r5
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r4.f6940b
            h.c r0 = (p152h.c) r0
            if (r0 == 0) goto L45
            r1 = 0
            android.content.IntentSender r5 = r5.getIntentSender()     // Catch: java.lang.Exception -> L3a
            java.lang.String r2 = "pendingIntent.intentSender"
            kotlin.jvm.internal.l.f(r5, r2)     // Catch: java.lang.Exception -> L3a
            h.j r2 = new h.j     // Catch: java.lang.Exception -> L3a
            r3 = 0
            r2.<init>(r5, r1, r3, r3)     // Catch: java.lang.Exception -> L3a
            r0.a(r2, r1)     // Catch: java.lang.Exception -> L3a
            goto L45
        L3a:
            java.lang.Object r4 = r4.f6941c
            com.apple.android.music.utils.y r4 = (com.apple.android.music.utils.C4184y) r4
            com.apple.android.music.commerce.WebViewModel$b$b r4 = r4.f51465c
            if (r4 == 0) goto L45
            r4.a(r1)
        L45:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L48:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r0 = r4.f6940b
            com.apple.android.music.listennow.ListenNowRoomViewModel r0 = (com.apple.android.music.listennow.ListenNowRoomViewModel) r0
            java.lang.Object r4 = r4.f6941c
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            kotlin.Unit r4 = com.apple.android.music.listennow.ListenNowRoomViewModel.c(r0, r4, r5)
            return r4
        L57:
            o5.a r5 = (p295o5.a) r5
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r4.f6940b
            U5.u r0 = (U5.C2446u) r0
            U5.u$a r0 = r0.f22160b
            java.lang.Object r4 = r4.f6941c
            U5.s r4 = (U5.C2444s) r4
            r0.insert(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L6e:
            z0.S r5 = (p506z0.S) r5
            Nj.I r5 = Nj.I.UNDISPATCHED
            I.C0$e r0 = new I.C0$e
            java.lang.Object r1 = r4.f6941c
            I.C0 r1 = (I.C0) r1
            r2 = 0
            r0.<init>(r1, r2)
            r1 = 1
            java.lang.Object r4 = r4.f6940b
            Nj.G r4 = (Nj.G) r4
            Nj.C1699g.c(r4, r2, r5, r0, r1)
            I.C0$f r4 = new I.C0$f
            r4.<init>()
            return r4
    }
}
