package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25515a;

    public /* synthetic */ i(int r1) {
            r0 = this;
            r0.f25515a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f25515a
            switch(r1) {
                case 0: goto L11;
                case 1: goto L8;
                default: goto L5;
            }
        L5:
            z1.X r1 = p331q0.i1.f69199a
            return r1
        L8:
            float r1 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            return r1
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "No default size"
            r1.<init>(r0)
            throw r1
    }
}
