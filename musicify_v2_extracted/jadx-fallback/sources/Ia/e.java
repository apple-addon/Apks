package Ia;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends androidx.recyclerview.widget.p.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ia.f f7562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f7563e;

    public e(Ia.f r1, com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2) {
            r0 = this;
            r0.f7562d = r1
            r0.f7563e = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r2 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r3)
            Ia.f r3 = r2.f7562d
            Z6.f r3 = r3.f7565a
            if (r3 == 0) goto L19
            int r4 = r4.c()
            com.apple.android.music.model.CollectionItemView r3 = r3.getItemAtIndex(r4)
            goto L1a
        L19:
            r3 = 0
        L1a:
            r4 = 0
            if (r3 == 0) goto L56
            boolean r0 = r3.isAvailable()
            r1 = 1
            if (r0 != r1) goto L56
            int r3 = r3.getContentType()
            if (r3 == r1) goto L35
            r0 = 2
            if (r3 == r0) goto L35
            r0 = 30
            if (r3 == r0) goto L35
            r0 = 27
            if (r3 != r0) goto L56
        L35:
            Ia.f r2 = r2.f7562d
            r2.getClass()
            J4.x r2 = p182ia.a.f59746f
            if (r2 == 0) goto L4d
            android.os.Bundle r2 = r2.g()
            java.lang.String r3 = "getSessionExtras(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"
            boolean r4 = r2.getBoolean(r3)
        L4d:
            if (r4 == 0) goto L52
            r2 = 12
            goto L53
        L52:
            r2 = 4
        L53:
            int r2 = r2 << 8
            return r2
        L56:
            return r4
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void o(android.graphics.Canvas r18, androidx.recyclerview.widget.RecyclerView r19, androidx.recyclerview.widget.RecyclerView.D r20, float r21, float r22, int r23, boolean r24) {
            r17 = this;
            r0 = r18
            r1 = r20
            r2 = r21
            java.lang.String r3 = "c"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "viewHolder"
            kotlin.jvm.internal.l.g(r1, r3)
            android.view.View r3 = r1.f33215a
            java.lang.String r4 = "itemView"
            kotlin.jvm.internal.l.f(r3, r4)
            r4 = 1
            r5 = r23
            if (r5 != r4) goto L196
            int r4 = r3.getBottom()
            int r6 = r3.getTop()
            int r4 = r4 - r6
            r6 = r17
            Ia.f r7 = r6.f7562d
            r7.getClass()
            J4.x r8 = p182ia.a.f59746f
            r9 = 0
            if (r8 == 0) goto L3e
            android.os.Bundle r8 = r8.g()
            if (r8 == 0) goto L3e
            java.lang.String r10 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            boolean r8 = r8.getBoolean(r10)
            goto L3f
        L3e:
            r8 = r9
        L3f:
            r10 = 0
            r11 = 0
            if (r24 == 0) goto Lfd
            int r12 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            java.lang.String r13 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
            if (r12 >= 0) goto Lc2
            Z6.f r12 = r7.f7565a
            if (r12 == 0) goto L56
            int r14 = r1.c()
            com.apple.android.music.model.CollectionItemView r12 = r12.getItemAtIndex(r14)
            goto L57
        L56:
            r12 = r11
        L57:
            if (r12 == 0) goto L5c
            r12.getTitle()
        L5c:
            if (r12 == 0) goto L61
            r12.isDownloaded()
        L61:
            if (r12 == 0) goto L66
            r12.isInLibrary()
        L66:
            if (r12 == 0) goto L95
            int r14 = r12.getContentType()
            if (r14 == 0) goto L95
            boolean r14 = r12.isLoading()
            if (r14 != 0) goto L95
            boolean r14 = r12.isDownloaded()
            if (r14 == 0) goto L80
            boolean r14 = r12.isInLibrary()
            if (r14 != 0) goto L95
        L80:
            boolean r14 = r12.isInLibrary()
            if (r14 != 0) goto L87
            goto L91
        L87:
            boolean r12 = r12.isDownloaded()
            if (r12 != 0) goto L91
            r12 = 2131100704(0x7f060420, float:1.7813797E38)
            goto L98
        L91:
            r12 = 2131100702(0x7f06041e, float:1.7813793E38)
            goto L98
        L95:
            r12 = 2131100703(0x7f06041f, float:1.7813795E38)
        L98:
            android.graphics.drawable.ColorDrawable r14 = r7.f7566b
            kotlin.jvm.internal.l.e(r14, r13)
            android.content.Context r13 = r19.getContext()
            int r12 = r13.getColor(r12)
            r14.setColor(r12)
            android.graphics.drawable.ColorDrawable r12 = r7.f7566b
            int r13 = r3.getRight()
            int r14 = (int) r2
            int r13 = r13 + r14
            int r14 = r3.getTop()
            int r15 = r3.getRight()
            r16 = r10
            int r10 = r3.getBottom()
            r12.setBounds(r13, r14, r15, r10)
            goto L104
        Lc2:
            r16 = r10
            android.graphics.drawable.ColorDrawable r10 = r7.f7566b
            kotlin.jvm.internal.l.e(r10, r13)
            if (r8 == 0) goto Ld7
            android.content.Context r12 = r3.getContext()
            r13 = 2131100705(0x7f060421, float:1.78138E38)
            int r12 = r12.getColor(r13)
            goto Le2
        Ld7:
            android.content.Context r12 = r3.getContext()
            r13 = 2131100706(0x7f060422, float:1.7813801E38)
            int r12 = r12.getColor(r13)
        Le2:
            r10.setColor(r12)
            android.graphics.drawable.ColorDrawable r10 = r7.f7566b
            int r12 = r3.getLeft()
            int r13 = r3.getTop()
            int r14 = r3.getLeft()
            int r15 = (int) r2
            int r14 = r14 + r15
            int r15 = r3.getBottom()
            r10.setBounds(r12, r13, r14, r15)
            goto L104
        Lfd:
            r16 = r10
            android.graphics.drawable.ColorDrawable r10 = r7.f7566b
            r10.setBounds(r9, r9, r9, r9)
        L104:
            android.graphics.drawable.ColorDrawable r10 = r7.f7566b
            r10.draw(r0)
            Z6.f r10 = r7.f7565a
            if (r10 == 0) goto L116
            int r12 = r1.c()
            com.apple.android.music.model.CollectionItemView r10 = r10.getItemAtIndex(r12)
            goto L117
        L116:
            r10 = r11
        L117:
            int r12 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r12 >= 0) goto L14a
            if (r10 == 0) goto L147
            int r8 = r10.getContentType()
            if (r8 == 0) goto L147
            boolean r8 = r10.isLoading()
            if (r8 != 0) goto L147
            boolean r8 = r10.isDownloaded()
            if (r8 == 0) goto L135
            boolean r8 = r10.isInLibrary()
            if (r8 != 0) goto L147
        L135:
            boolean r8 = r10.isInLibrary()
            if (r8 != 0) goto L13e
            android.graphics.drawable.Drawable r11 = r7.f7568d
            goto L151
        L13e:
            boolean r8 = r10.isDownloaded()
            if (r8 != 0) goto L151
            android.graphics.drawable.Drawable r11 = r7.f7569e
            goto L151
        L147:
            android.graphics.drawable.Drawable r11 = r7.f7567c
            goto L151
        L14a:
            if (r8 == 0) goto L14f
            android.graphics.drawable.Drawable r11 = r7.f7571g
            goto L151
        L14f:
            android.graphics.drawable.Drawable r11 = r7.f7570f
        L151:
            if (r24 == 0) goto L18b
            if (r11 == 0) goto L15a
            int r8 = r11.getIntrinsicWidth()
            goto L15b
        L15a:
            r8 = r9
        L15b:
            if (r11 == 0) goto L161
            int r9 = r11.getIntrinsicWidth()
        L161:
            int r10 = r3.getTop()
            r13 = 2
            int r4 = G3.f.a(r4, r9, r13, r10)
            int r9 = r9 + r4
            if (r12 >= 0) goto L178
            int r3 = r3.getRight()
            int r10 = (int) r2
            int r3 = r3 + r10
            int r7 = r7.f7572h
            int r3 = r3 + r7
            int r8 = r8 + r3
            goto L185
        L178:
            int r3 = r3.getLeft()
            int r10 = (int) r2
            int r3 = r3 + r10
            int r7 = r7.f7572h
            int r3 = r3 - r7
            int r7 = r3 - r8
            r8 = r3
            r3 = r7
        L185:
            if (r11 == 0) goto L190
            r11.setBounds(r3, r4, r8, r9)
            goto L190
        L18b:
            if (r11 == 0) goto L190
            r11.setBounds(r9, r9, r9, r9)
        L190:
            if (r11 == 0) goto L198
            r11.draw(r0)
            goto L198
        L196:
            r6 = r17
        L198:
            super.o(r18, r19, r20, r21, r22, r23, r24)
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2, androidx.recyclerview.widget.RecyclerView.D r3) {
            r0 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(androidx.recyclerview.widget.RecyclerView.D r4, int r5) {
            r3 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.c()
            Ia.f r1 = r3.f7562d
            Z6.f r1 = r1.f7565a
            r2 = 0
            if (r1 == 0) goto L19
            int r4 = r4.c()
            com.apple.android.music.model.CollectionItemView r4 = r1.getItemAtIndex(r4)
            goto L1a
        L19:
            r4 = r2
        L1a:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r3 = r3.f7563e
            r1 = 4
            if (r5 != r1) goto L86
            if (r4 == 0) goto L6d
            int r5 = r4.getContentType()
            if (r5 == 0) goto L6d
            boolean r5 = r4.isLoading()
            if (r5 != 0) goto L6d
            boolean r5 = r4.isDownloaded()
            if (r5 == 0) goto L39
            boolean r5 = r4.isInLibrary()
            if (r5 != 0) goto L6d
        L39:
            boolean r5 = r4.isInLibrary()
            if (r5 != 0) goto L53
            r4.getTitle()
            r4.getId()
            r4.getPersistentId()
            Z6.d r5 = r3.f43800U
            r5.h(r0)
            h9.c r3 = r3.f43801V
            r3.t(r2, r4)
            return
        L53:
            boolean r5 = r4.isDownloaded()
            if (r5 != 0) goto Lc0
            r4.getTitle()
            r4.getId()
            r4.getPersistentId()
            Z6.d r5 = r3.f43800U
            r5.h(r0)
            h9.c r3 = r3.f43801V
            r3.t(r2, r4)
            return
        L6d:
            if (r4 != 0) goto L70
            goto Lc0
        L70:
            r4.getTitle()
            r4.getId()
            r4.getPersistentId()
            Z6.d r5 = r3.f43800U
            r5.h(r0)
            h9.c r3 = r3.f43801V
            boolean r5 = r3.f41691H
            r3.v0(r4, r5)
            return
        L86:
            J4.x r5 = p182ia.a.f59746f
            if (r5 == 0) goto L97
            android.os.Bundle r5 = r5.g()
            if (r5 == 0) goto L97
            java.lang.String r1 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            boolean r5 = r5.getBoolean(r1)
            goto L98
        L97:
            r5 = 0
        L98:
            if (r5 == 0) goto Lbe
            if (r4 != 0) goto L9d
            goto Lc0
        L9d:
            r4.getTitle()
            r4.getId()
            r4.getPersistentId()
            Z6.d r5 = r3.f43800U
            r5.h(r0)
            h9.c r3 = r3.f43801V
            com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
            com.apple.android.music.metrics.b.P(r5, r4)
            com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
            F9.a r3 = r3.f41704x
            com.apple.android.music.player.L0.b(r3, r5, r4)
            return
        Lbe:
            if (r4 != 0) goto Lc1
        Lc0:
            return
        Lc1:
            r4.getTitle()
            r4.getId()
            r4.getPersistentId()
            Z6.d r5 = r3.f43800U
            r5.h(r0)
            h9.c r3 = r3.f43801V
            com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
            com.apple.android.music.metrics.b.Q(r5, r4)
            com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
            F9.a r3 = r3.f41704x
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 2
            com.apple.android.music.player.L0.C(r4, r5, r3, r0, r2)
            return
    }
}
