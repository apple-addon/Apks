package p338q8;

/* JADX INFO: renamed from: q8.kd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5981kd extends p338q8.AbstractC5948id implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72809o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72810p0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p338q8.AbstractC6235zd f72811j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p338q8.AbstractC6167vd f72812k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.c f72813l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f72814m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f72815n0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 7
            r0.<init>(r1)
            p338q8.C5981kd.f72809o0 = r0
            java.lang.String r1 = "small_list_d_item_end"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 5
            int[] r2 = new int[]{r2}
            r3 = 2131560256(0x7f0d0740, float:1.874588E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "small_list_d_start_collection"
            java.lang.String r2 = "small_list_d_mid_collection"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 3
            r3 = 4
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560261(0x7f0d0745, float:1.874589E38)
            r4 = 2131560259(0x7f0d0743, float:1.8745885E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5981kd.f72810p0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public C5981kd(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5981kd.f72809o0
            android.util.SparseIntArray r1 = p338q8.C5981kd.f72810p0
            r2 = 7
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 2
            r2 = r0[r1]
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r2 = 6
            r2 = r0[r2]
            r7 = r2
            android.view.View r7 = (android.view.View) r7
            r2 = 5
            r2 = r0[r2]
            r8 = r2
            q8.nd r8 = (p338q8.AbstractC6032nd) r8
            r2 = 0
            r2 = r0[r2]
            r9 = r2
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f72815n0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            android.widget.LinearLayout r10 = r3.f72640X
            r11 = 0
            r10.setTag(r11)
            q8.nd r10 = r3.f72642Z
            if (r10 == 0) goto L3c
            r10.l = r3
        L3c:
            r10 = 1
            r12 = r0[r10]
            android.widget.RelativeLayout r12 = (android.widget.RelativeLayout) r12
            r12.setTag(r11)
            r12 = 3
            r12 = r0[r12]
            q8.zd r12 = (p338q8.AbstractC6235zd) r12
            r3.f72811j0 = r12
            if (r12 == 0) goto L4f
            r12.l = r3
        L4f:
            r12 = 4
            r12 = r0[r12]
            q8.vd r12 = (p338q8.AbstractC6167vd) r12
            r3.f72812k0 = r12
            if (r12 == 0) goto L5a
            r12.l = r3
        L5a:
            android.widget.FrameLayout r12 = r3.f72643a0
            r12.setTag(r11)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.c r11 = new U8.c
            r11.<init>(r3, r1)
            r3.f72813l0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f72814m0 = r11
            r3.x()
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
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72815n0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72815n0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.nd r6 = (p338q8.AbstractC6032nd) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72815n0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72815n0 = r4     // Catch: java.lang.Throwable -> L25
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f72645c0
            int r0 = r1.f72646d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72644b0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f72645c0
            int r1 = r2.f72646d0
            com.apple.android.music.model.CollectionItemView r2 = r2.f72644b0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72648f0 = r5
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> L1d
            r2 = 4
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 196(0xc4, float:2.75E-43)
            if (r1 != r5) goto L3f
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f72651i0 = r5
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> L3c
            r2 = 8
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 13
            if (r1 != r5) goto L5e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72649g0 = r5
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> L5b
            r2 = 16
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L5b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            throw r5
        L5e:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L7d
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72646d0 = r5
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> L7a
            r2 = 32
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L7a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7a
            throw r5
        L7d:
            r1 = 95
            if (r1 != r5) goto L98
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f72645c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> L95
            r2 = 64
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> L95
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L95:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            throw r5
        L98:
            r1 = 45
            if (r1 != r5) goto Lb3
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            r4.f72650h0 = r6
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> Lb0
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lb0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb0
            throw r5
        Lb3:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r5) goto Ld2
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72647e0 = r5
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> Lcf
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> Lcf
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcf
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lcf:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcf
            throw r5
        Ld2:
            r1 = 92
            if (r1 != r5) goto Lf0
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.n0(r0, r6)
            r4.f72644b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72815n0     // Catch: java.lang.Throwable -> Led
            r2 = 2
            long r5 = r5 | r2
            r4.f72815n0 = r5     // Catch: java.lang.Throwable -> Led
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Led
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Led:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Led
            throw r5
        Lf0:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f72815n0     // Catch: java.lang.Throwable -> Le5
            r4 = 0
            r1.f72815n0 = r4     // Catch: java.lang.Throwable -> Le5
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Le5
            boolean r0 = r1.f72648f0
            float r6 = r1.f72651i0
            boolean r7 = r1.f72649g0
            int r8 = r1.f72646d0
            com.apple.android.music.common.R0 r9 = r1.f72645c0
            q8.w0 r10 = r1.f72650h0
            boolean r11 = r1.f72647e0
            com.apple.android.music.model.CollectionItemView r12 = r1.f72644b0
            r13 = 516(0x204, double:2.55E-321)
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 520(0x208, double:2.57E-321)
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 528(0x210, double:2.61E-321)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 544(0x220, double:2.69E-321)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 576(0x240, double:2.846E-321)
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 640(0x280, double:3.16E-321)
            long r18 = r2 & r18
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 768(0x300, double:3.794E-321)
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r20 = 514(0x202, double:2.54E-321)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r15 == 0) goto L53
            q8.nd r15 = r1.f72642Z
            r15.o0(r7)
            q8.zd r15 = r1.f72811j0
            r15.o0(r7)
        L53:
            if (r18 == 0) goto L5f
            q8.nd r7 = r1.f72642Z
            r7.p0(r10)
            q8.zd r7 = r1.f72811j0
            r7.p0(r10)
        L5f:
            if (r20 == 0) goto L70
            q8.nd r7 = r1.f72642Z
            r7.q0(r12)
            q8.zd r7 = r1.f72811j0
            r7.q0(r12)
            q8.vd r7 = r1.f72812k0
            r7.o0(r12)
        L70:
            if (r17 == 0) goto L7c
            q8.nd r7 = r1.f72642Z
            r7.r0(r9)
            q8.zd r7 = r1.f72811j0
            r7.r0(r9)
        L7c:
            if (r13 == 0) goto L88
            q8.nd r7 = r1.f72642Z
            r7.t0(r0)
            q8.zd r7 = r1.f72811j0
            r7.s0(r0)
        L88:
            if (r19 == 0) goto L94
            q8.nd r0 = r1.f72642Z
            r0.u0(r11)
            q8.zd r0 = r1.f72811j0
            r0.t0(r11)
        L94:
            if (r16 == 0) goto La0
            q8.nd r0 = r1.f72642Z
            r0.setPosition(r8)
            q8.zd r0 = r1.f72811j0
            r0.setPosition(r8)
        La0:
            if (r14 == 0) goto Lb1
            q8.zd r0 = r1.f72811j0
            r0.getClass()
            android.widget.FrameLayout r0 = r1.f72643a0
            p338q8.G0.z(r0, r6)
            android.widget.FrameLayout r0 = r1.f72643a0
            p338q8.G0.y(r0, r6)
        Lb1:
            r6 = 512(0x200, double:2.53E-321)
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Ld5
            android.widget.FrameLayout r0 = r1.f72643a0
            U8.b r2 = r1.f72814m0
            r0.setOnClickListener(r2)
            android.widget.FrameLayout r0 = r1.f72643a0
            U8.c r2 = r1.f72813l0
            r0.setOnLongClickListener(r2)
            q8.w0 r0 = r1.f72650h0
            q8.W2 r2 = r0.p()
            android.widget.FrameLayout r3 = r1.f72643a0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2.u(r3, r4, r5, r6, r7)
        Ld5:
            q8.zd r0 = r1.f72811j0
            r0.m()
            q8.vd r0 = r1.f72812k0
            r0.m()
            q8.nd r0 = r1.f72642Z
            r0.m()
            return
        Le5:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Le5
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72815n0     // Catch: java.lang.Throwable -> Lc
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
            q8.zd r0 = r4.f72811j0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.vd r0 = r4.f72812k0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.nd r4 = r4.f72642Z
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
            r2.f72815n0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.zd r0 = r2.f72811j0
            r0.x()
            q8.vd r0 = r2.f72812k0
            r0.x()
            q8.nd r0 = r2.f72642Z
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
