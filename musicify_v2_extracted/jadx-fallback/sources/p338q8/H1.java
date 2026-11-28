package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H1 extends p338q8.G1 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70063j0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70064e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.TintableImageView f70065f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f70066g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.c f70067h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f70068i0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.H1.f70063j0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public H1(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.H1.f70063j0
            r1 = 7
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 6
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r10 = 2
            r3 = r0[r10]
            r8 = r3
            com.apple.android.music.common.views.TintableImageView r8 = (com.apple.android.music.common.views.TintableImageView) r8
            r3 = 3
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r11 = -1
            r3.f70068i0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r3.k(r11)
            android.view.View r11 = r3.f69985c0
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r2)
            android.view.View r11 = r3.f69986d0
            com.apple.android.music.common.views.TintableImageView r11 = (com.apple.android.music.common.views.TintableImageView) r11
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f69980X
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r11.setTag(r2)
            r11 = 4
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f70064e0 = r11
            r11.setTag(r2)
            r11 = 5
            r11 = r0[r11]
            com.apple.android.music.common.views.TintableImageView r11 = (com.apple.android.music.common.views.TintableImageView) r11
            r3.f70065f0 = r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.b r11 = new U8.b
            r11.<init>(r3, r1)
            r3.f70066g0 = r11
            U8.c r11 = new U8.c
            r11.<init>(r3, r10)
            r3.f70067h0 = r11
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70068i0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70068i0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70068i0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70068i0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70068i0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70068i0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f69983a0
            int r0 = r1.f69984b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69982Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f69983a0
            int r1 = r2.f69984b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f69982Z
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69984b0 = r6
            monitor-enter(r5)
            long r6 = r5.f70068i0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70068i0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69982Z = r7
            monitor-enter(r5)
            long r6 = r5.f70068i0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70068i0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69983a0 = r7
            monitor-enter(r5)
            long r6 = r5.f70068i0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70068i0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f70068i0     // Catch: java.lang.Throwable -> L12e
            r4 = 0
            r1.f70068i0 = r4     // Catch: java.lang.Throwable -> L12e
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L12e
            com.apple.android.music.model.CollectionItemView r0 = r1.f69982Z
            r6 = 57
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 0
            r8 = 41
            r10 = 33
            r12 = 49
            r14 = 0
            if (r6 == 0) goto L9b
            long r15 = r2 & r12
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r15 = 8
            if (r6 == 0) goto L5c
            if (r0 == 0) goto L2a
            java.lang.String r16 = r0.getSubTitle()
            goto L2c
        L2a:
            r16 = r14
        L2c:
            r17 = 1
            if (r16 == 0) goto L33
            r18 = r17
            goto L35
        L33:
            r18 = r7
        L35:
            if (r16 != 0) goto L38
            goto L3a
        L38:
            r17 = r7
        L3a:
            if (r6 == 0) goto L46
            if (r18 == 0) goto L43
            r19 = 128(0x80, double:6.3E-322)
        L40:
            long r2 = r2 | r19
            goto L46
        L43:
            r19 = 64
            goto L40
        L46:
            long r19 = r2 & r12
            int r6 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r6 == 0) goto L56
            if (r17 == 0) goto L53
            r19 = 512(0x200, double:2.53E-321)
        L50:
            long r2 = r2 | r19
            goto L56
        L53:
            r19 = 256(0x100, double:1.265E-321)
            goto L50
        L56:
            if (r18 == 0) goto L5a
            r6 = r7
            goto L61
        L5a:
            r6 = r15
            goto L61
        L5c:
            r6 = r7
            r17 = r6
            r16 = r14
        L61:
            long r18 = r2 & r10
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r18 == 0) goto L83
            int r18 = p338q8.I8.f70159b
            r18 = r4
            boolean r4 = r0 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r4 == 0) goto L79
            r4 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r4 = (com.apple.android.music.model.CommonHeaderCollectionItem) r4
            boolean r4 = r4.isShowCheckMark()
            if (r4 == 0) goto L79
            goto L7a
        L79:
            r7 = r15
        L7a:
            if (r0 == 0) goto L81
            android.graphics.drawable.Drawable r4 = r0.getIconDrawable()
            goto L86
        L81:
            r4 = r14
            goto L86
        L83:
            r18 = r4
            goto L81
        L86:
            long r20 = r2 & r8
            int r5 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            if (r5 == 0) goto L97
            if (r0 == 0) goto L97
            java.lang.String r5 = r0.getTitle()
            r15 = r6
            r6 = r7
        L94:
            r7 = r17
            goto La3
        L97:
            r15 = r6
            r6 = r7
            r5 = r14
            goto L94
        L9b:
            r18 = r4
            r6 = r7
            r15 = r6
            r4 = r14
            r5 = r4
            r16 = r5
        La3:
            long r12 = r12 & r2
            int r12 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r12 == 0) goto Lb0
            if (r7 == 0) goto Lac
            java.lang.String r16 = ""
        Lac:
            android.text.Spanned r14 = android.text.Html.fromHtml(r16)
        Lb0:
            r16 = 32
            long r16 = r2 & r16
            int r7 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r7 == 0) goto Lca
            android.view.View r7 = r1.f69985c0
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            U8.b r13 = r1.f70066g0
            r7.setOnClickListener(r13)
            android.view.View r7 = r1.f69985c0
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            U8.c r13 = r1.f70067h0
            r7.setOnLongClickListener(r13)
        Lca:
            long r10 = r10 & r2
            int r7 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r7 == 0) goto L117
            androidx.databinding.f r7 = r1.f30570k
            r7.p()
            android.view.View r7 = r1.f69986d0
            com.apple.android.music.common.views.TintableImageView r7 = (com.apple.android.music.common.views.TintableImageView) r7
            r7.setImageDrawable(r4)
            androidx.databinding.f r4 = r1.f30570k
            r4.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f69980X
            java.text.DateFormat r7 = p338q8.G0.f69971a
            boolean r7 = r0 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r7 == 0) goto L100
            com.apple.android.music.model.CommonHeaderCollectionItem r0 = (com.apple.android.music.model.CommonHeaderCollectionItem) r0
            boolean r0 = r0.isShowCheckMark()
            if (r0 == 0) goto L100
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r7 = 2131099777(0x7f060081, float:1.7811917E38)
            int r0 = r0.getColor(r7)
            goto L10f
        L100:
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r7 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r0 = r0.getColor(r7)
        L10f:
            r4.setTextColor(r0)
            com.apple.android.music.common.views.TintableImageView r0 = r1.f70065f0
            r0.setVisibility(r6)
        L117:
            long r2 = r2 & r8
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto L121
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69980X
            I2.e.a(r0, r5)
        L121:
            if (r12 == 0) goto L12d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70064e0
            I2.e.a(r0, r14)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70064e0
            r0.setVisibility(r15)
        L12d:
            return
        L12e:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L12e
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70068i0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f70068i0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
