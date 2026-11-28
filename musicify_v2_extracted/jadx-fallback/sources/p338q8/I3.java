package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I3 extends p338q8.H3 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f70145h0;

    public I3(androidx.databinding.f r11, android.view.View[] r12) {
            r10 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.G(r11, r12, r0, r1)
            r2 = 0
            r5 = r12[r2]
            r3 = 3
            r3 = r0[r3]
            r6 = r3
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r3 = 1
            r3 = r0[r3]
            r7 = r3
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r3 = 2
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r0 = r0[r2]
            r9 = r0
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r10
            r4 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f70145h0 = r10
            com.apple.android.music.common.views.CustomTextView r10 = r3.f70071X
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f70072Y
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f70073Z
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f70074a0
            r10.setTag(r1)
            r3.i0(r12)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 216(0xd8, float:3.03E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.r0(r3)
            return r1
        Lf:
            r0 = 96
            if (r0 != r3) goto L19
            java.lang.String r4 = (java.lang.String) r4
            r2.setCopyright(r4)
            return r1
        L19:
            r0 = 26
            if (r0 != r3) goto L23
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.o0(r4)
            return r1
        L23:
            r0 = 119(0x77, float:1.67E-43)
            if (r0 != r3) goto L2d
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        L2d:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r3) goto L37
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.q0(r4)
            return r1
        L37:
            r0 = 358(0x166, float:5.02E-43)
            if (r0 != r3) goto L41
            java.lang.String r4 = (java.lang.String) r4
            r2.s0(r4)
            return r1
        L41:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f70145h0     // Catch: java.lang.Throwable -> Ld9
            r4 = 0
            r1.f70145h0 = r4     // Catch: java.lang.Throwable -> Ld9
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Ld9
            boolean r0 = r1.f70075b0
            java.lang.String r6 = r1.f70080g0
            java.lang.Integer r7 = r1.f70077d0
            java.lang.String r8 = r1.f70078e0
            java.lang.Boolean r9 = r1.f70076c0
            java.lang.String r10 = r1.f70079f0
            r11 = 65
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 8
            r15 = 0
            if (r13 == 0) goto L32
            if (r13 == 0) goto L2d
            if (r0 == 0) goto L2a
            r16 = 256(0x100, double:1.265E-321)
        L27:
            long r2 = r2 | r16
            goto L2d
        L2a:
            r16 = 128(0x80, double:6.3E-322)
            goto L27
        L2d:
            if (r0 == 0) goto L30
            goto L32
        L30:
            r13 = r14
            goto L33
        L32:
            r13 = r15
        L33:
            r16 = 66
            long r18 = r2 & r16
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 1
            if (r18 == 0) goto L5c
            if (r6 != 0) goto L42
            r20 = r19
            goto L44
        L42:
            r20 = r15
        L44:
            if (r18 == 0) goto L50
            if (r20 == 0) goto L4d
            r21 = 4096(0x1000, double:2.0237E-320)
        L4a:
            long r2 = r2 | r21
            goto L50
        L4d:
            r21 = 2048(0x800, double:1.012E-320)
            goto L4a
        L50:
            if (r20 == 0) goto L55
            r18 = r14
            goto L57
        L55:
            r18 = r15
        L57:
            r20 = r4
            r4 = r18
            goto L5f
        L5c:
            r20 = r4
            r4 = r15
        L5f:
            r22 = 96
            long r24 = r2 & r22
            int r5 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r5 == 0) goto L7d
            if (r10 != 0) goto L6a
            goto L6c
        L6a:
            r19 = r15
        L6c:
            if (r5 == 0) goto L78
            if (r19 == 0) goto L75
            r24 = 1024(0x400, double:5.06E-321)
        L72:
            long r2 = r2 | r24
            goto L78
        L75:
            r24 = 512(0x200, double:2.53E-321)
            goto L72
        L78:
            if (r19 == 0) goto L7b
            goto L7c
        L7b:
            r14 = r15
        L7c:
            r15 = r14
        L7d:
            long r16 = r2 & r16
            int r5 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r5 == 0) goto L8d
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70071X
            I2.e.a(r5, r6)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70071X
            r5.setVisibility(r4)
        L8d:
            r4 = 84
            long r4 = r4 & r2
            int r4 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r4 == 0) goto Lad
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70071X
            p338q8.T1.k(r4, r9, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70072Y
            p338q8.T1.k(r4, r9, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70073Z
            p338q8.T1.k(r4, r9, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70074a0
            p338q8.T1.k(r4, r9, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70074a0
            p338q8.T1.h(r4, r9, r7)
        Lad:
            long r4 = r2 & r22
            int r4 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r4 == 0) goto Lbd
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70072Y
            I2.e.a(r4, r10)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70072Y
            r4.setVisibility(r15)
        Lbd:
            r4 = 72
            long r4 = r4 & r2
            int r4 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r4 == 0) goto Lc9
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70073Z
            I2.e.a(r4, r8)
        Lc9:
            long r2 = r2 & r11
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 == 0) goto Ld8
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70074a0
            r2.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70074a0
            r1.setEnabled(r0)
        Ld8:
            return
        Ld9:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Ld9
            throw r0
    }

    @Override // p338q8.H3
    public final void o0(java.lang.Integer r5) {
            r4 = this;
            r4.f70077d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70145h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 26
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.H3
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f70078e0 = r5
            monitor-enter(r4)
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70145h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 119(0x77, float:1.67E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.H3
    public final void q0(java.lang.Boolean r5) {
            r4 = this;
            r4.f70076c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f70145h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 211(0xd3, float:2.96E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.H3
    public final void r0(boolean r5) {
            r4 = this;
            r4.f70075b0 = r5
            monitor-enter(r4)
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70145h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 216(0xd8, float:3.03E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.H3
    public final void s0(java.lang.String r5) {
            r4 = this;
            r4.f70079f0 = r5
            monitor-enter(r4)
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f70145h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 358(0x166, float:5.02E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.H3
    public final void setCopyright(java.lang.String r5) {
            r4 = this;
            r4.f70080g0 = r5
            monitor-enter(r4)
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70145h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 96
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
            long r0 = r4.f70145h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f70145h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
