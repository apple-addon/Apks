package p338q8;

/* JADX INFO: renamed from: q8.r8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6094r8 extends p338q8.E1 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73377f0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.AbstractC6054p1 f73378c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73379d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73380e0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6094r8.f73377f0 = r0
            java.lang.String r1 = "button_group_play_shuffle"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131558748(0x7f0d015c, float:1.874282E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6094r8(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6094r8.f73377f0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 0
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r3 = 3
            r3 = r0[r3]
            android.view.View r3 = (android.view.View) r3
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f73380e0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            android.view.View r6 = r5.f69831X
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 1
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r2)
            r6 = 4
            r6 = r0[r6]
            q8.p1 r6 = (p338q8.AbstractC6054p1) r6
            r5.f73378c0 = r6
            if (r6 == 0) goto L38
            r6.l = r5
        L38:
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f73379d0 = r6
            r6.setTag(r2)
            android.view.View r6 = r5.f69834a0
            r6.setTag(r2)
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
            com.apple.android.music.model.CommonHeaderCollectionItem r5 = (com.apple.android.music.model.CommonHeaderCollectionItem) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73380e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73380e0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69833Z = r6
            monitor-enter(r5)
            long r6 = r5.f73380e0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73380e0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f69832Y = r7
            monitor-enter(r5)
            long r6 = r5.f73380e0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f73380e0 = r6     // Catch: java.lang.Throwable -> L38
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
            com.apple.android.music.model.CommonHeaderCollectionItem r7 = (com.apple.android.music.model.CommonHeaderCollectionItem) r7
            r5.n0(r1, r7)
            r5.f69835b0 = r7
            monitor-enter(r5)
            long r6 = r5.f73380e0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f73380e0 = r6     // Catch: java.lang.Throwable -> L57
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
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f73380e0     // Catch: java.lang.Throwable -> L8f
            r4 = 0
            r1.f73380e0 = r4     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L8f
            int r0 = r1.f69833Z
            java.lang.Object r6 = r1.f69832Y
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            java.lang.Object r7 = r1.f69835b0
            com.apple.android.music.model.CommonHeaderCollectionItem r7 = (com.apple.android.music.model.CommonHeaderCollectionItem) r7
            r8 = 11
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 9
            r13 = 0
            r14 = 0
            if (r10 == 0) goto L45
            long r15 = r2 & r11
            int r10 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r10 == 0) goto L45
            if (r7 == 0) goto L31
            boolean r14 = r7.isShowPlayShuffle()
            java.lang.String r15 = r7.getSubTitle()
            goto L33
        L31:
            r15 = r14
            r14 = r13
        L33:
            if (r10 == 0) goto L3f
            if (r14 == 0) goto L3c
            r16 = 32
        L39:
            long r2 = r2 | r16
            goto L3f
        L3c:
            r16 = 16
            goto L39
        L3f:
            if (r14 == 0) goto L42
            goto L44
        L42:
            r13 = 8
        L44:
            r14 = r15
        L45:
            r15 = 12
            long r15 = r15 & r2
            int r10 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r10 == 0) goto L51
            q8.p1 r10 = r1.f73378c0
            r10.o0(r6)
        L51:
            r15 = 10
            long r15 = r15 & r2
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L5d
            q8.p1 r6 = r1.f73378c0
            r6.setPosition(r0)
        L5d:
            long r10 = r2 & r11
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L79
            q8.p1 r6 = r1.f73378c0
            android.view.View r6 = r6.f30564d
            r6.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73379d0
            I2.e.a(r6, r14)
            int r6 = androidx.databinding.ViewDataBinding.f30553L
            r10 = 4
            if (r6 < r10) goto L79
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73379d0
            r6.setContentDescription(r14)
        L79:
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L89
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            android.view.View r3 = r1.f69834a0
            r2.a(r0, r3, r7)
        L89:
            q8.p1 r0 = r1.f73378c0
            r0.m()
            return
        L8f:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L8f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73380e0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.p1 r4 = r4.f73378c0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 8
            r2.f73380e0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.p1 r0 = r2.f73378c0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
