package p338q8;

/* JADX INFO: renamed from: q8.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6059p6 extends p338q8.AbstractC6042o6 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73184h0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.RelativeLayout f73185f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73186g0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6059p6.f73184h0 = r0
            r1 = 2131364018(0x7f0a08b2, float:1.8347861E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public C6059p6(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.C6059p6.f73184h0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.AutosizeTextView r7 = (com.apple.android.music.common.views.AutosizeTextView) r7
            r1 = 4
            r1 = r0[r1]
            r8 = r1
            android.view.View r8 = (android.view.View) r8
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f73186g0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            android.widget.FrameLayout r10 = r3.f73114X
            r10.setTag(r2)
            com.apple.android.music.common.views.AutosizeTextView r10 = r3.f73115Y
            r10.setTag(r2)
            r10 = 1
            r10 = r0[r10]
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            r3.f73185f0 = r10
            r10.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f73117a0
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            r3.x()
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
            long r4 = r2.f73186g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73186g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73186g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f73186g0 = r4     // Catch: java.lang.Throwable -> L23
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 17
            if (r1 != r6) goto L1c
            java.lang.String r7 = (java.lang.String) r7
            r5.f73119c0 = r7
            monitor-enter(r5)
            long r6 = r5.f73186g0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f73186g0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3b
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73118b0 = r7
            monitor-enter(r5)
            long r6 = r5.f73186g0     // Catch: java.lang.Throwable -> L38
            r3 = 1
            long r6 = r6 | r3
            r5.f73186g0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r2 = 390(0x186, float:5.47E-43)
            if (r2 != r6) goto L5a
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73121e0 = r6
            monitor-enter(r5)
            long r6 = r5.f73186g0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f73186g0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r2 = 16
            if (r2 != r6) goto L75
            java.lang.String r7 = (java.lang.String) r7
            r5.f73120d0 = r7
            monitor-enter(r5)
            long r6 = r5.f73186g0     // Catch: java.lang.Throwable -> L72
            r3 = 8
            long r6 = r6 | r3
            r5.f73186g0 = r6     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L72:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r6
        L75:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f73186g0     // Catch: java.lang.Throwable -> L17d
            r4 = 0
            r1.f73186g0 = r4     // Catch: java.lang.Throwable -> L17d
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L17d
            java.lang.String r0 = r1.f73119c0
            com.apple.android.music.model.CollectionItemView r6 = r1.f73118b0
            boolean r7 = r1.f73121e0
            java.lang.String r8 = r1.f73120d0
            r9 = 59
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 256(0x100, double:1.265E-321)
            r12 = 1024(0x400, double:5.06E-321)
            r14 = 0
            r15 = 41
            r17 = 51
            r19 = 1
            r20 = 0
            if (r9 == 0) goto L7f
            long r21 = r2 & r15
            int r9 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r9 == 0) goto L3e
            if (r6 == 0) goto L31
            r21 = r19
            goto L33
        L31:
            r21 = r20
        L33:
            if (r9 == 0) goto L40
            if (r21 == 0) goto L3c
            r22 = 2048(0x800, double:1.012E-320)
            long r2 = r2 | r22
            goto L40
        L3c:
            long r2 = r2 | r12
            goto L40
        L3e:
            r21 = r20
        L40:
            long r22 = r2 & r17
            int r9 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r9 == 0) goto L78
            if (r6 == 0) goto L4d
            java.lang.String r22 = r6.getTitle()
            goto L4f
        L4d:
            r22 = r14
        L4f:
            if (r22 != 0) goto L54
            r23 = r19
            goto L56
        L54:
            r23 = r20
        L56:
            if (r22 == 0) goto L5b
            r24 = r19
            goto L5d
        L5b:
            r24 = r20
        L5d:
            if (r9 == 0) goto L69
            if (r23 == 0) goto L66
            r25 = 128(0x80, double:6.3E-322)
        L63:
            long r2 = r2 | r25
            goto L69
        L66:
            r25 = 64
            goto L63
        L69:
            long r25 = r2 & r17
            int r9 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r9 == 0) goto L86
            if (r24 == 0) goto L76
            r25 = 512(0x200, double:2.53E-321)
            long r2 = r2 | r25
            goto L86
        L76:
            long r2 = r2 | r10
            goto L86
        L78:
            r22 = r14
            r23 = r20
        L7c:
            r24 = r23
            goto L86
        L7f:
            r22 = r14
            r21 = r20
            r23 = r21
            goto L7c
        L86:
            r25 = 36
            long r27 = r2 & r25
            int r9 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            r27 = 8
            if (r9 == 0) goto Lc6
            if (r9 == 0) goto L9e
            if (r7 == 0) goto L9a
            r28 = 532480(0x82000, double:2.6308E-318)
        L97:
            long r2 = r2 | r28
            goto L9e
        L9a:
            r28 = 266240(0x41000, double:1.3154E-318)
            goto L97
        L9e:
            if (r7 == 0) goto La5
            r9 = r20
        La2:
            r28 = r4
            goto La8
        La5:
            r9 = r27
            goto La2
        La8:
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            android.widget.RelativeLayout r5 = r1.f73185f0
            android.content.res.Resources r5 = r5.getResources()
            float r4 = r5.getDimension(r4)
            if (r7 == 0) goto Lcb
            android.widget.RelativeLayout r5 = r1.f73185f0
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2131165592(0x7f070198, float:1.7945405E38)
            float r5 = r5.getDimension(r7)
            float r4 = r4 - r5
            goto Lcb
        Lc6:
            r28 = r4
            r4 = 0
            r9 = r20
        Lcb:
            r30 = 384(0x180, double:1.897E-321)
            long r30 = r2 & r30
            int r5 = (r30 > r28 ? 1 : (r30 == r28 ? 0 : -1))
            if (r5 == 0) goto Ldd
            long r10 = r10 & r2
            int r5 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r5 == 0) goto Ldd
            if (r0 == 0) goto Ldd
            r5 = r19
            goto Ldf
        Ldd:
            r5 = r20
        Ldf:
            long r10 = r2 & r12
            int r7 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r7 == 0) goto Lec
            boolean r7 = android.text.TextUtils.isEmpty(r8)
            r7 = r7 ^ 1
            goto Lee
        Lec:
            r7 = r20
        Lee:
            long r10 = r2 & r17
            int r10 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r10 == 0) goto L112
            if (r23 == 0) goto Lf7
            goto Lf9
        Lf7:
            r0 = r22
        Lf9:
            if (r24 == 0) goto Lfd
            r5 = r19
        Lfd:
            if (r10 == 0) goto L109
            if (r5 == 0) goto L106
            r10 = 32768(0x8000, double:1.61895E-319)
        L104:
            long r2 = r2 | r10
            goto L109
        L106:
            r10 = 16384(0x4000, double:8.095E-320)
            goto L104
        L109:
            if (r5 == 0) goto L10e
            r5 = r20
            goto L110
        L10e:
            r5 = r27
        L110:
            r14 = r0
            goto L114
        L112:
            r5 = r20
        L114:
            long r10 = r2 & r15
            int r0 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r0 == 0) goto L131
            if (r21 == 0) goto L11d
            goto L11f
        L11d:
            r19 = r7
        L11f:
            if (r0 == 0) goto L12c
            if (r19 == 0) goto L128
            r10 = 131072(0x20000, double:6.4758E-319)
        L126:
            long r2 = r2 | r10
            goto L12c
        L128:
            r10 = 65536(0x10000, double:3.2379E-319)
            goto L126
        L12c:
            if (r19 == 0) goto L12f
            goto L131
        L12f:
            r20 = r27
        L131:
            r0 = r20
            long r10 = r2 & r17
            int r7 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r7 == 0) goto L143
            com.apple.android.music.common.views.AutosizeTextView r7 = r1.f73115Y
            I2.e.a(r7, r14)
            android.widget.RelativeLayout r7 = r1.f73185f0
            r7.setVisibility(r5)
        L143:
            long r10 = r2 & r25
            int r5 = (r10 > r28 ? 1 : (r10 == r28 ? 0 : -1))
            if (r5 == 0) goto L153
            android.widget.RelativeLayout r5 = r1.f73185f0
            p338q8.G0.y(r5, r4)
            android.view.View r4 = r1.f73116Z
            r4.setVisibility(r9)
        L153:
            long r4 = r2 & r15
            int r4 = (r4 > r28 ? 1 : (r4 == r28 ? 0 : -1))
            if (r4 == 0) goto L15e
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73117a0
            r4.setVisibility(r0)
        L15e:
            r4 = 33
            long r4 = r4 & r2
            int r0 = (r4 > r28 ? 1 : (r4 == r28 ? 0 : -1))
            if (r0 == 0) goto L170
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73117a0
            r0.l(r4, r6)
        L170:
            r4 = 40
            long r2 = r2 & r4
            int r0 = (r2 > r28 ? 1 : (r2 == r28 ? 0 : -1))
            if (r0 == 0) goto L17c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73117a0
            I2.e.a(r0, r8)
        L17c:
            return
        L17d:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L17d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73186g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73186g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
