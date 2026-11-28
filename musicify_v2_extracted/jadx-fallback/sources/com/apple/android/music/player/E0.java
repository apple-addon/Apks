package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 extends p338q8.W2 implements p338q8.InterfaceC5979kb {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.view.animation.DecelerateInterpolator f45950d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView.f f45951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.player.e1 f45952c;

    static {
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r1 = 1067030938(0x3f99999a, float:1.2)
            r0.<init>(r1)
            com.apple.android.music.player.E0.f45950d = r0
            return
    }

    public E0(androidx.recyclerview.widget.RecyclerView.f r1, com.apple.android.music.player.e1 r2) {
            r0 = this;
            r0.<init>()
            r0.f45951b = r1
            r0.f45952c = r2
            return
    }

    @Override // p338q8.W2
    public final void C(android.widget.ImageView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.f45951b
            boolean r2 = r0 instanceof p100ea.a
            if (r2 == 0) goto L13
            ea.a r0 = (p100ea.a) r0
            boolean r0 = r0.f57195k
            if (r0 == 0) goto L13
            r0 = 2131231522(0x7f080322, float:1.8079127E38)
            r1.setImageResource(r0)
            return
        L13:
            r0 = 0
            r1.setImageDrawable(r0)
            return
    }

    public final void P(android.view.View r12, int r13, boolean r14) {
            r11 = this;
            r11 = 1
            r0 = 0
            r1 = 2
            android.view.animation.Animation r2 = r12.getAnimation()
            if (r2 == 0) goto L10
            android.view.animation.Animation r2 = r12.getAnimation()
            r2.cancel()
        L10:
            r2 = 2131362823(0x7f0a0407, float:1.8345437E38)
            android.view.View r2 = r12.findViewById(r2)
            androidx.cardview.widget.CardView r2 = (androidx.cardview.widget.CardView) r2
            if (r2 != 0) goto L1c
            goto L4b
        L1c:
            r3 = 2131362077(0x7f0a011d, float:1.8343924E38)
            android.view.View r3 = r12.findViewById(r3)
            if (r3 == 0) goto L29
            int r3 = r3.getVisibility()
        L29:
            r3 = 2131364068(0x7f0a08e4, float:1.8347963E38)
            java.lang.Object r4 = r12.getTag(r3)
            java.lang.Integer r4 = (java.lang.Integer) r4
            r5 = 2131364067(0x7f0a08e3, float:1.834796E38)
            java.lang.Object r6 = r12.getTag(r5)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r4 == 0) goto L4c
            if (r6 == 0) goto L4c
            int r4 = r4.intValue()
            if (r4 != r13) goto L4c
            boolean r4 = r6.booleanValue()
            if (r4 != r14) goto L4c
        L4b:
            return
        L4c:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            r12.setTag(r3, r4)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r14)
            r12.setTag(r5, r3)
            float r3 = r12.getScaleX()
            float r4 = r12.getScaleY()
            float r5 = r2.getCardElevation()
            android.content.Context r6 = r12.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131166482(0x7f070512, float:1.794721E38)
            int r6 = r6.getDimensionPixelSize(r7)
            float r6 = (float) r6
            if (r13 != r1) goto L8c
            android.content.Context r13 = r12.getContext()
            android.content.res.Resources r13 = r13.getResources()
            r14 = 2131166483(0x7f070513, float:1.7947213E38)
            int r13 = r13.getDimensionPixelSize(r14)
            float r6 = (float) r13
            r13 = 1062836634(0x3f59999a, float:0.85)
            goto L94
        L8c:
            if (r14 == 0) goto L92
            r13 = 1064514355(0x3f733333, float:0.95)
            goto L94
        L92:
            r13 = 1065353216(0x3f800000, float:1.0)
        L94:
            boolean r14 = r12.isAttachedToWindow()
            if (r14 == 0) goto Lf8
            boolean r14 = r12.isShown()
            if (r14 == 0) goto Lf8
            boolean r14 = r12.isLaidOut()
            if (r14 == 0) goto Lf8
            android.util.Property r14 = android.view.View.SCALE_X
            float[] r7 = new float[r1]
            r7[r0] = r3
            r7[r11] = r13
            android.animation.ObjectAnimator r14 = android.animation.ObjectAnimator.ofFloat(r12, r14, r7)
            r7 = 300(0x12c, double:1.48E-321)
            android.animation.ObjectAnimator r3 = r14.setDuration(r7)
            android.view.animation.DecelerateInterpolator r9 = com.apple.android.music.player.E0.f45950d
            r3.setInterpolator(r9)
            android.util.Property r3 = android.view.View.SCALE_Y
            float[] r10 = new float[r1]
            r10[r0] = r4
            r10[r11] = r13
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofFloat(r12, r3, r10)
            android.animation.ObjectAnimator r13 = r12.setDuration(r7)
            r13.setInterpolator(r9)
            java.lang.String r13 = "cardElevation"
            float[] r3 = new float[r1]
            r3[r0] = r5
            r3[r11] = r6
            android.animation.ObjectAnimator r13 = android.animation.ObjectAnimator.ofFloat(r2, r13, r3)
            android.animation.ObjectAnimator r2 = r13.setDuration(r7)
            r2.setInterpolator(r9)
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            r3 = 3
            android.animation.Animator[] r3 = new android.animation.Animator[r3]
            r3[r0] = r14
            r3[r11] = r12
            r3[r1] = r13
            r2.playTogether(r3)
            r2.start()
            return
        Lf8:
            r12.setScaleX(r13)
            r12.setScaleY(r13)
            r2.setCardElevation(r6)
            return
    }

    public final void Q(android.widget.ImageView r6, com.apple.android.music.player.Y0 r7, com.apple.android.music.model.PlaybackItem r8, com.apple.android.music.model.CollectionItemView r9) {
            r5 = this;
            r5 = 0
            if (r8 == 0) goto L8
            int r0 = r8.getContentType()
            goto L9
        L8:
            r0 = r5
        L9:
            if (r9 == 0) goto L10
            int r1 = r9.getContentType()
            goto L11
        L10:
            r1 = r5
        L11:
            int r2 = r7.f46306c
            if (r8 == 0) goto L1b
            r8.getCollectionName()
            r8.isLiveRadio()
        L1b:
            r8 = 1
            if (r9 == 0) goto L3b
            r9.getNameRaw()
            boolean r3 = r9 instanceof com.apple.android.music.model.RadioStation
            if (r3 == 0) goto L3b
            com.apple.android.music.model.RadioStation r9 = (com.apple.android.music.model.RadioStation) r9
            com.apple.android.music.model.RadioStation$StreamType r3 = r9.getStreamType()
            com.apple.android.music.model.RadioStation$StreamType r4 = com.apple.android.music.model.RadioStation.StreamType.Other
            if (r3 != r4) goto L3b
            r9.isLiveRadio()
            com.apple.android.music.model.RadioStation$StreamType r9 = r9.getStreamType()
            java.util.Objects.toString(r9)
            r9 = r8
            goto L3c
        L3b:
            r9 = r5
        L3c:
            r3 = 300(0x12c, float:4.2E-43)
            if (r2 <= r3) goto L5b
            r2 = 30
            if (r0 == r2) goto L5a
            r2 = 27
            if (r0 == r2) goto L5a
            r2 = 14
            if (r0 == r2) goto L5a
            r2 = 42
            if (r0 == r2) goto L5a
            r0 = 9
            if (r1 != r0) goto L5b
            boolean r0 = r7.f46304a
            if (r0 != 0) goto L5b
            if (r9 != 0) goto L5b
        L5a:
            r5 = r8
        L5b:
            int r9 = r6.getId()
            r0 = 2131364076(0x7f0a08ec, float:1.8347979E38)
            r1 = 2132020130(0x7f140ba2, float:1.9678614E38)
            r2 = 2132017712(0x7f140230, float:1.967371E38)
            if (r9 != r0) goto L98
            if (r5 == 0) goto L81
            r5 = 2131232243(0x7f0805f3, float:1.808059E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r2)
            r6.setContentDescription(r5)
            r6.setEnabled(r8)
            return
        L81:
            r5 = 2131232285(0x7f08061d, float:1.8080675E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r1)
            r6.setContentDescription(r5)
            boolean r5 = r7.f46308e
            r6.setEnabled(r5)
            return
        L98:
            int r9 = r6.getId()
            r0 = 2131363902(0x7f0a083e, float:1.8347626E38)
            r3 = 2132020129(0x7f140ba1, float:1.9678612E38)
            r4 = 2132017723(0x7f14023b, float:1.9673732E38)
            if (r9 != r0) goto Ld5
            if (r5 == 0) goto Lbe
            r5 = 2131232250(0x7f0805fa, float:1.8080604E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r4)
            r6.setContentDescription(r5)
            r6.setEnabled(r8)
            return
        Lbe:
            r5 = 2131232249(0x7f0805f9, float:1.8080602E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r3)
            r6.setContentDescription(r5)
            boolean r5 = r7.f46309f
            r6.setEnabled(r5)
            return
        Ld5:
            int r9 = r6.getId()
            r0 = 2131363729(0x7f0a0791, float:1.8347275E38)
            if (r9 != r0) goto L10c
            if (r5 == 0) goto Lf5
            r5 = 2131232259(0x7f080603, float:1.8080622E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r4)
            r6.setContentDescription(r5)
            r6.setEnabled(r8)
            return
        Lf5:
            r5 = 2131232258(0x7f080602, float:1.808062E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r3)
            r6.setContentDescription(r5)
            boolean r5 = r7.f46309f
            r6.setEnabled(r5)
            return
        L10c:
            int r9 = r6.getId()
            r0 = 2131363726(0x7f0a078e, float:1.8347269E38)
            if (r9 != r0) goto L142
            if (r5 == 0) goto L12c
            r5 = 2131232269(0x7f08060d, float:1.8080642E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r2)
            r6.setContentDescription(r5)
            r6.setEnabled(r8)
            return
        L12c:
            r5 = 2131232268(0x7f08060c, float:1.808064E38)
            r6.setImageResource(r5)
            android.content.Context r5 = r6.getContext()
            java.lang.String r5 = r5.getString(r1)
            r6.setContentDescription(r5)
            boolean r5 = r7.f46308e
            r6.setEnabled(r5)
        L142:
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void c(com.apple.android.music.common.views.CustomTextView r4, com.apple.android.music.model.CollectionItemView r5) {
            r3 = this;
            boolean r0 = r5 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto L88
            java.lang.String r3 = r5.getWorkName()
            java.lang.String r0 = "view"
            if (r3 != 0) goto L20
            java.lang.String r3 = r5.getTitle()
            boolean r1 = r5.isExplicit()
            com.apple.android.music.utils.i1 r2 = com.apple.android.music.utils.i1.f51301b
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.utils.i1.s(r4, r3, r1)
            p338q8.G0.t(r4, r5)
            return
        L20:
            int r3 = r5.getShowWorkAsDisplayName()
            if (r3 != 0) goto L4a
            java.lang.String r3 = r5.getMovementName()
            if (r3 != 0) goto L34
            java.lang.String r3 = r5.getTitle()
            r4.setText(r3)
            return
        L34:
            java.lang.String r3 = r5.getWorkName()
            java.lang.String r0 = ": "
            java.lang.String r3 = r3.concat(r0)
            java.lang.String r5 = r5.getMovementName()
            java.lang.String r3 = r3.concat(r5)
            r4.setText(r3)
            return
        L4a:
            java.lang.String r3 = r5.getMovementName()
            if (r3 == 0) goto L74
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r0 = r5.getMovementNumber()
            java.lang.String r0 = com.apple.android.music.model.RomanLiteralUtils.getRomanLiteral(r0)
            r3.append(r0)
            java.lang.String r0 = ". "
            r3.append(r0)
            java.lang.String r5 = r5.getMovementName()
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r4.setText(r3)
            return
        L74:
            java.lang.String r3 = r5.getTitle()
            boolean r1 = r5.isExplicit()
            com.apple.android.music.utils.i1 r2 = com.apple.android.music.utils.i1.f51301b
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.utils.i1.s(r4, r3, r1)
            p338q8.G0.t(r4, r5)
            return
        L88:
            super.c(r4, r5)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final com.apple.android.music.common.R0 f(android.content.Context r1, Z6.f r2) {
            r0 = this;
            com.apple.android.music.player.e1 r0 = r0.f45952c
            return r0
    }

    @Override // p338q8.W2, androidx.databinding.f
    public final p338q8.InterfaceC5979kb o() {
            r0 = this;
            return r0
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void u(android.view.View r7, float r8, float r9, com.apple.android.music.model.CollectionItemView r10, int r11) {
            r6 = this;
            int r8 = r7.getId()
            r9 = 2131363406(0x7f0a064e, float:1.834662E38)
            if (r8 != r9) goto L23
            android.content.Context r8 = r7.getContext()
            android.content.res.Resources r8 = r8.getResources()
            r9 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r8 = r8.getDimension(r9)
            int r8 = (int) r8
            float r2 = (float) r8
            r3 = r2
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            super.u(r1, r2, r3, r4, r5)
            return
        L23:
            int r8 = r7.getId()
            r9 = 2131364584(0x7f0a0ae8, float:1.834901E38)
            if (r8 != r9) goto L31
            r8 = 0
            r9 = 0
            super.u(r7, r8, r9, r10, r11)
        L31:
            return
    }
}
