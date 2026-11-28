package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Nf extends p338q8.Mf implements U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70676g0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f70677d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f70678e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70679f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Nf.f70676g0 = r0
            r1 = 2131362194(0x7f0a0192, float:1.8344162E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public Nf(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.Nf.f70676g0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 5
            r1 = r0[r1]
            android.widget.ProgressBar r1 = (android.widget.ProgressBar) r1
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r3 = 2
            r4 = r0[r3]
            r9 = r4
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = 4
            r4 = r0[r4]
            r10 = r4
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r4 = r11
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11 = -1
            r4.f70679f0 = r11
            android.widget.LinearLayout r11 = r4.f70604X
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            android.widget.RelativeLayout r11 = (android.widget.RelativeLayout) r11
            r11.setTag(r2)
            android.view.View r11 = r4.f70606Z
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r11.setTag(r2)
            android.view.View r11 = r4.f70607a0
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r11.setTag(r2)
            android.view.View r11 = r4.f70608b0
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r11, r4)
            U8.b r11 = new U8.b
            r11.<init>(r4, r3)
            r4.f70677d0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r4, r1)
            r4.f70678e0 = r11
            r4.x()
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
            long r4 = r2.f70679f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70679f0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 195(0xc3, float:2.73E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70679f0     // Catch: java.lang.Throwable -> L23
            r0 = 4
            long r4 = r4 | r0
            r2.f70679f0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 117(0x75, float:1.64E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70679f0     // Catch: java.lang.Throwable -> L34
            r0 = 8
            long r4 = r4 | r0
            r2.f70679f0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 343(0x157, float:4.8E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f70679f0     // Catch: java.lang.Throwable -> L45
            r0 = 16
            long r4 = r4 | r0
            r2.f70679f0 = r4     // Catch: java.lang.Throwable -> L45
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
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 2
            if (r3 == r0) goto L7
            goto L1a
        L7:
            com.apple.android.music.common.R0 r3 = r1.f70605Y
            com.apple.android.music.model.CollectionItemView r1 = r1.f70609c0
            if (r3 == 0) goto L1a
            r3.t(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f70605Y
            com.apple.android.music.model.CollectionItemView r1 = r1.f70609c0
            if (r3 == 0) goto L1a
            r3.t(r2, r1)
        L1a:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f70609c0 = r7
            monitor-enter(r5)
            long r6 = r5.f70679f0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f70679f0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 95
            if (r2 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f70605Y = r7
            monitor-enter(r5)
            long r6 = r5.f70679f0     // Catch: java.lang.Throwable -> L38
            r3 = 2
            long r6 = r6 | r3
            r5.f70679f0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r38 = this;
            r1 = r38
            monitor-enter(r38)
            long r2 = r1.f70679f0     // Catch: java.lang.Throwable -> L18e
            r4 = 0
            r1.f70679f0 = r4     // Catch: java.lang.Throwable -> L18e
            monitor-exit(r38)     // Catch: java.lang.Throwable -> L18e
            com.apple.android.music.model.CollectionItemView r0 = r1.f70609c0
            r6 = 61
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 37
            r11 = 8192(0x2000, double:4.0474E-320)
            r13 = 16384(0x4000, double:8.095E-320)
            r15 = 32768(0x8000, double:1.61895E-319)
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = 64
            r20 = 128(0x80, double:6.3E-322)
            r22 = 1
            r23 = 49
            r25 = 41
            r27 = 8
            r28 = 0
            r29 = 0
            if (r8 == 0) goto Lbf
            long r30 = r2 & r25
            int r8 = (r30 > r4 ? 1 : (r30 == r4 ? 0 : -1))
            if (r8 == 0) goto L4f
            if (r0 == 0) goto L3c
            boolean r30 = r0.isDownloaded()
            goto L3e
        L3c:
            r30 = r28
        L3e:
            if (r8 == 0) goto L47
            if (r30 == 0) goto L45
            long r2 = r2 | r20
            goto L47
        L45:
            long r2 = r2 | r18
        L47:
            if (r30 == 0) goto L4c
            r8 = r28
            goto L53
        L4c:
            r8 = r27
            goto L53
        L4f:
            r8 = r28
            r30 = r8
        L53:
            long r31 = r2 & r23
            int r31 = (r31 > r4 ? 1 : (r31 == r4 ? 0 : -1))
            if (r31 == 0) goto L77
            if (r0 == 0) goto L5f
            float r29 = r0.getProgress()
        L5f:
            int r32 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r32 != 0) goto L66
            r32 = r22
            goto L68
        L66:
            r32 = r28
        L68:
            if (r31 == 0) goto L6f
            if (r32 == 0) goto L6e
            long r2 = r2 | r15
            goto L6f
        L6e:
            long r2 = r2 | r13
        L6f:
            if (r32 == 0) goto L74
            r31 = r27
            goto L7b
        L74:
            r31 = r28
            goto L7b
        L77:
            r31 = r28
            r32 = r31
        L7b:
            if (r0 == 0) goto L82
            boolean r33 = r0.isInLibrary()
            goto L84
        L82:
            r33 = r28
        L84:
            long r34 = r2 & r6
            int r34 = (r34 > r4 ? 1 : (r34 == r4 ? 0 : -1))
            if (r34 == 0) goto L92
            if (r33 == 0) goto L8e
            long r2 = r2 | r11
            goto L92
        L8e:
            r34 = 4096(0x1000, double:2.0237E-320)
            long r2 = r2 | r34
        L92:
            long r34 = r2 & r9
            int r34 = (r34 > r4 ? 1 : (r34 == r4 ? 0 : -1))
            if (r34 == 0) goto Lba
            if (r34 == 0) goto La4
            if (r33 != 0) goto La1
            r34 = 2048(0x800, double:1.012E-320)
        L9e:
            long r2 = r2 | r34
            goto La4
        La1:
            r34 = 1024(0x400, double:5.06E-321)
            goto L9e
        La4:
            if (r33 != 0) goto La9
            r34 = r28
            goto Lab
        La9:
            r34 = r27
        Lab:
            r36 = r6
            r6 = r34
            r34 = r36
        Lb1:
            r36 = r4
            r4 = r31
            r5 = r32
            r31 = r36
            goto Lcc
        Lba:
            r34 = r6
            r6 = r28
            goto Lb1
        Lbf:
            r31 = r4
            r34 = r6
            r4 = r28
            r5 = r4
            r6 = r5
            r8 = r6
            r30 = r8
            r33 = r30
        Lcc:
            long r11 = r11 & r2
            int r7 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r7 == 0) goto Le7
            if (r0 == 0) goto Ld7
            boolean r30 = r0.isDownloaded()
        Ld7:
            long r11 = r2 & r25
            int r7 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r7 == 0) goto Le4
            if (r30 == 0) goto Le2
            long r2 = r2 | r20
            goto Le4
        Le2:
            long r2 = r2 | r18
        Le4:
            r7 = r30 ^ 1
            goto Le9
        Le7:
            r7 = r28
        Le9:
            long r11 = r2 & r34
            int r11 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            r18 = 512(0x200, double:2.53E-321)
            if (r11 == 0) goto L101
            if (r33 == 0) goto Lf4
            goto Lf6
        Lf4:
            r7 = r28
        Lf6:
            if (r11 == 0) goto L103
            if (r7 == 0) goto Lfd
            long r2 = r2 | r18
            goto L103
        Lfd:
            r11 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r11
            goto L103
        L101:
            r7 = r28
        L103:
            long r11 = r2 & r18
            int r11 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r11 == 0) goto L124
            if (r0 == 0) goto L10f
            float r29 = r0.getProgress()
        L10f:
            int r0 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r0 != 0) goto L114
            goto L116
        L114:
            r22 = r28
        L116:
            long r11 = r2 & r23
            int r0 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r0 == 0) goto L11f
            if (r22 == 0) goto L122
            long r2 = r2 | r15
        L11f:
            r5 = r22
            goto L124
        L122:
            long r2 = r2 | r13
            goto L11f
        L124:
            long r11 = r2 & r34
            int r0 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r0 == 0) goto L143
            if (r7 == 0) goto L12d
            goto L12f
        L12d:
            r5 = r28
        L12f:
            if (r0 == 0) goto L13c
            if (r5 == 0) goto L138
            r11 = 131072(0x20000, double:6.4758E-319)
        L136:
            long r2 = r2 | r11
            goto L13c
        L138:
            r11 = 65536(0x10000, double:3.2379E-319)
            goto L136
        L13c:
            if (r5 == 0) goto L140
            r27 = r28
        L140:
            r0 = r27
            goto L145
        L143:
            r0 = r28
        L145:
            r11 = 32
            long r11 = r11 & r2
            int r5 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r5 == 0) goto L15c
            android.widget.LinearLayout r5 = r1.f70604X
            U8.b r7 = r1.f70678e0
            r5.setOnClickListener(r7)
            android.view.View r5 = r1.f70606Z
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            U8.b r7 = r1.f70677d0
            r5.setOnClickListener(r7)
        L15c:
            long r9 = r9 & r2
            int r5 = (r9 > r31 ? 1 : (r9 == r31 ? 0 : -1))
            if (r5 == 0) goto L166
            android.widget.LinearLayout r5 = r1.f70604X
            r5.setVisibility(r6)
        L166:
            long r5 = r2 & r34
            int r5 = (r5 > r31 ? 1 : (r5 == r31 ? 0 : -1))
            if (r5 == 0) goto L173
            android.view.View r5 = r1.f70606Z
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r5.setVisibility(r0)
        L173:
            long r5 = r2 & r25
            int r0 = (r5 > r31 ? 1 : (r5 == r31 ? 0 : -1))
            if (r0 == 0) goto L180
            android.view.View r0 = r1.f70607a0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setVisibility(r8)
        L180:
            long r2 = r2 & r23
            int r0 = (r2 > r31 ? 1 : (r2 == r31 ? 0 : -1))
            if (r0 == 0) goto L18d
            android.view.View r0 = r1.f70608b0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setVisibility(r4)
        L18d:
            return
        L18e:
            r0 = move-exception
            monitor-exit(r38)     // Catch: java.lang.Throwable -> L18e
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70679f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70679f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
