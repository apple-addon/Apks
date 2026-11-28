package p338q8;

/* JADX INFO: renamed from: q8.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6037o1 extends p338q8.AbstractC6020n1 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73098h0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.Space f73099f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73100g0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6037o1.f73098h0 = r0
            java.lang.String r1 = "button_c"
            java.lang.String r2 = "button_b_knockout"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r1}
            r2 = 4
            r3 = 2
            r4 = 3
            int[] r2 = new int[]{r3, r4, r2}
            r3 = 2131558746(0x7f0d015a, float:1.8742817E38)
            r4 = 2131558745(0x7f0d0159, float:1.8742814E38)
            int[] r3 = new int[]{r3, r4, r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6037o1(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6037o1.f73098h0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r0, r2)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            q8.j1 r6 = (p338q8.AbstractC5952j1) r6
            r1 = 0
            r1 = r0[r1]
            r7 = r1
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            q8.h1 r8 = (p338q8.AbstractC5919h1) r8
            r1 = 2
            r1 = r0[r1]
            r9 = r1
            q8.j1 r9 = (p338q8.AbstractC5952j1) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f73100g0 = r10
            q8.j1 r10 = r3.f73020X
            if (r10 == 0) goto L30
            r10.l = r3
        L30:
            android.widget.LinearLayout r10 = r3.f73021Y
            r10.setTag(r2)
            q8.h1 r10 = r3.f73022Z
            if (r10 == 0) goto L3b
            r10.l = r3
        L3b:
            q8.j1 r10 = r3.f73023a0
            if (r10 == 0) goto L41
            r10.l = r3
        L41:
            r10 = 1
            r10 = r0[r10]
            android.widget.Space r10 = (android.widget.Space) r10
            r3.f73099f0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L9
            goto L3c
        L9:
            q8.h1 r6 = (p338q8.AbstractC5919h1) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f73100g0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f73100g0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            q8.j1 r6 = (p338q8.AbstractC5952j1) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f73100g0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f73100g0 = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        L2b:
            q8.j1 r6 = (p338q8.AbstractC5952j1) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f73100g0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f73100g0 = r4     // Catch: java.lang.Throwable -> L39
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            return r0
        L39:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4
        L3c:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.j1 r0 = r1.f73023a0
            r0.g0(r2)
            q8.h1 r0 = r1.f73022Z
            r0.g0(r2)
            q8.j1 r1 = r1.f73020X
            r1.g0(r2)
            return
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
            r0 = 15
            if (r0 != r5) goto L15
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.p0(r6)
            return r1
        L15:
            r0 = 7
            if (r0 != r5) goto L1e
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = (com.apple.android.music.collection.mediaapi.viewmodel.C3348b) r6
            r4.o0(r6)
            return r1
        L1e:
            r0 = 95
            if (r0 != r5) goto L39
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f73024b0 = r6
            monitor-enter(r4)
            long r5 = r4.f73100g0     // Catch: java.lang.Throwable -> L36
            r2 = 64
            long r5 = r5 | r2
            r4.f73100g0 = r5     // Catch: java.lang.Throwable -> L36
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L36
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L36:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L36
            throw r5
        L39:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r5) goto L43
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.q0(r6)
            return r1
        L43:
            r0 = 263(0x107, float:3.69E-43)
            if (r0 != r5) goto L51
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.r0(r5)
            return r1
        L51:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f73100g0     // Catch: java.lang.Throwable -> L24c
            r4 = 0
            r1.f73100g0 = r4     // Catch: java.lang.Throwable -> L24c
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L24c
            java.lang.Boolean r0 = r1.f73026d0
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = r1.f73027e0
            com.apple.android.music.common.R0 r7 = r1.f73024b0
            java.lang.Boolean r8 = r1.f73025c0
            r9 = 528(0x210, double:2.61E-321)
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 1
            r13 = 0
            if (r11 == 0) goto L2e
            if (r0 != 0) goto L20
            r14 = r12
            goto L21
        L20:
            r14 = r13
        L21:
            if (r11 == 0) goto L2f
            if (r14 == 0) goto L2a
            r15 = 33554432(0x2000000, double:1.6578092E-316)
        L28:
            long r2 = r2 | r15
            goto L2f
        L2a:
            r15 = 16777216(0x1000000, double:8.289046E-317)
            goto L28
        L2e:
            r14 = r13
        L2f:
            r15 = 544(0x220, double:2.69E-321)
            long r17 = r2 & r15
            int r11 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r17 = 4194304(0x400000, double:2.0722615E-317)
            if (r11 == 0) goto L67
            if (r6 == 0) goto L3f
            r19 = r12
            goto L41
        L3f:
            r19 = r13
        L41:
            if (r6 != 0) goto L46
            r20 = r12
            goto L48
        L46:
            r20 = r13
        L48:
            if (r11 == 0) goto L56
            if (r19 == 0) goto L52
            r21 = 172032(0x2a000, double:8.4995E-319)
        L4f:
            long r2 = r2 | r21
            goto L56
        L52:
            r21 = 86016(0x15000, double:4.24976E-319)
            goto L4f
        L56:
            long r21 = r2 & r15
            int r11 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r11 == 0) goto L6b
            if (r20 == 0) goto L64
            r21 = 8388608(0x800000, double:4.144523E-317)
            long r2 = r2 | r21
            goto L6b
        L64:
            long r2 = r2 | r17
            goto L6b
        L67:
            r19 = r13
            r20 = r19
        L6b:
            r21 = 640(0x280, double:3.16E-321)
            long r23 = r2 & r21
            int r11 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            r23 = 67108864(0x4000000, double:3.3156184E-316)
            if (r11 == 0) goto L8a
            if (r8 != 0) goto L7b
            r25 = r12
            goto L7d
        L7b:
            r25 = r13
        L7d:
            if (r11 == 0) goto L8c
            if (r25 == 0) goto L87
            r26 = 134217728(0x8000000, double:6.63123685E-316)
            long r2 = r2 | r26
            goto L8c
        L87:
            long r2 = r2 | r23
            goto L8c
        L8a:
            r25 = r13
        L8c:
            long r17 = r2 & r17
            int r11 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r11 == 0) goto L97
            if (r6 == 0) goto L97
            boolean r11 = r6.f39614d
            goto L98
        L97:
            r11 = r13
        L98:
            r17 = 32768(0x8000, double:1.61895E-319)
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto La8
            if (r6 == 0) goto La8
            r17 = r4
            boolean r4 = r6.f39613c
            goto Lab
        La8:
            r17 = r4
            r4 = r13
        Lab:
            r26 = 131072(0x20000, double:6.4758E-319)
            long r26 = r2 & r26
            int r5 = (r26 > r17 ? 1 : (r26 == r17 ? 0 : -1))
            r26 = 0
            if (r5 == 0) goto Lca
            if (r6 == 0) goto Lbd
            int r5 = r6.f39612b
        Lba:
            r27 = r9
            goto Lbf
        Lbd:
            r5 = r13
            goto Lba
        Lbf:
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            java.lang.String r5 = r9.getString(r5)
            goto Lce
        Lca:
            r27 = r9
            r5 = r26
        Lce:
            r9 = 8192(0x2000, double:4.0474E-320)
            long r9 = r9 & r2
            int r9 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r9 == 0) goto Lda
            if (r6 == 0) goto Lda
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = r6.f39611a
            goto Ldc
        Lda:
            r6 = r26
        Ldc:
            long r9 = r2 & r23
            int r9 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r9 == 0) goto L10e
            boolean r10 = androidx.databinding.ViewDataBinding.f0(r8)
            if (r9 == 0) goto Lf4
            if (r10 == 0) goto Lf0
            r23 = 2097152(0x200000, double:1.036131E-317)
        Led:
            long r2 = r2 | r23
            goto Lf4
        Lf0:
            r23 = 1048576(0x100000, double:5.180654E-318)
            goto Led
        Lf4:
            if (r10 == 0) goto L104
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            r10 = 2131231675(0x7f0803bb, float:1.8079438E38)
        Lff:
            android.graphics.drawable.Drawable r9 = Bj.a.f(r9, r10)
            goto L110
        L104:
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            r10 = 2131231673(0x7f0803b9, float:1.8079434E38)
            goto Lff
        L10e:
            r9 = r26
        L110:
            long r23 = r2 & r27
            int r10 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            r23 = 8
            if (r10 == 0) goto L133
            if (r14 == 0) goto L11c
            r0 = r12
            goto L120
        L11c:
            boolean r0 = r0.booleanValue()
        L120:
            if (r10 == 0) goto L12e
            if (r0 == 0) goto L12a
            r29 = 524288(0x80000, double:2.590327E-318)
        L127:
            long r2 = r2 | r29
            goto L12e
        L12a:
            r29 = 262144(0x40000, double:1.295163E-318)
            goto L127
        L12e:
            if (r0 == 0) goto L133
            r0 = r23
            goto L134
        L133:
            r0 = r13
        L134:
            long r29 = r2 & r15
            int r10 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r10 == 0) goto L15d
            if (r19 == 0) goto L13d
            goto L13f
        L13d:
            r6 = r26
        L13f:
            if (r19 == 0) goto L142
            goto L143
        L142:
            r4 = r13
        L143:
            if (r19 == 0) goto L146
            goto L148
        L146:
            r5 = r26
        L148:
            if (r20 == 0) goto L14b
            goto L14c
        L14b:
            r12 = r11
        L14c:
            if (r10 == 0) goto L157
            if (r12 == 0) goto L154
            r10 = 2048(0x800, double:1.012E-320)
        L152:
            long r2 = r2 | r10
            goto L157
        L154:
            r10 = 1024(0x400, double:5.06E-321)
            goto L152
        L157:
            if (r12 == 0) goto L15a
            goto L161
        L15a:
            r13 = r23
            goto L161
        L15d:
            r4 = r13
            r5 = r26
            r6 = r5
        L161:
            long r10 = r2 & r21
            int r10 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r10 == 0) goto L178
            if (r25 == 0) goto L176
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            r11 = 2131231672(0x7f0803b8, float:1.8079432E38)
            android.graphics.drawable.Drawable r9 = Bj.a.f(r9, r11)
        L176:
            r26 = r9
        L178:
            r9 = r26
            long r11 = r2 & r15
            int r11 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r11 == 0) goto L19a
            q8.j1 r11 = r1.f73020X
            android.view.View r11 = r11.f30564d
            r11.setVisibility(r13)
            q8.j1 r11 = r1.f73020X
            r11.r0(r6)
            q8.j1 r6 = r1.f73020X
            r6.o0(r5)
            q8.j1 r5 = r1.f73020X
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5.p0(r4)
        L19a:
            r4 = 512(0x200, double:2.53E-321)
            long r4 = r4 & r2
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L1f9
            q8.j1 r4 = r1.f73020X
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.u0(r5)
            q8.h1 r4 = r1.f73022Z
            android.view.View r6 = r1.f30564d
            android.content.Context r6 = r6.getContext()
            r11 = 2131231668(0x7f0803b4, float:1.8079424E38)
            android.graphics.drawable.Drawable r6 = Bj.a.f(r6, r11)
            r4.p0(r6)
            q8.h1 r4 = r1.f73022Z
            r4.t0(r5)
            q8.h1 r4 = r1.f73022Z
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r5 = r5.getString(r6)
            r4.q0(r5)
            q8.h1 r4 = r1.f73022Z
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getString(r6)
            r4.o0(r5)
            q8.j1 r4 = r1.f73023a0
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.u0(r5)
            q8.j1 r4 = r1.f73023a0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2132019162(0x7f1407da, float:1.9676651E38)
            java.lang.String r5 = r5.getString(r6)
            r4.o0(r5)
        L1f9:
            r4 = 576(0x240, double:2.846E-321)
            long r4 = r4 & r2
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L20f
            q8.j1 r4 = r1.f73020X
            r4.s0(r7)
            q8.h1 r4 = r1.f73022Z
            r4.r0(r7)
            q8.j1 r4 = r1.f73023a0
            r4.s0(r7)
        L20f:
            if (r10 == 0) goto L225
            q8.j1 r4 = r1.f73020X
            r4.t0(r8)
            q8.h1 r4 = r1.f73022Z
            r4.s0(r8)
            q8.j1 r4 = r1.f73023a0
            r4.q0(r9)
            q8.j1 r4 = r1.f73023a0
            r4.t0(r8)
        L225:
            r4 = 768(0x300, double:3.794E-321)
            long r4 = r4 & r2
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L231
            q8.h1 r4 = r1.f73022Z
            r4.getClass()
        L231:
            long r2 = r2 & r27
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L23c
            android.widget.Space r2 = r1.f73099f0
            r2.setVisibility(r0)
        L23c:
            q8.j1 r0 = r1.f73023a0
            r0.m()
            q8.h1 r0 = r1.f73022Z
            r0.m()
            q8.j1 r0 = r1.f73020X
            r0.m()
            return
        L24c:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L24c
            throw r0
    }

    @Override // p338q8.AbstractC6020n1
    public final void o0(com.apple.android.music.collection.mediaapi.viewmodel.C3348b r5) {
            r4 = this;
            r4.f73027e0 = r5
            monitor-enter(r4)
            long r0 = r4.f73100g0     // Catch: java.lang.Throwable -> L13
            r2 = 32
            long r0 = r0 | r2
            r4.f73100g0 = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            r5 = 7
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L13:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            throw r5
    }

    @Override // p338q8.AbstractC6020n1
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73026d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73100g0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73100g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 15
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6020n1
    public final void q0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73025c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73100g0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f73100g0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6020n1
    public final void r0(boolean r5) {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73100g0     // Catch: java.lang.Throwable -> L12
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f73100g0 = r0     // Catch: java.lang.Throwable -> L12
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73100g0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.j1 r0 = r4.f73023a0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.h1 r0 = r4.f73022Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.j1 r4 = r4.f73020X
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 512(0x200, double:2.53E-321)
            r2.f73100g0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.j1 r0 = r2.f73023a0
            r0.x()
            q8.h1 r0 = r2.f73022Z
            r0.x()
            q8.j1 r0 = r2.f73020X
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
