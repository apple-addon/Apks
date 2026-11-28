package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends p338q8.R0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71065f0;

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
            r1 = 182(0xb6, float:2.55E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f70971Z = r5
            monitor-enter(r4)
            long r5 = r4.f71065f0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f71065f0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 334(0x14e, float:4.68E-43)
            if (r1 != r5) goto L2e
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.q0(r5)
            return r0
        L2e:
            r1 = 333(0x14d, float:4.67E-43)
            if (r1 != r5) goto L3c
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.p0(r5)
            return r0
        L3c:
            r1 = 246(0xf6, float:3.45E-43)
            if (r1 != r5) goto L5b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70975d0 = r5
            monitor-enter(r4)
            long r5 = r4.f71065f0     // Catch: java.lang.Throwable -> L58
            r2 = 8
            long r5 = r5 | r2
            r4.f71065f0 = r5     // Catch: java.lang.Throwable -> L58
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L58
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L58:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L58
            throw r5
        L5b:
            r1 = 458(0x1ca, float:6.42E-43)
            if (r1 != r5) goto L69
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.r0(r5)
            return r0
        L69:
            r1 = 97
            if (r1 != r5) goto L77
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.o0(r5)
            return r0
        L77:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.f71065f0     // Catch: java.lang.Throwable -> Lb7
            r4 = 0
            r1.f71065f0 = r4     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lb7
            float r0 = r1.f70971Z
            float r6 = r1.f70973b0
            float r7 = r1.f70974c0
            boolean r8 = r1.f70975d0
            boolean r9 = r1.f70976e0
            float r10 = r1.f70972a0
            r11 = 94
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            r15 = 72
            if (r13 == 0) goto L7b
            long r17 = r2 & r15
            int r13 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r13 == 0) goto L31
            if (r8 == 0) goto L2e
            r17 = 1280(0x500, double:6.324E-321)
        L2b:
            long r2 = r2 | r17
            goto L31
        L2e:
            r17 = 640(0x280, double:3.16E-321)
            goto L2b
        L31:
            long r17 = r2 & r15
            int r13 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r13 == 0) goto L7b
            r13 = 2131166696(0x7f0705e8, float:1.7947645E38)
            r14 = 2131166710(0x7f0705f6, float:1.7947673E38)
            r17 = r4
            android.widget.FrameLayout r4 = r1.f70970Y
            android.content.res.Resources r4 = r4.getResources()
            if (r8 == 0) goto L4c
            float r4 = r4.getDimension(r14)
            goto L5c
        L4c:
            float r4 = r4.getDimension(r13)
            android.widget.FrameLayout r5 = r1.f70970Y
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r14)
            float r5 = r5 + r4
            r4 = r5
        L5c:
            android.widget.FrameLayout r5 = r1.f70970Y
            android.content.res.Resources r5 = r5.getResources()
            if (r8 == 0) goto L75
            float r5 = r5.getDimension(r13)
            android.widget.FrameLayout r13 = r1.f70970Y
            android.content.res.Resources r13 = r13.getResources()
            float r13 = r13.getDimension(r14)
            float r13 = r13 + r5
            r14 = r13
            goto L7e
        L75:
            float r5 = r5.getDimension(r14)
            r14 = r5
            goto L7e
        L7b:
            r17 = r4
            r4 = r14
        L7e:
            r19 = 96
            long r19 = r2 & r19
            int r5 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r5 == 0) goto L8b
            com.google.android.material.card.MaterialCardView r5 = r1.f70969X
            r5.setRadius(r10)
        L8b:
            long r10 = r2 & r11
            int r5 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r5 == 0) goto L96
            com.google.android.material.card.MaterialCardView r5 = r1.f70969X
            p338q8.Q0.b(r5, r6, r7, r8, r9)
        L96:
            r5 = 65
            long r5 = r5 & r2
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 == 0) goto La7
            android.widget.FrameLayout r5 = r1.f70970Y
            I2.f.e(r5, r0)
            android.widget.FrameLayout r5 = r1.f70970Y
            I2.f.d(r5, r0)
        La7:
            long r2 = r2 & r15
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto Lb6
            android.widget.FrameLayout r0 = r1.f70970Y
            I2.f.f(r0, r14)
            android.widget.FrameLayout r0 = r1.f70970Y
            I2.f.c(r0, r4)
        Lb6:
            return
        Lb7:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lb7
            throw r0
    }

    @Override // p338q8.R0
    public final void o0(float r5) {
            r4 = this;
            r4.f70972a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71065f0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71065f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 97
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.R0
    public final void p0(float r5) {
            r4 = this;
            r4.f70974c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71065f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71065f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 333(0x14d, float:4.67E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.R0
    public final void q0(float r5) {
            r4 = this;
            r4.f70973b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71065f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71065f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 334(0x14e, float:4.68E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.R0
    public final void r0(boolean r5) {
            r4 = this;
            r4.f70976e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71065f0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71065f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 458(0x1ca, float:6.42E-43)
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
            long r0 = r4.f71065f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71065f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
