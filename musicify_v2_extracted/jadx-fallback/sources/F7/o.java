package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4012b;

    public /* synthetic */ o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4011a = r2
            r0.f4012b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f4012b
            int r7 = r7.f4011a
            switch(r7) {
                case 0: goto L85;
                case 1: goto L6f;
                case 2: goto L5d;
                case 3: goto L47;
                case 4: goto L3e;
                case 5: goto L32;
                case 6: goto L1c;
                case 7: goto L12;
                default: goto L7;
            }
        L7:
            z0.q0 r0 = (p506z0.InterfaceC6995q0) r0
            float r7 = r0.a()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        L12:
            int r7 = p453w7.i0.f80492a
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1c:
            U.L r0 = (U.L) r0
            int r7 = r0.h()
            if (r7 != 0) goto L2a
            int r7 = r0.i()
            float r7 = (float) r7
            goto L2d
        L2a:
            r7 = 2139095039(0x7f7fffff, float:3.4028235E38)
        L2d:
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        L32:
            la.v0 r0 = (p242la.C5382v0) r0
            oi.a<kotlin.Unit> r7 = r0.f64200i
            if (r7 == 0) goto L3b
            r7.invoke()
        L3b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L3e:
            androidx.room.a$a r0 = (androidx.room.AbstractC2967a.C0400a) r0
            java.lang.String r7 = ":memory:"
            o5.a r7 = r0.a(r7)
            return r7
        L47:
            int r7 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r0 = (com.apple.android.music.social.fragments.SocialProfileFragment) r0
            O4.w r1 = E1.M.g(r0)
            r4 = 0
            r5 = 0
            r2 = 2131364369(0x7f0a0a11, float:1.8348573E38)
            r3 = 0
            r6 = 14
            M9.p.p(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L5d:
            com.apple.android.music.account.DialogConnectorViewModel r0 = (com.apple.android.music.account.DialogConnectorViewModel) r0
            r0.hideAMSAuthWithType()
            Pj.c r7 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.O r7 = com.apple.android.music.utils.O.f51156a
            com.apple.android.music.utils.W.a(r7)
            r0.cancelAction()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L6f:
            O4.E r0 = (O4.E) r0
            java.lang.String r7 = r0.f14607a
            if (r7 == 0) goto L7f
            Gj.n r0 = O4.E.f14606v
            boolean r7 = r0.e(r7)
            if (r7 == 0) goto L7f
            r7 = 1
            goto L80
        L7f:
            r7 = 0
        L80:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L85:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r0
            Qj.x0 r7 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.c(r0)
            return r7
    }
}
