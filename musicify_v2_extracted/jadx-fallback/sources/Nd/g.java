package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Pd.b.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13396c;

    public /* synthetic */ g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f13395b = r1
            r0.f13396c = r3
            r0.f13394a = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            com.apple.android.music.model.SocialProfileStatus r4 = (com.apple.android.music.model.SocialProfileStatus) r4
            java.lang.Object r0 = r3.f13395b
            com.apple.android.music.common.r r0 = (com.apple.android.music.common.r) r0
            r0.getClass()
            r1 = 1
            p202ja.T0.n(r1)
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            java.lang.Object r2 = r3.f13396c
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r4 == r1) goto L18
            r2.setSocialProfileFollowStatus(r4)
        L18:
            int r3 = r3.f13394a
            r0.o(r3, r2)
            lh.b r3 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r4 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r0 = W7.d.c.PROFILE_FOLLOW_REQUESTCANCEL
            r4.<init>(r0)
            r3.f(r4)
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r2 = this;
            int r0 = r2.f13394a
            int r0 = r0 + 1
            java.lang.Object r1 = r2.f13395b
            Nd.l r1 = (Nd.l) r1
            Nd.q r1 = r1.f13411d
            java.lang.Object r2 = r2.f13396c
            Hd.l r2 = (Hd.l) r2
            r1.b(r2, r0)
            r2 = 0
            return r2
    }
}
