package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements J4.C1391e1.c, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8274c;

    public /* synthetic */ T0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f8272a = r1
            r0.f8273b = r2
            r0.f8274c = r3
            r0.<init>()
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r9, int r10) {
            r8 = this;
            java.lang.Object r0 = r8.f8272a
            J4.e1 r0 = (J4.C1391e1) r0
            r0.getClass()
            java.lang.Object r1 = r8.f8273b
            J4.r4 r1 = (J4.r4) r1
            android.os.Bundle r5 = r1.b()
            J4.z1 r3 = r0.f8499c
            java.lang.Object r8 = r8.f8274c
            r6 = r8
            android.os.Bundle r6 = (android.os.Bundle) r6
            r7 = 0
            r2 = r9
            r4 = r10
            r2.K1(r3, r4, r5, r6, r7)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.v1 r3 = (com.apple.android.music.v1) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            java.lang.Object r7 = r6.f8272a
            r0 = r7
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.Object r7 = r6.f8273b
            r1 = r7
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = (com.apple.android.music.listennow.ListenNowEpoxyController) r1
            java.lang.Object r6 = r6.f8274c
            r2 = r6
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            r5 = r9
            com.apple.android.music.listennow.ListenNowEpoxyController.o(r0, r1, r2, r3, r4, r5)
            return
    }
}
