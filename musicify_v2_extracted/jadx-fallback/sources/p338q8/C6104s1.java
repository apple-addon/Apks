package p338q8;

/* JADX INFO: renamed from: q8.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6104s1 extends p338q8.AbstractC6087r1 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73413d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73414c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C6104s1.f73413d0 = r0
            java.lang.String r1 = "button_b"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1}
            r2 = 1
            r3 = 2
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558744(0x7f0d0158, float:1.8742812E38)
            int[] r3 = new int[]{r3, r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            q8.f1 r6 = (p338q8.AbstractC5885f1) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73414c0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73414c0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.f1 r6 = (p338q8.AbstractC5885f1) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73414c0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73414c0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        Lb:
            r0 = 95
            if (r0 != r5) goto L26
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f73349a0 = r6
            monitor-enter(r4)
            long r5 = r4.f73414c0     // Catch: java.lang.Throwable -> L23
            r2 = 8
            long r5 = r5 | r2
            r4.f73414c0 = r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L23:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
        L26:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r5) goto L45
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73350b0 = r5
            monitor-enter(r4)
            long r5 = r4.f73414c0     // Catch: java.lang.Throwable -> L42
            r2 = 16
            long r5 = r5 | r2
            r4.f73414c0 = r5     // Catch: java.lang.Throwable -> L42
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L42:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            throw r5
        L45:
            r4 = 263(0x107, float:3.69E-43)
            if (r4 != r5) goto L4f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            return r1
        L4f:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f73414c0     // Catch: java.lang.Throwable -> Leb
            r2 = 0
            r11.f73414c0 = r2     // Catch: java.lang.Throwable -> Leb
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Leb
            com.apple.android.music.common.R0 r4 = r11.f73349a0
            boolean r5 = r11.f73350b0
            r6 = 80
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L53
            if (r8 == 0) goto L1f
            if (r5 == 0) goto L1c
            r8 = 1280(0x500, double:6.324E-321)
        L1a:
            long r0 = r0 | r8
            goto L1f
        L1c:
            r8 = 640(0x280, double:3.16E-321)
            goto L1a
        L1f:
            if (r5 == 0) goto L2f
            android.view.View r8 = r11.f30564d
            android.content.Context r8 = r8.getContext()
            r9 = 2131231673(0x7f0803b9, float:1.8079434E38)
        L2a:
            android.graphics.drawable.Drawable r8 = Bj.a.f(r8, r9)
            goto L39
        L2f:
            android.view.View r8 = r11.f30564d
            android.content.Context r8 = r8.getContext()
            r9 = 2131231675(0x7f0803bb, float:1.8079438E38)
            goto L2a
        L39:
            if (r5 == 0) goto L49
            android.view.View r9 = r11.f30564d
            android.content.Context r9 = r9.getContext()
            r10 = 2131231667(0x7f0803b3, float:1.8079421E38)
        L44:
            android.graphics.drawable.Drawable r9 = Bj.a.f(r9, r10)
            goto L55
        L49:
            android.view.View r9 = r11.f30564d
            android.content.Context r9 = r9.getContext()
            r10 = 2131231669(0x7f0803b5, float:1.8079426E38)
            goto L44
        L53:
            r8 = 0
            r9 = r8
        L55:
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L76
            q8.f1 r6 = r11.f73347Y
            r6.p0(r9)
            q8.f1 r6 = r11.f73347Y
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            r6.s0(r7)
            q8.f1 r6 = r11.f73348Z
            r6.p0(r8)
            q8.f1 r6 = r11.f73348Z
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6.s0(r5)
        L76:
            r5 = 64
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto Lcf
            q8.f1 r5 = r11.f73347Y
            android.view.View r6 = r11.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r6 = r6.getString(r7)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.q0(r6)
            q8.f1 r5 = r11.f73347Y
            r5.getClass()
            q8.f1 r5 = r11.f73347Y
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.t0(r6)
            q8.f1 r5 = r11.f73348Z
            android.view.View r6 = r11.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2132019162(0x7f1407da, float:1.9676651E38)
            java.lang.String r6 = r6.getString(r7)
            r5.o0(r6)
            q8.f1 r5 = r11.f73348Z
            android.view.View r6 = r11.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2132019726(0x7f140a0e, float:1.9677795E38)
            java.lang.String r6 = r6.getString(r7)
            r5.q0(r6)
            q8.f1 r5 = r11.f73348Z
            r5.getClass()
            q8.f1 r5 = r11.f73348Z
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r5.t0(r6)
        Lcf:
            r5 = 72
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le0
            q8.f1 r0 = r11.f73347Y
            r0.r0(r4)
            q8.f1 r0 = r11.f73348Z
            r0.r0(r4)
        Le0:
            q8.f1 r0 = r11.f73347Y
            r0.m()
            q8.f1 r11 = r11.f73348Z
            r11.m()
            return
        Leb:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Leb
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73414c0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.f1 r0 = r4.f73347Y
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.f1 r4 = r4.f73348Z
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 64
            r2.f73414c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.f1 r0 = r2.f73347Y
            r0.x()
            q8.f1 r0 = r2.f73348Z
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
