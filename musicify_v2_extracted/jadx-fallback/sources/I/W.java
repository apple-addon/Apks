package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements C3.C1004w.a, C3.InterfaceC0997o, Tf.e, O3.v, Dh.e, com.airbnb.epoxy.AbstractC3245w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6685a;

    public /* synthetic */ W(int r1) {
            r0 = this;
            r0.f6685a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ W(J3.InterfaceC1328b.a r1, java.lang.String r2, long r3, long r5) {
            r0 = this;
            r1 = 1
            r0.f6685a = r1
            r0.<init>()
            return
    }

    public static int a(int r0, int r1, int r2) {
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            int r0 = r0 * r2
            return r0
    }

    public static java.lang.String c(p506z0.C6994q r0, int r1, int r2, p506z0.C6994q r3, boolean r4) {
            r0.P(r1)
            java.lang.String r1 = O1.q.s(r3, r2)
            r0.Y(r4)
            return r1
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f6685a
            switch(r0) {
                case 2: goto L12;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.common.activity.PlayerActivity$m r0 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
            return
        La:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            int r0 = com.apple.android.music.social.activities.SocialWebActivity.f50024X0
            r1.getMessage()
            return
        L12:
            J4.n4 r1 = (J4.n4) r1
            r1.G()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            L3.m r1 = (L3.m) r1
            r1.l()
            R3.T r0 = r1.f11517l0
            A6.m r1 = new A6.m
            r1.<init>()
            Uf.l0 r0 = r0.f16697b
            java.util.AbstractList r0 = Uf.S.a(r1, r0)
            Uf.E r0 = Uf.E.y(r0)
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.r(r1, r2, r3)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
