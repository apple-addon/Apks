package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialUpsellFragment f50274a;

    public t(com.apple.android.music.social.fragments.SocialUpsellFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f50274a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r5.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L80
        L19:
            com.apple.android.music.social.fragments.SocialUpsellFragment r7 = r7.f50274a
            com.apple.android.music.model.CollectionItemView r8 = r7.f50089a
            r9 = 0
            if (r8 == 0) goto L26
            java.lang.String r8 = r8.getImageUrl()
            r0 = r8
            goto L27
        L26:
            r0 = r9
        L27:
            com.apple.android.music.model.CollectionItemView r8 = r7.f50089a
            if (r8 == 0) goto L2f
            java.lang.String r9 = r8.getTitle()
        L2f:
            r1 = r9
            z0.C0 r8 = r7.f50090b
            java.lang.Object r8 = r8.getValue()
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
            r8 = 804799962(0x2ff845da, float:4.516057E-10)
            r5.P(r8)
            boolean r8 = r5.C(r7)
            java.lang.Object r9 = r5.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto L4d
            if (r9 != r3) goto L56
        L4d:
            Ba.M r9 = new Ba.M
            r8 = 7
            r9.<init>(r7, r8)
            r5.t(r9)
        L56:
            oi.a r9 = (p308oi.a) r9
            r5.J()
            r8 = 804802186(0x2ff84e8a, float:4.5166743E-10)
            r5.P(r8)
            boolean r8 = r5.C(r7)
            java.lang.Object r4 = r5.A()
            if (r8 != 0) goto L6d
            if (r4 != r3) goto L76
        L6d:
            Ba.N r4 = new Ba.N
            r8 = 6
            r4.<init>(r7, r8)
            r5.t(r4)
        L76:
            oi.a r4 = (p308oi.a) r4
            r5.J()
            r6 = 0
            r3 = r9
            p057cb.l1.b(r0, r1, r2, r3, r4, r5, r6)
        L80:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
