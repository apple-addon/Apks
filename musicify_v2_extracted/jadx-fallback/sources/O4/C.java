package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14598b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14597a = r2
            r0.f14598b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r9.f14598b
            int r9 = r9.f14597a
            switch(r9) {
                case 0: goto L14a;
                case 1: goto L134;
                case 2: goto L124;
                case 3: goto L11d;
                case 4: goto Lf7;
                case 5: goto Lea;
                case 6: goto L1d;
                default: goto L9;
            }
        L9:
            float r9 = p466x0.G0.f82516f
            float r0 = p466x0.G0.f82517g
            x0.G0$b r2 = (x0.G0.b) r2
            float r1 = r2.invoke()
            float r9 = O1.q.m(r9, r0, r1)
            O1.f r0 = new O1.f
            r0.<init>(r9)
            return r0
        L1d:
            q0.j r2 = (p331q0.C5765j) r2
            z0.C0 r9 = r2.f69209i
            java.lang.Object r9 = r9.getValue()
            if (r9 != 0) goto Le9
            z0.z0 r9 = r2.f69207g
            float r9 = r9.a()
            boolean r3 = java.lang.Float.isNaN(r9)
            z0.C0 r4 = r2.f69205e
            if (r3 != 0) goto Le5
            java.lang.Object r3 = r4.getValue()
            q0.J r4 = r2.b()
            float r5 = r4.c(r3)
            Ck.h0 r6 = r2.f69202b
            java.lang.Object r6 = r6.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 != 0) goto L53
            goto Le1
        L53:
            boolean r8 = java.lang.Float.isNaN(r5)
            if (r8 == 0) goto L5b
            goto Le1
        L5b:
            Sb.N2 r2 = r2.f69201a
            if (r7 >= 0) goto L9a
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 < 0) goto L6c
            java.lang.Object r9 = r4.a(r9, r1)
            kotlin.jvm.internal.l.d(r9)
            goto Le9
        L6c:
            java.lang.Object r0 = r4.a(r9, r1)
            kotlin.jvm.internal.l.d(r0)
            float r1 = r4.c(r0)
            float r1 = r1 - r5
            float r1 = java.lang.Math.abs(r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object r1 = r2.invoke(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = java.lang.Math.abs(r1)
            float r1 = r1 + r5
            float r1 = java.lang.Math.abs(r1)
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 >= 0) goto L98
            goto Le1
        L98:
            r9 = r0
            goto Le9
        L9a:
            float r1 = -r6
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r6 = 0
            if (r1 > 0) goto La8
            java.lang.Object r9 = r4.a(r9, r6)
            kotlin.jvm.internal.l.d(r9)
            goto Le9
        La8:
            java.lang.Object r1 = r4.a(r9, r6)
            kotlin.jvm.internal.l.d(r1)
            float r4 = r4.c(r1)
            float r4 = r5 - r4
            float r4 = java.lang.Math.abs(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object r2 = r2.invoke(r4)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = java.lang.Math.abs(r2)
            float r5 = r5 - r2
            float r2 = java.lang.Math.abs(r5)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto Ldd
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 >= 0) goto Le3
            goto Le1
        Ldd:
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 <= 0) goto Le3
        Le1:
            r9 = r3
            goto Le9
        Le3:
            r9 = r1
            goto Le9
        Le5:
            java.lang.Object r9 = r4.getValue()
        Le9:
            return r9
        Lea:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.String r9 = r2.getMessage()
            java.lang.String r0 = "accept: onclick setSocialProfileAdditionalSettings error "
            java.lang.String r9 = A.b.e(r0, r9)
            return r9
        Lf7:
            int r9 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r9 = "is.fragment.standalone"
            r5.putBoolean(r9, r1)
            java.lang.String r9 = "pageContext"
            java.lang.String r0 = "Profile"
            r5.putString(r9, r0)
            O4.w r3 = E1.M.g(r2)
            r6 = 0
            r7 = 0
            r4 = 2131364363(0x7f0a0a0b, float:1.834856E38)
            r8 = 12
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L11d:
            com.apple.android.music.radio2.w r2 = (com.apple.android.music.radio2.w) r2
            kotlin.Unit r9 = com.apple.android.music.radio2.w.v1(r2)
            return r9
        L124:
            androidx.lifecycle.MediatorLiveData r9 = new androidx.lifecycle.MediatorLiveData
            r9.<init>()
            com.apple.android.music.commerce.fragments.e r0 = new com.apple.android.music.commerce.fragments.e
            com.apple.android.music.listennow.RecommendationHelper r2 = (com.apple.android.music.listennow.RecommendationHelper) r2
            r0.<init>(r2, r1)
            r9.observeForever(r0)
            return r9
        L134:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.B r9 = new com.apple.android.music.collection.mediaapi.fragment.B
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r2.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r2.B1()
            u3.a r1 = androidx.lifecycle.c0.a(r1)
            r9.<init>(r0, r1)
            return r9
        L14a:
            O4.E r2 = (O4.E) r2
            java.lang.Object r9 = r2.l
            java.lang.Object r9 = r9.getValue()
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L15e
            Gj.n r0 = new Gj.n
            Gj.q r1 = Gj.q.IGNORE_CASE
            r0.<init>(r9, r1)
            goto L15f
        L15e:
            r0 = 0
        L15f:
            return r0
    }
}
