package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R8 extends p338q8.P8 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71005e0;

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
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f70826d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71005e0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f71005e0 = r5     // Catch: java.lang.Throwable -> L19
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
            r4.f70824b0 = r6
            monitor-enter(r4)
            long r5 = r4.f71005e0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f71005e0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 352(0x160, float:4.93E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f70825c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71005e0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f71005e0 = r5     // Catch: java.lang.Throwable -> L4f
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
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f71005e0     // Catch: java.lang.Throwable -> L6f
            r4 = 0
            r1.f71005e0 = r4     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r8 = r1.f70826d0
            java.lang.String r0 = r1.f70824b0
            java.lang.String r6 = r1.f70825c0
            r9 = 9
            long r11 = r2 & r9
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r11 = 0
            if (r7 == 0) goto L2e
            if (r8 == 0) goto L1d
            r12 = 1
            goto L1e
        L1d:
            r12 = r11
        L1e:
            if (r7 == 0) goto L29
            if (r12 == 0) goto L26
            r13 = 32
        L24:
            long r2 = r2 | r13
            goto L29
        L26:
            r13 = 16
            goto L24
        L29:
            if (r12 == 0) goto L2c
            goto L2e
        L2c:
            r11 = 8
        L2e:
            r12 = 10
            long r12 = r12 & r2
            int r7 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 12
            long r12 = r12 & r2
            int r17 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r7 == 0) goto L44
            com.apple.android.music.common.views.Monogram r7 = r1.f70820X
            r7.setUserName(r0)
            com.apple.android.music.common.views.AutosizeTextView r7 = r1.f70823a0
            I2.e.a(r7, r0)
        L44:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L66
            com.apple.android.music.common.CustomImageView r0 = r1.f70821Y
            r0.setVisibility(r11)
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r7 = r1.f70821Y
            r15 = 0
            r16 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r18 = r6
            r6 = r0
            r0 = r18
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L67
        L66:
            r0 = r6
        L67:
            if (r17 == 0) goto L6e
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70822Z
            I2.e.a(r1, r0)
        L6e:
            return
        L6f:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L6f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71005e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71005e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
