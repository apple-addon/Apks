package p338q8;

/* JADX INFO: renamed from: q8.d9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5859d9 extends p338q8.AbstractC5842c9 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72159d0;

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
            r1 = 278(0x116, float:3.9E-43)
            if (r1 != r5) goto L1c
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r4.f72008a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72159d0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72159d0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 452(0x1c4, float:6.33E-43)
            if (r1 != r5) goto L37
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r4.f72009b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72159d0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f72159d0 = r5     // Catch: java.lang.Throwable -> L34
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
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f72159d0     // Catch: java.lang.Throwable -> L44
            r2 = 0
            r13.f72159d0 = r2     // Catch: java.lang.Throwable -> L44
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L44
            java.lang.CharSequence r4 = r13.f72008a0
            java.lang.CharSequence r5 = r13.f72009b0
            r6 = 6
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L28
            boolean r10 = android.text.TextUtils.isEmpty(r5)
            if (r8 == 0) goto L24
            if (r10 == 0) goto L21
            r11 = 16
        L1f:
            long r0 = r0 | r11
            goto L24
        L21:
            r11 = 8
            goto L1f
        L24:
            if (r10 == 0) goto L28
            r9 = 8
        L28:
            r10 = 5
            long r10 = r10 & r0
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r8 == 0) goto L34
            com.apple.android.music.common.views.CustomTextView r8 = r13.f72005X
            I2.e.a(r8, r4)
        L34:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L43
            com.apple.android.music.common.views.CustomTextView r0 = r13.f72006Y
            I2.e.a(r0, r5)
            com.apple.android.music.common.views.CustomTextView r13 = r13.f72006Y
            r13.setVisibility(r9)
        L43:
            return
        L44:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L44
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72159d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72159d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
