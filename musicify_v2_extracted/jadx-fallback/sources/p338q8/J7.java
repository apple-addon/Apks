package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J7 extends p338q8.I7 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f70264c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.ImageView f70265d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70266e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70267f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f70268g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.c f70269h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f70270i0;

    public J7(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 4
            r2 = r0[r2]
            android.view.View r2 = (android.view.View) r2
            r4.<init>(r5, r6, r2)
            r2 = -1
            r4.f70270i0 = r2
            android.view.View r5 = r4.f70154X
            r5.setTag(r1)
            r5 = 0
            r5 = r0[r5]
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r4.f70264c0 = r5
            r5.setTag(r1)
            r5 = 1
            r2 = r0[r5]
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r4.f70265d0 = r2
            r2.setTag(r1)
            r2 = 2
            r3 = r0[r2]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r4.f70266e0 = r3
            r3.setTag(r1)
            r3 = 3
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r4.f70267f0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r2)
            r4.f70268g0 = r6
            U8.c r6 = new U8.c
            r6.<init>(r4, r5)
            r4.f70269h0 = r6
            r4.x()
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
            long r4 = r2.f70270i0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70270i0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70270i0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f70270i0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70270i0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f70270i0 = r4     // Catch: java.lang.Throwable -> L34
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
            com.apple.android.music.common.R0 r3 = r1.f70156Z
            int r0 = r1.f70157a0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70155Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70156Z
            int r1 = r2.f70157a0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70155Y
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
            r5.f70157a0 = r6
            monitor-enter(r5)
            long r6 = r5.f70270i0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70270i0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f70155Y = r7
            monitor-enter(r5)
            long r6 = r5.f70270i0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70270i0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f70156Z = r7
            monitor-enter(r5)
            long r6 = r5.f70270i0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70270i0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r2 = 175(0xaf, float:2.45E-43)
            if (r2 != r6) goto L79
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70158b0 = r6
            monitor-enter(r5)
            long r6 = r5.f70270i0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f70270i0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f70270i0     // Catch: java.lang.Throwable -> L129
            r4 = 0
            r1.f70270i0 = r4     // Catch: java.lang.Throwable -> L129
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L129
            int r0 = r1.f70157a0
            com.apple.android.music.model.CollectionItemView r9 = r1.f70155Y
            int r6 = r1.f70158b0
            r7 = 74
            long r10 = r2 & r7
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 0
            if (r10 == 0) goto L2f
            if (r0 != r6) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = r12
        L20:
            if (r10 == 0) goto L2b
            if (r0 == 0) goto L28
            r13 = 256(0x100, double:1.265E-321)
        L26:
            long r2 = r2 | r13
            goto L2b
        L28:
            r13 = 128(0x80, double:6.3E-322)
            goto L26
        L2b:
            if (r0 == 0) goto L2f
            r0 = r11
            goto L30
        L2f:
            r0 = r12
        L30:
            r13 = 113(0x71, double:5.6E-322)
            long r13 = r13 & r2
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 81
            r15 = 65
            r17 = 97
            r10 = 0
            r19 = 0
            if (r6 == 0) goto La2
            long r20 = r2 & r17
            int r6 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r6 == 0) goto L4d
            if (r9 == 0) goto L4d
            java.lang.String r6 = r9.getTitle()
            goto L4e
        L4d:
            r6 = r10
        L4e:
            long r20 = r2 & r15
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto L8a
            if (r9 == 0) goto L5f
            int r21 = r9.getContentType()
            float r22 = r9.getImageAspectRatio()
            goto L63
        L5f:
            r21 = r12
            r22 = r19
        L63:
            java.lang.Integer r21 = java.lang.Integer.valueOf(r21)
            boolean r21 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r21)
            if (r20 == 0) goto L77
            if (r21 == 0) goto L74
            r23 = 5120(0x1400, double:2.5296E-320)
        L71:
            long r2 = r2 | r23
            goto L77
        L74:
            r23 = 2560(0xa00, double:1.265E-320)
            goto L71
        L77:
            r23 = r4
            if (r21 == 0) goto L7c
            goto L90
        L7c:
            android.widget.LinearLayout r4 = r1.f70264c0
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r19 = r4.getDimension(r5)
            goto L90
        L8a:
            r23 = r4
            r21 = r12
            r22 = r19
        L90:
            long r4 = r2 & r13
            int r4 = (r4 > r23 ? 1 : (r4 == r23 ? 0 : -1))
            if (r4 == 0) goto L9c
            if (r9 == 0) goto L9c
            java.lang.String r10 = r9.getImageUrl()
        L9c:
            r4 = r6
            r5 = r19
            r6 = r22
            goto Laa
        La2:
            r23 = r4
            r4 = r10
            r21 = r12
            r5 = r19
            r6 = r5
        Laa:
            r19 = 4096(0x1000, double:2.0237E-320)
            long r19 = r2 & r19
            int r19 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r19 == 0) goto Lc8
            boolean r20 = com.apple.android.music.collection.mediaapi.controller.b.p(r9)
            if (r19 == 0) goto Lc2
            if (r20 == 0) goto Lbf
            r25 = 16384(0x4000, double:8.095E-320)
        Lbc:
            long r2 = r2 | r25
            goto Lc2
        Lbf:
            r25 = 8192(0x2000, double:4.0474E-320)
            goto Lbc
        Lc2:
            if (r20 == 0) goto Lc5
            goto Lc8
        Lc5:
            r19 = 4
            goto Lca
        Lc8:
            r19 = r12
        Lca:
            long r15 = r15 & r2
            int r15 = (r15 > r23 ? 1 : (r15 == r23 ? 0 : -1))
            if (r15 == 0) goto Ld4
            if (r21 == 0) goto Ld3
            r11 = r19
        Ld3:
            r12 = r11
        Ld4:
            long r7 = r7 & r2
            int r7 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r7 == 0) goto Lde
            android.view.View r7 = r1.f70154X
            r7.setVisibility(r0)
        Lde:
            r7 = 64
            long r7 = r7 & r2
            int r0 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r0 == 0) goto Lf3
            android.widget.LinearLayout r0 = r1.f70264c0
            U8.c r7 = r1.f70269h0
            r0.setOnLongClickListener(r7)
            android.widget.LinearLayout r0 = r1.f70264c0
            U8.b r7 = r1.f70268g0
            r0.setOnClickListener(r7)
        Lf3:
            if (r15 == 0) goto L104
            android.widget.LinearLayout r0 = r1.f70264c0
            I2.f.e(r0, r5)
            android.widget.ImageView r0 = r1.f70265d0
            r0.setVisibility(r12)
            com.apple.android.music.common.CustomImageView r0 = r1.f70266e0
            r0.setAspectRatio(r6)
        L104:
            long r5 = r2 & r13
            int r0 = (r5 > r23 ? 1 : (r5 == r23 ? 0 : -1))
            if (r0 == 0) goto L11d
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70266e0
            r13 = 0
            r14 = 0
            r8 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L11d:
            long r2 = r2 & r17
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L128
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70267f0
            I2.e.a(r0, r4)
        L128:
            return
        L129:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L129
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70270i0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70270i0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
