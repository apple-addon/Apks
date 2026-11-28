package p338q8;

/* JADX INFO: renamed from: q8.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6193x5 extends p338q8.AbstractC6176w5 {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73827s0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f73828r0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6193x5.f73827s0 = r0
            r1 = 2131361941(0x7f0a0095, float:1.8343649E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131361940(0x7f0a0094, float:1.8343647E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364188(0x7f0a095c, float:1.8348206E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131361938(0x7f0a0092, float:1.8343642E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362100(0x7f0a0134, float:1.8343971E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363369(0x7f0a0629, float:1.8346545E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131363371(0x7f0a062b, float:1.8346549E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131363370(0x7f0a062a, float:1.8346547E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131363360(0x7f0a0620, float:1.8346527E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131364632(0x7f0a0b18, float:1.8349107E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131363641(0x7f0a0739, float:1.8347097E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131364297(0x7f0a09c9, float:1.8348427E38)
            r2 = 16
            r0.put(r1, r2)
            r1 = 2131363476(0x7f0a0694, float:1.8346762E38)
            r2 = 17
            r0.put(r1, r2)
            r1 = 2131364300(0x7f0a09cc, float:1.8348433E38)
            r2 = 18
            r0.put(r1, r2)
            r1 = 2131363366(0x7f0a0626, float:1.8346539E38)
            r2 = 19
            r0.put(r1, r2)
            r1 = 2131363640(0x7f0a0738, float:1.8347095E38)
            r2 = 20
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73828r0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73828r0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73828r0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f73828r0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 274(0x112, float:3.84E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.q0(r3)
            return r1
        Lf:
            r0 = 92
            if (r0 != r3) goto L19
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.p0(r4)
            return r1
        L19:
            r0 = 74
            if (r0 != r3) goto L27
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        L27:
            r0 = 379(0x17b, float:5.31E-43)
            if (r0 != r3) goto L35
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.r0(r3)
            return r1
        L35:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f73828r0     // Catch: java.lang.Throwable -> L16a
            r4 = 0
            r1.f73828r0 = r4     // Catch: java.lang.Throwable -> L16a
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L16a
            int r0 = r1.f73759o0
            com.apple.android.music.model.CollectionItemView r9 = r1.f73758n0
            int r6 = r1.f73760p0
            int r7 = r1.f73761q0
            r10 = 34
            long r12 = r2 & r10
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 4096(0x1000, double:2.0237E-320)
            r14 = 1
            r15 = 0
            if (r8 == 0) goto L30
            if (r0 != 0) goto L23
            r16 = r14
            goto L25
        L23:
            r16 = r15
        L25:
            if (r8 == 0) goto L32
            if (r16 == 0) goto L2e
            r17 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 | r17
            goto L32
        L2e:
            long r2 = r2 | r12
            goto L32
        L30:
            r16 = r15
        L32:
            r17 = 49
            long r19 = r2 & r17
            int r8 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r19 = 33
            r21 = 0
            if (r8 == 0) goto L74
            if (r9 == 0) goto L45
            java.lang.String r8 = r9.getImageUrl()
            goto L47
        L45:
            r8 = r21
        L47:
            long r22 = r2 & r19
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r22 == 0) goto L6f
            if (r9 == 0) goto L56
            java.lang.String r23 = r9.getArtworkBGColor()
        L53:
            r24 = r4
            goto L59
        L56:
            r23 = r21
            goto L53
        L59:
            int r4 = com.apple.android.music.utils.F.o(r23)
            r5 = -1
            if (r4 == r5) goto L62
            r5 = r14
            goto L63
        L62:
            r5 = r15
        L63:
            if (r22 == 0) goto L7a
            if (r5 == 0) goto L6c
            r22 = 2176(0x880, double:1.075E-320)
        L69:
            long r2 = r2 | r22
            goto L7a
        L6c:
            r22 = 1088(0x440, double:5.375E-321)
            goto L69
        L6f:
            r24 = r4
            r4 = r15
            r5 = r4
            goto L7a
        L74:
            r24 = r4
            r4 = r15
            r5 = r4
            r8 = r21
        L7a:
            r22 = 44
            long r26 = r2 & r22
            int r26 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            r27 = 256(0x100, double:1.265E-321)
            if (r26 == 0) goto L94
            if (r6 != 0) goto L87
            goto L88
        L87:
            r14 = r15
        L88:
            if (r26 == 0) goto L95
            if (r14 == 0) goto L91
            r29 = 512(0x200, double:2.53E-321)
            long r2 = r2 | r29
            goto L95
        L91:
            long r2 = r2 | r27
            goto L95
        L94:
            r14 = r15
        L95:
            long r19 = r2 & r19
            int r19 = (r19 > r24 ? 1 : (r19 == r24 ? 0 : -1))
            r29 = r10
            if (r19 == 0) goto Lb4
            r10 = 2131099694(0x7f06002e, float:1.7811748E38)
            if (r5 == 0) goto La4
            r11 = r4
            goto Laa
        La4:
            com.apple.android.music.player.PlayerTransitionImageView r11 = r1.f73756l0
            int r11 = androidx.databinding.ViewDataBinding.p(r11, r10)
        Laa:
            if (r5 == 0) goto Lad
            goto Lb6
        Lad:
            com.google.android.material.card.MaterialCardView r4 = r1.f73752h0
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r10)
            goto Lb6
        Lb4:
            r4 = r15
            r11 = r4
        Lb6:
            long r12 = r12 & r2
            int r5 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r5 == 0) goto Ld1
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73753i0
            android.content.res.Resources r5 = r5.getResources()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            r12 = 2131886122(0x7f12002a, float:1.9406814E38)
            java.lang.String r0 = r5.getQuantityString(r12, r0, r10)
            goto Ld3
        Ld1:
            r0 = r21
        Ld3:
            long r12 = r2 & r27
            int r5 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r5 == 0) goto Lf3
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73746b0
            android.content.res.Resources r5 = r5.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            r7 = 2132019628(0x7f1409ac, float:1.9677596E38)
            java.lang.String r5 = r5.getString(r7, r6)
            goto Lf5
        Lf3:
            r5 = r21
        Lf5:
            long r6 = r2 & r22
            int r6 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r6 == 0) goto L10b
            if (r14 == 0) goto L10d
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73746b0
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2132020212(0x7f140bf4, float:1.967878E38)
            java.lang.String r5 = r5.getString(r7)
            goto L10d
        L10b:
            r5 = r21
        L10d:
            long r12 = r2 & r29
            int r7 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r7 == 0) goto L124
            if (r16 == 0) goto L122
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73753i0
            android.content.res.Resources r0 = r0.getResources()
            r10 = 2132020213(0x7f140bf5, float:1.9678783E38)
            java.lang.String r0 = r0.getString(r10)
        L122:
            r21 = r0
        L124:
            r0 = r21
            if (r6 == 0) goto L12d
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73746b0
            I2.e.a(r6, r5)
        L12d:
            if (r19 == 0) goto L13e
            com.google.android.material.card.MaterialCardView r5 = r1.f73752h0
            r5.setCardBackgroundColor(r4)
            com.apple.android.music.player.PlayerTransitionImageView r4 = r1.f73756l0
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable
            r5.<init>(r11)
            r4.setBackground(r5)
        L13e:
            if (r7 == 0) goto L145
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73753i0
            I2.e.a(r4, r0)
        L145:
            r4 = 32
            long r4 = r4 & r2
            int r0 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r0 == 0) goto L151
            com.apple.android.music.player.PlayerTransitionImageView r0 = r1.f73756l0
            r0.setDefaultBackgroundVisible(r15)
        L151:
            long r2 = r2 & r17
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L169
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.player.PlayerTransitionImageView r7 = r1.f73756l0
            r15 = 0
            r16 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L169:
            return
        L16a:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L16a
            throw r0
    }

    @Override // p338q8.AbstractC6176w5
    public final void o0(int r5) {
            r4 = this;
            r4.f73760p0 = r5
            monitor-enter(r4)
            long r0 = r4.f73828r0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73828r0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 74
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6176w5
    public final void p0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73758n0 = r5
            monitor-enter(r4)
            long r0 = r4.f73828r0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73828r0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6176w5
    public final void q0(int r5) {
            r4 = this;
            r4.f73759o0 = r5
            monitor-enter(r4)
            long r0 = r4.f73828r0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73828r0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 274(0x112, float:3.84E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6176w5
    public final void r0(int r5) {
            r4 = this;
            r4.f73761q0 = r5
            monitor-enter(r4)
            long r0 = r4.f73828r0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73828r0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 379(0x17b, float:5.31E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73828r0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73828r0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
