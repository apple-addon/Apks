package p338q8;

/* JADX INFO: renamed from: q8.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6143u6 extends p338q8.AbstractC6109s6 implements U8.b.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73614j0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73615k0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p338q8.Qc f73616f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f73617g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f73618h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f73619i0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 10
            r0.<init>(r1)
            p338q8.C6143u6.f73614j0 = r0
            java.lang.String r1 = "shows_header_page_bottom"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 7
            int[] r2 = new int[]{r2}
            r3 = 2131560238(0x7f0d072e, float:1.8745843E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6143u6.f73615k0 = r0
            r1 = 2131363394(0x7f0a0642, float:1.8346596E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public C6143u6(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6143u6.f73614j0
            android.util.SparseIntArray r1 = p338q8.C6143u6.f73615k0
            r2 = 10
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r2, r0, r1)
            r1 = 6
            r1 = r0[r1]
            r5 = r1
            com.apple.android.music.common.views.TintableImageView r5 = (com.apple.android.music.common.views.TintableImageView) r5
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r1 = 9
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = 5
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.ExpandCollapseTextView r8 = (com.apple.android.music.common.views.ExpandCollapseTextView) r8
            r1 = 8
            r1 = r0[r1]
            android.widget.Space r1 = (android.widget.Space) r1
            r1 = 1
            r2 = r0[r1]
            r9 = r2
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r2 = 4
            r2 = r0[r2]
            r10 = r2
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r2 = r11
            r3 = r12
            r4 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r2.f73619i0 = r11
            android.view.View r11 = r2.f73426Y
            com.apple.android.music.common.views.TintableImageView r11 = (com.apple.android.music.common.views.TintableImageView) r11
            r12 = 0
            r11.setTag(r12)
            android.view.View r11 = r2.f73427Z
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r11 = r2.f73425X
            r11.setTag(r12)
            android.view.View r11 = r2.f73428a0
            com.apple.android.music.common.views.ExpandCollapseTextView r11 = (com.apple.android.music.common.views.ExpandCollapseTextView) r11
            r11.setTag(r12)
            java.lang.Object r11 = r2.f73429b0
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r11.setTag(r12)
            java.lang.Object r11 = r2.f73430c0
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r11.setTag(r12)
            r11 = 2
            r13 = r0[r11]
            android.widget.LinearLayout r13 = (android.widget.LinearLayout) r13
            r13.setTag(r12)
            r12 = 7
            r12 = r0[r12]
            q8.Qc r12 = (p338q8.Qc) r12
            r2.f73616f0 = r12
            if (r12 == 0) goto L80
            r12.l = r2
        L80:
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r12, r2)
            U8.b r12 = new U8.b
            r12.<init>(r2, r1)
            r2.f73617g0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r2, r11)
            r2.f73618h0 = r12
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            com.apple.android.music.model.Show r6 = (com.apple.android.music.model.Show) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73619i0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73619i0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73619i0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73619i0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L1b
            r0 = 2
            if (r3 == r0) goto L7
            goto L2e
        L7:
            java.lang.Object r3 = r1.f73431d0
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            java.io.Serializable r1 = r1.f73432e0
            com.apple.android.music.model.Show r1 = (com.apple.android.music.model.Show) r1
            if (r3 == 0) goto L2e
            if (r1 == 0) goto L2e
            com.apple.android.music.model.CollectionItemView r1 = r1.getBookmarkEpisodeToPlay()
            r3.f(r2, r1)
            return
        L1b:
            java.lang.Object r3 = r1.f73431d0
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            java.io.Serializable r1 = r1.f73432e0
            com.apple.android.music.model.Show r1 = (com.apple.android.music.model.Show) r1
            if (r3 == 0) goto L2e
            if (r1 == 0) goto L2e
            com.apple.android.music.model.CollectionItemView r1 = r1.getBookmarkEpisodeToPlay()
            r3.b(r2, r1)
        L2e:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 92
            if (r1 != r5) goto L1f
            com.apple.android.music.model.Show r6 = (com.apple.android.music.model.Show) r6
            r4.n0(r0, r6)
            r4.f73432e0 = r6
            monitor-enter(r4)
            long r5 = r4.f73619i0     // Catch: java.lang.Throwable -> L1c
            r2 = 2
            long r5 = r5 | r2
            r4.f73619i0 = r5     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            throw r5
        L1f:
            r1 = 95
            if (r1 != r5) goto L3a
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f73431d0 = r6
            monitor-enter(r4)
            long r5 = r4.f73619i0     // Catch: java.lang.Throwable -> L37
            r2 = 4
            long r5 = r5 | r2
            r4.f73619i0 = r5     // Catch: java.lang.Throwable -> L37
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L37:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            throw r5
        L3a:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f73619i0     // Catch: java.lang.Throwable -> Ldb
            r4 = 0
            r1.f73619i0 = r4     // Catch: java.lang.Throwable -> Ldb
            monitor-exit(r27)     // Catch: java.lang.Throwable -> Ldb
            java.io.Serializable r0 = r1.f73432e0
            com.apple.android.music.model.Show r0 = (com.apple.android.music.model.Show) r0
            r6 = 11
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 10
            r11 = 1
            r12 = 0
            r13 = 0
            if (r8 == 0) goto L5f
            if (r0 == 0) goto L22
            com.apple.android.music.model.CollectionItemView r14 = r0.getBookmarkEpisodeToPlay()
            goto L23
        L22:
            r14 = r13
        L23:
            r1.n0(r12, r14)
            if (r14 != 0) goto L2a
            r14 = r11
            goto L2b
        L2a:
            r14 = r12
        L2b:
            if (r8 == 0) goto L36
            if (r14 == 0) goto L33
            r15 = 32
        L31:
            long r2 = r2 | r15
            goto L36
        L33:
            r15 = 16
            goto L31
        L36:
            if (r14 == 0) goto L3a
            r12 = 8
        L3a:
            long r14 = r2 & r9
            int r8 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r8 == 0) goto L5f
            if (r0 == 0) goto L5f
            java.lang.String r13 = r0.getTitleEpisodeBookmark()
            java.lang.String r8 = "subscriptionCover"
            java.lang.String r14 = "subscriptionHero"
            java.lang.String[] r8 = new java.lang.String[]{r8, r14}
            java.lang.String r8 = r0.getImageUrlWithEditorialType(r8)
            java.lang.String r14 = r0.getTitle()
            java.lang.String r15 = r0.getDescription()
            r16 = r8
            r8 = r13
            r13 = r14
            goto L63
        L5f:
            r8 = r13
            r15 = r8
            r16 = r15
        L63:
            r17 = 8
            long r17 = r2 & r17
            int r14 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r14 == 0) goto L87
            android.view.View r14 = r1.f73426Y
            com.apple.android.music.common.views.TintableImageView r14 = (com.apple.android.music.common.views.TintableImageView) r14
            r25 = r4
            U8.b r4 = r1.f73618h0
            r14.setOnClickListener(r4)
            java.lang.Object r4 = r1.f73429b0
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r4.setGradientMask(r11)
            java.lang.Object r4 = r1.f73430c0
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            U8.b r5 = r1.f73617g0
            r4.setOnClickListener(r5)
            goto L89
        L87:
            r25 = r4
        L89:
            long r4 = r2 & r9
            int r4 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r4 == 0) goto Lc9
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 4
            if (r4 < r5) goto L9b
            android.view.View r4 = r1.f73427Z
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r4.setContentDescription(r13)
        L9b:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73425X
            I2.e.a(r4, r8)
            android.view.View r4 = r1.f73428a0
            com.apple.android.music.common.views.ExpandCollapseTextView r4 = (com.apple.android.music.common.views.ExpandCollapseTextView) r4
            I2.e.a(r4, r15)
            androidx.databinding.f r4 = r1.f30570k
            r14 = r4
            q8.w0 r14 = (p338q8.InterfaceC6171w0) r14
            java.lang.Object r4 = r1.f73429b0
            r15 = r4
            com.apple.android.music.common.CustomImageView r15 = (com.apple.android.music.common.CustomImageView) r15
            j7.a r18 = p199j7.a.SPECIFIC_RECTANGLE
            r21 = 0
            r22 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r24 = 0
            p338q8.G0.m(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            q8.Qc r4 = r1.f73616f0
            r4.o0(r0)
        Lc9:
            long r2 = r2 & r6
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r1.f73430c0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setVisibility(r12)
        Ld5:
            q8.Qc r0 = r1.f73616f0
            r0.m()
            return
        Ldb:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> Ldb
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73619i0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Qc r4 = r4.f73616f0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 8
            r2.f73619i0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Qc r0 = r2.f73616f0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
