package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50133b;

    public /* synthetic */ o(int r1, p308oi.a r2) {
            r0 = this;
            r1 = 1
            r0.f50132a = r1
            r0.<init>()
            r0.f50133b = r2
            return
    }

    public /* synthetic */ o(com.apple.android.music.social.fragments.SocialProfileFragment r2) {
            r1 = this;
            r0 = 0
            r1.f50132a = r0
            r1.<init>()
            r1.f50133b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Object r0 = r2.f50133b
            r1 = 1
            int r2 = r2.f50132a
            switch(r2) {
                case 0: goto L1b;
                default: goto L8;
            }
        L8:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            int r2 = com.apple.android.music.library3.librarypin.o.m(r1)
            oi.a r0 = (p308oi.a) r0
            p162hb.n.a(r0, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            java.lang.String r3 = (java.lang.String) r3
            android.os.Bundle r4 = (android.os.Bundle) r4
            int r2 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            java.lang.String r2 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "bundle"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "social_edit_profile_deleted"
            boolean r2 = r4.getBoolean(r2)
            com.apple.android.music.social.fragments.SocialProfileFragment r0 = (com.apple.android.music.social.fragments.SocialProfileFragment) r0
            if (r2 == 0) goto L3d
            O4.w r2 = E1.M.g(r0)
            r2.f()
            goto L44
        L3d:
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r0.t1()
            r2.reload(r1)
        L44:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
