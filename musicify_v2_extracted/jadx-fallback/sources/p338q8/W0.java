package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 extends p338q8.V0 implements U8.b.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.FrameLayout f71402e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71403f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71404g0;

    public W0(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            r5.<init>(r6, r7, r3)
            r3 = -1
            r5.f71404g0 = r3
            com.apple.android.music.common.views.CustomTextButton r6 = r5.f71294X
            r6.setTag(r1)
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f71402e0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f71403f0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71404g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71404g0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71296Z
            int r0 = r1.f71297a0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71295Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lf
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.setPosition(r5)
            return r1
        Lf:
            r0 = 95
            if (r0 != r5) goto L19
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r1
        L19:
            r0 = 266(0x10a, float:3.73E-43)
            if (r0 != r5) goto L23
            java.lang.String r6 = (java.lang.String) r6
            r4.setLabel(r6)
            return r1
        L23:
            r0 = 63
            if (r0 != r5) goto L42
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f71299c0 = r5
            monitor-enter(r4)
            long r5 = r4.f71404g0     // Catch: java.lang.Throwable -> L3f
            r2 = 16
            long r5 = r5 | r2
            r4.f71404g0 = r5     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L3f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            throw r5
        L42:
            r0 = 400(0x190, float:5.6E-43)
            if (r0 != r5) goto L50
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.q0(r5)
            return r1
        L50:
            r0 = 92
            if (r0 != r5) goto L5a
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r1
        L5a:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f71404g0     // Catch: java.lang.Throwable -> L79
            r4 = 0
            r1.f71404g0 = r4     // Catch: java.lang.Throwable -> L79
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = r1.f71300d0
            float r6 = r1.f71299c0
            float r7 = r1.f71298b0
            com.apple.android.music.model.CollectionItemView r8 = r1.f71295Y
            r9 = 73
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 128(0x80, double:6.3E-322)
            r14 = 0
            if (r11 == 0) goto L29
            if (r0 == 0) goto L20
            r14 = 1
        L20:
            if (r11 == 0) goto L29
            if (r14 == 0) goto L28
            r15 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r15
            goto L29
        L28:
            long r2 = r2 | r12
        L29:
            r15 = 80
            long r15 = r15 & r2
            int r11 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r15 = 96
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L40
            if (r8 == 0) goto L40
            java.lang.String r8 = r8.getLabel()
            goto L41
        L40:
            r8 = r13
        L41:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L4b
            if (r14 == 0) goto L49
            goto L4a
        L49:
            r0 = r8
        L4a:
            r13 = r0
        L4b:
            if (r11 == 0) goto L57
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71294X
            I2.f.e(r0, r6)
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71294X
            I2.f.d(r0, r6)
        L57:
            r10 = 64
            long r2 = r2 & r10
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L65
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71294X
            U8.b r2 = r1.f71403f0
            r0.setOnClickListener(r2)
        L65:
            if (r9 == 0) goto L6c
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71294X
            I2.e.a(r0, r13)
        L6c:
            if (r15 == 0) goto L78
            android.widget.FrameLayout r0 = r1.f71402e0
            I2.f.e(r0, r7)
            android.widget.FrameLayout r0 = r1.f71402e0
            I2.f.d(r0, r7)
        L78:
            return
        L79:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L79
            throw r0
    }

    @Override // p338q8.V0
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71295Y = r5
            monitor-enter(r4)
            long r0 = r4.f71404g0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71404g0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.V0
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71296Z = r5
            monitor-enter(r4)
            long r0 = r4.f71404g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71404g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V0
    public final void q0(float r5) {
            r4 = this;
            r4.f71298b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71404g0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71404g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 400(0x190, float:5.6E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V0
    public final void setLabel(java.lang.String r5) {
            r4 = this;
            r4.f71300d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71404g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71404g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 266(0x10a, float:3.73E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V0
    public final void setPosition(int r5) {
            r4 = this;
            r4.f71297a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71404g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71404g0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71404g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71404g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
