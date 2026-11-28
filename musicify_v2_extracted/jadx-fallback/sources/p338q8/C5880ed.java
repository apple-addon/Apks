package p338q8;

/* JADX INFO: renamed from: q8.ed, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5880ed extends p338q8.AbstractC5863dd {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72251c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L59
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72251c0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72251c0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72251c0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72251c0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f72251c0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72251c0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f72251c0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72251c0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f72251c0     // Catch: java.lang.Throwable -> L56
            r0 = 64
            long r4 = r4 | r0
            r2.f72251c0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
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
            r2 = 95
            if (r2 != r3) goto L1c
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            return r1
        L1c:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f72251c0     // Catch: java.lang.Throwable -> L145
            r4 = 0
            r1.f72251c0 = r4     // Catch: java.lang.Throwable -> L145
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L145
            com.apple.android.music.model.CollectionItemView r9 = r1.f72172b0
            r6 = 249(0xf9, double:1.23E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 137(0x89, double:6.77E-322)
            r17 = 177(0xb1, double:8.74E-322)
            r10 = 129(0x81, double:6.37E-322)
            r12 = 193(0xc1, double:9.54E-322)
            r8 = 0
            r14 = 0
            r15 = 0
            if (r0 == 0) goto Lb1
            long r19 = r2 & r12
            int r0 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r16 = 1
            if (r0 == 0) goto L47
            if (r9 == 0) goto L2d
            java.lang.String r19 = r9.getSubTitle()
            goto L2f
        L2d:
            r19 = r8
        L2f:
            if (r19 != 0) goto L34
            r19 = r16
            goto L36
        L34:
            r19 = r14
        L36:
            if (r0 == 0) goto L42
            if (r19 == 0) goto L3f
            r20 = 512(0x200, double:2.53E-321)
        L3c:
            long r2 = r2 | r20
            goto L42
        L3f:
            r20 = 256(0x100, double:1.265E-321)
            goto L3c
        L42:
            if (r19 == 0) goto L47
            r0 = 8
            goto L48
        L47:
            r0 = r14
        L48:
            long r19 = r2 & r10
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L88
            if (r9 == 0) goto L5b
            int r15 = r9.getContentType()
            java.lang.String r20 = r9.getArtworkBGColor()
        L58:
            r21 = r4
            goto L5f
        L5b:
            r20 = r8
            r15 = r14
            goto L58
        L5f:
            r4 = 2
            if (r15 == r4) goto L6f
            r4 = 3
            if (r15 == r4) goto L6f
            r4 = 4
            if (r15 == r4) goto L6f
            r4 = 6
            if (r15 == r4) goto L6f
            r4 = 1065353216(0x3f800000, float:1.0)
        L6d:
            r15 = r4
            goto L73
        L6f:
            r4 = 1071877689(0x3fe38e39, float:1.7777778)
            goto L6d
        L73:
            int r4 = com.apple.android.music.utils.F.o(r20)
            r5 = -1
            if (r4 == r5) goto L7b
            goto L7d
        L7b:
            r16 = r14
        L7d:
            if (r19 == 0) goto L8e
            if (r16 == 0) goto L85
            r4 = 2048(0x800, double:1.012E-320)
        L83:
            long r2 = r2 | r4
            goto L8e
        L85:
            r4 = 1024(0x400, double:5.06E-321)
            goto L83
        L88:
            r21 = r4
            r20 = r8
            r16 = r14
        L8e:
            long r4 = r2 & r17
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L9f
            if (r9 == 0) goto L9f
            boolean r4 = r9.isExplicit()
            java.lang.String r5 = r9.getTitle()
            goto La1
        L9f:
            r5 = r8
            r4 = r14
        La1:
            long r23 = r2 & r6
            int r19 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r19 == 0) goto Lae
            if (r9 == 0) goto Lae
            java.lang.String r19 = r9.getImageUrl()
            goto Lbc
        Lae:
            r19 = r8
            goto Lbc
        Lb1:
            r21 = r4
            r5 = r8
            r19 = r5
            r20 = r19
            r0 = r14
            r4 = r0
            r16 = r4
        Lbc:
            long r10 = r10 & r2
            int r10 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r10 == 0) goto Lda
            if (r16 == 0) goto Lc8
            r23 = r6
            r8 = r20
            goto Ldc
        Lc8:
            com.apple.android.music.common.CustomImageView r8 = r1.f72170Z
            r11 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r8 = androidx.databinding.ViewDataBinding.p(r8, r11)
            r23 = r6
            long r6 = (long) r8
            java.lang.String r6 = com.apple.android.music.utils.F.j(r6)
            r8 = r6
            goto Ldc
        Lda:
            r23 = r6
        Ldc:
            long r6 = r2 & r12
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Le7
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72168X
            r6.setVisibility(r0)
        Le7:
            if (r10 == 0) goto L113
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72168X
            r0.m(r6, r9)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72168X
            r0.d(r6, r9, r14)
            com.apple.android.music.common.CustomImageView r0 = r1.f72170Z
            r0.setAspectRatio(r15)
            com.apple.android.music.common.CustomImageView r0 = r1.f72170Z
            r0.setBackgroundColor(r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72171a0
            p338q8.G0.w(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72171a0
            p338q8.G0.t(r0, r9)
        L113:
            long r6 = r2 & r23
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 == 0) goto L12d
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f72170Z
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r8 = r19
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L12d:
            r6 = 145(0x91, double:7.16E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 == 0) goto L139
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72171a0
            I2.e.a(r0, r5)
        L139:
            long r2 = r2 & r17
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L144
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72171a0
            p338q8.T1.b(r0, r4, r5)
        L144:
            return
        L145:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L145
            throw r0
    }

    @Override // p338q8.AbstractC5863dd
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72172b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72251c0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72251c0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72251c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72251c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
