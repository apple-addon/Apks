package p338q8;

/* JADX INFO: renamed from: q8.e7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5874e7 extends p338q8.AbstractC5857d7 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72235e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            if (r0 != r3) goto L9
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r0
        L9:
            r1 = 59
            if (r1 != r3) goto L17
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r0
        L17:
            r1 = 65
            if (r1 != r3) goto L21
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r0
        L21:
            r1 = 364(0x16c, float:5.1E-43)
            if (r1 != r3) goto L2b
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.r0(r4)
            return r0
        L2b:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f72235e0     // Catch: java.lang.Throwable -> Ld1
            r4 = 0
            r1.f72235e0 = r4     // Catch: java.lang.Throwable -> Ld1
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Ld1
            java.lang.String r0 = r1.f72146d0
            int r6 = r1.f72143a0
            java.lang.String r7 = r1.f72144b0
            java.lang.Boolean r8 = r1.f72145c0
            r9 = 18
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L45
            if (r6 <= 0) goto L1f
            r13 = 1
            goto L20
        L1f:
            r13 = r12
        L20:
            if (r11 == 0) goto L2b
            if (r13 == 0) goto L28
            r14 = 5120(0x1400, double:2.5296E-320)
        L26:
            long r2 = r2 | r14
            goto L2b
        L28:
            r14 = 2560(0xa00, double:1.265E-320)
            goto L26
        L2b:
            com.apple.android.music.common.views.CustomTextView r11 = r1.f72142Z
            android.content.res.Resources r11 = r11.getResources()
            if (r13 == 0) goto L3b
            r14 = 2131166632(0x7f0705a8, float:1.7947515E38)
        L36:
            float r11 = r11.getDimension(r14)
            goto L3f
        L3b:
            r14 = 2131166627(0x7f0705a3, float:1.7947505E38)
            goto L36
        L3f:
            if (r13 == 0) goto L42
            goto L46
        L42:
            r13 = 8
            goto L47
        L45:
            r11 = 0
        L46:
            r13 = r12
        L47:
            r14 = 20
            long r16 = r2 & r14
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = r4
            if (r16 == 0) goto L5b
            android.widget.LinearLayout r4 = r1.f72140X
            p338q8.G0.k(r4, r7)
            if (r16 == 0) goto L5b
            r4 = 128(0x80, double:6.3E-322)
            long r2 = r2 | r4
        L5b:
            r4 = 24
            long r19 = r2 & r4
            int r16 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r16 == 0) goto L85
            boolean r8 = androidx.databinding.ViewDataBinding.f0(r8)
            if (r16 == 0) goto L73
            if (r8 == 0) goto L70
            r19 = 64
        L6d:
            long r2 = r2 | r19
            goto L73
        L70:
            r19 = 32
            goto L6d
        L73:
            if (r8 == 0) goto L85
            android.widget.ImageView r8 = r1.f72141Y
            android.content.res.Resources r8 = r8.getResources()
            r19 = r4
            r4 = 2131427459(0x7f0b0083, float:1.8476535E38)
            int r4 = r8.getInteger(r4)
            goto L88
        L85:
            r19 = r4
            r4 = r12
        L88:
            r21 = 17
            long r21 = r2 & r21
            int r5 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r5 == 0) goto L9a
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r8 = 4
            if (r5 < r8) goto L9a
            android.widget.LinearLayout r5 = r1.f72140X
            r5.setContentDescription(r0)
        L9a:
            long r8 = r2 & r9
            int r0 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r0 == 0) goto Lb1
            android.widget.ImageView r0 = r1.f72141Y
            java.text.DateFormat r5 = p338q8.G0.f69971a
            r0.setImageResource(r6)
            android.widget.ImageView r0 = r1.f72141Y
            r0.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72142Z
            p338q8.G0.z(r0, r11)
        Lb1:
            long r5 = r2 & r19
            int r0 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r0 == 0) goto Lc1
            android.widget.ImageView r0 = r1.f72141Y
            java.text.DateFormat r5 = p338q8.G0.f69971a
            if (r0 == 0) goto Lc1
            float r4 = (float) r4
            r0.setRotationY(r4)
        Lc1:
            long r2 = r2 & r14
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto Ld0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72142Z
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72142Z
            r0.setVisibility(r12)
        Ld0:
            return
        Ld1:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Ld1
            throw r0
    }

    @Override // p338q8.AbstractC5857d7
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72146d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72235e0     // Catch: java.lang.Throwable -> L13
            r2 = 1
            long r0 = r0 | r2
            r4.f72235e0 = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            r5 = 1
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L13:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            throw r5
    }

    @Override // p338q8.AbstractC5857d7
    public final void p0(int r5) {
            r4 = this;
            r4.f72143a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72235e0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72235e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 59
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5857d7
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f72144b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72235e0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72235e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 65
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5857d7
    public final void r0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72145c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72235e0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72235e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 364(0x16c, float:5.1E-43)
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
            long r0 = r4.f72235e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72235e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
