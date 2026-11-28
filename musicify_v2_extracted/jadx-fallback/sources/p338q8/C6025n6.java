package p338q8;

/* JADX INFO: renamed from: q8.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6025n6 extends p338q8.AbstractC6008m6 implements U8.b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f73043f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73044g0;

    public C6025n6(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            r6 = r2
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r2 = 2
            r2 = r0[r2]
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r2 = 0
            r2 = r0[r2]
            r8 = r2
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8
            r2 = 1
            r0 = r0[r2]
            r9 = r0
            com.apple.android.music.common.views.AutosizeTextView r9 = (com.apple.android.music.common.views.AutosizeTextView) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f73044g0 = r10
            com.apple.android.music.common.views.CustomTextView r10 = r3.f72947X
            r10.setTag(r1)
            android.widget.ImageView r10 = r3.f72948Y
            r10.setTag(r1)
            android.widget.RelativeLayout r10 = r3.f72949Z
            r10.setTag(r1)
            com.apple.android.music.common.views.AutosizeTextView r10 = r3.f72950a0
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            U8.b r10 = new U8.b
            r10.<init>(r3, r2)
            r3.f73043f0 = r10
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
            long r4 = r2.f73044g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73044g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73044g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f73044g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73044g0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f73044g0 = r4     // Catch: java.lang.Throwable -> L34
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
            com.apple.android.music.common.r r3 = r1.f72953d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72951b0
            if (r3 == 0) goto La
            r0 = 0
            r3.s(r0, r2, r1)
        La:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 92
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 168(0xa8, float:2.35E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        L19:
            r0 = 95
            if (r0 != r3) goto L23
            com.apple.android.music.common.r r4 = (com.apple.android.music.common.r) r4
            r2.p0(r4)
            return r1
        L23:
            r0 = 359(0x167, float:5.03E-43)
            if (r0 != r3) goto L31
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.r0(r3)
            return r1
        L31:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r30 = this;
            r1 = r30
            monitor-enter(r30)
            long r2 = r1.f73044g0     // Catch: java.lang.Throwable -> L104
            r4 = 0
            r1.f73044g0 = r4     // Catch: java.lang.Throwable -> L104
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L104
            com.apple.android.music.model.CollectionItemView r0 = r1.f72951b0
            boolean r6 = r1.f72954e0
            boolean r7 = r1.f72952c0
            r8 = 113(0x71, double:5.6E-322)
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 81
            r11 = 1
            r12 = 97
            r14 = 0
            r15 = 0
            if (r8 == 0) goto L53
            long r16 = r2 & r9
            int r8 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r8 == 0) goto L2b
            if (r0 == 0) goto L2b
            java.lang.String r8 = r0.getTitle()
            goto L2c
        L2b:
            r8 = r14
        L2c:
            long r16 = r2 & r12
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L4e
            if (r0 == 0) goto L39
            java.lang.String r17 = r0.getDescription()
            goto L3b
        L39:
            r17 = r14
        L3b:
            if (r17 != 0) goto L40
            r18 = r11
            goto L42
        L40:
            r18 = r15
        L42:
            if (r16 == 0) goto L57
            if (r18 == 0) goto L4b
            r19 = 256(0x100, double:1.265E-321)
        L48:
            long r2 = r2 | r19
            goto L57
        L4b:
            r19 = 128(0x80, double:6.3E-322)
            goto L48
        L4e:
            r17 = r14
        L50:
            r18 = r15
            goto L57
        L53:
            r8 = r14
            r17 = r8
            goto L50
        L57:
            r19 = 67
            long r21 = r2 & r19
            int r16 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 2048(0x800, double:1.012E-320)
            if (r16 == 0) goto L6c
            if (r16 == 0) goto L6c
            if (r6 == 0) goto L6a
            r23 = 4096(0x1000, double:2.0237E-320)
            long r2 = r2 | r23
            goto L6c
        L6a:
            long r2 = r2 | r21
        L6c:
            r23 = 72
            long r25 = r2 & r23
            int r16 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            r25 = 8
            if (r16 == 0) goto L87
            if (r16 == 0) goto L82
            if (r7 == 0) goto L7f
            r26 = 16384(0x4000, double:8.095E-320)
        L7c:
            long r2 = r2 | r26
            goto L82
        L7f:
            r26 = 8192(0x2000, double:4.0474E-320)
            goto L7c
        L82:
            if (r7 == 0) goto L87
            r7 = r25
            goto L88
        L87:
            r7 = r15
        L88:
            long r26 = r2 & r12
            int r16 = (r26 > r4 ? 1 : (r26 == r4 ? 0 : -1))
            if (r16 == 0) goto L9d
            if (r18 == 0) goto L92
            java.lang.String r17 = ""
        L92:
            android.text.Spanned r16 = android.text.Html.fromHtml(r17)
            r28 = r4
            r4 = r16
            r16 = r28
            goto La0
        L9d:
            r16 = r4
            r4 = r14
        La0:
            long r21 = r2 & r21
            int r5 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r5 == 0) goto Lb0
            if (r0 == 0) goto Lac
            java.lang.String r14 = r0.getShortDescription()
        Lac:
            if (r14 != 0) goto Lb0
            r0 = r11
            goto Lb1
        Lb0:
            r0 = r15
        Lb1:
            long r21 = r2 & r19
            int r5 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r5 == 0) goto Lca
            if (r6 == 0) goto Lba
            goto Lbb
        Lba:
            r11 = r0
        Lbb:
            if (r5 == 0) goto Lc6
            if (r11 == 0) goto Lc3
            r5 = 1024(0x400, double:5.06E-321)
        Lc1:
            long r2 = r2 | r5
            goto Lc6
        Lc3:
            r5 = 512(0x200, double:2.53E-321)
            goto Lc1
        Lc6:
            if (r11 == 0) goto Lca
            r15 = r25
        Lca:
            long r5 = r2 & r12
            int r0 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r0 == 0) goto Ld5
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72947X
            I2.e.a(r0, r4)
        Ld5:
            long r4 = r2 & r19
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto Le0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72947X
            r0.setVisibility(r15)
        Le0:
            r4 = 64
            long r4 = r4 & r2
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto Lee
            android.widget.ImageView r0 = r1.f72948Y
            U8.b r4 = r1.f73043f0
            r0.setOnClickListener(r4)
        Lee:
            long r4 = r2 & r23
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto Lf9
            android.widget.ImageView r0 = r1.f72948Y
            r0.setVisibility(r7)
        Lf9:
            long r2 = r2 & r9
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L103
            com.apple.android.music.common.views.AutosizeTextView r0 = r1.f72950a0
            I2.e.a(r0, r8)
        L103:
            return
        L104:
            r0 = move-exception
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L104
            throw r0
    }

    @Override // p338q8.AbstractC6008m6
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72951b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73044g0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73044g0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6008m6
    public final void p0(com.apple.android.music.common.r r5) {
            r4 = this;
            r4.f72953d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73044g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73044g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6008m6
    public final void q0(boolean r5) {
            r4 = this;
            r4.f72954e0 = r5
            monitor-enter(r4)
            long r0 = r4.f73044g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73044g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 168(0xa8, float:2.35E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6008m6
    public final void r0(boolean r5) {
            r4 = this;
            r4.f72952c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73044g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73044g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 359(0x167, float:5.03E-43)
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
            long r0 = r4.f73044g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73044g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
