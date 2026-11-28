package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Of extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70784a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70785b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70786c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f70787d0;

    public Of(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f70787d0 = r3
            r6 = r0[r2]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r1)
            r6 = 1
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f70784a0 = r6
            r6.setTag(r1)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f70785b0 = r6
            r6.setTag(r1)
            r6 = 3
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f70786c0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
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
            r0 = 286(0x11e, float:4.01E-43)
            r1 = 1
            if (r0 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f72574X = r6
            monitor-enter(r4)
            long r5 = r4.f70787d0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f70787d0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r0 = 293(0x125, float:4.1E-43)
            if (r0 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f72576Z = r6
            monitor-enter(r4)
            long r5 = r4.f70787d0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f70787d0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r0 = 73
            if (r0 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f72575Y = r6
            monitor-enter(r4)
            long r5 = r4.f70787d0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f70787d0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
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
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f70787d0     // Catch: java.lang.Throwable -> L39
            r2 = 0
            r11.f70787d0 = r2     // Catch: java.lang.Throwable -> L39
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L39
            java.lang.Object r4 = r11.f72574X
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r11.f72576Z
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r11.f72575Y
            java.lang.String r6 = (java.lang.String) r6
            r7 = 9
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 10
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 12
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L2a
            com.apple.android.music.common.views.CustomTextView r1 = r11.f70784a0
            I2.e.a(r1, r4)
        L2a:
            if (r0 == 0) goto L31
            com.apple.android.music.common.views.CustomTextView r0 = r11.f70785b0
            I2.e.a(r0, r6)
        L31:
            if (r8 == 0) goto L38
            com.apple.android.music.common.views.CustomTextView r11 = r11.f70786c0
            I2.e.a(r11, r5)
        L38:
            return
        L39:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L39
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70787d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70787d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
