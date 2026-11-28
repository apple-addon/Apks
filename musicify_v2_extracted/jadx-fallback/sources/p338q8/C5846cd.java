package p338q8;

/* JADX INFO: renamed from: q8.cd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5846cd extends p338q8.AbstractC5987l2 implements U8.a.InterfaceC0232a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72051h0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f72052d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72053e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.a f72054f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72055g0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5846cd.f72051h0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364572(0x7f0a0adc, float:1.8348985E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public C5846cd(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.C5846cd.f72051h0
            r1 = 7
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            com.apple.android.music.common.views.CustomCheckBox r7 = (com.apple.android.music.common.views.CustomCheckBox) r7
            r3 = 5
            r3 = r0[r3]
            r8 = r3
            android.view.View r8 = (android.view.View) r8
            r3 = 4
            r3 = r0[r3]
            r9 = r3
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r3 = 6
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r4 = r10
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = -1
            r4.f72055g0 = r10
            android.view.View r10 = r4.f72836X
            com.apple.android.music.common.views.CustomCheckBox r10 = (com.apple.android.music.common.views.CustomCheckBox) r10
            r10.setTag(r2)
            android.view.View r10 = r4.f72840b0
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r10.setTag(r2)
            r10 = 2
            r10 = r0[r10]
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r4.f72052d0 = r10
            r10.setTag(r2)
            r10 = 3
            r10 = r0[r10]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r4.f72053e0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r10, r4)
            U8.a r10 = new U8.a
            r10.<init>(r4, r1)
            r4.f72054f0 = r10
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72055g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72055g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72055g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72055g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f72055g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72055g0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f72055g0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72055g0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int r2, android.widget.CompoundButton r3, boolean r4) {
            r1 = this;
            com.apple.android.music.common.R0 r2 = r1.f72837Y
            int r0 = r1.f72838Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            if (r2 == 0) goto Lb
            r2.e(r3, r4, r1, r0)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72838Z = r6
            monitor-enter(r5)
            long r6 = r5.f72055g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72055g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 95
            if (r1 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72837Y = r7
            monitor-enter(r5)
            long r6 = r5.f72055g0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f72055g0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72841c0 = r7
            monitor-enter(r5)
            long r6 = r5.f72055g0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f72055g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.f72055g0     // Catch: java.lang.Throwable -> Lcc
            r4 = 0
            r1.f72055g0 = r4     // Catch: java.lang.Throwable -> Lcc
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lcc
            com.apple.android.music.model.CollectionItemView r9 = r1.f72841c0
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 97
            r10 = 65
            r12 = 89
            r8 = 0
            r14 = 0
            r15 = 0
            if (r0 == 0) goto L75
            long r16 = r2 & r12
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 == 0) goto L2d
            if (r9 == 0) goto L2d
            java.lang.String r0 = r9.getImageUrl()
            java.lang.String[] r16 = r9.getImageUrls()
            goto L30
        L2d:
            r0 = r8
            r16 = r0
        L30:
            long r17 = r2 & r10
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L40
            if (r9 == 0) goto L40
            boolean r14 = r9.isSharedPlaylist()
            float r15 = r9.getImageAspectRatio()
        L40:
            long r17 = r2 & r6
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L6a
            if (r9 == 0) goto L4c
            java.lang.String r8 = r9.getTitle()
        L4c:
            r17 = r4
            android.view.View r4 = r1.f72840b0
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017722(0x7f14023a, float:1.967373E38)
            r19 = r6
            java.lang.Object[] r6 = new java.lang.Object[]{r8}
            java.lang.String r4 = r4.getString(r5, r6)
            r5 = r8
            r8 = r0
            r0 = r5
            r5 = r12
            r12 = r16
            goto L7d
        L6a:
            r17 = r4
            r19 = r6
            r4 = r8
            r5 = r12
            r12 = r16
            r8 = r0
            r0 = r4
            goto L7d
        L75:
            r17 = r4
            r19 = r6
            r0 = r8
            r4 = r0
            r5 = r12
            r12 = r4
        L7d:
            long r10 = r10 & r2
            int r7 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r7 == 0) goto L8e
            android.view.View r7 = r1.f72836X
            com.apple.android.music.common.views.CustomCheckBox r7 = (com.apple.android.music.common.views.CustomCheckBox) r7
            I2.a.a(r7, r14)
            com.apple.android.music.common.CustomImageView r7 = r1.f72052d0
            r7.setAspectRatio(r15)
        L8e:
            r10 = 64
            long r10 = r10 & r2
            int r7 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r7 == 0) goto L9e
            android.view.View r7 = r1.f72836X
            com.apple.android.music.common.views.CustomCheckBox r7 = (com.apple.android.music.common.views.CustomCheckBox) r7
            U8.a r10 = r1.f72054f0
            r7.setOnCheckedChangeListener(r10)
        L9e:
            long r10 = r2 & r19
            int r7 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r7 == 0) goto Lb5
            int r7 = androidx.databinding.ViewDataBinding.f30553L
            r10 = 4
            if (r7 < r10) goto Lb0
            android.view.View r7 = r1.f72840b0
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r7.setContentDescription(r4)
        Lb0:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72053e0
            I2.e.a(r4, r0)
        Lb5:
            long r2 = r2 & r5
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto Lcb
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f72052d0
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lcb:
            return
        Lcc:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lcc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72055g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f72055g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
