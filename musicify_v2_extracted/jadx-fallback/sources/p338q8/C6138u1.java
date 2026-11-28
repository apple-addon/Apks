package p338q8;

/* JADX INFO: renamed from: q8.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6138u1 extends p338q8.AbstractC6121t1 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73593g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73594f0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6138u1.f73593g0 = r0
            java.lang.String r1 = "button_b_knockout"
            java.lang.String r2 = "button_b"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1, r2, r2}
            r2 = 1
            r3 = 2
            r4 = 3
            r5 = 4
            int[] r2 = new int[]{r2, r3, r4, r5}
            r3 = 2131558745(0x7f0d0159, float:1.8742814E38)
            r4 = 2131558744(0x7f0d0158, float:1.8742812E38)
            int[] r3 = new int[]{r3, r3, r4, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L3f
            if (r4 == r0) goto L2e
            r1 = 2
            if (r4 == r1) goto L1d
            r1 = 3
            if (r4 == r1) goto Lc
            goto L50
        Lc:
            q8.h1 r6 = (p338q8.AbstractC5919h1) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73594f0     // Catch: java.lang.Throwable -> L1a
            r1 = 8
            long r4 = r4 | r1
            r3.f73594f0 = r4     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
        L1d:
            q8.f1 r6 = (p338q8.AbstractC5885f1) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73594f0     // Catch: java.lang.Throwable -> L2b
            r1 = 4
            long r4 = r4 | r1
            r3.f73594f0 = r4     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            return r0
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L2e:
            q8.f1 r6 = (p338q8.AbstractC5885f1) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73594f0     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            long r4 = r4 | r1
            r3.f73594f0 = r4     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            return r0
        L3c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r4
        L3f:
            q8.h1 r6 = (p338q8.AbstractC5919h1) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73594f0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            long r4 = r4 | r1
            r3.f73594f0 = r4     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            return r0
        L4d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r4
        L50:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.h1 r0 = r1.f73503Z
            r0.g0(r2)
            q8.h1 r0 = r1.f73505b0
            r0.g0(r2)
            q8.f1 r0 = r1.f73502Y
            r0.g0(r2)
            q8.f1 r1 = r1.f73504a0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        Lb:
            r0 = 95
            if (r0 != r3) goto L15
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.o0(r4)
            return r1
        L15:
            r0 = 457(0x1c9, float:6.4E-43)
            if (r0 != r3) goto L1f
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.r0(r4)
            return r1
        L1f:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r3) goto L29
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r1
        L29:
            r0 = 263(0x107, float:3.69E-43)
            if (r0 != r3) goto L37
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        L37:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f73594f0     // Catch: java.lang.Throwable -> L2a9
            r4 = 0
            r1.f73594f0 = r4     // Catch: java.lang.Throwable -> L2a9
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L2a9
            com.apple.android.music.common.R0 r0 = r1.f73506c0
            java.lang.Boolean r6 = r1.f73508e0
            java.lang.Boolean r7 = r1.f73507d0
            r8 = 576(0x240, double:2.846E-321)
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 33556480(0x2000800, double:1.6579104E-316)
            r13 = 1
            r14 = 0
            if (r10 == 0) goto L2e
            if (r6 == 0) goto L21
            r15 = r13
            goto L22
        L21:
            r15 = r14
        L22:
            if (r10 == 0) goto L2f
            if (r15 == 0) goto L28
            long r2 = r2 | r11
            goto L2f
        L28:
            r16 = 16778240(0x1000400, double:8.289552E-317)
            long r2 = r2 | r16
            goto L2f
        L2e:
            r15 = r14
        L2f:
            r16 = 640(0x280, double:3.16E-321)
            long r18 = r2 & r16
            int r10 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 1052672(0x101000, double:5.20089E-318)
            if (r10 == 0) goto L4b
            if (r7 != 0) goto L3d
            goto L3e
        L3d:
            r13 = r14
        L3e:
            if (r10 == 0) goto L4c
            if (r13 == 0) goto L48
            r20 = 2105344(0x202000, double:1.040178E-317)
            long r2 = r2 | r20
            goto L4c
        L48:
            long r2 = r2 | r18
            goto L4c
        L4b:
            r13 = r14
        L4c:
            long r10 = r2 & r11
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            if (r10 == 0) goto L99
            boolean r6 = androidx.databinding.ViewDataBinding.f0(r6)
            r20 = 33554432(0x2000000, double:1.6578092E-316)
            long r22 = r2 & r20
            int r10 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r10 == 0) goto L6d
            if (r6 == 0) goto L69
            r22 = 131072(0x20000, double:6.4758E-319)
        L66:
            long r2 = r2 | r22
            goto L6d
        L69:
            r22 = 65536(0x10000, double:3.2379E-319)
            goto L66
        L6d:
            r22 = 2048(0x800, double:1.012E-320)
            long r24 = r2 & r22
            int r10 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r10 == 0) goto L81
            if (r6 == 0) goto L7d
            r24 = 8388608(0x800000, double:4.144523E-317)
        L7a:
            long r2 = r2 | r24
            goto L81
        L7d:
            r24 = 4194304(0x400000, double:2.0722615E-317)
            goto L7a
        L81:
            long r20 = r2 & r20
            int r10 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r10 == 0) goto L8c
            if (r6 == 0) goto L8a
            goto L8c
        L8a:
            r10 = r11
            goto L8d
        L8c:
            r10 = r14
        L8d:
            long r20 = r2 & r22
            int r12 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r12 == 0) goto L97
            if (r6 == 0) goto L97
            r6 = r11
            goto L9b
        L97:
            r6 = r14
            goto L9b
        L99:
            r6 = r14
            r10 = r6
        L9b:
            long r18 = r2 & r18
            int r12 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 0
            if (r12 == 0) goto L11a
            boolean r12 = androidx.databinding.ViewDataBinding.f0(r7)
            r19 = 4096(0x1000, double:2.0237E-320)
            long r21 = r2 & r19
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto Lba
            if (r12 == 0) goto Lb7
            r21 = 32768(0x8000, double:1.61895E-319)
        Lb4:
            long r2 = r2 | r21
            goto Lba
        Lb7:
            r21 = 16384(0x4000, double:8.095E-320)
            goto Lb4
        Lba:
            r21 = 1048576(0x100000, double:5.180654E-318)
            long r23 = r2 & r21
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto Lcf
            if (r12 == 0) goto Lcb
            r23 = 524288(0x80000, double:2.590327E-318)
        Lc8:
            long r2 = r2 | r23
            goto Lcf
        Lcb:
            r23 = 262144(0x40000, double:1.295163E-318)
            goto Lc8
        Lcf:
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto Lf3
            if (r12 == 0) goto Le7
            r19 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            r5 = 2131231667(0x7f0803b3, float:1.8079421E38)
        Le2:
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r5)
            goto Lf7
        Le7:
            r19 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            r5 = 2131231669(0x7f0803b5, float:1.8079426E38)
            goto Le2
        Lf3:
            r19 = r4
            r4 = r18
        Lf7:
            long r21 = r2 & r21
            int r5 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
            if (r5 == 0) goto L117
            if (r12 == 0) goto L10d
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            r12 = 2131231673(0x7f0803b9, float:1.8079434E38)
        L108:
            android.graphics.drawable.Drawable r5 = Bj.a.f(r5, r12)
            goto L11f
        L10d:
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            r12 = 2131231675(0x7f0803bb, float:1.8079438E38)
            goto L108
        L117:
            r5 = r18
            goto L11f
        L11a:
            r19 = r4
            r4 = r18
            r5 = r4
        L11f:
            long r8 = r8 & r2
            int r8 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r8 == 0) goto L12c
            if (r15 == 0) goto L127
            r14 = r6
        L127:
            if (r15 == 0) goto L12a
            goto L12d
        L12a:
            r10 = r11
            goto L12d
        L12c:
            r10 = r14
        L12d:
            long r11 = r2 & r16
            int r6 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r6 == 0) goto L159
            if (r13 == 0) goto L142
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            r9 = 2131231666(0x7f0803b2, float:1.807942E38)
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r9)
        L142:
            r18 = r4
            if (r13 == 0) goto L154
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            r5 = 2131231672(0x7f0803b8, float:1.8079432E38)
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r5)
            goto L155
        L154:
            r4 = r5
        L155:
            r5 = r4
            r4 = r18
            goto L15c
        L159:
            r4 = r18
            r5 = r4
        L15c:
            if (r8 == 0) goto L17a
            q8.f1 r8 = r1.f73502Y
            android.view.View r8 = r8.f30564d
            r8.setVisibility(r14)
            q8.h1 r8 = r1.f73503Z
            android.view.View r8 = r8.f30564d
            r8.setVisibility(r10)
            q8.f1 r8 = r1.f73504a0
            android.view.View r8 = r8.f30564d
            r8.setVisibility(r14)
            q8.h1 r8 = r1.f73505b0
            android.view.View r8 = r8.f30564d
            r8.setVisibility(r10)
        L17a:
            if (r6 == 0) goto L19a
            q8.f1 r6 = r1.f73502Y
            r6.p0(r4)
            q8.f1 r4 = r1.f73502Y
            r4.s0(r7)
            q8.h1 r4 = r1.f73503Z
            r4.s0(r7)
            q8.f1 r4 = r1.f73504a0
            r4.p0(r5)
            q8.f1 r4 = r1.f73504a0
            r4.s0(r7)
            q8.h1 r4 = r1.f73505b0
            r4.s0(r7)
        L19a:
            r4 = 512(0x200, double:2.53E-321)
            long r4 = r4 & r2
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L25e
            q8.f1 r4 = r1.f73502Y
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.t0(r5)
            q8.f1 r4 = r1.f73502Y
            android.view.View r6 = r1.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r6 = r6.getString(r7)
            r4.q0(r6)
            q8.f1 r4 = r1.f73502Y
            android.view.View r6 = r1.f30564d
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getString(r7)
            r4.o0(r6)
            q8.h1 r4 = r1.f73503Z
            android.view.View r6 = r1.f30564d
            android.content.Context r6 = r6.getContext()
            r8 = 2131231668(0x7f0803b4, float:1.8079424E38)
            android.graphics.drawable.Drawable r6 = Bj.a.f(r6, r8)
            r4.p0(r6)
            q8.h1 r4 = r1.f73503Z
            r4.t0(r5)
            q8.h1 r4 = r1.f73503Z
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getString(r7)
            r4.q0(r5)
            q8.h1 r4 = r1.f73503Z
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getString(r7)
            r4.o0(r5)
            q8.f1 r4 = r1.f73504a0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2132019726(0x7f140a0e, float:1.9677795E38)
            java.lang.String r5 = r5.getString(r6)
            r4.q0(r5)
            q8.f1 r4 = r1.f73504a0
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.t0(r5)
            q8.f1 r4 = r1.f73504a0
            android.view.View r7 = r1.f30564d
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2132019162(0x7f1407da, float:1.9676651E38)
            java.lang.String r7 = r7.getString(r8)
            r4.o0(r7)
            q8.h1 r4 = r1.f73505b0
            android.view.View r7 = r1.f30564d
            android.content.Context r7 = r7.getContext()
            r9 = 2131231674(0x7f0803ba, float:1.8079436E38)
            android.graphics.drawable.Drawable r7 = Bj.a.f(r7, r9)
            r4.p0(r7)
            q8.h1 r4 = r1.f73505b0
            android.view.View r7 = r1.f30564d
            android.content.res.Resources r7 = r7.getResources()
            java.lang.String r6 = r7.getString(r6)
            r4.q0(r6)
            q8.h1 r4 = r1.f73505b0
            r4.t0(r5)
            q8.h1 r4 = r1.f73505b0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getString(r8)
            r4.o0(r5)
        L25e:
            r4 = 544(0x220, double:2.69E-321)
            long r4 = r4 & r2
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L279
            q8.f1 r4 = r1.f73502Y
            r4.r0(r0)
            q8.h1 r4 = r1.f73503Z
            r4.r0(r0)
            q8.f1 r4 = r1.f73504a0
            r4.r0(r0)
            q8.h1 r4 = r1.f73505b0
            r4.r0(r0)
        L279:
            r4 = 768(0x300, double:3.794E-321)
            long r2 = r2 & r4
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L294
            q8.f1 r0 = r1.f73502Y
            r0.getClass()
            q8.h1 r0 = r1.f73503Z
            r0.getClass()
            q8.f1 r0 = r1.f73504a0
            r0.getClass()
            q8.h1 r0 = r1.f73505b0
            r0.getClass()
        L294:
            q8.h1 r0 = r1.f73503Z
            r0.m()
            q8.h1 r0 = r1.f73505b0
            r0.m()
            q8.f1 r0 = r1.f73502Y
            r0.m()
            q8.f1 r0 = r1.f73504a0
            r0.m()
            return
        L2a9:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L2a9
            throw r0
    }

    @Override // p338q8.AbstractC6121t1
    public final void o0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f73506c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73594f0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f73594f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6121t1
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73507d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73594f0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f73594f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6121t1
    public final void q0(boolean r5) {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73594f0     // Catch: java.lang.Throwable -> L12
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f73594f0 = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            r5 = 263(0x107, float:3.69E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L12:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            throw r5
    }

    @Override // p338q8.AbstractC6121t1
    public final void r0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73508e0 = r5
            monitor-enter(r4)
            long r0 = r4.f73594f0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f73594f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 457(0x1c9, float:6.4E-43)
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
            long r0 = r4.f73594f0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L35
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.h1 r0 = r4.f73503Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.h1 r0 = r4.f73505b0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.f1 r0 = r4.f73502Y
            boolean r0 = r0.v()
            if (r0 == 0) goto L2a
            return r1
        L2a:
            q8.f1 r4 = r4.f73504a0
            boolean r4 = r4.v()
            if (r4 == 0) goto L33
            return r1
        L33:
            r4 = 0
            return r4
        L35:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 512(0x200, double:2.53E-321)
            r2.f73594f0 = r0     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            q8.h1 r0 = r2.f73503Z
            r0.x()
            q8.h1 r0 = r2.f73505b0
            r0.x()
            q8.f1 r0 = r2.f73502Y
            r0.x()
            q8.f1 r0 = r2.f73504a0
            r0.x()
            r2.b0()
            return
        L1e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }
}
