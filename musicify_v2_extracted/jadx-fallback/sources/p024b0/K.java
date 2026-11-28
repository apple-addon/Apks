package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34279b;

    public /* synthetic */ K(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f34278a = r2
            r0.f34279b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            z0.t0 r0 = r1.f34279b
            int r1 = r1.f34278a
            switch(r1) {
                case 0: goto L19;
                case 1: goto Lf;
                default: goto L7;
            }
        L7:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            float r1 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L19:
            if (r0 == 0) goto L22
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            goto L23
        L22:
            r1 = 0
        L23:
            return r1
    }
}
