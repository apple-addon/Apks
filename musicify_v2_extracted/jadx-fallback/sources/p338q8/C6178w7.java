package p338q8;

/* JADX INFO: renamed from: q8.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6178w7 extends p338q8.I2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73772c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73773d0;

    public C6178w7(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 1
            r2 = r0[r2]
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r3 = 2
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r4.<init>(r5, r6, r2, r3)
            r2 = -1
            r4.f73773d0 = r2
            r5 = 0
            r5 = r0[r5]
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r5.setTag(r1)
            r5 = 3
            r5 = r0[r5]
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r4.f73772c0 = r5
            r5.setTag(r1)
            android.view.View r5 = r4.f70142Z
            com.apple.android.music.common.CustomImageView r5 = (com.apple.android.music.common.CustomImageView) r5
            r5.setTag(r1)
            android.view.View r5 = r4.f70140X
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 185(0xb9, float:2.59E-43)
            if (r1 != r5) goto L1c
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            r4.f70144b0 = r6
            monitor-enter(r4)
            long r5 = r4.f73773d0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f73773d0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f70141Y = r6
            monitor-enter(r4)
            long r5 = r4.f73773d0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f73773d0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f70143a0 = r6
            monitor-enter(r4)
            long r5 = r4.f73773d0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f73773d0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f73773d0     // Catch: java.lang.Throwable -> L88
            r4 = 0
            r1.f73773d0 = r4     // Catch: java.lang.Throwable -> L88
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L88
            java.lang.Object r0 = r1.f70144b0
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            java.io.Serializable r6 = r1.f70141Y
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r1.f70143a0
            java.lang.String r7 = (java.lang.String) r7
            r8 = 9
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 1
            r13 = 0
            if (r10 == 0) goto L37
            if (r0 == 0) goto L26
            r14 = r12
            goto L27
        L26:
            r14 = r13
        L27:
            if (r10 == 0) goto L32
            if (r14 == 0) goto L2f
            r15 = 128(0x80, double:6.3E-322)
        L2d:
            long r2 = r2 | r15
            goto L32
        L2f:
            r15 = 64
            goto L2d
        L32:
            if (r14 == 0) goto L35
            goto L37
        L35:
            r10 = r11
            goto L38
        L37:
            r10 = r13
        L38:
            r14 = 12
            long r16 = r2 & r14
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L55
            if (r7 != 0) goto L43
            goto L44
        L43:
            r12 = r13
        L44:
            if (r16 == 0) goto L50
            if (r12 == 0) goto L4d
            r16 = 32
        L4a:
            long r2 = r2 | r16
            goto L50
        L4d:
            r16 = 16
            goto L4a
        L50:
            if (r12 == 0) goto L53
            goto L54
        L53:
            r11 = r13
        L54:
            r13 = r11
        L55:
            long r11 = r2 & r14
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L65
            com.apple.android.music.common.views.CustomTextView r11 = r1.f73772c0
            I2.e.a(r11, r7)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f73772c0
            r7.setVisibility(r13)
        L65:
            long r7 = r2 & r8
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L79
            android.view.View r7 = r1.f70142Z
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r7.setVisibility(r10)
            android.view.View r7 = r1.f70142Z
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r7.setImageDrawable(r0)
        L79:
            r7 = 10
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L87
            android.view.View r0 = r1.f70140X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r6)
        L87:
            return
        L88:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L88
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73773d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73773d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
