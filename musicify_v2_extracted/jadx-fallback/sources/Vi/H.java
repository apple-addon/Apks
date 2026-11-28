package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24256b;

    public /* synthetic */ H(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24255a = r2
            r0.f24256b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = r7.f24256b
            int r7 = r7.f24255a
            switch(r7) {
                case 0: goto Lb6;
                default: goto L7;
            }
        L7:
            android.view.View r8 = (android.view.View) r8
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r0
            q8.X4 r7 = r0.f46566l0
            q8.T0 r7 = r7.f71514n0
            com.google.android.material.card.MaterialCardView r7 = r7.f71144X
            Bf.j r1 = r7.getShapeAppearanceModel()
            Bf.f r1 = r1.f1358k
            boolean r2 = r1 instanceof V7.a
            r3 = 0
            if (r2 == 0) goto L22
            r4 = r1
            V7.a r4 = (V7.a) r4
            float r4 = r4.f23513b
            goto L2d
        L22:
            boolean r4 = r1 instanceof com.apple.android.music.profiles.C4010b
            if (r4 == 0) goto L2c
            r4 = r1
            com.apple.android.music.profiles.b r4 = (com.apple.android.music.profiles.C4010b) r4
            float r4 = r4.f47699a
            goto L2d
        L2c:
            r4 = r3
        L2d:
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto Lb3
            android.content.res.Resources r3 = r8.getResources()
            r4 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r3 = r3.getBoolean(r4)
            int r4 = r8.getWidth()
            int r5 = r8.getPaddingStart()
            int r4 = r4 - r5
            int r5 = r8.getPaddingEnd()
            int r4 = r4 - r5
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r5 = r8.getPaddingStart()
            float r5 = (float) r5
            float r4 = r4 + r5
            android.view.ViewGroup$LayoutParams r5 = r8.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L65
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r5 = r5.getMarginStart()
            goto L66
        L65:
            r5 = 0
        L66:
            float r5 = (float) r5
            float r4 = r4 + r5
            if (r3 != 0) goto L81
            android.view.ViewParent r8 = r8.getParent()
            android.view.View r8 = (android.view.View) r8
            int r3 = r8.getWidth()
            int r5 = r8.getPaddingStart()
            int r3 = r3 - r5
            int r8 = r8.getPaddingEnd()
            int r3 = r3 - r8
            float r8 = (float) r3
            float r4 = r8 - r4
        L81:
            Bf.j r8 = r7.getShapeAppearanceModel()
            Bf.c r8 = r8.f1354g
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            float r8 = r8.a(r3)
            q8.X4 r0 = r0.f46566l0
            q8.T0 r0 = r0.f71514n0
            android.widget.FrameLayout r0 = r0.f71146Z
            int r0 = r0.getPaddingRight()
            float r4 = r4 - r8
            float r8 = (float) r0
            float r4 = r4 - r8
            if (r2 == 0) goto La4
            V7.a r1 = (V7.a) r1
            r1.f23513b = r4
            goto Lac
        La4:
            boolean r8 = r1 instanceof com.apple.android.music.profiles.C4010b
            if (r8 == 0) goto Lac
            com.apple.android.music.profiles.b r1 = (com.apple.android.music.profiles.C4010b) r1
            r1.f47699a = r4
        Lac:
            Bf.j r8 = r7.getShapeAppearanceModel()
            r7.setShapeAppearanceModel(r8)
        Lb3:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lb6:
            Vi.Z$a$a r8 = (Vi.Z.a.C0253a) r8
            java.lang.String r7 = "$this$function"
            kotlin.jvm.internal.l.g(r8, r7)
            Vi.h r7 = Vi.Q.f24269b
            Vi.h[] r7 = new Vi.C2611h[]{r7}
            java.lang.String r0 = (java.lang.String) r0
            r8.a(r0, r7)
            lj.c r7 = p249lj.c.BOOLEAN
            r8.c(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
