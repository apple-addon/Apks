package p338q8;

/* JADX INFO: renamed from: q8.kc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5980kc extends p338q8.AbstractC5963jc {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72808g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 436(0x1b4, float:6.11E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L19
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        L19:
            r0 = 439(0x1b7, float:6.15E-43)
            if (r0 != r3) goto L27
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.s0(r3)
            return r1
        L27:
            r0 = 438(0x1b6, float:6.14E-43)
            if (r0 != r3) goto L31
            java.lang.String r4 = (java.lang.String) r4
            r2.r0(r4)
            return r1
        L31:
            r0 = 437(0x1b5, float:6.12E-43)
            if (r0 != r3) goto L3b
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        L3b:
            r0 = 435(0x1b3, float:6.1E-43)
            if (r0 != r3) goto L45
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r1
        L45:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f72808g0     // Catch: java.lang.Throwable -> Lb8
            r4 = 0
            r1.f72808g0 = r4     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = r1.f72734d0
            int r6 = r1.f72735e0
            int r7 = r1.f72736f0
            java.lang.String r10 = r1.f72731a0
            java.lang.String r8 = r1.f72733c0
            java.lang.String r9 = r1.f72732b0
            r11 = 70
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            r15 = 0
            if (r13 == 0) goto L41
            if (r6 != r7) goto L24
            r6 = 1
            goto L25
        L24:
            r6 = r15
        L25:
            if (r13 == 0) goto L31
            if (r6 == 0) goto L2e
            r16 = 256(0x100, double:1.265E-321)
        L2b:
            long r2 = r2 | r16
            goto L31
        L2e:
            r16 = 128(0x80, double:6.3E-322)
            goto L2b
        L31:
            if (r6 == 0) goto L34
            goto L41
        L34:
            android.widget.FrameLayout r6 = r1.f72728X
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131165485(0x7f07012d, float:1.7945188E38)
            float r14 = r6.getDimension(r7)
        L41:
            r6 = 80
            long r16 = r2 & r6
            int r13 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r16 = r4
            r4 = 4
            if (r13 == 0) goto L60
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r13 == 0) goto L5c
            if (r5 == 0) goto L59
            r18 = 1024(0x400, double:5.06E-321)
        L56:
            long r2 = r2 | r18
            goto L5c
        L59:
            r18 = 512(0x200, double:2.53E-321)
            goto L56
        L5c:
            if (r5 == 0) goto L60
            r5 = r4
            goto L61
        L60:
            r5 = r15
        L61:
            r18 = 96
            long r18 = r2 & r18
            int r13 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            long r6 = r6 & r2
            int r6 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r6 == 0) goto L76
            android.widget.FrameLayout r6 = r1.f72728X
            r6.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72730Z
            I2.e.a(r5, r8)
        L76:
            long r5 = r2 & r11
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto L81
            android.widget.FrameLayout r5 = r1.f72728X
            p338q8.I8.y(r5, r14)
        L81:
            r5 = 65
            long r5 = r5 & r2
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto L91
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            if (r5 < r4) goto L91
            com.apple.android.music.common.CustomImageView r4 = r1.f72729Y
            r4.setContentDescription(r0)
        L91:
            if (r13 == 0) goto L98
            com.apple.android.music.common.CustomImageView r0 = r1.f72729Y
            r0.setBackgroundColor(r9)
        L98:
            r4 = 72
            long r2 = r2 & r4
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto Lb7
            androidx.databinding.f r0 = r1.f30570k
            r8 = r0
            q8.w0 r8 = (p338q8.InterfaceC6171w0) r8
            com.apple.android.music.common.CustomImageView r9 = r1.f72729Y
            j7.a r14 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.Integer r16 = java.lang.Integer.valueOf(r15)
            r13 = 0
            r15 = 0
            r11 = 0
            r12 = 0
            r17 = 0
            r18 = 0
            p338q8.G0.n(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        Lb7:
            return
        Lb8:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Lb8
            throw r0
    }

    @Override // p338q8.AbstractC5963jc
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72732b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f72808g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 435(0x1b3, float:6.1E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5963jc
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f72734d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72808g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 436(0x1b4, float:6.11E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5963jc
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f72733c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72808g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 437(0x1b5, float:6.12E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5963jc
    public final void r0(java.lang.String r5) {
            r4 = this;
            r4.f72731a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72808g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 438(0x1b6, float:6.14E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5963jc
    public final void s0(int r5) {
            r4 = this;
            r4.f72736f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72808g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 439(0x1b7, float:6.15E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5963jc
    public final void setPosition(int r5) {
            r4 = this;
            r4.f72735e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72808g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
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
            long r0 = r4.f72808g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72808g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
