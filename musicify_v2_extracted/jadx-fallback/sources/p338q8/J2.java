package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J2 extends p338q8.I2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70214c0;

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
            r1 = 98
            if (r1 != r5) goto L1c
            java.util.List r6 = (java.util.List) r6
            r4.f70144b0 = r6
            monitor-enter(r4)
            long r5 = r4.f70214c0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f70214c0 = r5     // Catch: java.lang.Throwable -> L19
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
            long r5 = r4.f70214c0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f70214c0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f70214c0     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            r14.f70214c0 = r2     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r4 = r14.f70144b0
            java.util.List r4 = (java.util.List) r4
            java.io.Serializable r5 = r14.f70141Y
            java.lang.String r5 = (java.lang.String) r5
            r6 = 6
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L40
            boolean r10 = android.text.TextUtils.isEmpty(r5)
            android.view.View r11 = r14.f70140X
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            android.content.res.Resources r11 = r11.getResources()
            r12 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.Object[] r13 = new java.lang.Object[]{r5}
            java.lang.String r11 = r11.getString(r12, r13)
            if (r8 == 0) goto L3b
            if (r10 == 0) goto L38
            r12 = 16
        L36:
            long r0 = r0 | r12
            goto L3b
        L38:
            r12 = 8
            goto L36
        L3b:
            if (r10 == 0) goto L41
            r9 = 8
            goto L41
        L40:
            r11 = 0
        L41:
            r12 = 5
            long r12 = r12 & r0
            int r8 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r8 == 0) goto L4f
            java.lang.Object r8 = r14.f70143a0
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            p338q8.T1.s(r8, r4)
        L4f:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6e
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r1 = 4
            if (r0 < r1) goto L60
            android.view.View r0 = r14.f70140X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setContentDescription(r11)
        L60:
            android.view.View r0 = r14.f70140X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r5)
            android.view.View r14 = r14.f70140X
            com.apple.android.music.common.views.CustomTextView r14 = (com.apple.android.music.common.views.CustomTextView) r14
            r14.setVisibility(r9)
        L6e:
            return
        L6f:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L6f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70214c0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f70214c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
