package Ia;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.airbnb.epoxy.C<com.airbnb.epoxy.AbstractC3245w> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Ia.c f7549h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Ia.b.a f7550j;

    public a(Ia.b.a r1, Ia.c r2) {
            r0 = this;
            r0.f7550j = r1
            r0.f7549h = r2
            r1 = 0
            java.lang.Class<com.airbnb.epoxy.w> r2 = com.airbnb.epoxy.AbstractC3245w.class
            r0.<init>(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void D(int r2, int r3, android.view.View r4, com.airbnb.epoxy.AbstractC3245w r5) {
            r1 = this;
            Ia.c r1 = r1.f7549h
            android.graphics.drawable.Drawable r4 = Ia.d.f7557a
            r4 = 1
            r1.f7555c = r4
            com.apple.android.music.mediaapi.models.MediaEntity r5 = Ia.d.a.a(r5)
            Ha.a r1 = r1.f7556d
            r0 = 4
            if (r3 != r0) goto L5d
            if (r5 == 0) goto L17
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            goto L18
        L17:
            r3 = 0
        L18:
            if (r3 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            if (r3 == 0) goto L27
            boolean r3 = r3.getInMyLibrary()
            if (r3 != 0) goto L27
            goto L57
        L27:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            if (r3 == 0) goto L39
            boolean r3 = r3.isDownloaded()
            if (r3 != r4) goto L39
            if (r1 == 0) goto L7f
            r1.onDeleteFromLibraryItemActionSwiped(r5, r2)
            return
        L39:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            if (r3 == 0) goto L7f
            boolean r3 = r3.getInMyLibrary()
            if (r3 != r4) goto L7f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            if (r3 == 0) goto L7f
            boolean r3 = r3.isDownloaded()
            if (r3 != 0) goto L7f
            if (r1 == 0) goto L7f
            r1.onDownloadItemActionSwiped(r5, r2)
            return
        L57:
            if (r1 == 0) goto L7f
            r1.onAddToLibraryItemActionSwiped(r5, r2)
            return
        L5d:
            J4.x r3 = p182ia.a.f59746f
            if (r3 == 0) goto L71
            android.os.Bundle r3 = r3.g()
            java.lang.String r4 = "getSessionExtras(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r4 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            boolean r3 = r3.getBoolean(r4)
            goto L72
        L71:
            r3 = 0
        L72:
            if (r3 == 0) goto L7a
            if (r1 == 0) goto L7f
            r1.onAddToQueueItemActionSwiped(r5, r2)
            return
        L7a:
            if (r1 == 0) goto L7f
            r1.onPlayNextItemActionSwiped(r5, r2)
        L7f:
            return
    }

    @Override // com.airbnb.epoxy.C
    public final void E(com.airbnb.epoxy.AbstractC3245w r11, android.view.View r12, float r13, android.graphics.Canvas r14) {
            r10 = this;
            Ia.c r10 = r10.f7549h
            android.graphics.drawable.Drawable r0 = Ia.d.f7557a
            J4.x r0 = p182ia.a.f59746f
            r1 = 0
            if (r0 == 0) goto L19
            android.os.Bundle r0 = r0.g()
            java.lang.String r2 = "getSessionExtras(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            boolean r0 = r0.getBoolean(r2)
            goto L1a
        L19:
            r0 = r1
        L1a:
            boolean r2 = r10.f7555c
            if (r2 == 0) goto L20
            goto L1e8
        L20:
            float r2 = java.lang.Math.abs(r13)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            android.graphics.drawable.ColorDrawable r3 = r10.f7553a
            r4 = 0
            r5 = 1
            if (r2 != 0) goto L47
            if (r12 == 0) goto L43
            int r2 = r12.getLeft()
            int r6 = r12.getTop()
            int r7 = r12.getRight()
            int r8 = r12.getBottom()
            r3.setBounds(r2, r6, r7, r8)
        L43:
            r10.f7555c = r5
            goto L10c
        L47:
            r10.f7555c = r1
            int r2 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            java.lang.String r6 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
            if (r2 >= 0) goto Lcc
            if (r12 == 0) goto L10c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = Ia.d.a.a(r11)
            if (r2 != 0) goto L58
            goto L97
        L58:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r2.getLibraryAttributes()
            if (r7 == 0) goto L99
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r2.getLibraryAttributes()
            if (r7 == 0) goto L6b
            boolean r7 = r7.getInMyLibrary()
            if (r7 != 0) goto L6b
            goto L99
        L6b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r2.getLibraryAttributes()
            if (r7 == 0) goto L7b
            boolean r7 = r7.isDownloaded()
            if (r7 != r5) goto L7b
            r2 = 2131100703(0x7f06041f, float:1.7813795E38)
            goto L9c
        L7b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r2.getLibraryAttributes()
            if (r7 == 0) goto L97
            boolean r7 = r7.getInMyLibrary()
            if (r7 != r5) goto L97
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            if (r2 == 0) goto L97
            boolean r2 = r2.isDownloaded()
            if (r2 != 0) goto L97
            r2 = 2131100704(0x7f060420, float:1.7813797E38)
            goto L9c
        L97:
            r2 = r1
            goto L9c
        L99:
            r2 = 2131100702(0x7f06041e, float:1.7813793E38)
        L9c:
            if (r2 == 0) goto Lac
            kotlin.jvm.internal.l.e(r3, r6)
            android.content.Context r6 = r12.getContext()
            int r2 = r6.getColor(r2)
            r3.setColor(r2)
        Lac:
            int r2 = r12.getRight()
            int r6 = r12.getRight()
            float r6 = (float) r6
            float r7 = java.lang.Math.abs(r13)
            float r7 = r7 * r6
            int r6 = (int) r7
            int r2 = r2 - r6
            int r6 = r12.getTop()
            int r7 = r12.getRight()
            int r8 = r12.getBottom()
            r3.setBounds(r2, r6, r7, r8)
            goto L10c
        Lcc:
            if (r12 == 0) goto L10c
            if (r0 == 0) goto Ldc
            android.content.Context r2 = r12.getContext()
            r7 = 2131100705(0x7f060421, float:1.78138E38)
            int r2 = r2.getColor(r7)
            goto Le7
        Ldc:
            android.content.Context r2 = r12.getContext()
            r7 = 2131100706(0x7f060422, float:1.7813801E38)
            int r2 = r2.getColor(r7)
        Le7:
            kotlin.jvm.internal.l.e(r3, r6)
            r3.setColor(r2)
            int r2 = r12.getLeft()
            int r6 = r12.getTop()
            int r7 = r12.getLeft()
            int r8 = r12.getRight()
            float r8 = (float) r8
            float r9 = java.lang.Math.abs(r13)
            float r9 = r9 * r8
            int r8 = (int) r9
            int r7 = r7 + r8
            int r8 = r12.getBottom()
            r3.setBounds(r2, r6, r7, r8)
        L10c:
            if (r14 == 0) goto L111
            r3.draw(r14)
        L111:
            com.apple.android.music.mediaapi.models.MediaEntity r11 = Ia.d.a.a(r11)
            int r2 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r2 >= 0) goto L15e
            r0 = 0
            if (r11 == 0) goto L121
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r11.getLibraryAttributes()
            goto L122
        L121:
            r3 = r0
        L122:
            if (r3 == 0) goto L15b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r11.getLibraryAttributes()
            if (r3 == 0) goto L131
            boolean r3 = r3.getInMyLibrary()
            if (r3 != 0) goto L131
            goto L15b
        L131:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r11.getLibraryAttributes()
            if (r3 == 0) goto L140
            boolean r3 = r3.isDownloaded()
            if (r3 != r5) goto L140
            android.graphics.drawable.Drawable r0 = Ia.d.f7557a
            goto L165
        L140:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r11.getLibraryAttributes()
            if (r3 == 0) goto L165
            boolean r3 = r3.getInMyLibrary()
            if (r3 != r5) goto L165
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r11.getLibraryAttributes()
            if (r11 == 0) goto L165
            boolean r11 = r11.isDownloaded()
            if (r11 != 0) goto L165
            android.graphics.drawable.Drawable r0 = Ia.d.f7559c
            goto L165
        L15b:
            android.graphics.drawable.Drawable r0 = Ia.d.f7558b
            goto L165
        L15e:
            if (r0 == 0) goto L163
            android.graphics.drawable.Drawable r0 = Ia.d.f7561e
            goto L165
        L163:
            android.graphics.drawable.Drawable r0 = Ia.d.f7560d
        L165:
            if (r12 == 0) goto L16c
            int r11 = r12.getBottom()
            goto L16d
        L16c:
            r11 = r1
        L16d:
            if (r12 == 0) goto L174
            int r3 = r12.getTop()
            goto L175
        L174:
            r3 = r1
        L175:
            int r11 = r11 - r3
            if (r0 == 0) goto L17d
            int r3 = r0.getIntrinsicWidth()
            goto L17e
        L17d:
            r3 = r1
        L17e:
            if (r0 == 0) goto L185
            int r4 = r0.getIntrinsicWidth()
            goto L186
        L185:
            r4 = r1
        L186:
            if (r12 == 0) goto L18d
            int r5 = r12.getTop()
            goto L18e
        L18d:
            r5 = r1
        L18e:
            r6 = 2
            int r11 = G3.f.a(r11, r4, r6, r5)
            int r4 = r4 + r11
            int r10 = r10.f7554b
            if (r2 >= 0) goto L1bd
            if (r12 == 0) goto L19f
            int r2 = r12.getRight()
            goto L1a0
        L19f:
            r2 = r1
        L1a0:
            if (r12 == 0) goto L1a6
            int r1 = r12.getRight()
        L1a6:
            float r12 = (float) r1
            float r13 = java.lang.Math.abs(r13)
            float r13 = r13 * r12
            int r12 = (int) r13
            int r2 = r2 - r12
            int r2 = r2 + r10
            int r3 = r3 + r2
            if (r0 == 0) goto L1b5
            r0.setBounds(r2, r11, r3, r4)
        L1b5:
            if (r14 == 0) goto L1e8
            if (r0 == 0) goto L1e8
            r0.draw(r14)
            return
        L1bd:
            if (r12 == 0) goto L1c4
            int r2 = r12.getLeft()
            goto L1c5
        L1c4:
            r2 = r1
        L1c5:
            if (r12 == 0) goto L1cb
            int r1 = r12.getRight()
        L1cb:
            float r12 = (float) r1
            float r13 = java.lang.Math.abs(r13)
            float r13 = r13 * r12
            int r12 = (int) r13
            int r2 = r2 + r12
            int r2 = r2 - r10
            int r10 = r2 - r3
            if (r0 == 0) goto L1db
            r0.setBounds(r10, r11, r2, r4)
        L1db:
            if (r0 == 0) goto L1e1
            r10 = -1
            r0.setTint(r10)
        L1e1:
            if (r14 == 0) goto L1e8
            if (r0 == 0) goto L1e8
            r0.draw(r14)
        L1e8:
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
            Ia.c r0 = r0.f7549h
            r1 = 0
            r0.f7555c = r1
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final float h(float r1) {
            r0 = this;
            r0 = 1101004800(0x41a00000, float:20.0)
            float r1 = r1 * r0
            return r1
    }

    @Override // androidx.recyclerview.widget.p.d
    public final float j(float r1) {
            r0 = this;
            r0 = 1008981770(0x3c23d70a, float:0.01)
            float r1 = r1 * r0
            return r1
    }

    @Override // com.airbnb.epoxy.I
    public final float v(com.airbnb.epoxy.J r1) {
            r0 = this;
            r0 = 1059481190(0x3f266666, float:0.65)
            return r0
    }

    @Override // com.airbnb.epoxy.C
    public final void x(com.airbnb.epoxy.AbstractC3245w r1, android.view.View r2) {
            r0 = this;
            android.graphics.drawable.Drawable r0 = Ia.d.f7557a
            return
    }

    @Override // com.airbnb.epoxy.C
    public final boolean y(com.airbnb.epoxy.AbstractC3245w<?> r7) {
            r6 = this;
            Ia.b$a r0 = r6.f7550j
            java.util.ArrayList r0 = r0.f7552a
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto L12
            java.lang.Class<T extends com.airbnb.epoxy.w> r6 = r6.f37364e
            boolean r6 = r6.isInstance(r7)
            goto L1a
        L12:
            java.lang.Class r6 = r7.getClass()
            boolean r6 = r0.contains(r6)
        L1a:
            r0 = 0
            if (r6 == 0) goto Laf
            android.graphics.drawable.Drawable r6 = Ia.d.f7557a
            com.apple.android.music.mediaapi.models.MediaEntity r6 = Ia.d.a.a(r7)
            if (r6 == 0) goto Lab
            int r7 = r6.getContentType()
            if (r7 == r2) goto L36
            r1 = 2
            if (r7 == r1) goto L36
            r1 = 30
            if (r7 == r1) goto L36
            r1 = 27
            if (r7 != r1) goto Lab
        L36:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r6.getLibraryAttributes()
            if (r7 == 0) goto L4d
            java.util.Map r3 = r7.getOffers()
            if (r3 == 0) goto L4d
            java.lang.String r4 = "subscription"
            boolean r3 = r3.containsKey(r4)
            goto L4e
        L4d:
            r3 = r0
        L4e:
            r4 = 0
            if (r7 == 0) goto L56
            com.apple.android.music.mediaapi.models.internals.PlayParams r7 = r7.getPlayParams()
            goto L57
        L56:
            r7 = r4
        L57:
            if (r7 == 0) goto L5b
            r7 = r2
            goto L5c
        L5b:
            r7 = r0
        L5c:
            boolean r5 = r1 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r5 == 0) goto L63
            r4 = r1
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r4
        L63:
            if (r4 == 0) goto L6a
            boolean r1 = r4.isAvailable()
            goto L6b
        L6a:
            r1 = r0
        L6b:
            if (r3 != 0) goto L71
            if (r7 != 0) goto L71
            if (r1 == 0) goto Lab
        L71:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 == 0) goto La9
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 == 0) goto L84
            boolean r7 = r7.getInMyLibrary()
            if (r7 != 0) goto L84
            goto La9
        L84:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 == 0) goto L91
            boolean r7 = r7.isDownloaded()
            if (r7 != r2) goto L91
            goto La9
        L91:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 == 0) goto Lab
            boolean r7 = r7.getInMyLibrary()
            if (r7 != r2) goto Lab
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            if (r6 == 0) goto Lab
            boolean r6 = r6.isDownloaded()
            if (r6 != 0) goto Lab
        La9:
            r6 = r2
            goto Lac
        Lab:
            r6 = r0
        Lac:
            if (r6 == 0) goto Laf
            return r2
        Laf:
            return r0
    }

    @Override // com.airbnb.epoxy.InterfaceC3230g
    public final int z() {
            r2 = this;
            J4.x r2 = p182ia.a.f59746f
            r0 = 0
            if (r2 == 0) goto L10
            android.os.Bundle r2 = r2.g()
            java.lang.String r1 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"
            boolean r2 = r2.getBoolean(r1)
            goto L11
        L10:
            r2 = r0
        L11:
            if (r2 == 0) goto L1a
            r2 = 12
        L15:
            int r2 = androidx.recyclerview.widget.p.d.n(r0, r2)
            return r2
        L1a:
            r2 = 4
            goto L15
    }
}
