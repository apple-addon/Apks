package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L7 extends p338q8.K7 implements U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70433g0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70434b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70435c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.TintableImageView f70436d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f70437e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70438f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.L7.f70433g0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public L7(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.L7.f70433g0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            android.view.View r1 = (android.view.View) r1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f70438f0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 1
            r1 = r0[r6]
            com.apple.android.music.common.CustomImageView r1 = (com.apple.android.music.common.CustomImageView) r1
            r5.f70434b0 = r1
            r1.setTag(r2)
            r1 = 2
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r5.f70435c0 = r1
            r1.setTag(r2)
            r1 = 3
            r0 = r0[r1]
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r5.f70436d0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r6)
            r5.f70437e0 = r7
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
            long r4 = r2.f70438f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70438f0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70438f0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70438f0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70438f0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70438f0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 144(0x90, float:2.02E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f70438f0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f70438f0 = r4     // Catch: java.lang.Throwable -> L45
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
            com.apple.android.music.common.R0 r3 = r1.f70343Z
            int r0 = r1.f70344a0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70342Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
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
            r5.f70344a0 = r6
            monitor-enter(r5)
            long r6 = r5.f70438f0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70438f0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f70343Z = r7
            monitor-enter(r5)
            long r6 = r5.f70438f0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f70438f0 = r6     // Catch: java.lang.Throwable -> L38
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
            r5.f70342Y = r7
            monitor-enter(r5)
            long r6 = r5.f70438f0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f70438f0 = r6     // Catch: java.lang.Throwable -> L57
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
            r24 = this;
            r1 = r24
            monitor-enter(r24)
            long r2 = r1.f70438f0     // Catch: java.lang.Throwable -> L10c
            r4 = 0
            r1.f70438f0 = r4     // Catch: java.lang.Throwable -> L10c
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L10c
            com.apple.android.music.model.CollectionItemView r9 = r1.f70342Y
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 65
            r10 = 73
            r17 = 97
            r19 = 113(0x71, double:5.6E-322)
            r8 = 0
            r12 = 0
            if (r0 == 0) goto Lb0
            long r13 = r2 & r10
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 == 0) goto L2a
            if (r9 == 0) goto L2a
            java.lang.String r0 = r9.getImageUrl()
            goto L2b
        L2a:
            r0 = r8
        L2b:
            long r13 = r2 & r19
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L9a
            r13 = 0
            if (r9 == 0) goto L3f
            boolean r14 = r9.isFollowing()
            java.lang.String r15 = r9.getTitle()
        L3c:
            r21 = r4
            goto L42
        L3f:
            r15 = r8
            r14 = r13
            goto L3c
        L42:
            r4 = 1
            if (r14 != r4) goto L46
            r13 = r4
        L46:
            long r4 = r2 & r17
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L55
            if (r13 == 0) goto L52
            r4 = 256(0x100, double:1.265E-321)
        L50:
            long r2 = r2 | r4
            goto L55
        L52:
            r4 = 128(0x80, double:6.3E-322)
            goto L50
        L55:
            long r4 = r2 & r19
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L64
            if (r13 == 0) goto L61
            r4 = 1024(0x400, double:5.06E-321)
        L5f:
            long r2 = r2 | r4
            goto L64
        L61:
            r4 = 512(0x200, double:2.53E-321)
            goto L5f
        L64:
            long r4 = r2 & r17
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L7f
            com.apple.android.music.common.views.TintableImageView r4 = r1.f70436d0
            android.content.Context r4 = r4.getContext()
            if (r13 == 0) goto L7b
            r5 = 2131231510(0x7f080316, float:1.8079103E38)
        L75:
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r5)
            r8 = r4
            goto L7f
        L7b:
            r5 = 2131231501(0x7f08030d, float:1.8079085E38)
            goto L75
        L7f:
            com.apple.android.music.common.views.TintableImageView r4 = r1.f70436d0
            android.content.res.Resources r4 = r4.getResources()
            if (r13 == 0) goto L8f
            r5 = 2132018542(0x7f14056e, float:1.9675394E38)
        L8a:
            java.lang.String r4 = r4.getString(r5)
            goto L93
        L8f:
            r5 = 2132019094(0x7f140796, float:1.9676513E38)
            goto L8a
        L93:
            java.lang.String r4 = A.c.d(r4, r15)
            r5 = r8
            r8 = r15
            goto L9e
        L9a:
            r21 = r4
            r4 = r8
            r5 = r4
        L9e:
            long r13 = r2 & r6
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 == 0) goto Laa
            if (r9 == 0) goto Laa
            float r12 = r9.getImageAspectRatio()
        Laa:
            r23 = r8
            r8 = r0
            r0 = r23
            goto Lb5
        Lb0:
            r21 = r4
            r0 = r8
            r4 = r0
            r5 = r4
        Lb5:
            long r6 = r6 & r2
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Lbf
            com.apple.android.music.common.CustomImageView r6 = r1.f70434b0
            r6.setAspectRatio(r12)
        Lbf:
            long r6 = r2 & r10
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Ld6
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70434b0
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Ld6:
            r6 = 81
            long r6 = r6 & r2
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Le2
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70435c0
            I2.e.a(r6, r0)
        Le2:
            r6 = 64
            long r6 = r6 & r2
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 == 0) goto Lf0
            com.apple.android.music.common.views.TintableImageView r0 = r1.f70436d0
            U8.b r6 = r1.f70437e0
            r0.setOnClickListener(r6)
        Lf0:
            long r6 = r2 & r19
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 == 0) goto L100
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r0 < r6) goto L100
            com.apple.android.music.common.views.TintableImageView r0 = r1.f70436d0
            r0.setContentDescription(r4)
        L100:
            long r2 = r2 & r17
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L10b
            com.apple.android.music.common.views.TintableImageView r0 = r1.f70436d0
            r0.setImageDrawable(r5)
        L10b:
            return
        L10c:
            r0 = move-exception
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L10c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70438f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70438f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
