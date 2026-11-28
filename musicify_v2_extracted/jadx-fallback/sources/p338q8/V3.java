package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V3 extends p338q8.U3 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f71302f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71303g0;

    public V3(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 5
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextButton r7 = (com.apple.android.music.common.views.CustomTextButton) r7
            r2 = 3
            r2 = r0[r2]
            r8 = r2
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r2 = 1
            r2 = r0[r2]
            r5 = r2
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r2 = 2
            r2 = r0[r2]
            r9 = r2
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r10
            r6 = r11
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f71303g0 = r10
            com.apple.android.music.common.views.CustomTextButton r10 = r3.f71222X
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f71223Y
            r10.setTag(r1)
            android.widget.ImageView r10 = r3.f71224Z
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f71225a0
            r10.setTag(r1)
            r10 = 0
            r10 = r0[r10]
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r10.setTag(r1)
            r10 = 4
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r3.f71302f0 = r10
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r10, r3)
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
            long r4 = r2.f71303g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71303g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71303g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71303g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71303g0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f71303g0 = r4     // Catch: java.lang.Throwable -> L34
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 388(0x184, float:5.44E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71228d0 = r6
            monitor-enter(r5)
            long r6 = r5.f71303g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71303g0 = r6     // Catch: java.lang.Throwable -> L1d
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
            if (r1 != r6) goto L29
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71229e0 = r7
            return r0
        L29:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L48
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71226b0 = r7
            monitor-enter(r5)
            long r6 = r5.f71303g0     // Catch: java.lang.Throwable -> L45
            r3 = 1
            long r6 = r6 | r3
            r5.f71303g0 = r6     // Catch: java.lang.Throwable -> L45
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L45
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L45:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L45
            throw r6
        L48:
            r2 = 381(0x17d, float:5.34E-43)
            if (r2 != r6) goto L67
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71227c0 = r6
            monitor-enter(r5)
            long r6 = r5.f71303g0     // Catch: java.lang.Throwable -> L64
            r3 = 8
            long r6 = r6 | r3
            r5.f71303g0 = r6     // Catch: java.lang.Throwable -> L64
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L64
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L64:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L64
            throw r6
        L67:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f71303g0     // Catch: java.lang.Throwable -> Lc4
            r4 = 0
            r1.f71303g0 = r4     // Catch: java.lang.Throwable -> Lc4
            monitor-exit(r27)     // Catch: java.lang.Throwable -> Lc4
            boolean r0 = r1.f71228d0
            com.apple.android.music.model.CollectionItemView r6 = r1.f71226b0
            boolean r7 = r1.f71227c0
            r8 = 66
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 0
            if (r10 == 0) goto L2b
            if (r10 == 0) goto L26
            if (r0 == 0) goto L23
            r13 = 256(0x100, double:1.265E-321)
        L21:
            long r2 = r2 | r13
            goto L26
        L23:
            r13 = 128(0x80, double:6.3E-322)
            goto L21
        L26:
            if (r0 == 0) goto L29
            goto L2b
        L29:
            r0 = r11
            goto L2c
        L2b:
            r0 = r12
        L2c:
            r13 = 113(0x71, double:5.6E-322)
            long r13 = r13 & r2
            int r10 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 81
            r15 = 97
            r17 = 65
            r19 = 0
            if (r10 == 0) goto L6e
            long r20 = r2 & r17
            int r10 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r10 == 0) goto L48
            if (r6 == 0) goto L48
            java.lang.String r10 = r6.getLabel()
            goto L4a
        L48:
            r10 = r19
        L4a:
            long r20 = r2 & r15
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto L57
            if (r6 == 0) goto L57
            java.lang.String r20 = r6.getDescription()
            goto L59
        L57:
            r20 = r19
        L59:
            long r21 = r2 & r13
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L65
            if (r6 == 0) goto L65
            java.lang.String r19 = r6.getTitle()
        L65:
            r6 = r20
            r25 = r4
            r4 = r19
            r19 = r25
            goto L74
        L6e:
            r6 = r19
            r10 = r6
            r19 = r4
            r4 = r10
        L74:
            r21 = 72
            long r23 = r2 & r21
            int r5 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r5 == 0) goto L8c
            if (r5 == 0) goto L88
            if (r7 == 0) goto L85
            r23 = 1024(0x400, double:5.06E-321)
        L82:
            long r2 = r2 | r23
            goto L88
        L85:
            r23 = 512(0x200, double:2.53E-321)
            goto L82
        L88:
            if (r7 == 0) goto L8b
            r11 = r12
        L8b:
            r12 = r11
        L8c:
            long r17 = r2 & r17
            int r5 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r5 == 0) goto L97
            com.apple.android.music.common.views.CustomTextButton r5 = r1.f71222X
            I2.e.a(r5, r10)
        L97:
            long r10 = r2 & r15
            int r5 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r5 == 0) goto La2
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71223Y
            I2.e.a(r5, r6)
        La2:
            long r5 = r2 & r8
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto Lad
            android.widget.ImageView r5 = r1.f71224Z
            r5.setVisibility(r0)
        Lad:
            long r5 = r2 & r13
            int r0 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r0 == 0) goto Lb8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71225a0
            I2.e.a(r0, r4)
        Lb8:
            long r2 = r2 & r21
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto Lc3
            android.widget.FrameLayout r0 = r1.f71302f0
            r0.setVisibility(r12)
        Lc3:
            return
        Lc4:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> Lc4
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71303g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71303g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
