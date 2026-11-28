package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S1 extends p338q8.R1 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71066f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 366(0x16e, float:5.13E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        Lb:
            r0 = 231(0xe7, float:3.24E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L19:
            r0 = 281(0x119, float:3.94E-43)
            if (r0 != r3) goto L27
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r1
        L27:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71066f0     // Catch: java.lang.Throwable -> L13b
            r4 = 0
            r1.f71066f0 = r4     // Catch: java.lang.Throwable -> L13b
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L13b
            java.lang.String r0 = r1.f70984e0
            boolean r6 = r1.f70982c0
            int r7 = r1.f70983d0
            r8 = 9
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L2b
            boolean r12 = android.text.TextUtils.isEmpty(r0)
            r13 = r12 ^ 1
            if (r10 == 0) goto L2c
            if (r12 != 0) goto L28
            r14 = 34816(0x8800, double:1.72014E-319)
        L26:
            long r2 = r2 | r14
            goto L2c
        L28:
            r14 = 17408(0x4400, double:8.6007E-320)
            goto L26
        L2b:
            r13 = r11
        L2c:
            r14 = 10
            long r16 = r2 & r14
            int r10 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r12 = 0
            r16 = 0
            if (r10 == 0) goto Lb2
            if (r10 == 0) goto L42
            if (r6 == 0) goto L3f
            r10 = 8864(0x22a0, double:4.3794E-320)
        L3d:
            long r2 = r2 | r10
            goto L42
        L3f:
            r10 = 4432(0x1150, double:2.1897E-320)
            goto L3d
        L42:
            android.widget.FrameLayout r10 = r1.f70980a0
            android.content.res.Resources r10 = r10.getResources()
            if (r6 == 0) goto L52
            r11 = 2131165414(0x7f0700e6, float:1.7945044E38)
        L4d:
            float r10 = r10.getDimension(r11)
            goto L56
        L52:
            r11 = 2131166584(0x7f070578, float:1.7947417E38)
            goto L4d
        L56:
            r11 = 2131100754(0x7f060452, float:1.7813898E38)
            r17 = r4
            android.widget.ImageView r4 = r1.f70979Z
            if (r6 == 0) goto L64
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r11)
            goto L6b
        L64:
            r5 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r5)
        L6b:
            if (r6 == 0) goto L89
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f70977X
            android.content.Context r5 = r5.getContext()
            r19 = r8
            r8 = 2131231748(0x7f080404, float:1.8079586E38)
            android.graphics.drawable.Drawable r5 = Bj.a.f(r5, r8)
            android.graphics.drawable.Drawable$ConstantState r5 = r5.getConstantState()
            android.graphics.drawable.Drawable r5 = r5.newDrawable()
            android.graphics.drawable.Drawable r5 = r5.mutate()
            goto L98
        L89:
            r19 = r8
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f70977X
            android.content.Context r5 = r5.getContext()
            r8 = 2131231747(0x7f080403, float:1.8079584E38)
            android.graphics.drawable.Drawable r5 = Bj.a.f(r5, r8)
        L98:
            if (r6 == 0) goto La2
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70978Y
            int r6 = androidx.databinding.ViewDataBinding.p(r6, r11)
        La0:
            r11 = r6
            goto Lac
        La2:
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70978Y
            r8 = 2131100731(0x7f06043b, float:1.7813852E38)
            int r6 = androidx.databinding.ViewDataBinding.p(r6, r8)
            goto La0
        Lac:
            r21 = r11
            r11 = r4
            r4 = r21
            goto Lba
        Lb2:
            r17 = r4
            r19 = r8
            r4 = r11
            r10 = r12
            r5 = r16
        Lba:
            r8 = 12
            long r8 = r8 & r2
            int r6 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            long r8 = r2 & r19
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r8 == 0) goto Lee
            r9 = 2132019406(0x7f1408ce, float:1.9677146E38)
            if (r13 == 0) goto Lcf
            r16 = r0
            r19 = r14
            goto Ldd
        Lcf:
            r19 = r14
            com.apple.android.music.common.views.CustomTextView r14 = r1.f70978Y
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getString(r9)
            r16 = r14
        Ldd:
            if (r13 == 0) goto Le0
            goto Lea
        Le0:
            com.apple.android.music.common.views.CustomSearchView r0 = r1.f70981b0
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getString(r9)
        Lea:
            r9 = r0
            r0 = r16
            goto Lf3
        Lee:
            r19 = r14
            r0 = r16
            r9 = r0
        Lf3:
            long r2 = r2 & r19
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L117
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f70977X
            r2.setBackground(r5)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70978Y
            r2.setTextColor(r4)
            android.widget.FrameLayout r2 = r1.f70980a0
            p338q8.G0.A(r2, r12, r10)
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 21
            if (r2 < r3) goto L117
            android.widget.ImageView r2 = r1.f70979Z
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r11)
            r2.setImageTintList(r3)
        L117:
            if (r8 == 0) goto L132
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 4
            if (r2 < r3) goto L128
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70978Y
            r2.setContentDescription(r0)
            com.apple.android.music.common.views.CustomSearchView r2 = r1.f70981b0
            r2.setContentDescription(r9)
        L128:
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70978Y
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomSearchView r0 = r1.f70981b0
            r0.setQueryHint(r9)
        L132:
            if (r6 == 0) goto L13a
            android.widget.FrameLayout r0 = r1.f70980a0
            float r1 = (float) r7
            I2.f.f(r0, r1)
        L13a:
            return
        L13b:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L13b
            throw r0
    }

    @Override // p338q8.R1
    public final void o0(boolean r5) {
            r4 = this;
            r4.f70982c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71066f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71066f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 231(0xe7, float:3.24E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.R1
    public final void p0(int r5) {
            r4 = this;
            r4.f70983d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71066f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71066f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 281(0x119, float:3.94E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.R1
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f70984e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71066f0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71066f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 366(0x16e, float:5.13E-43)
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
            long r0 = r4.f71066f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71066f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
