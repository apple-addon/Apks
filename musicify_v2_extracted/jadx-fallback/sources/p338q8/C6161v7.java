package p338q8;

/* JADX INFO: renamed from: q8.v7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6161v7 extends p338q8.AbstractC6144u7 implements U8.c.a, U8.a.InterfaceC0232a, U8.b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73692m0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f73693f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73694g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73695h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.c f73696i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.a f73697j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f73698k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f73699l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6161v7.f73692m0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364549(0x7f0a0ac5, float:1.8348938E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public C6161v7(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.C6161v7.f73692m0
            r1 = 7
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 5
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            com.apple.android.music.common.views.CustomCheckBox r7 = (com.apple.android.music.common.views.CustomCheckBox) r7
            r9 = 2
            r3 = r0[r9]
            r8 = r3
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r3 = 6
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            r10 = -1
            r3.f73699l0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            com.apple.android.music.common.views.CustomCheckBox r10 = r3.f73620X
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r3.f73693f0 = r10
            r10.setTag(r2)
            r10 = 3
            r11 = r0[r10]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f73694g0 = r11
            r11.setTag(r2)
            r11 = 4
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f73695h0 = r11
            r11.setTag(r2)
            android.view.View r11 = r3.f73626d0
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.c r11 = new U8.c
            r11.<init>(r3, r9)
            r3.f73696i0 = r11
            U8.a r11 = new U8.a
            r11.<init>(r3, r10)
            r3.f73697j0 = r11
            U8.b r10 = new U8.b
            r10.<init>(r3, r1)
            r3.f73698k0 = r10
            r3.x()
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
            long r4 = r2.f73699l0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73699l0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73699l0     // Catch: java.lang.Throwable -> L23
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f73699l0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73699l0     // Catch: java.lang.Throwable -> L34
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f73699l0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73699l0     // Catch: java.lang.Throwable -> L45
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f73699l0 = r4     // Catch: java.lang.Throwable -> L45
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f73623a0
            int r0 = r1.f73624b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73621Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f73623a0
            int r1 = r2.f73624b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f73621Y
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int r2, android.widget.CompoundButton r3, boolean r4) {
            r1 = this;
            com.apple.android.music.common.R0 r2 = r1.f73623a0
            int r0 = r1.f73624b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73621Y
            if (r2 == 0) goto Lb
            r2.e(r3, r4, r1, r0)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 219(0xdb, float:3.07E-43)
            r1 = 1
            if (r0 != r6) goto Lb
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r1
        Lb:
            r0 = 13
            if (r0 != r6) goto L15
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r1
        L15:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r6) goto L34
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73624b0 = r6
            monitor-enter(r5)
            long r6 = r5.f73699l0     // Catch: java.lang.Throwable -> L31
            r2 = 8
            long r6 = r6 | r2
            r5.f73699l0 = r6     // Catch: java.lang.Throwable -> L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L31
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L31:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L31
            throw r6
        L34:
            r0 = 45
            if (r0 != r6) goto L3d
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f73627e0 = r7
            return r1
        L3d:
            r0 = 233(0xe9, float:3.27E-43)
            if (r0 != r6) goto L5c
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73622Z = r6
            monitor-enter(r5)
            long r6 = r5.f73699l0     // Catch: java.lang.Throwable -> L59
            r2 = 32
            long r6 = r6 | r2
            r5.f73699l0 = r6     // Catch: java.lang.Throwable -> L59
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L59
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L59:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L59
            throw r6
        L5c:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L7b
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f73621Y = r7
            monitor-enter(r5)
            long r6 = r5.f73699l0     // Catch: java.lang.Throwable -> L78
            r3 = 1
            long r6 = r6 | r3
            r5.f73699l0 = r6     // Catch: java.lang.Throwable -> L78
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L78
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L78:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L78
            throw r6
        L7b:
            r2 = 95
            if (r2 != r6) goto L96
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73623a0 = r7
            monitor-enter(r5)
            long r6 = r5.f73699l0     // Catch: java.lang.Throwable -> L93
            r3 = 64
            long r6 = r6 | r3
            r5.f73699l0 = r6     // Catch: java.lang.Throwable -> L93
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L93
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L93:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L93
            throw r6
        L96:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f73699l0     // Catch: java.lang.Throwable -> L100
            r4 = 0
            r1.f73699l0 = r4     // Catch: java.lang.Throwable -> L100
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L100
            boolean r0 = r1.f73622Z
            com.apple.android.music.model.CollectionItemView r9 = r1.f73621Y
            r6 = 1056(0x420, double:5.217E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 1921(0x781, double:9.49E-321)
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r10 = 1153(0x481, double:5.697E-321)
            r12 = 1793(0x701, double:8.86E-321)
            r14 = 1025(0x401, double:5.064E-321)
            r8 = 0
            r16 = r4
            r4 = 0
            if (r7 == 0) goto L57
            long r18 = r2 & r14
            int r5 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r5 == 0) goto L2f
            int r5 = p338q8.I8.I(r9)
            goto L30
        L2f:
            r5 = r4
        L30:
            long r18 = r2 & r12
            int r7 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r7 == 0) goto L41
            if (r9 == 0) goto L41
            boolean r7 = r9.isExplicit()
            java.lang.String r18 = r9.getTitle()
            goto L44
        L41:
            r7 = r4
            r18 = r8
        L44:
            long r19 = r2 & r10
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r19 == 0) goto L50
            if (r9 == 0) goto L50
            java.lang.String r8 = r9.getImageUrl()
        L50:
            r21 = r18
            r18 = r8
            r8 = r21
            goto L5b
        L57:
            r5 = r4
            r7 = r5
            r18 = r8
        L5b:
            if (r6 == 0) goto L62
            com.apple.android.music.common.views.CustomCheckBox r6 = r1.f73620X
            I2.a.a(r6, r0)
        L62:
            r19 = 1024(0x400, double:5.06E-321)
            long r19 = r2 & r19
            int r0 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r0 == 0) goto L7f
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f73620X
            U8.a r6 = r1.f73697j0
            r0.setOnCheckedChangeListener(r6)
            android.widget.FrameLayout r0 = r1.f73693f0
            U8.b r6 = r1.f73698k0
            r0.setOnClickListener(r6)
            android.widget.FrameLayout r0 = r1.f73693f0
            U8.c r6 = r1.f73696i0
            r0.setOnLongClickListener(r6)
        L7f:
            long r14 = r14 & r2
            int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r0 == 0) goto Lcc
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73694g0
            r0.setMaxLines(r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73694g0
            p338q8.G0.w(r0, r9)
            java.lang.Object r0 = r1.f73627e0
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73694g0
            r0.s(r5, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73694g0
            p338q8.G0.t(r0, r9)
            java.lang.Object r0 = r1.f73627e0
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73695h0
            r0.H(r5, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73695h0
            p338q8.G0.t(r0, r9)
            java.lang.Object r0 = r1.f73627e0
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73695h0
            r0.m(r5, r9)
            java.lang.Object r0 = r1.f73627e0
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73695h0
            r0.d(r5, r9, r4)
        Lcc:
            r4 = 1281(0x501, double:6.33E-321)
            long r4 = r4 & r2
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto Ld8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73694g0
            I2.e.a(r0, r8)
        Ld8:
            long r4 = r2 & r12
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto Le3
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73694g0
            p338q8.T1.b(r0, r7, r8)
        Le3:
            long r2 = r2 & r10
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto Lff
            java.lang.Object r0 = r1.f73627e0
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            android.view.View r0 = r1.f73626d0
            r7 = r0
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r8 = r18
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lff:
            return
        L100:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L100
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73699l0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f73699l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
