package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Rc extends p338q8.Qc {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71026d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseShow r5 = (com.apple.android.music.model.BaseShow) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71026d0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71026d0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 92
            if (r0 != r2) goto Lb
            com.apple.android.music.model.BaseShow r3 = (com.apple.android.music.model.BaseShow) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f71026d0     // Catch: java.lang.Throwable -> L9a
            r4 = 0
            r1.f71026d0 = r4     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L9a
            com.apple.android.music.model.BaseShow r0 = r1.f70947c0
            r6 = 3
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L72
            if (r0 == 0) goto L2d
            java.lang.String r9 = r0.getDurationInMins()
            boolean r11 = r0.hasHD()
            boolean r12 = r0.hasCC()
            java.lang.String r13 = r0.getGenreYearDescription()
            java.lang.String r0 = r0.getRatingName()
            goto L31
        L2d:
            r0 = r9
            r13 = r0
            r11 = r10
            r12 = r11
        L31:
            if (r8 == 0) goto L3c
            if (r11 == 0) goto L39
            r14 = 8
        L37:
            long r2 = r2 | r14
            goto L3c
        L39:
            r14 = 4
            goto L37
        L3c:
            long r14 = r2 & r6
            int r8 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r8 == 0) goto L4b
            if (r12 == 0) goto L48
            r14 = 128(0x80, double:6.3E-322)
        L46:
            long r2 = r2 | r14
            goto L4b
        L48:
            r14 = 64
            goto L46
        L4b:
            if (r9 == 0) goto L4f
            r8 = 1
            goto L50
        L4f:
            r8 = r10
        L50:
            r14 = 8
            if (r11 == 0) goto L56
            r11 = r10
            goto L57
        L56:
            r11 = r14
        L57:
            if (r12 == 0) goto L5b
            r12 = r10
            goto L5c
        L5b:
            r12 = r14
        L5c:
            long r15 = r2 & r6
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L6b
            if (r8 == 0) goto L68
            r15 = 32
        L66:
            long r2 = r2 | r15
            goto L6b
        L68:
            r15 = 16
            goto L66
        L6b:
            if (r8 == 0) goto L6e
            goto L6f
        L6e:
            r10 = r14
        L6f:
            r8 = r10
            r10 = r12
            goto L76
        L72:
            r0 = r9
            r13 = r0
            r8 = r10
            r11 = r8
        L76:
            long r2 = r2 & r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L99
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70942X
            r2.setVisibility(r10)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70943Y
            r2.setVisibility(r11)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70944Z
            I2.e.a(r2, r9)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70944Z
            r2.setVisibility(r8)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70945a0
            I2.e.a(r2, r13)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70946b0
            I2.e.a(r1, r0)
        L99:
            return
        L9a:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L9a
            throw r0
    }

    @Override // p338q8.Qc
    public final void o0(com.apple.android.music.model.BaseShow r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70947c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71026d0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71026d0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71026d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f71026d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
