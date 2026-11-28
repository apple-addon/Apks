package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B8 extends p338q8.A8 implements U8.b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f69617h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f69618i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69619j0;

    public B8(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
            r2 = 4
            r2 = r0[r2]
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r2 = 3
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.AutosizeTextView r7 = (com.apple.android.music.common.views.AutosizeTextView) r7
            r2 = 0
            r2 = r0[r2]
            r8 = r2
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r2 = 2
            r3 = r0[r2]
            r9 = r3
            com.google.android.material.progressindicator.LinearProgressIndicator r9 = (com.google.android.material.progressindicator.LinearProgressIndicator) r9
            r11 = 1
            r0 = r0[r11]
            r10 = r0
            com.apple.android.music.common.views.AutosizeTextView r10 = (com.apple.android.music.common.views.AutosizeTextView) r10
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r12 = -1
            r3.f69619j0 = r12
            android.widget.ImageView r12 = r3.f69546X
            r12.setTag(r1)
            com.apple.android.music.common.views.AutosizeTextView r12 = r3.f69547Y
            r12.setTag(r1)
            androidx.constraintlayout.widget.ConstraintLayout r12 = r3.f69548Z
            r12.setTag(r1)
            com.google.android.material.progressindicator.LinearProgressIndicator r12 = r3.f69549a0
            r12.setTag(r1)
            com.apple.android.music.common.views.AutosizeTextView r12 = r3.f69550b0
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r2)
            r3.f69617h0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r3, r11)
            r3.f69618i0 = r12
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto Lf
            r0 = 2
            if (r3 == r0) goto L7
            goto L16
        L7:
            android.view.View$OnClickListener r1 = r1.f69555g0
            if (r1 == 0) goto L16
            r1.onClick(r2)
            return
        Lf:
            android.view.View$OnClickListener r1 = r1.f69554f0
            if (r1 == 0) goto L16
            r1.onClick(r2)
        L16:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 343(0x157, float:4.8E-43)
            if (r1 != r5) goto L1c
            java.lang.Float r6 = (java.lang.Float) r6
            r4.f69552d0 = r6
            monitor-enter(r4)
            long r5 = r4.f69619j0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f69619j0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 132(0x84, float:1.85E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f69553e0 = r6
            monitor-enter(r4)
            long r5 = r4.f69619j0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f69619j0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 419(0x1a3, float:5.87E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f69551c0 = r6
            monitor-enter(r4)
            long r5 = r4.f69619j0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f69619j0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 361(0x169, float:5.06E-43)
            if (r1 != r5) goto L6d
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f69554f0 = r6
            monitor-enter(r4)
            long r5 = r4.f69619j0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f69619j0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 112(0x70, float:1.57E-43)
            if (r1 != r5) goto L88
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f69555g0 = r6
            monitor-enter(r4)
            long r5 = r4.f69619j0     // Catch: java.lang.Throwable -> L85
            r2 = 16
            long r5 = r5 | r2
            r4.f69619j0 = r5     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L85:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r5
        L88:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f69619j0     // Catch: java.lang.Throwable -> Lad
            r4 = 0
            r1.f69619j0 = r4     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lad
            java.lang.Float r0 = r1.f69552d0
            java.lang.String r6 = r1.f69553e0
            java.lang.String r7 = r1.f69551c0
            r8 = 33
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 1
            r13 = 0
            if (r10 == 0) goto L42
            if (r0 == 0) goto L20
            r14 = r12
            goto L21
        L20:
            r14 = r13
        L21:
            float r0 = androidx.databinding.ViewDataBinding.c0(r0)
            if (r10 == 0) goto L30
            if (r14 == 0) goto L2d
            r15 = 128(0x80, double:6.3E-322)
        L2b:
            long r2 = r2 | r15
            goto L30
        L2d:
            r15 = 64
            goto L2b
        L30:
            if (r14 == 0) goto L34
            r10 = r13
            goto L35
        L34:
            r10 = r11
        L35:
            r14 = 0
            int r14 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r14 > 0) goto L3c
            r14 = r12
            goto L3d
        L3c:
            r14 = r13
        L3d:
            int r0 = java.lang.Math.round(r0)
            goto L45
        L42:
            r0 = r13
            r10 = r0
            r14 = r10
        L45:
            r15 = 34
            long r17 = r2 & r15
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L61
            if (r6 == 0) goto L50
            goto L51
        L50:
            r12 = r13
        L51:
            if (r17 == 0) goto L5d
            if (r12 == 0) goto L5a
            r17 = 512(0x200, double:2.53E-321)
        L57:
            long r2 = r2 | r17
            goto L5d
        L5a:
            r17 = 256(0x100, double:1.265E-321)
            goto L57
        L5d:
            if (r12 == 0) goto L60
            r11 = r13
        L60:
            r13 = r11
        L61:
            r11 = 36
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r17 = 32
            long r17 = r2 & r17
            int r12 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r12 == 0) goto L7f
            android.widget.ImageView r12 = r1.f69546X
            r17 = r4
            U8.b r4 = r1.f69617h0
            r12.setOnClickListener(r4)
            com.apple.android.music.common.views.AutosizeTextView r4 = r1.f69547Y
            U8.b r5 = r1.f69618i0
            r4.setOnClickListener(r5)
            goto L81
        L7f:
            r17 = r4
        L81:
            long r4 = r2 & r15
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L91
            com.apple.android.music.common.views.AutosizeTextView r4 = r1.f69547Y
            I2.e.a(r4, r6)
            com.apple.android.music.common.views.AutosizeTextView r4 = r1.f69547Y
            r4.setVisibility(r13)
        L91:
            long r2 = r2 & r8
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto La5
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = r1.f69549a0
            r2.setIndeterminate(r14)
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = r1.f69549a0
            r2.setVisibility(r10)
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = r1.f69549a0
            p338q8.Q0.a(r2, r0)
        La5:
            if (r11 == 0) goto Lac
            com.apple.android.music.common.views.AutosizeTextView r0 = r1.f69550b0
            I2.e.a(r0, r7)
        Lac:
            return
        Lad:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lad
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69619j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69619j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
