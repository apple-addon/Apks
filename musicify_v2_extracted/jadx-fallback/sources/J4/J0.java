package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements J4.C1391e1.c, J4.G2.e, com.airbnb.epoxy.e0, Ve.InterfaceC2603f, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8147b;

    public /* synthetic */ J0(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8146a = r1
            r0.f8147b = r2
            r0.<init>()
            return
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.f8146a
            J4.r4 r0 = (J4.r4) r0
            java.lang.Object r1 = r1.f8147b
            android.os.Bundle r1 = (android.os.Bundle) r1
            r2.e(r3, r0, r1)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r5, int r6) {
            r4 = this;
            java.lang.Object r0 = r4.f8146a
            J4.e1 r0 = (J4.C1391e1) r0
            r0.getClass()
            java.lang.Object r4 = r4.f8147b
            z3.E r4 = (p509z3.E) r4
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = p509z3.E.f86452e
            float r3 = r4.f86454a
            r1.putFloat(r2, r3)
            java.lang.String r2 = p509z3.E.f86453f
            float r4 = r4.f86455b
            r1.putFloat(r2, r4)
            J4.z1 r4 = r0.f8499c
            r5.O(r4, r6, r1)
            return
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, android.view.View r9, int r10) {
            r6 = this;
            r2 = r7
            com.apple.android.music.M r2 = (com.apple.android.music.M) r2
            r3 = r8
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r7 = r6.f8146a
            r0 = r7
            Q7.e r0 = (Q7.e) r0
            java.lang.Object r6 = r6.f8147b
            r1 = r6
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r1
            r4 = r9
            r5 = r10
            com.apple.android.music.library2.LibraryMainContentEpoxyController.c(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8146a
            com.apple.android.music.concerts.ConcertHubViewModel r0 = (com.apple.android.music.concerts.ConcertHubViewModel) r0
            java.lang.Object r1 = r1.f8147b
            Pe.a r1 = (Pe.C1817a) r1
            com.apple.android.music.concerts.ConcertHubViewModel.e(r0, r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.S r1 = (com.apple.android.music.S) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            r1 = 0
            if (r2 == 0) goto La
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto Lb
        La:
            r2 = r1
        Lb:
            boolean r3 = r2 instanceof p338q8.AbstractC6207y2
            if (r3 == 0) goto L12
            r1 = r2
            q8.y2 r1 = (p338q8.AbstractC6207y2) r1
        L12:
            if (r1 == 0) goto L30
            java.lang.Object r2 = r0.f8146a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.String r2 = r2.getId()
            java.lang.Object r0 = r0.f8147b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r0 = r0.getId()
            java.lang.String r0 = A.c.d(r2, r0)
            r2 = 2131363690(0x7f0a076a, float:1.8347196E38)
            android.view.View r1 = r1.f30564d
            r1.setTag(r2, r0)
        L30:
            return
    }
}
