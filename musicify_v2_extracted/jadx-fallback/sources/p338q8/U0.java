package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 extends p338q8.T0 {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71215r0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f71216q0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.U0.f71215r0 = r0
            r1 = 2131362189(0x7f0a018d, float:1.8344152E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364606(0x7f0a0afe, float:1.8349054E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362143(0x7f0a015f, float:1.8344058E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364419(0x7f0a0a43, float:1.8348675E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362644(0x7f0a0354, float:1.8345074E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131362187(0x7f0a018b, float:1.8344147E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    @Override // p338q8.T0
    public final void A0(boolean r5) {
            r4 = this;
            r4.f71154h0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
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
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 187(0xbb, float:2.62E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.p0(r3)
            return r1
        Lf:
            r0 = 426(0x1aa, float:5.97E-43)
            if (r0 != r3) goto L1d
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.x0(r3)
            return r1
        L1d:
            r0 = 246(0xf6, float:3.45E-43)
            if (r0 != r3) goto L2b
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.t0(r3)
            return r1
        L2b:
            r0 = 189(0xbd, float:2.65E-43)
            if (r0 != r3) goto L35
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.r0(r4)
            return r1
        L35:
            r0 = 182(0xb6, float:2.55E-43)
            if (r0 != r3) goto L43
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.o0(r3)
            return r1
        L43:
            r0 = 333(0x14d, float:4.67E-43)
            if (r0 != r3) goto L51
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.u0(r3)
            return r1
        L51:
            r0 = 443(0x1bb, float:6.21E-43)
            if (r0 != r3) goto L5f
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.y0(r3)
            return r1
        L5f:
            r0 = 193(0xc1, float:2.7E-43)
            if (r0 != r3) goto L6d
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.s0(r3)
            return r1
        L6d:
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r3) goto L77
            java.lang.String r4 = (java.lang.String) r4
            r2.w0(r4)
            return r1
        L77:
            r0 = 334(0x14e, float:4.68E-43)
            if (r0 != r3) goto L85
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.v0(r3)
            return r1
        L85:
            r0 = 458(0x1ca, float:6.42E-43)
            if (r0 != r3) goto L93
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.A0(r3)
            return r1
        L93:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L9d
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L9d:
            r0 = 188(0xbc, float:2.63E-43)
            if (r0 != r3) goto La7
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.q0(r4)
            return r1
        La7:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r45 = this;
            r1 = r45
            monitor-enter(r45)
            long r2 = r1.f71216q0     // Catch: java.lang.Throwable -> L229
            r4 = 0
            r1.f71216q0 = r4     // Catch: java.lang.Throwable -> L229
            monitor-exit(r45)     // Catch: java.lang.Throwable -> L229
            float r0 = r1.f71156j0
            int r6 = r1.f71160n0
            boolean r7 = r1.f71153g0
            java.lang.Integer r8 = r1.f71158l0
            float r9 = r1.f71150d0
            float r10 = r1.f71152f0
            int r11 = r1.f71159m0
            float r12 = r1.f71155i0
            java.lang.String r13 = r1.f71162p0
            float r14 = r1.f71151e0
            boolean r15 = r1.f71154h0
            r16 = r4
            java.lang.String r4 = r1.f71161o0
            android.graphics.drawable.Drawable r5 = r1.f71157k0
            r18 = 8450(0x2102, double:4.175E-320)
            long r20 = r2 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            r21 = 524288(0x80000, double:2.590327E-318)
            r23 = 1
            r24 = 0
            if (r20 == 0) goto L49
            if (r6 == 0) goto L3a
            r25 = r23
            goto L3c
        L3a:
            r25 = r24
        L3c:
            if (r20 == 0) goto L4b
            if (r25 == 0) goto L43
            long r2 = r2 | r21
            goto L4b
        L43:
            r26 = 262144(0x40000, double:1.295163E-318)
            long r2 = r2 | r26
            goto L4b
        L49:
            r25 = r24
        L4b:
            r26 = 9764(0x2624, double:4.824E-320)
            long r28 = r2 & r26
            int r20 = (r28 > r16 ? 1 : (r28 == r16 ? 0 : -1))
            r28 = 0
            r29 = 8196(0x2004, double:4.0494E-320)
            if (r20 == 0) goto Lca
            long r31 = r2 & r29
            int r20 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            if (r20 == 0) goto L69
            if (r7 == 0) goto L65
            r31 = 33587200(0x2008000, double:1.65942817E-316)
        L62:
            long r2 = r2 | r31
            goto L69
        L65:
            r31 = 16793600(0x1004000, double:8.297141E-317)
            goto L62
        L69:
            long r31 = r2 & r29
            int r20 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            if (r20 == 0) goto Lca
            r31 = r2
            r2 = 2131166696(0x7f0705e8, float:1.7947645E38)
            if (r7 == 0) goto L92
            android.widget.FrameLayout r3 = r1.f71146Z
            android.content.res.Resources r3 = r3.getResources()
            float r3 = r3.getDimension(r2)
            android.widget.FrameLayout r2 = r1.f71146Z
            android.content.res.Resources r2 = r2.getResources()
            r34 = r3
            r3 = 2131166710(0x7f0705f6, float:1.7947673E38)
            float r2 = r2.getDimension(r3)
            float r2 = r2 + r34
            goto L9f
        L92:
            r3 = 2131166710(0x7f0705f6, float:1.7947673E38)
            android.widget.FrameLayout r2 = r1.f71146Z
            android.content.res.Resources r2 = r2.getResources()
            float r2 = r2.getDimension(r3)
        L9f:
            r20 = r2
            android.widget.FrameLayout r2 = r1.f71146Z
            android.content.res.Resources r2 = r2.getResources()
            if (r7 == 0) goto Lae
            float r2 = r2.getDimension(r3)
            goto Lc6
        Lae:
            r3 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r2 = r2.getDimension(r3)
            android.widget.FrameLayout r3 = r1.f71146Z
            android.content.res.Resources r3 = r3.getResources()
            r33 = r2
            r2 = 2131166710(0x7f0705f6, float:1.7947673E38)
            float r2 = r3.getDimension(r2)
            float r2 = r2 + r33
        Lc6:
            r3 = r2
            r2 = r20
            goto Lcf
        Lca:
            r31 = r2
            r2 = r28
            r3 = r2
        Lcf:
            r33 = 8200(0x2008, double:4.0513E-320)
            long r35 = r31 & r33
            int r20 = (r35 > r16 ? 1 : (r35 == r16 ? 0 : -1))
            r35 = 0
            if (r20 == 0) goto L115
            if (r8 != 0) goto Lde
            r36 = r23
            goto Le0
        Lde:
            r36 = r24
        Le0:
            if (r8 == 0) goto Le5
            r37 = r23
            goto Le7
        Le5:
            r37 = r24
        Le7:
            if (r20 == 0) goto Lf5
            if (r36 == 0) goto Lf1
            r38 = 2097152(0x200000, double:1.036131E-317)
        Lee:
            long r31 = r31 | r38
            goto Lf5
        Lf1:
            r38 = 1048576(0x100000, double:5.180654E-318)
            goto Lee
        Lf5:
            long r38 = r31 & r33
            int r20 = (r38 > r16 ? 1 : (r38 == r16 ? 0 : -1))
            if (r20 == 0) goto L107
            if (r37 == 0) goto L103
            r38 = 131072(0x20000, double:6.4758E-319)
        L100:
            long r31 = r31 | r38
            goto L107
        L103:
            r38 = 65536(0x10000, double:3.2379E-319)
            goto L100
        L107:
            if (r37 == 0) goto L10c
            android.graphics.PorterDuff$Mode r20 = android.graphics.PorterDuff.Mode.SRC_IN
            goto L10e
        L10c:
            android.graphics.PorterDuff$Mode r20 = android.graphics.PorterDuff.Mode.SRC_ATOP
        L10e:
            r44 = r20
            r20 = r4
            r4 = r44
            goto L11b
        L115:
            r20 = r4
            r36 = r24
            r4 = r35
        L11b:
            r37 = 10304(0x2840, double:5.091E-320)
            long r39 = r31 & r37
            int r39 = (r39 > r16 ? 1 : (r39 == r16 ? 0 : -1))
            r40 = 8388608(0x800000, double:4.144523E-317)
            if (r39 == 0) goto L138
            if (r11 == 0) goto L129
            goto L12b
        L129:
            r23 = r24
        L12b:
            if (r39 == 0) goto L13a
            if (r23 == 0) goto L132
            long r31 = r31 | r40
            goto L13a
        L132:
            r42 = 4194304(0x400000, double:2.0722615E-317)
            long r31 = r31 | r42
            goto L13a
        L138:
            r23 = r24
        L13a:
            r42 = 8320(0x2080, double:4.1106E-320)
            long r42 = r31 & r42
            int r39 = (r42 > r16 ? 1 : (r42 == r16 ? 0 : -1))
            r42 = 12288(0x3000, double:6.071E-320)
            long r42 = r31 & r42
            int r42 = (r42 > r16 ? 1 : (r42 == r16 ? 0 : -1))
            long r21 = r31 & r21
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto L159
            r21 = r8
            android.view.View r8 = r1.f30564d
            android.content.Context r8 = r8.getContext()
            java.lang.String r6 = r8.getString(r6)
            goto L15d
        L159:
            r21 = r8
            r6 = r35
        L15d:
            long r33 = r31 & r33
            int r8 = (r33 > r16 ? 1 : (r33 == r16 ? 0 : -1))
            if (r8 == 0) goto L16a
            if (r36 == 0) goto L166
            goto L16a
        L166:
            int r24 = r21.intValue()
        L16a:
            long r21 = r31 & r40
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto L17d
            r21 = r6
            android.view.View r6 = r1.f30564d
            android.content.Context r6 = r6.getContext()
            java.lang.String r6 = r6.getString(r11)
            goto L181
        L17d:
            r21 = r6
            r6 = r35
        L181:
            long r18 = r31 & r18
            int r11 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r11 == 0) goto L18c
            if (r25 == 0) goto L18e
            r13 = r21
            goto L18e
        L18c:
            r13 = r35
        L18e:
            long r18 = r31 & r37
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 == 0) goto L19b
            if (r23 == 0) goto L198
            r20 = r6
        L198:
            r6 = r20
            goto L19d
        L19b:
            r6 = r35
        L19d:
            long r19 = r31 & r26
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r19 == 0) goto L1ab
            r19 = r8
            com.google.android.material.card.MaterialCardView r8 = r1.f71144X
            p338q8.Q0.b(r8, r14, r10, r7, r15)
            goto L1ad
        L1ab:
            r19 = r8
        L1ad:
            r7 = 8208(0x2010, double:4.0553E-320)
            long r7 = r31 & r7
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 == 0) goto L1bf
            android.widget.FrameLayout r7 = r1.f71146Z
            I2.f.e(r7, r9)
            android.widget.FrameLayout r7 = r1.f71146Z
            I2.f.d(r7, r9)
        L1bf:
            long r7 = r31 & r29
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 == 0) goto L1cf
            android.widget.FrameLayout r7 = r1.f71146Z
            I2.f.f(r7, r2)
            android.widget.FrameLayout r2 = r1.f71146Z
            I2.f.c(r2, r3)
        L1cf:
            if (r11 == 0) goto L1d6
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71147a0
            I2.e.a(r2, r13)
        L1d6:
            if (r39 == 0) goto L1f7
            android.widget.ImageView r2 = r1.f71148b0
            java.text.DateFormat r3 = p338q8.G0.f69971a
            int r3 = (r12 > r28 ? 1 : (r12 == r28 ? 0 : -1))
            if (r3 <= 0) goto L1f7
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            if (r3 == 0) goto L1ef
            int r7 = (int) r12
            r3.width = r7
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r2.setLayoutParams(r3)
            goto L1f7
        L1ef:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r0.<init>(r1)
            throw r0
        L1f7:
            r2 = 8193(0x2001, double:4.048E-320)
            long r2 = r31 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L204
            android.widget.ImageView r2 = r1.f71148b0
            p338q8.G0.v(r2, r0)
        L204:
            if (r42 == 0) goto L20b
            android.widget.ImageView r0 = r1.f71148b0
            r0.setImageDrawable(r5)
        L20b:
            if (r19 == 0) goto L221
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 21
            if (r0 < r2) goto L21c
            android.widget.ImageView r0 = r1.f71148b0
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r24)
            r0.setImageTintList(r2)
        L21c:
            android.widget.ImageView r0 = r1.f71148b0
            r0.setImageTintMode(r4)
        L221:
            if (r18 == 0) goto L228
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71149c0
            I2.e.a(r0, r6)
        L228:
            return
        L229:
            r0 = move-exception
            monitor-exit(r45)     // Catch: java.lang.Throwable -> L229
            throw r0
    }

    @Override // p338q8.T0
    public final void o0(float r5) {
            r4 = this;
            r4.f71150d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 182(0xb6, float:2.55E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void p0(float r5) {
            r4 = this;
            r4.f71156j0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 187(0xbb, float:2.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void q0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f71157k0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 4096(0x1000, double:2.0237E-320)
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 188(0xbc, float:2.63E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void r0(java.lang.Integer r5) {
            r4 = this;
            r4.f71158l0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 189(0xbd, float:2.65E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void s0(float r5) {
            r4 = this;
            r4.f71155i0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 193(0xc1, float:2.7E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f71161o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 2048(0x800, double:1.012E-320)
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void t0(boolean r5) {
            r4 = this;
            r4.f71153g0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 246(0xf6, float:3.45E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void u0(float r5) {
            r4 = this;
            r4.f71152f0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> Lc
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

    @Override // p338q8.T0
    public final void v0(float r5) {
            r4 = this;
            r4.f71151e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.T0
    public final void w0(java.lang.String r5) {
            r4 = this;
            r4.f71162p0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 424(0x1a8, float:5.94E-43)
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
            r2.f71216q0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    @Override // p338q8.T0
    public final void x0(int r5) {
            r4 = this;
            r4.f71160n0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 426(0x1aa, float:5.97E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T0
    public final void y0(int r5) {
            r4 = this;
            r4.f71159m0 = r5
            monitor-enter(r4)
            long r0 = r4.f71216q0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71216q0 = r0     // Catch: java.lang.Throwable -> L14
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
}
