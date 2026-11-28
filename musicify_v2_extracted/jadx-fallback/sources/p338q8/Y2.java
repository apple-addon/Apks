package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y2 extends p338q8.X2 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71611f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 409(0x199, float:5.73E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        Lb:
            r0 = 118(0x76, float:1.65E-43)
            if (r0 != r3) goto L19
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        L19:
            r0 = 443(0x1bb, float:6.21E-43)
            if (r0 != r3) goto L27
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.r0(r3)
            return r1
        L27:
            r0 = 128(0x80, float:1.8E-43)
            if (r0 != r3) goto L31
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        L31:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71611f0     // Catch: java.lang.Throwable -> Lc3
            r4 = 0
            r1.f71611f0 = r4     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = r1.f71493e0
            int r6 = r1.f71490b0
            int r7 = r1.f71491c0
            java.lang.String r8 = r1.f71492d0
            r9 = 17
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 8
            r13 = 1
            r14 = 0
            r15 = 0
            if (r11 == 0) goto L64
            if (r0 == 0) goto L24
            r16 = r13
            goto L26
        L24:
            r16 = r15
        L26:
            if (r0 != 0) goto L2b
            r17 = r13
            goto L2d
        L2b:
            r17 = r15
        L2d:
            if (r11 == 0) goto L39
            if (r16 == 0) goto L36
            r18 = 1024(0x400, double:5.06E-321)
        L33:
            long r2 = r2 | r18
            goto L39
        L36:
            r18 = 512(0x200, double:2.53E-321)
            goto L33
        L39:
            long r18 = r2 & r9
            int r11 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r11 == 0) goto L49
            if (r17 == 0) goto L46
            r18 = 256(0x100, double:1.265E-321)
        L43:
            long r2 = r2 | r18
            goto L49
        L46:
            r18 = 128(0x80, double:6.3E-322)
            goto L43
        L49:
            if (r16 == 0) goto L4d
            r11 = r15
            goto L4e
        L4d:
            r11 = r12
        L4e:
            if (r17 == 0) goto L60
            r16 = r4
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71488Z
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131166550(0x7f070556, float:1.7947349E38)
            float r4 = r4.getDimension(r5)
            goto L68
        L60:
            r16 = r4
            r4 = r14
            goto L68
        L64:
            r16 = r4
            r4 = r14
            r11 = r15
        L68:
            r18 = 24
            long r20 = r2 & r18
            int r5 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r5 == 0) goto L84
            if (r8 == 0) goto L73
            goto L74
        L73:
            r13 = r15
        L74:
            if (r5 == 0) goto L80
            if (r13 == 0) goto L7d
            r20 = 64
        L7a:
            long r2 = r2 | r20
            goto L80
        L7d:
            r20 = 32
            goto L7a
        L80:
            if (r13 == 0) goto L83
            r12 = r15
        L83:
            r15 = r12
        L84:
            r12 = 18
            long r12 = r12 & r2
            int r5 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r5 == 0) goto L92
            android.widget.ImageView r5 = r1.f71486X
            java.text.DateFormat r12 = p338q8.G0.f69971a
            r5.setImageResource(r6)
        L92:
            r5 = 20
            long r5 = r5 & r2
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto L9e
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71487Y
            r5.setText(r7)
        L9e:
            long r5 = r2 & r18
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto Lae
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71488Z
            I2.e.a(r5, r8)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71488Z
            r5.setVisibility(r15)
        Lae:
            long r2 = r2 & r9
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto Lc2
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71488Z
            p338q8.G0.A(r2, r14, r4)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71489a0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71489a0
            r0.setVisibility(r11)
        Lc2:
            return
        Lc3:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lc3
            throw r0
    }

    @Override // p338q8.X2
    public final void o0(int r5) {
            r4 = this;
            r4.f71490b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71611f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71611f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 118(0x76, float:1.65E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.X2
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f71492d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71611f0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71611f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 128(0x80, float:1.8E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.X2
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f71493e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71611f0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71611f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 409(0x199, float:5.73E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.X2
    public final void r0(int r5) {
            r4 = this;
            r4.f71491c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71611f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71611f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 443(0x1bb, float:6.21E-43)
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
            long r0 = r4.f71611f0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f71611f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
