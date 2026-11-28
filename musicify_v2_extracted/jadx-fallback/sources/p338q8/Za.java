package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Za extends p338q8.Ya {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71733Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71734a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.Space f71735b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71736c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71737d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.Space f71738e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71739f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71740g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71741h0;

    public Za(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 9
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f71741h0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71733Z = r6
            r6.setTag(r1)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71734a0 = r6
            r6.setTag(r1)
            r6 = 3
            r6 = r0[r6]
            android.widget.Space r6 = (android.widget.Space) r6
            r5.f71735b0 = r6
            r6.setTag(r1)
            r6 = 4
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71736c0 = r6
            r6.setTag(r1)
            r6 = 5
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71737d0 = r6
            r6.setTag(r1)
            r6 = 6
            r6 = r0[r6]
            android.widget.Space r6 = (android.widget.Space) r6
            r5.f71738e0 = r6
            r6.setTag(r1)
            r6 = 7
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71739f0 = r6
            r6.setTag(r1)
            r6 = 8
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71740g0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71741h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71741h0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        Lb:
            r0 = 92
            if (r0 != r3) goto L15
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L15:
            r0 = 170(0xaa, float:2.38E-43)
            if (r0 != r3) goto L1f
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L1f:
            r0 = 95
            if (r0 != r3) goto L28
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f71647Y = r4
            return r1
        L28:
            r2 = 174(0xae, float:2.44E-43)
            if (r2 != r3) goto L32
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L32:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f71741h0     // Catch: java.lang.Throwable -> L156
            r4 = 0
            r1.f71741h0 = r4     // Catch: java.lang.Throwable -> L156
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L156
            com.apple.android.music.model.CollectionItemView r0 = r1.f71646X
            r6 = 33
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto Lfb
            if (r0 == 0) goto L31
            java.lang.String r9 = r0.getContentBody1()
            java.lang.String r11 = r0.getContentTitle1()
            java.lang.String r12 = r0.getContentTitle3()
            java.lang.String r13 = r0.getContentTitle2()
            java.lang.String r14 = r0.getContentBody2()
            java.lang.String r0 = r0.getContentBody3()
            goto L36
        L31:
            r0 = r9
            r11 = r0
            r12 = r11
            r13 = r12
            r14 = r13
        L36:
            r15 = 1
            if (r9 == 0) goto L3c
            r16 = r15
            goto L3e
        L3c:
            r16 = r10
        L3e:
            if (r11 == 0) goto L43
            r17 = r15
            goto L45
        L43:
            r17 = r10
        L45:
            if (r12 == 0) goto L4a
            r18 = r15
            goto L4c
        L4a:
            r18 = r10
        L4c:
            if (r13 == 0) goto L51
            r19 = r15
            goto L53
        L51:
            r19 = r10
        L53:
            if (r14 == 0) goto L58
            r20 = r15
            goto L5a
        L58:
            r20 = r10
        L5a:
            if (r0 == 0) goto L5d
            goto L5e
        L5d:
            r15 = r10
        L5e:
            if (r8 == 0) goto L6a
            if (r16 == 0) goto L67
            r21 = 128(0x80, double:6.3E-322)
        L64:
            long r2 = r2 | r21
            goto L6a
        L67:
            r21 = 64
            goto L64
        L6a:
            long r21 = r2 & r6
            int r8 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r8 == 0) goto L7a
            if (r17 == 0) goto L77
            r21 = 512(0x200, double:2.53E-321)
        L74:
            long r2 = r2 | r21
            goto L7a
        L77:
            r21 = 256(0x100, double:1.265E-321)
            goto L74
        L7a:
            long r21 = r2 & r6
            int r8 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r8 == 0) goto L8c
            if (r18 == 0) goto L88
            r21 = 131072(0x20000, double:6.4758E-319)
        L85:
            long r2 = r2 | r21
            goto L8c
        L88:
            r21 = 65536(0x10000, double:3.2379E-319)
            goto L85
        L8c:
            long r21 = r2 & r6
            int r8 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r8 == 0) goto L9c
            if (r19 == 0) goto L99
            r21 = 8192(0x2000, double:4.0474E-320)
        L96:
            long r2 = r2 | r21
            goto L9c
        L99:
            r21 = 4096(0x1000, double:2.0237E-320)
            goto L96
        L9c:
            long r21 = r2 & r6
            int r8 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r8 == 0) goto Lac
            if (r20 == 0) goto La9
            r21 = 2048(0x800, double:1.012E-320)
        La6:
            long r2 = r2 | r21
            goto Lac
        La9:
            r21 = 1024(0x400, double:5.06E-321)
            goto La6
        Lac:
            long r21 = r2 & r6
            int r8 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r8 == 0) goto Lbd
            if (r15 == 0) goto Lba
            r21 = 32768(0x8000, double:1.61895E-319)
        Lb7:
            long r2 = r2 | r21
            goto Lbd
        Lba:
            r21 = 16384(0x4000, double:8.095E-320)
            goto Lb7
        Lbd:
            r8 = 8
            if (r16 == 0) goto Lc4
            r16 = r10
            goto Lc6
        Lc4:
            r16 = r8
        Lc6:
            if (r17 == 0) goto Lcb
            r17 = r10
            goto Lcd
        Lcb:
            r17 = r8
        Lcd:
            if (r18 == 0) goto Ld2
            r18 = r10
            goto Ld4
        Ld2:
            r18 = r8
        Ld4:
            if (r19 == 0) goto Ld9
            r19 = r10
            goto Ldb
        Ld9:
            r19 = r8
        Ldb:
            if (r20 == 0) goto Le0
            r20 = r10
            goto Le2
        Le0:
            r20 = r8
        Le2:
            if (r15 == 0) goto Le5
            goto Le6
        Le5:
            r10 = r8
        Le6:
            r8 = r0
            r0 = r9
            r9 = r11
            r11 = r16
            r15 = r19
            r23 = r6
            r6 = r10
            r10 = r17
            r16 = r4
            r5 = r18
            r4 = r20
            r18 = r23
            goto L109
        Lfb:
            r16 = r4
            r18 = r6
            r0 = r9
            r8 = r0
            r12 = r8
            r13 = r12
            r14 = r13
            r4 = r10
            r5 = r4
            r6 = r5
            r11 = r6
            r15 = r11
        L109:
            long r2 = r2 & r18
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L155
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71733Z
            I2.e.a(r2, r9)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71733Z
            r2.setVisibility(r10)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71734a0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71734a0
            r0.setVisibility(r11)
            android.widget.Space r0 = r1.f71735b0
            r0.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71736c0
            I2.e.a(r0, r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71736c0
            r0.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71737d0
            I2.e.a(r0, r14)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71737d0
            r0.setVisibility(r4)
            android.widget.Space r0 = r1.f71738e0
            r0.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71739f0
            I2.e.a(r0, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71739f0
            r0.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71740g0
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71740g0
            r0.setVisibility(r6)
        L155:
            return
        L156:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L156
            throw r0
    }

    @Override // p338q8.Ya
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71646X = r5
            monitor-enter(r4)
            long r0 = r4.f71741h0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71741h0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Ya
    public final void p0(com.apple.android.music.common.R0 r1) {
            r0 = this;
            r0.f71647Y = r1
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71741h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71741h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
