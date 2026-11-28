package p338q8;

/* JADX INFO: renamed from: q8.p7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6060p7 extends p338q8.AbstractC6043o7 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73187i0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.RelativeLayout f73188b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f73189c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73190d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73191e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.c f73192f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f73193g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73194h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6060p7.f73187i0 = r0
            r1 = 2131363587(0x7f0a0703, float:1.8346987E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363595(0x7f0a070b, float:1.8347003E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public C6060p7(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.C6060p7.f73187i0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 5
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f73194h0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r5.f73188b0 = r6
            r6.setTag(r2)
            r6 = r0[r1]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f73189c0 = r6
            r6.setTag(r2)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f73190d0 = r3
            r3.setTag(r2)
            r3 = 3
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f73191e0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f73192f0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r1)
            r5.f73193g0 = r6
            r5.x()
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
            long r4 = r2.f73194h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73194h0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73194h0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f73194h0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f73194h0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f73194h0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f73194h0     // Catch: java.lang.Throwable -> L45
            r0 = 64
            long r4 = r4 | r0
            r2.f73194h0 = r4     // Catch: java.lang.Throwable -> L45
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
            com.apple.android.music.common.R0 r3 = r1.f73123Y
            int r0 = r1.f73124Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f73122X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f73123Y
            int r1 = r2.f73124Z
            com.apple.android.music.model.CollectionItemView r2 = r2.f73122X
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
            r5.f73124Z = r6
            monitor-enter(r5)
            long r6 = r5.f73194h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73194h0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f73123Y = r7
            monitor-enter(r5)
            long r6 = r5.f73194h0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f73194h0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 45
            if (r1 != r6) goto L44
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f73125a0 = r7
            return r0
        L44:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L63
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73122X = r7
            monitor-enter(r5)
            long r6 = r5.f73194h0     // Catch: java.lang.Throwable -> L60
            r3 = 1
            long r6 = r6 | r3
            r5.f73194h0 = r6     // Catch: java.lang.Throwable -> L60
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L60
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L60:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L60
            throw r6
        L63:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f73194h0     // Catch: java.lang.Throwable -> La6
            r4 = 0
            r1.f73194h0 = r4     // Catch: java.lang.Throwable -> La6
            monitor-exit(r23)     // Catch: java.lang.Throwable -> La6
            com.apple.android.music.model.CollectionItemView r9 = r1.f73122X
            r6 = 241(0xf1, double:1.19E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r17 = 225(0xe1, double:1.11E-321)
            r6 = 145(0x91, double:7.16E-322)
            r8 = 0
            r10 = 0
            if (r0 == 0) goto L3d
            long r11 = r2 & r6
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 == 0) goto L26
            if (r9 == 0) goto L26
            java.lang.String r0 = r9.getImageUrl()
            goto L27
        L26:
            r0 = r8
        L27:
            long r11 = r2 & r17
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L37
            if (r9 == 0) goto L37
            boolean r10 = r9.isExplicit()
            java.lang.String r8 = r9.getTitle()
        L37:
            r22 = r8
            r8 = r0
            r0 = r22
            goto L3e
        L3d:
            r0 = r8
        L3e:
            r11 = 128(0x80, double:6.3E-322)
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L53
            android.widget.RelativeLayout r11 = r1.f73188b0
            U8.b r12 = r1.f73193g0
            r11.setOnClickListener(r12)
            android.widget.RelativeLayout r11 = r1.f73188b0
            U8.c r12 = r1.f73192f0
            r11.setOnLongClickListener(r12)
        L53:
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L75
            java.lang.Object r6 = r1.f73125a0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f73189c0
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.CIRCLE
            r13 = 0
            r14 = 0
            r12 = r10
            r10 = 0
            r15 = r12
            r12 = 0
            r16 = r15
            r15 = 0
            r19 = r16
            r16 = 0
            r20 = r4
            r4 = r19
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L78
        L75:
            r20 = r4
            r4 = r10
        L78:
            r5 = 161(0xa1, double:7.95E-322)
            long r5 = r5 & r2
            int r5 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r5 == 0) goto L84
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73190d0
            I2.e.a(r5, r0)
        L84:
            r5 = 129(0x81, double:6.37E-322)
            long r5 = r5 & r2
            int r5 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r5 == 0) goto L9a
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73190d0
            p338q8.G0.w(r5, r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73190d0
            p338q8.G0.t(r5, r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73191e0
            p338q8.G0.t(r5, r9)
        L9a:
            long r2 = r2 & r17
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 == 0) goto La5
            com.apple.android.music.common.views.CustomTextView r1 = r1.f73190d0
            p338q8.T1.b(r1, r4, r0)
        La5:
            return
        La6:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> La6
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73194h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f73194h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
