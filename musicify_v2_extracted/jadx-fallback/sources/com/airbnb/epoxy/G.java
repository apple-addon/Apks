package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends com.airbnb.epoxy.C<com.airbnb.epoxy.AbstractC3245w> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.Y f37397h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.H f37398j;

    public G(com.airbnb.epoxy.H r1, com.apple.android.music.collection.mediaapi.fragment.Y r2) {
            r0 = this;
            r0.f37398j = r1
            r0.f37397h = r2
            r1 = 0
            java.lang.Class<com.airbnb.epoxy.w> r2 = com.airbnb.epoxy.AbstractC3245w.class
            r0.<init>(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void D(int r6, int r7, android.view.View r8, com.airbnb.epoxy.AbstractC3245w r9) {
            r5 = this;
            com.apple.android.music.collection.mediaapi.fragment.Y r5 = r5.f37397h
            boolean r6 = r9 instanceof com.apple.android.music.C4189v0
            r7 = 0
            if (r6 == 0) goto Lb
            r8 = r9
            com.apple.android.music.v0 r8 = (com.apple.android.music.C4189v0) r8
            goto Lc
        Lb:
            r8 = r7
        Lc:
            if (r8 == 0) goto L11
            int r8 = r8.f51504V
            goto L12
        L11:
            r8 = -1
        L12:
            if (r8 < 0) goto L8a
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r5 = r5.f39060h
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r5.d1()
            if (r6 == 0) goto L20
            r6 = r9
            com.apple.android.music.v0 r6 = (com.apple.android.music.C4189v0) r6
            goto L21
        L20:
            r6 = r7
        L21:
            if (r6 == 0) goto L26
            java.lang.String r6 = r6.f51501Q
            goto L27
        L26:
            r6 = r7
        L27:
            boolean r6 = r0.isSelfProfile(r6)
            java.lang.String r0 = "b"
            java.lang.String r1 = "requireContext(...)"
            if (r6 == 0) goto L64
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r6 = r5.d1()
            android.content.Context r8 = r5.requireContext()
            kotlin.jvm.internal.l.f(r8, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r5.d1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getCollaboratorItem()
            if (r1 == 0) goto L4b
            java.lang.String r1 = r1.getId()
            goto L4c
        L4b:
            r1 = r7
        L4c:
            if (r9 == 0) goto L54
            long r2 = r9.f37592a
            java.lang.Long r7 = java.lang.Long.valueOf(r2)
        L54:
            com.apple.android.music.commerce.fragments.b$c r6 = r6.getLeaveCollabDialogBuilder(r8, r1, r7)
            com.apple.android.music.commerce.fragments.b r6 = r6.a()
            androidx.fragment.app.G r5 = r5.getChildFragmentManager()
            r6.show(r5, r0)
            return
        L64:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r6 = r5.d1()
            android.content.Context r2 = r5.requireContext()
            kotlin.jvm.internal.l.f(r2, r1)
            if (r9 == 0) goto L77
            long r3 = r9.f37592a
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
        L77:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            com.apple.android.music.commerce.fragments.b$c r6 = r6.getRemoveCollabDialogBuilder(r2, r7, r8)
            com.apple.android.music.commerce.fragments.b r6 = r6.a()
            androidx.fragment.app.G r5 = r5.getChildFragmentManager()
            r6.show(r5, r0)
        L8a:
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void E(com.airbnb.epoxy.AbstractC3245w r5, android.view.View r6, float r7, android.graphics.Canvas r8) {
            r4 = this;
            com.apple.android.music.collection.mediaapi.fragment.Y r4 = r4.f37397h
            r5 = 0
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            android.graphics.drawable.ColorDrawable r0 = r4.f39054b
            if (r5 >= 0) goto L3d
            if (r6 == 0) goto L3d
            java.lang.String r5 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
            kotlin.jvm.internal.l.e(r0, r5)
            android.content.Context r5 = r6.getContext()
            r1 = 2131100703(0x7f06041f, float:1.7813795E38)
            int r5 = r5.getColor(r1)
            r0.setColor(r5)
            int r5 = r6.getRight()
            int r1 = r6.getRight()
            float r1 = (float) r1
            float r2 = java.lang.Math.abs(r7)
            float r2 = r2 * r1
            int r1 = (int) r2
            int r5 = r5 - r1
            int r1 = r6.getTop()
            int r2 = r6.getRight()
            int r3 = r6.getBottom()
            r0.setBounds(r5, r1, r2, r3)
        L3d:
            if (r8 == 0) goto L42
            r0.draw(r8)
        L42:
            if (r6 == 0) goto L94
            int r5 = r6.getBottom()
            int r0 = r6.getTop()
            int r5 = r5 - r0
            int r0 = r6.getRight()
            float r0 = (float) r0
            int r1 = r6.getRight()
            float r1 = (float) r1
            float r7 = java.lang.Math.abs(r7)
            float r7 = r7 * r1
            float r0 = r0 - r7
            int r7 = r4.f39055c
            float r7 = (float) r7
            float r0 = r0 + r7
            int r6 = r6.getTop()
            float r6 = (float) r6
            float r5 = (float) r5
            r7 = 2
            float r7 = (float) r7
            float r5 = r5 / r7
            float r5 = r5 + r6
            r6 = 4
            float r6 = (float) r6
            float r7 = r4.f39057e
            float r6 = r7 / r6
            float r6 = r6 + r5
            android.graphics.Paint r5 = r4.f39059g
            r1 = -1
            r5.setColor(r1)
            android.graphics.LightingColorFilter r2 = new android.graphics.LightingColorFilter
            r3 = 0
            r2.<init>(r1, r3)
            r5.setColorFilter(r2)
            r5.setTextSize(r7)
            r7 = 1
            r5.setAntiAlias(r7)
            android.graphics.Typeface r7 = r4.f39058f
            r5.setTypeface(r7)
            if (r8 == 0) goto L94
            java.lang.String r4 = r4.f39056d
            r8.drawText(r4, r0, r6, r5)
        L94:
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void F() {
            r0 = this;
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void G(com.airbnb.epoxy.AbstractC3245w r1, android.view.View r2, int r3) {
            r0 = this;
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void x(com.airbnb.epoxy.AbstractC3245w r1, android.view.View r2) {
            r0 = this;
            return
    }

    @Override // com.airbnb.epoxy.C
    public final boolean y(com.airbnb.epoxy.AbstractC3245w<?> r5) {
            r4 = this;
            com.airbnb.epoxy.H r0 = r4.f37398j
            java.util.List<java.lang.Class<? extends com.airbnb.epoxy.w>> r0 = r0.f37400b
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto L12
            java.lang.Class<T extends com.airbnb.epoxy.w> r0 = r4.f37364e
            boolean r0 = r0.isInstance(r5)
            goto L1a
        L12:
            java.lang.Class r1 = r5.getClass()
            boolean r0 = r0.contains(r1)
        L1a:
            r1 = 0
            if (r0 == 0) goto L67
            com.apple.android.music.collection.mediaapi.fragment.Y r4 = r4.f37397h
            boolean r0 = r5 instanceof com.apple.android.music.C4189v0
            if (r0 == 0) goto L26
            com.apple.android.music.v0 r5 = (com.apple.android.music.C4189v0) r5
            goto L27
        L26:
            r5 = 0
        L27:
            if (r5 == 0) goto L63
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r4 = r4.f39060h
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r4.d1()
            boolean r0 = r0.isHost()
            if (r0 == 0) goto L41
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r4.d1()
            java.lang.String r3 = r5.f51501Q
            boolean r0 = r0.isSelfProfile(r3)
            if (r0 == 0) goto L61
        L41:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r4.d1()
            boolean r0 = r0.isHost()
            if (r0 != 0) goto L63
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r4.d1()
            java.lang.String r0 = r5.f51501Q
            boolean r4 = r4.isSelfProfile(r0)
            if (r4 == 0) goto L63
            java.lang.Boolean r4 = r5.f51498H
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L63
        L61:
            r4 = r2
            goto L64
        L63:
            r4 = r1
        L64:
            if (r4 == 0) goto L67
            return r2
        L67:
            return r1
    }

    @Override // com.airbnb.epoxy.InterfaceC3230g
    public final int z() {
            r0 = this;
            com.airbnb.epoxy.H r0 = r0.f37398j
            int r0 = r0.f37399a
            return r0
    }
}
