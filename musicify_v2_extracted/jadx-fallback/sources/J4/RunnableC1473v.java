package J4;

/* JADX INFO: renamed from: J4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1473v implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9062c;

    public /* synthetic */ RunnableC1473v(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9060a = r2
            r0.f9061b = r1
            r0.f9062c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f9060a
            switch(r0) {
                case 0: goto L47;
                case 1: goto L2d;
                case 2: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f9061b
            com.google.firebase.messaging.FirebaseMessaging r0 = (com.google.firebase.messaging.FirebaseMessaging) r0
            java.lang.Object r4 = r4.f9062c
            Ve.l r4 = (Ve.l) r4
            com.google.firebase.messaging.FirebaseMessaging.e(r0, r4)
            return
        L11:
            java.lang.Object r0 = r4.f9062c
            q8.zb r0 = (p338q8.AbstractC6233zb) r0
            com.apple.android.music.common.views.CustomTextView r1 = r0.f74065g0
            int r1 = r1.getLineCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r4 = r4.f9061b
            com.apple.android.music.listennow.ListenNowEpoxyController$y r4 = (com.apple.android.music.listennow.ListenNowEpoxyController.C3749y) r4
            r4.f45056a = r1
            java.lang.Integer r1 = r4.f45057b
            if (r1 == 0) goto L2c
            r4.a(r0)
        L2c:
            return
        L2d:
            java.lang.Object r0 = r4.f9061b
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r0 = r0.f8083g
            java.lang.Object r4 = r4.f9062c
            J4.q2$e r4 = (J4.C1452q2.e) r4
            J4.w1 r1 = new J4.w1
            r1.<init>()
            D9.o r1 = J4.i4.R3(r1)
            r2 = 1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.P3(r4, r3, r2, r1)
            return
        L47:
            java.lang.Object r0 = r4.f9061b
            C3.o r0 = (C3.InterfaceC0997o) r0
            java.lang.Object r4 = r4.f9062c
            J4.x$a r4 = (J4.C1483x.a) r4
            r0.accept(r4)
            return
    }
}
