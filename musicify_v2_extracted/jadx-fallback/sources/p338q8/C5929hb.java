package p338q8;

/* JADX INFO: renamed from: q8.hb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5929hb extends p338q8.AbstractC5912gb implements U8.b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f72550i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72551j0;

    public C5929hb(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.view.View r7 = (android.view.View) r7
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.ExpandCollapseTextView r8 = (com.apple.android.music.common.views.ExpandCollapseTextView) r8
            r3 = 4
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.ExpandCollapseTextView r9 = (com.apple.android.music.common.views.ExpandCollapseTextView) r9
            r3 = 5
            r3 = r0[r3]
            r10 = r3
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = 2
            r3 = r0[r3]
            r11 = r3
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r4 = r12
            r5 = r13
            r6 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r12 = -1
            r4.f72551j0 = r12
            java.lang.Class<q8.w0> r12 = p338q8.InterfaceC6171w0.class
            r4.k(r12)
            android.view.View r12 = r4.f72443X
            r12.setTag(r1)
            r12 = 0
            r12 = r0[r12]
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            r12.setTag(r1)
            com.apple.android.music.common.views.ExpandCollapseTextView r12 = r4.f72444Y
            r12.setTag(r1)
            com.apple.android.music.common.views.ExpandCollapseTextView r12 = r4.f72445Z
            r12.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r12 = r4.f72446a0
            r12.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r12 = r4.f72447b0
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r12, r4)
            U8.b r12 = new U8.b
            r12.<init>(r4, r2)
            r4.f72550i0 = r12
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
            long r4 = r2.f72551j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72551j0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72551j0     // Catch: java.lang.Throwable -> L23
            r0 = 64
            long r4 = r4 | r0
            r2.f72551j0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f72551j0     // Catch: java.lang.Throwable -> L34
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f72551j0 = r4     // Catch: java.lang.Throwable -> L34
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
            com.apple.android.music.common.R0 r3 = r1.f72449d0
            int r0 = r1.f72450e0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72448c0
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
            r5.f72450e0 = r6
            monitor-enter(r5)
            long r6 = r5.f72551j0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72551j0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f72448c0 = r7
            monitor-enter(r5)
            long r6 = r5.f72551j0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f72551j0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 272(0x110, float:3.81E-43)
            if (r2 != r6) goto L5e
            java.lang.Float r7 = (java.lang.Float) r7
            float r6 = r7.floatValue()
            r5.f72453h0 = r6
            monitor-enter(r5)
            long r6 = r5.f72551j0     // Catch: java.lang.Throwable -> L5b
            r3 = 4
            long r6 = r6 | r3
            r5.f72551j0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 170(0xaa, float:2.38E-43)
            if (r2 != r6) goto L7d
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72451f0 = r6
            monitor-enter(r5)
            long r6 = r5.f72551j0     // Catch: java.lang.Throwable -> L7a
            r3 = 8
            long r6 = r6 | r3
            r5.f72551j0 = r6     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L7a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r6
        L7d:
            r2 = 95
            if (r2 != r6) goto L98
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72449d0 = r7
            monitor-enter(r5)
            long r6 = r5.f72551j0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f72551j0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            r2 = 174(0xae, float:2.44E-43)
            if (r2 != r6) goto Lb7
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72452g0 = r6
            monitor-enter(r5)
            long r6 = r5.f72551j0     // Catch: java.lang.Throwable -> Lb4
            r3 = 32
            long r6 = r6 | r3
            r5.f72551j0 = r6     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lb4:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            throw r6
        Lb7:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r37 = this;
            r1 = r37
            monitor-enter(r37)
            long r2 = r1.f72551j0     // Catch: java.lang.Throwable -> L196
            r4 = 0
            r1.f72551j0 = r4     // Catch: java.lang.Throwable -> L196
            monitor-exit(r37)     // Catch: java.lang.Throwable -> L196
            com.apple.android.music.model.CollectionItemView r0 = r1.f72448c0
            float r6 = r1.f72453h0
            boolean r7 = r1.f72451f0
            boolean r8 = r1.f72452g0
            r9 = 449(0x1c1, double:2.22E-321)
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 321(0x141, double:1.586E-321)
            r12 = 385(0x181, double:1.9E-321)
            r14 = 257(0x101, double:1.27E-321)
            r16 = 0
            r17 = 1
            r18 = 8
            r19 = 0
            if (r9 == 0) goto L9e
            long r20 = r2 & r14
            int r9 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r9 == 0) goto L53
            if (r0 == 0) goto L34
            boolean r20 = r0.isCompact()
            goto L36
        L34:
            r20 = r19
        L36:
            if (r9 == 0) goto L44
            if (r20 == 0) goto L40
            r21 = 263168(0x40400, double:1.300223E-318)
        L3d:
            long r2 = r2 | r21
            goto L44
        L40:
            r21 = 131584(0x20200, double:6.5011E-319)
            goto L3d
        L44:
            if (r20 == 0) goto L49
            r9 = r18
            goto L4b
        L49:
            r9 = r19
        L4b:
            if (r20 == 0) goto L50
            r20 = r19
            goto L57
        L50:
            r20 = r18
            goto L57
        L53:
            r9 = r19
            r20 = r9
        L57:
            long r21 = r2 & r12
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L7f
            if (r0 == 0) goto L64
            java.lang.String r22 = r0.getSecondarySubTitle()
            goto L66
        L64:
            r22 = r16
        L66:
            if (r22 == 0) goto L6b
            r23 = r17
            goto L6d
        L6b:
            r23 = r19
        L6d:
            if (r21 == 0) goto L79
            if (r23 == 0) goto L76
            r24 = 4096(0x1000, double:2.0237E-320)
        L73:
            long r2 = r2 | r24
            goto L79
        L76:
            r24 = 2048(0x800, double:1.012E-320)
            goto L73
        L79:
            if (r23 == 0) goto L7c
            goto L81
        L7c:
            r21 = r18
            goto L83
        L7f:
            r22 = r16
        L81:
            r21 = r19
        L83:
            long r23 = r2 & r10
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L8f
            if (r0 == 0) goto L8f
            java.lang.String r16 = r0.getDescription()
        L8f:
            r35 = r4
            r4 = r16
            r5 = r22
            r22 = r10
            r10 = r20
            r11 = r21
            r20 = r35
            goto La9
        L9e:
            r20 = r4
            r22 = r10
            r4 = r16
            r5 = r4
            r9 = r19
            r10 = r9
            r11 = r10
        La9:
            r24 = 260(0x104, double:1.285E-321)
            long r26 = r2 & r24
            int r16 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            r26 = 0
            if (r16 == 0) goto Lca
            int r27 = (r6 > r26 ? 1 : (r6 == r26 ? 0 : -1))
            if (r27 != 0) goto Lba
            r27 = r17
            goto Lbc
        Lba:
            r27 = r19
        Lbc:
            if (r16 == 0) goto Lcc
            if (r27 == 0) goto Lc6
            r28 = 65536(0x10000, double:3.2379E-319)
        Lc3:
            long r2 = r2 | r28
            goto Lcc
        Lc6:
            r28 = 32768(0x8000, double:1.61895E-319)
            goto Lc3
        Lca:
            r27 = r19
        Lcc:
            r28 = 264(0x108, double:1.304E-321)
            long r30 = r2 & r28
            int r16 = (r30 > r20 ? 1 : (r30 == r20 ? 0 : -1))
            if (r16 == 0) goto Ld7
            r7 = r7 ^ 1
            goto Ld9
        Ld7:
            r7 = r19
        Ld9:
            r16 = 289(0x121, double:1.43E-321)
            long r30 = r2 & r16
            int r30 = (r30 > r20 ? 1 : (r30 == r20 ? 0 : -1))
            r31 = 8192(0x2000, double:4.0474E-320)
            if (r30 == 0) goto Lee
            if (r30 == 0) goto Lee
            if (r8 == 0) goto Lec
            r33 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r33
            goto Lee
        Lec:
            long r2 = r2 | r31
        Lee:
            long r30 = r2 & r31
            int r30 = (r30 > r20 ? 1 : (r30 == r20 ? 0 : -1))
            if (r30 == 0) goto Lf9
            int r30 = p338q8.G0.b(r0)
            goto Lfb
        Lf9:
            r30 = r19
        Lfb:
            long r24 = r2 & r24
            int r24 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r24 == 0) goto L116
            if (r27 == 0) goto L113
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72447b0
            android.content.res.Resources r6 = r6.getResources()
            r31 = r12
            r12 = 2131166628(0x7f0705a4, float:1.7947507E38)
            float r6 = r6.getDimension(r12)
            goto L11a
        L113:
            r31 = r12
            goto L11a
        L116:
            r31 = r12
            r6 = r26
        L11a:
            long r12 = r2 & r16
            int r12 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r12 == 0) goto L128
            if (r8 == 0) goto L123
            goto L125
        L123:
            r18 = r30
        L125:
            r8 = r18
            goto L12a
        L128:
            r8 = r19
        L12a:
            if (r12 == 0) goto L131
            android.view.View r12 = r1.f72443X
            r12.setVisibility(r8)
        L131:
            long r12 = r2 & r22
            int r8 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r8 == 0) goto L141
            com.apple.android.music.common.views.ExpandCollapseTextView r8 = r1.f72444Y
            I2.e.a(r8, r4)
            com.apple.android.music.common.views.ExpandCollapseTextView r8 = r1.f72445Z
            I2.e.a(r8, r4)
        L141:
            long r12 = r2 & r14
            int r4 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r4 == 0) goto L15c
            com.apple.android.music.common.views.ExpandCollapseTextView r4 = r1.f72444Y
            r4.setVisibility(r9)
            com.apple.android.music.common.views.ExpandCollapseTextView r4 = r1.f72445Z
            r4.setVisibility(r10)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r8 = r1.f72447b0
            r4.c(r8, r0)
        L15c:
            long r8 = r2 & r28
            int r0 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r0 == 0) goto L16c
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f72444Y
            r0.setEllipsizeEnabled(r7)
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f72445Z
            r0.setEllipsizeEnabled(r7)
        L16c:
            r7 = 256(0x100, double:1.265E-321)
            long r7 = r7 & r2
            int r0 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r0 == 0) goto L17a
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72446a0
            U8.b r4 = r1.f72550i0
            r0.setOnClickListener(r4)
        L17a:
            long r2 = r2 & r31
            int r0 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r0 == 0) goto L18a
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72446a0
            I2.e.a(r0, r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72446a0
            r0.setVisibility(r11)
        L18a:
            if (r24 == 0) goto L195
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72447b0
            float r1 = r0.getLineSpacingMultiplier()
            r0.setLineSpacing(r6, r1)
        L195:
            return
        L196:
            r0 = move-exception
            monitor-exit(r37)     // Catch: java.lang.Throwable -> L196
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72551j0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f72551j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
