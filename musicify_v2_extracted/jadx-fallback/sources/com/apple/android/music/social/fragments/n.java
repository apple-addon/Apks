package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment f50131a;

    public n(com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f50131a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r0 = 7
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L1b
            boolean r9 = r6.j()
            if (r9 != 0) goto L16
            goto L1b
        L16:
            r6.I()
            goto L116
        L1b:
            int r9 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r8 = r8.f50131a
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r9 = r8.r1()
            androidx.lifecycle.H r9 = r9.getUiState()
            com.apple.android.music.social.viewmodel.b$c r10 = com.apple.android.music.social.viewmodel.b.c.f50512a
            r1 = 48
            z0.t0 r9 = com.apple.android.music.library3.librarypin.j.f(r9, r10, r6, r1)
            java.lang.Object r10 = r9.getValue()
            com.apple.android.music.social.viewmodel.b r10 = (com.apple.android.music.social.viewmodel.b) r10
            r1 = 965481255(0x398c1327, float:2.671715E-4)
            r6.P(r1)
            boolean r1 = r6.O(r9)
            boolean r2 = r6.C(r8)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            r4 = 0
            if (r1 != 0) goto L4f
            if (r2 != r3) goto L57
        L4f:
            com.apple.android.music.social.fragments.l r2 = new com.apple.android.music.social.fragments.l
            r2.<init>(r8, r9, r4)
            r6.t(r2)
        L57:
            oi.p r2 = (p308oi.p) r2
            r6.J()
            p506z0.V.g(r10, r2, r6)
            java.lang.Object r10 = r9.getValue()
            com.apple.android.music.social.viewmodel.b r10 = (com.apple.android.music.social.viewmodel.b) r10
            r1 = 965495177(0x398c4989, float:2.675767E-4)
            r6.P(r1)
            boolean r1 = r6.O(r9)
            boolean r2 = r6.C(r8)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L7c
            if (r2 != r3) goto L84
        L7c:
            com.apple.android.music.social.fragments.m r2 = new com.apple.android.music.social.fragments.m
            r2.<init>(r8, r9, r4)
            r6.t(r2)
        L84:
            oi.p r2 = (p308oi.p) r2
            r6.J()
            p506z0.V.g(r10, r2, r6)
            java.lang.Object r9 = r9.getValue()
            r1 = r9
            com.apple.android.music.social.viewmodel.b r1 = (com.apple.android.music.social.viewmodel.b) r1
            r9 = 965504291(0x398c6d23, float:2.6784194E-4)
            r6.P(r9)
            boolean r9 = r6.C(r8)
            java.lang.Object r10 = r6.A()
            if (r9 != 0) goto La5
            if (r10 != r3) goto Lad
        La5:
            Sb.w1 r10 = new Sb.w1
            r10.<init>(r8, r0)
            r6.t(r10)
        Lad:
            r2 = r10
            oi.a r2 = (p308oi.a) r2
            r6.J()
            r9 = 965507212(0x398c788c, float:2.6792695E-4)
            r6.P(r9)
            boolean r9 = r6.C(r8)
            java.lang.Object r10 = r6.A()
            if (r9 != 0) goto Lc5
            if (r10 != r3) goto Lce
        Lc5:
            com.apple.android.music.collection.mediaapi.fragment.g r10 = new com.apple.android.music.collection.mediaapi.fragment.g
            r9 = 5
            r10.<init>(r8, r9)
            r6.t(r10)
        Lce:
            oi.l r10 = (p308oi.l) r10
            r6.J()
            r9 = 965509420(0x398c812c, float:2.679912E-4)
            r6.P(r9)
            boolean r9 = r6.C(r8)
            java.lang.Object r4 = r6.A()
            if (r9 != 0) goto Le5
            if (r4 != r3) goto Led
        Le5:
            I.t0 r4 = new I.t0
            r4.<init>(r8, r0)
            r6.t(r4)
        Led:
            oi.l r4 = (p308oi.l) r4
            r6.J()
            r9 = 965511719(0x398c8a27, float:2.6805812E-4)
            r6.P(r9)
            boolean r9 = r6.C(r8)
            java.lang.Object r5 = r6.A()
            if (r9 != 0) goto L104
            if (r5 != r3) goto L10c
        L104:
            I.x0 r5 = new I.x0
            r5.<init>(r8, r0)
            r6.t(r5)
        L10c:
            oi.a r5 = (p308oi.a) r5
            r6.J()
            r7 = 0
            r3 = r10
            p057cb.C3177n0.e(r1, r2, r3, r4, r5, r6, r7)
        L116:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
