package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements J4.C1391e1.c, C3.InterfaceC0997o, Dh.e, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8337c;

    public /* synthetic */ X0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8335a = r2
            r0.f8336b = r1
            r0.f8337c = r3
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f8335a
            switch(r0) {
                case 1: goto L5b;
                default: goto L5;
            }
        L5:
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r0 = r10.f8336b
            com.apple.android.music.common.O r0 = (com.apple.android.music.common.O) r0
            com.apple.android.music.model.CollectionItemView r1 = r0.f40600d
            long r2 = r1.getPersistentId()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r11 = r11.get(r2)
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto L53
            java.util.Iterator r11 = r11.iterator()
        L21:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r11.next()
            v6.a$a r2 = (p434v6.a.C0853a) r2
            com.apple.android.music.common.K r3 = new com.apple.android.music.common.K
            r3.<init>()
            long r4 = r2.f77398d
            r3.f40487a = r4
            com.apple.android.music.model.ArtworkVariantType r6 = r0.f40599c
            r3.f40494h = r6
            long r6 = r2.f77399e
            r8 = 0
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 == 0) goto L45
            r3.f40493g = r6
            goto L47
        L45:
            r3.f40493g = r4
        L47:
            r1.getId()
            r2 = 1
            r3.f40489c = r2
            java.util.ArrayList r2 = r0.f40601e
            r2.add(r3)
            goto L21
        L53:
            java.lang.Object r10 = r10.f8337c
            java.util.concurrent.CountDownLatch r10 = (java.util.concurrent.CountDownLatch) r10
            r10.countDown()
            return
        L5b:
            R3.z r11 = (R3.z) r11
            java.lang.Object r0 = r10.f8336b
            R3.z$a r0 = (R3.z.a) r0
            int r1 = r0.f16842a
            java.lang.Object r10 = r10.f8337c
            R3.t r10 = (R3.C1869t) r10
            R3.v$b r0 = r0.f16843b
            r11.l(r1, r0, r10)
            return
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3) {
            r1 = this;
            com.apple.android.music.Y0 r2 = (com.apple.android.music.Y0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8336b
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r1.f8337c
            com.apple.android.music.search2.SearchLandingEpoxyController r1 = (com.apple.android.music.search2.SearchLandingEpoxyController) r1
            com.apple.android.music.search2.SearchLandingEpoxyController.d(r0, r1, r2, r3)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r4, int r5) {
            r3 = this;
            java.lang.Object r0 = r3.f8336b
            J4.e1 r0 = (J4.C1391e1) r0
            int r1 = r0.x0()
            r2 = 1
            java.lang.Object r3 = r3.f8337c
            z3.w r3 = (p509z3.C7059w) r3
            android.os.Bundle r3 = r3.d(r1, r2)
            J4.z1 r0 = r0.f8499c
            r4.e1(r0, r5, r3)
            return
    }
}
