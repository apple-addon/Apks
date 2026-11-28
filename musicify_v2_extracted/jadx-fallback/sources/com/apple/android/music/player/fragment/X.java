package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46722a;

    public X(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46722a = r1
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
            r6 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r6 = r6.f46722a
            q8.X4 r7 = r6.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r7 = r7.f71518r0
            r7.dispatchTouchEvent(r8)
            int r7 = r8.getActionMasked()
            r0 = 2
            if (r7 != r0) goto L100
            q8.X4 r6 = r6.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r6 = r6.f71518r0
            float r7 = r8.getY()
            boolean r8 = r6.l
            if (r8 == 0) goto L100
            boolean r8 = r6.f42512x
            if (r8 == 0) goto L100
            Ba.c0 r8 = new Ba.c0
            r0 = 7
            r8.<init>(r6, r0)
            int r0 = r6.getPaddingTop()
            float r0 = (float) r0
            float r7 = r7 - r0
            float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42494h0
            java.lang.String r3 = "]"
            java.lang.String r4 = "number: "
            r5 = 0
            if (r1 <= 0) goto L85
            int r1 = r6.getPaddingTop()
            float r1 = (float) r1
            float r1 = r1 + r5
            r6.setPivotY(r1)
            float r2 = r2 + r0
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 <= 0) goto L48
            r7 = r2
        L48:
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 > 0) goto L5c
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 > 0) goto L5c
            float r7 = r7 - r0
            float r2 = r2 - r0
            float r7 = r7 / r2
            java.lang.Float r6 = java.lang.Float.valueOf(r7)
            r8.invoke(r6)
            goto L100
        L5c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            r6.append(r7)
            java.lang.String r7 = " is not within range ["
            r6.append(r7)
            r6.append(r0)
            java.lang.String r7 = ", "
            r6.append(r7)
            r6.append(r2)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L85:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 >= 0) goto Lcf
            int r1 = r6.getPaddingTop()
            float r1 = (float) r1
            float r0 = r0 + r1
            r6.setPivotY(r0)
            float r6 = java.lang.Math.abs(r7)
            int r7 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r7 <= 0) goto L9b
            r6 = r2
        L9b:
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 > 0) goto Lae
            int r7 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r7 > 0) goto Lae
            float r6 = r6 - r5
            float r2 = r2 - r5
            float r6 = r6 / r2
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r8.invoke(r6)
            goto L100
        Lae:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r4)
            r7.append(r6)
            java.lang.String r6 = " is not within range [0.0, "
            r7.append(r6)
            r7.append(r2)
            r7.append(r3)
            java.lang.String r6 = r7.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        Lcf:
            q8.eg r7 = r6.f42506e
            com.google.android.material.card.MaterialCardView r8 = r7.f72270X
            float r8 = r8.getRadius()
            float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42489c0
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 != 0) goto Lde
            goto Le3
        Lde:
            com.google.android.material.card.MaterialCardView r7 = r7.f72270X
            r7.setRadius(r0)
        Le3:
            float r7 = r6.getScaleX()
            r8 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto Lee
            goto Lf1
        Lee:
            r6.setScaleX(r8)
        Lf1:
            float r7 = r6.getScaleY()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto Lfa
            goto Lfd
        Lfa:
            r6.setScaleY(r8)
        Lfd:
            r6.resetPivot()
        L100:
            r6 = 1
            return r6
    }
}
