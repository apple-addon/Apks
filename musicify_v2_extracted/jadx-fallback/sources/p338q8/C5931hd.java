package p338q8;

/* JADX INFO: renamed from: q8.hd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5931hd extends p338q8.AbstractC5897fd implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72555A0 = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final p338q8.AbstractC6201xd f72556v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final p338q8.AbstractC6116sd f72557w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final U8.b f72558x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.c f72559y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f72560z0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 8
            r0.<init>(r1)
            p338q8.C5931hd.f72555A0 = r0
            java.lang.String r1 = "small_list_d_item_end"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 7
            int[] r2 = new int[]{r2}
            r3 = 2131560256(0x7f0d0740, float:1.874588E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "small_list_d_start"
            java.lang.String r2 = "small_list_d_mid"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 5
            r3 = 6
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560260(0x7f0d0744, float:1.8745887E38)
            r4 = 2131560258(0x7f0d0742, float:1.8745883E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 4
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5931hd(androidx.databinding.f r18, android.view.View r19) {
            r17 = this;
            r2 = r19
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5931hd.f72555A0
            r1 = 8
            r15 = 0
            r3 = r18
            java.lang.Object[] r16 = androidx.databinding.ViewDataBinding.C(r3, r2, r1, r0, r15)
            r0 = 4
            r0 = r16[r0]
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1 = 2
            r4 = r16[r1]
            r5 = r4
            android.view.View r5 = (android.view.View) r5
            r4 = 7
            r4 = r16[r4]
            r6 = r4
            q8.nd r6 = (p338q8.AbstractC6032nd) r6
            r4 = 3
            r4 = r16[r4]
            r10 = r4
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r4 = 0
            r4 = r16[r4]
            r13 = r4
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            r11 = 0
            r14 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 0
            r1 = r3
            r3 = r0
            r0 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r3 = -1
            r0.f72560z0 = r3
            java.lang.Class<q8.w0> r1 = p338q8.InterfaceC6171w0.class
            r0.k(r1)
            android.widget.LinearLayout r1 = r0.f72350X
            r1.setTag(r15)
            android.view.View r1 = r0.f72352Z
            r1.setTag(r15)
            q8.nd r1 = r0.f72353a0
            if (r1 == 0) goto L51
            r1.l = r0
        L51:
            android.widget.ImageView r1 = r0.f72357e0
            r1.setTag(r15)
            r1 = 1
            r3 = r16[r1]
            android.widget.RelativeLayout r3 = (android.widget.RelativeLayout) r3
            r3.setTag(r15)
            r3 = 5
            r3 = r16[r3]
            q8.xd r3 = (p338q8.AbstractC6201xd) r3
            r0.f72556v0 = r3
            if (r3 == 0) goto L69
            r3.l = r0
        L69:
            r3 = 6
            r3 = r16[r3]
            q8.sd r3 = (p338q8.AbstractC6116sd) r3
            r0.f72557w0 = r3
            if (r3 == 0) goto L74
            r3.l = r0
        L74:
            android.widget.FrameLayout r3 = r0.f72360h0
            r3.setTag(r15)
            r3 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r3, r0)
            U8.b r2 = new U8.b
            r2.<init>(r0, r1)
            r0.f72558x0 = r2
            U8.c r1 = new U8.c
            r2 = 2
            r1.<init>(r0, r2)
            r0.f72559y0 = r1
            r0.x()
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
            q8.nd r6 = (p338q8.AbstractC6032nd) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72560z0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72560z0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72560z0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72560z0 = r4     // Catch: java.lang.Throwable -> L25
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
            com.apple.android.music.common.R0 r3 = r1.f72363k0
            int r0 = r1.f72364l0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72362j0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f72363k0
            int r1 = r2.f72364l0
            com.apple.android.music.model.CollectionItemView r2 = r2.f72362j0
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
            r0 = 45
            r1 = 1
            if (r0 != r5) goto Lb
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            r4.q0(r6)
            return r1
        Lb:
            r0 = 92
            if (r0 != r5) goto L15
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.r0(r6)
            return r1
        L15:
            r0 = 206(0xce, float:2.89E-43)
            if (r0 != r5) goto L23
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.u0(r5)
            return r1
        L23:
            r0 = 37
            if (r0 != r5) goto L31
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.p0(r5)
            return r1
        L31:
            r0 = 219(0xdb, float:3.07E-43)
            if (r0 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.v0(r5)
            return r1
        L3f:
            r0 = 254(0xfe, float:3.56E-43)
            if (r0 != r5) goto L4d
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.x0(r5)
            return r1
        L4d:
            r0 = 13
            if (r0 != r5) goto L5b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.o0(r5)
            return r1
        L5b:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r5) goto L69
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.setPosition(r5)
            return r1
        L69:
            r0 = 233(0xe9, float:3.27E-43)
            if (r0 != r5) goto L77
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.w0(r5)
            return r1
        L77:
            r0 = 196(0xc4, float:2.75E-43)
            if (r0 != r5) goto L85
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.t0(r5)
            return r1
        L85:
            r0 = 95
            if (r0 != r5) goto L8f
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.s0(r6)
            return r1
        L8f:
            r0 = 175(0xaf, float:2.45E-43)
            if (r0 != r5) goto Lae
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72372t0 = r5
            monitor-enter(r4)
            long r5 = r4.f72560z0     // Catch: java.lang.Throwable -> Lab
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f72560z0 = r5     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lab
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Lab:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lab
            throw r5
        Lae:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f72560z0     // Catch: java.lang.Throwable -> L1ff
            r4 = 0
            r1.f72560z0 = r4     // Catch: java.lang.Throwable -> L1ff
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1ff
            q8.w0 r0 = r1.f72368p0
            com.apple.android.music.model.CollectionItemView r6 = r1.f72362j0
            boolean r7 = r1.f72373u0
            int r8 = r1.f72370r0
            boolean r9 = r1.f72366n0
            boolean r10 = r1.f72371s0
            boolean r11 = r1.f72367o0
            int r12 = r1.f72364l0
            boolean r13 = r1.f72365m0
            float r14 = r1.f72369q0
            com.apple.android.music.common.R0 r15 = r1.f72363k0
            r16 = r4
            int r4 = r1.f72372t0
            r18 = 8193(0x2001, double:4.048E-320)
            long r20 = r2 & r18
            int r5 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            r20 = 524288(0x80000, double:2.590327E-318)
            r22 = 0
            if (r5 == 0) goto L4f
            if (r6 == 0) goto L38
            int r23 = r6.getContentType()
            goto L3a
        L38:
            r23 = r22
        L3a:
            java.lang.Integer r23 = java.lang.Integer.valueOf(r23)
            boolean r23 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r23)
            if (r5 == 0) goto L51
            if (r23 == 0) goto L49
            long r2 = r2 | r20
            goto L51
        L49:
            r24 = 262144(0x40000, double:1.295163E-318)
            long r2 = r2 | r24
            goto L51
        L4f:
            r23 = r22
        L51:
            r24 = 8208(0x2010, double:4.0553E-320)
            long r26 = r2 & r24
            int r5 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            r26 = 1
            if (r5 == 0) goto L6f
            if (r8 != 0) goto L60
            r27 = r26
            goto L62
        L60:
            r27 = r22
        L62:
            if (r5 == 0) goto L71
            if (r27 == 0) goto L6c
            r28 = 32768(0x8000, double:1.61895E-319)
        L69:
            long r2 = r2 | r28
            goto L71
        L6c:
            r28 = 16384(0x4000, double:8.095E-320)
            goto L69
        L6f:
            r27 = r22
        L71:
            r28 = 12544(0x3100, double:6.1976E-320)
            long r30 = r2 & r28
            int r5 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            r30 = 8
            if (r5 == 0) goto L92
            if (r12 != r4) goto L7e
            goto L80
        L7e:
            r26 = r22
        L80:
            if (r5 == 0) goto L8d
            if (r26 == 0) goto L89
            r4 = 131072(0x20000, double:6.4758E-319)
        L87:
            long r2 = r2 | r4
            goto L8d
        L89:
            r4 = 65536(0x10000, double:3.2379E-319)
            goto L87
        L8d:
            if (r26 == 0) goto L92
            r4 = r30
            goto L94
        L92:
            r4 = r22
        L94:
            long r31 = r2 & r24
            int r5 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            if (r5 == 0) goto La6
            if (r27 == 0) goto La8
            android.widget.FrameLayout r5 = r1.f72360h0
            r8 = 17170445(0x106000d, float:2.461195E-38)
            int r8 = androidx.databinding.ViewDataBinding.p(r5, r8)
            goto La8
        La6:
            r8 = r22
        La8:
            long r20 = r2 & r20
            int r5 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r5 == 0) goto Lc5
            boolean r20 = com.apple.android.music.collection.mediaapi.controller.b.p(r6)
            if (r5 == 0) goto Lc0
            if (r20 == 0) goto Lbc
            r26 = 2097152(0x200000, double:1.036131E-317)
        Lb9:
            long r2 = r2 | r26
            goto Lc0
        Lbc:
            r26 = 1048576(0x100000, double:5.180654E-318)
            goto Lb9
        Lc0:
            if (r20 == 0) goto Lc3
            goto Lc5
        Lc3:
            r5 = 4
            goto Lc7
        Lc5:
            r5 = r22
        Lc7:
            long r18 = r2 & r18
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 == 0) goto Ld4
            if (r23 == 0) goto Ld2
            r22 = r5
            goto Ld4
        Ld2:
            r22 = r30
        Ld4:
            r5 = r22
            long r19 = r2 & r28
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r19 == 0) goto Le4
            r19 = r2
            android.view.View r2 = r1.f72352Z
            r2.setVisibility(r4)
            goto Le6
        Le4:
            r19 = r2
        Le6:
            r2 = 8320(0x2080, double:4.1106E-320)
            long r2 = r19 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto Lf8
            q8.nd r2 = r1.f72353a0
            r2.o0(r11)
            q8.xd r2 = r1.f72556v0
            r2.o0(r11)
        Lf8:
            r2 = 8256(0x2040, double:4.079E-320)
            long r2 = r19 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L105
            q8.nd r2 = r1.f72353a0
            r2.v0(r10)
        L105:
            r2 = 8196(0x2004, double:4.0494E-320)
            long r2 = r19 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L117
            q8.nd r2 = r1.f72353a0
            r2.p0(r0)
            q8.xd r2 = r1.f72556v0
            r2.p0(r0)
        L117:
            if (r18 == 0) goto L12d
            q8.nd r0 = r1.f72353a0
            r0.q0(r6)
            android.widget.ImageView r0 = r1.f72357e0
            r0.setVisibility(r5)
            q8.xd r0 = r1.f72556v0
            r0.q0(r6)
            q8.sd r0 = r1.f72557w0
            r0.o0(r6)
        L12d:
            r2 = 10240(0x2800, double:5.059E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L13f
            q8.nd r0 = r1.f72353a0
            r0.r0(r15)
            q8.xd r0 = r1.f72556v0
            r0.r0(r15)
        L13f:
            r2 = 8224(0x2020, double:4.063E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L151
            q8.nd r0 = r1.f72353a0
            r0.t0(r9)
            q8.xd r0 = r1.f72556v0
            r0.t0(r9)
        L151:
            r2 = 8704(0x2200, double:4.3003E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L163
            q8.nd r0 = r1.f72353a0
            r0.u0(r13)
            q8.xd r0 = r1.f72556v0
            r0.u0(r13)
        L163:
            r2 = 8200(0x2008, double:4.0513E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L175
            q8.nd r0 = r1.f72353a0
            r0.s0(r7)
            q8.xd r0 = r1.f72556v0
            r0.s0(r7)
        L175:
            r2 = 8448(0x2100, double:4.174E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L187
            q8.nd r0 = r1.f72353a0
            r0.setPosition(r12)
            q8.xd r0 = r1.f72556v0
            r0.setPosition(r12)
        L187:
            r2 = 9216(0x2400, double:4.5533E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L19e
            q8.xd r0 = r1.f72556v0
            r0.getClass()
            android.widget.FrameLayout r0 = r1.f72360h0
            p338q8.G0.z(r0, r14)
            android.widget.FrameLayout r0 = r1.f72360h0
            p338q8.G0.y(r0, r14)
        L19e:
            r2 = 8192(0x2000, double:4.0474E-320)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L1df
            android.widget.FrameLayout r0 = r1.f72360h0
            android.view.View r2 = r1.f30564d
            android.content.Context r2 = r2.getContext()
            android.widget.FrameLayout r3 = r1.f72360h0
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165588(0x7f070194, float:1.7945397E38)
            float r3 = r3.getDimension(r4)
            float r2 = p338q8.G0.c(r3, r2)
            I2.f.e(r0, r2)
            android.widget.FrameLayout r0 = r1.f72360h0
            U8.b r2 = r1.f72558x0
            r0.setOnClickListener(r2)
            android.widget.FrameLayout r0 = r1.f72360h0
            U8.c r2 = r1.f72559y0
            r0.setOnLongClickListener(r2)
            q8.w0 r0 = r1.f72368p0
            q8.W2 r2 = r0.p()
            android.widget.FrameLayout r3 = r1.f72360h0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2.u(r3, r4, r5, r6, r7)
        L1df:
            long r2 = r19 & r24
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L1ef
            android.widget.FrameLayout r0 = r1.f72360h0
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r2.<init>(r8)
            r0.setBackground(r2)
        L1ef:
            q8.xd r0 = r1.f72556v0
            r0.m()
            q8.sd r0 = r1.f72557w0
            r0.m()
            q8.nd r0 = r1.f72353a0
            r0.m()
            return
        L1ff:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1ff
            throw r0
    }

    @Override // p338q8.AbstractC5897fd
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72367o0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 13
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5897fd
    public final void p0(int r5) {
            r4 = this;
            r4.f72370r0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 37
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5897fd
    public final void q0(p338q8.InterfaceC6171w0 r5) {
            r4 = this;
            r4.f72368p0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 45
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5897fd
    public final void r0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72362j0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC5897fd
    public final void s0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f72363k0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 2048(0x800, double:1.012E-320)
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5897fd
    public final void setPosition(int r5) {
            r4 = this;
            r4.f72364l0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5897fd
    public final void t0(float r5) {
            r4 = this;
            r4.f72369q0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 196(0xc4, float:2.75E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5897fd
    public final void u0(boolean r5) {
            r4 = this;
            r4.f72373u0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 206(0xce, float:2.89E-43)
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
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> Lc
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
            q8.xd r0 = r4.f72556v0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.sd r0 = r4.f72557w0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.nd r4 = r4.f72353a0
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

    @Override // p338q8.AbstractC5897fd
    public final void v0(boolean r5) {
            r4 = this;
            r4.f72366n0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 219(0xdb, float:3.07E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5897fd
    public final void w0(boolean r5) {
            r4 = this;
            r4.f72365m0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 233(0xe9, float:3.27E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 8192(0x2000, double:4.0474E-320)
            r2.f72560z0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.xd r0 = r2.f72556v0
            r0.x()
            q8.sd r0 = r2.f72557w0
            r0.x()
            q8.nd r0 = r2.f72353a0
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }

    @Override // p338q8.AbstractC5897fd
    public final void x0(boolean r5) {
            r4 = this;
            r4.f72371s0 = r5
            monitor-enter(r4)
            long r0 = r4.f72560z0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f72560z0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 254(0xfe, float:3.56E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }
}
