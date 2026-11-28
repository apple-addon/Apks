package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8 extends p338q8.AbstractC6213y8 implements U8.b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f69715f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f69716g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69717h0;

    public C8(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            r6 = r2
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r3 = 4
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.AutosizeTextView r8 = (com.apple.android.music.common.views.AutosizeTextView) r8
            r3 = 5
            r3 = r0[r3]
            r9 = r3
            android.widget.ProgressBar r9 = (android.widget.ProgressBar) r9
            r11 = 2
            r3 = r0[r11]
            r10 = r3
            com.apple.android.music.common.views.AutosizeTextView r10 = (com.apple.android.music.common.views.AutosizeTextView) r10
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r12 = -1
            r3.f69717h0 = r12
            android.view.View r12 = r3.f73939Z
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r12.setTag(r1)
            android.view.View r12 = r3.f73940a0
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r12.setTag(r1)
            android.view.View r12 = r3.f73941b0
            com.apple.android.music.common.views.AutosizeTextView r12 = (com.apple.android.music.common.views.AutosizeTextView) r12
            r12.setTag(r1)
            android.view.View r12 = r3.f73942c0
            android.widget.ProgressBar r12 = (android.widget.ProgressBar) r12
            r12.setTag(r1)
            r12 = 0
            r12 = r0[r12]
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            r12.setTag(r1)
            android.view.View r12 = r3.f73943d0
            com.apple.android.music.common.views.AutosizeTextView r12 = (com.apple.android.music.common.views.AutosizeTextView) r12
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r11)
            r3.f69715f0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r3, r2)
            r3.f69716g0 = r12
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseCollectionItemView r5 = (com.apple.android.music.model.BaseCollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69717h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69717h0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L13
            r0 = 2
            if (r3 == r0) goto L7
            goto L20
        L7:
            com.apple.android.music.common.R0 r3 = r1.f73937X
            com.apple.android.music.model.CollectionItemView r1 = r1.f73944e0
            com.apple.android.music.model.BaseCollectionItemView r1 = (com.apple.android.music.model.BaseCollectionItemView) r1
            if (r3 == 0) goto L20
            r3.t(r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f73937X
            int r0 = r1.f73938Y
            com.apple.android.music.model.CollectionItemView r1 = r1.f73944e0
            com.apple.android.music.model.BaseCollectionItemView r1 = (com.apple.android.music.model.BaseCollectionItemView) r1
            if (r3 == 0) goto L20
            r3.n(r0, r2, r1)
        L20:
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
            r5.f73938Y = r6
            monitor-enter(r5)
            long r6 = r5.f69717h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f69717h0 = r6     // Catch: java.lang.Throwable -> L1d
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
            com.apple.android.music.model.BaseCollectionItemView r7 = (com.apple.android.music.model.BaseCollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73944e0 = r7
            monitor-enter(r5)
            long r6 = r5.f69717h0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f69717h0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f73937X = r7
            monitor-enter(r5)
            long r6 = r5.f69717h0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f69717h0 = r6     // Catch: java.lang.Throwable -> L57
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
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f69717h0     // Catch: java.lang.Throwable -> Lea
            r4 = 0
            r1.f69717h0 = r4     // Catch: java.lang.Throwable -> Lea
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Lea
            com.apple.android.music.model.CollectionItemView r0 = r1.f73944e0
            com.apple.android.music.model.BaseCollectionItemView r0 = (com.apple.android.music.model.BaseCollectionItemView) r0
            r6 = 9
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 1
            r10 = 0
            r11 = 8
            r12 = 0
            if (r8 == 0) goto L73
            r13 = 0
            if (r0 == 0) goto L33
            boolean r10 = r0.isDownloaded()
            java.lang.String r14 = r0.getTitle()
            java.lang.String r15 = r0.getDescription()
            boolean r16 = r0.isAvailable()
            float r0 = r0.getProgress()
            goto L39
        L33:
            r14 = r10
            r15 = r14
            r10 = r12
            r16 = r10
            r0 = r13
        L39:
            if (r8 == 0) goto L45
            if (r10 == 0) goto L42
            r17 = 2080(0x820, double:1.0277E-320)
        L3f:
            long r2 = r2 | r17
            goto L45
        L42:
            r17 = 1040(0x410, double:5.14E-321)
            goto L3f
        L45:
            long r17 = r2 & r6
            int r8 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r8 == 0) goto L55
            if (r16 == 0) goto L52
            r17 = 128(0x80, double:6.3E-322)
        L4f:
            long r2 = r2 | r17
            goto L55
        L52:
            r17 = 64
            goto L4f
        L55:
            if (r10 == 0) goto L59
            r8 = r12
            goto L5a
        L59:
            r8 = r11
        L5a:
            if (r16 == 0) goto L5f
            r17 = r12
            goto L61
        L5f:
            r17 = r11
        L61:
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 > 0) goto L67
            r13 = r9
            goto L68
        L67:
            r13 = r12
        L68:
            int r0 = java.lang.Math.round(r0)
            r21 = r4
            r4 = r17
            r17 = r21
            goto L7e
        L73:
            r17 = r4
            r14 = r10
            r15 = r14
            r0 = r12
            r4 = r0
            r8 = r4
            r10 = r8
            r13 = r10
            r16 = r13
        L7e:
            long r19 = r2 & r6
            int r5 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r5 == 0) goto L99
            if (r10 == 0) goto L87
            goto L89
        L87:
            r9 = r16
        L89:
            if (r5 == 0) goto L95
            if (r9 == 0) goto L92
            r19 = 512(0x200, double:2.53E-321)
        L8f:
            long r2 = r2 | r19
            goto L95
        L92:
            r19 = 256(0x100, double:1.265E-321)
            goto L8f
        L95:
            if (r9 == 0) goto L98
            r11 = r12
        L98:
            r12 = r11
        L99:
            long r5 = r2 & r6
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 == 0) goto Ld0
            android.view.View r5 = r1.f73939Z
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r5.setVisibility(r12)
            android.view.View r5 = r1.f73941b0
            com.apple.android.music.common.views.AutosizeTextView r5 = (com.apple.android.music.common.views.AutosizeTextView) r5
            I2.e.a(r5, r15)
            android.view.View r5 = r1.f73941b0
            com.apple.android.music.common.views.AutosizeTextView r5 = (com.apple.android.music.common.views.AutosizeTextView) r5
            r5.setVisibility(r4)
            android.view.View r4 = r1.f73942c0
            android.widget.ProgressBar r4 = (android.widget.ProgressBar) r4
            r4.setIndeterminate(r13)
            android.view.View r4 = r1.f73942c0
            android.widget.ProgressBar r4 = (android.widget.ProgressBar) r4
            r4.setProgress(r0)
            android.view.View r0 = r1.f73942c0
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            r0.setVisibility(r8)
            android.view.View r0 = r1.f73943d0
            com.apple.android.music.common.views.AutosizeTextView r0 = (com.apple.android.music.common.views.AutosizeTextView) r0
            I2.e.a(r0, r14)
        Ld0:
            r4 = 8
            long r2 = r2 & r4
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto Le9
            android.view.View r0 = r1.f73940a0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            U8.b r2 = r1.f69716g0
            r0.setOnClickListener(r2)
            android.view.View r0 = r1.f73941b0
            com.apple.android.music.common.views.AutosizeTextView r0 = (com.apple.android.music.common.views.AutosizeTextView) r0
            U8.b r1 = r1.f69715f0
            r0.setOnClickListener(r1)
        Le9:
            return
        Lea:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Lea
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69717h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f69717h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
