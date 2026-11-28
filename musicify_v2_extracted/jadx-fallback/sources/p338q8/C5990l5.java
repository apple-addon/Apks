package p338q8;

/* JADX INFO: renamed from: q8.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5990l5 extends p338q8.AbstractC5973k5 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72855n0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72856o0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final p338q8.Vf f72857l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72858m0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 9
            r0.<init>(r1)
            p338q8.C5990l5.f72855n0 = r0
            java.lang.String r1 = "search_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131560214(0x7f0d0716, float:1.8745794E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "view_loader_include"
            java.lang.String r2 = "search_custom_no_content_available"
            java.lang.String r3 = "content_layout_search2_results"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            r2 = 6
            r3 = 7
            r4 = 5
            int[] r2 = new int[]{r4, r2, r3}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            r4 = 2131560209(0x7f0d0711, float:1.8745784E38)
            r5 = 2131558886(0x7f0d01e6, float:1.87431E38)
            int[] r3 = new int[]{r5, r3, r4}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "query_summarization_search_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131559633(0x7f0d04d1, float:1.8744616E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5990l5.f72856o0 = r0
            r1 = 2131364113(0x7f0a0911, float:1.8348054E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    public C5990l5(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5990l5.f72855n0
            android.util.SparseIntArray r1 = p338q8.C5990l5.f72856o0
            r2 = 9
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r2, r0, r1)
            r1 = 0
            r1 = r0[r1]
            r5 = r1
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r1 = 2
            r1 = r0[r1]
            r6 = r1
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r1 = 8
            r1 = r0[r1]
            com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            q8.Mb r7 = (p338q8.Mb) r7
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            q8.C2 r8 = (p338q8.C2) r8
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            q8.lc r9 = (p338q8.AbstractC5997lc) r9
            r1 = 7
            r1 = r0[r1]
            r10 = r1
            q8.fc r10 = (p338q8.AbstractC5896fc) r10
            r2 = r11
            r3 = r12
            r4 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r2.f72858m0 = r11
            android.widget.LinearLayout r11 = r2.f72777X
            r12 = 0
            r11.setTag(r12)
            r11 = 1
            r11 = r0[r11]
            androidx.coordinatorlayout.widget.CoordinatorLayout r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r11
            r11.setTag(r12)
            r11 = 6
            r11 = r0[r11]
            q8.Vf r11 = (p338q8.Vf) r11
            r2.f72857l0 = r11
            if (r11 == 0) goto L57
            r11.l = r2
        L57:
            android.widget.LinearLayout r11 = r2.f72778Y
            r11.setTag(r12)
            q8.Mb r11 = r2.f72779Z
            if (r11 == 0) goto L62
            r11.l = r2
        L62:
            q8.C2 r11 = r2.f72780a0
            if (r11 == 0) goto L68
            r11.l = r2
        L68:
            q8.lc r11 = r2.f72781b0
            if (r11 == 0) goto L6e
            r11.l = r2
        L6e:
            q8.fc r11 = r2.f72782c0
            if (r11 == 0) goto L74
            r11.l = r2
        L74:
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r11, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L53
            if (r4 == r0) goto L42
            r1 = 2
            if (r4 == r1) goto L31
            r1 = 3
            if (r4 == r1) goto L20
            r1 = 4
            if (r4 == r1) goto Lf
            goto L64
        Lf:
            q8.lc r6 = (p338q8.AbstractC5997lc) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f72858m0     // Catch: java.lang.Throwable -> L1d
            r1 = 16
            long r4 = r4 | r1
            r3.f72858m0 = r4     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            return r0
        L1d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r4
        L20:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f72858m0     // Catch: java.lang.Throwable -> L2e
            r1 = 8
            long r4 = r4 | r1
            r3.f72858m0 = r4     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            return r0
        L2e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            throw r4
        L31:
            q8.fc r6 = (p338q8.AbstractC5896fc) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f72858m0     // Catch: java.lang.Throwable -> L3f
            r1 = 4
            long r4 = r4 | r1
            r3.f72858m0 = r4     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            return r0
        L3f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            throw r4
        L42:
            q8.Mb r6 = (p338q8.Mb) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f72858m0     // Catch: java.lang.Throwable -> L50
            r1 = 2
            long r4 = r4 | r1
            r3.f72858m0 = r4     // Catch: java.lang.Throwable -> L50
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L50
            return r0
        L50:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L50
            throw r4
        L53:
            q8.C2 r6 = (p338q8.C2) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f72858m0     // Catch: java.lang.Throwable -> L61
            r1 = 1
            long r4 = r4 | r1
            r3.f72858m0 = r4     // Catch: java.lang.Throwable -> L61
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L61
            return r0
        L61:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L61
            throw r4
        L64:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.lc r0 = r1.f72781b0
            r0.g0(r2)
            q8.Mb r0 = r1.f72779Z
            r0.g0(r2)
            q8.C2 r0 = r1.f72780a0
            r0.g0(r2)
            q8.Vf r0 = r1.f72857l0
            r0.g0(r2)
            q8.fc r1 = r1.f72782c0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 2
            r1 = 1
            if (r0 != r3) goto Le
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        Le:
            r0 = 181(0xb5, float:2.54E-43)
            if (r0 != r3) goto L18
            java.lang.Float r4 = (java.lang.Float) r4
            r2.p0(r4)
            return r1
        L18:
            r0 = 349(0x15d, float:4.89E-43)
            if (r0 != r3) goto L22
            java.lang.String r4 = (java.lang.String) r4
            r2.u0(r4)
            return r1
        L22:
            r0 = 205(0xcd, float:2.87E-43)
            if (r0 != r3) goto L30
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        L30:
            r0 = 347(0x15b, float:4.86E-43)
            if (r0 != r3) goto L3a
            java.lang.String r4 = (java.lang.String) r4
            r2.s0(r4)
            return r1
        L3a:
            r0 = 346(0x15a, float:4.85E-43)
            if (r0 != r3) goto L44
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.r0(r4)
            return r1
        L44:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L4e
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.v0(r4)
            return r1
        L4e:
            r0 = 348(0x15c, float:4.88E-43)
            if (r0 != r3) goto L58
            java.lang.String r4 = (java.lang.String) r4
            r2.t0(r4)
            return r1
        L58:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f72858m0     // Catch: java.lang.Throwable -> L11c
            r4 = 0
            r1.f72858m0 = r4     // Catch: java.lang.Throwable -> L11c
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L11c
            int r0 = r1.f72785f0
            java.lang.Float r6 = r1.f72790k0
            java.lang.String r7 = r1.f72786g0
            boolean r8 = r1.f72783d0
            java.lang.String r9 = r1.f72788i0
            java.lang.CharSequence r10 = r1.f72789j0
            androidx.lifecycle.H<java.lang.Integer> r11 = r1.f72784e0
            java.lang.String r12 = r1.f72787h0
            r13 = 6272(0x1880, double:3.099E-320)
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 65536(0x10000, double:3.2379E-319)
            r18 = 0
            if (r15 == 0) goto L38
            boolean r19 = android.text.TextUtils.isEmpty(r7)
            if (r15 == 0) goto L3a
            if (r19 == 0) goto L32
            long r2 = r2 | r16
            goto L3a
        L32:
            r20 = 32768(0x8000, double:1.61895E-319)
            long r2 = r2 | r20
            goto L3a
        L38:
            r19 = r18
        L3a:
            r20 = 4392(0x1128, double:2.17E-320)
            long r22 = r2 & r20
            int r15 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            r22 = 8192(0x2000, double:4.0474E-320)
            if (r15 == 0) goto L4f
            if (r15 == 0) goto L4f
            if (r8 == 0) goto L4d
            r24 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r24
            goto L4f
        L4d:
            long r2 = r2 | r22
        L4f:
            long r22 = r2 & r22
            int r15 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r15 == 0) goto L65
            if (r11 == 0) goto L5e
            java.lang.Object r11 = r11.getValue()
            java.lang.Integer r11 = (java.lang.Integer) r11
            goto L5f
        L5e:
            r11 = 0
        L5f:
            int r11 = androidx.databinding.ViewDataBinding.e0(r11)
            int r11 = r11 + r0
            goto L67
        L65:
            r11 = r18
        L67:
            long r15 = r2 & r16
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L72
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            goto L74
        L72:
            r0 = r18
        L74:
            long r15 = r2 & r20
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 0
            if (r15 == 0) goto L82
            if (r8 == 0) goto L7f
            goto L82
        L7f:
            float r8 = (float) r11
            r16 = r8
        L82:
            r8 = r16
            long r15 = r2 & r13
            int r11 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r11 == 0) goto La0
            if (r19 == 0) goto L8d
            goto L8f
        L8d:
            r0 = r18
        L8f:
            if (r11 == 0) goto L9c
            if (r0 == 0) goto L98
            r15 = 262144(0x40000, double:1.295163E-318)
        L96:
            long r2 = r2 | r15
            goto L9c
        L98:
            r15 = 131072(0x20000, double:6.4758E-319)
            goto L96
        L9c:
            if (r0 == 0) goto La0
            r18 = 8
        La0:
            r0 = r18
            long r15 = r2 & r20
            int r11 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r11 == 0) goto Lad
            android.widget.LinearLayout r11 = r1.f72777X
            I2.f.f(r11, r8)
        Lad:
            long r13 = r13 & r2
            int r8 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r8 == 0) goto Lb7
            android.widget.LinearLayout r8 = r1.f72778Y
            r8.setVisibility(r0)
        Lb7:
            r13 = 4160(0x1040, double:2.0553E-320)
            long r13 = r13 & r2
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 == 0) goto Ld2
            q8.Mb r0 = r1.f72779Z
            r0.o0(r6)
            q8.C2 r0 = r1.f72780a0
            r0.o0(r6)
            q8.lc r0 = r1.f72781b0
            r0.o0(r6)
            q8.fc r0 = r1.f72782c0
            r0.o0(r6)
        Ld2:
            r13 = 4608(0x1200, double:2.2767E-320)
            long r13 = r13 & r2
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 == 0) goto Lde
            q8.Mb r0 = r1.f72779Z
            r0.q0(r9)
        Lde:
            r8 = 6144(0x1800, double:3.0355E-320)
            long r8 = r8 & r2
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 == 0) goto Lea
            q8.Mb r0 = r1.f72779Z
            r0.r0(r12)
        Lea:
            r8 = 4224(0x1080, double:2.087E-320)
            long r8 = r8 & r2
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 == 0) goto Lf6
            q8.Mb r0 = r1.f72779Z
            r0.s0(r7)
        Lf6:
            r6 = 5120(0x1400, double:2.5296E-320)
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L102
            q8.Mb r0 = r1.f72779Z
            r0.p0(r10)
        L102:
            q8.lc r0 = r1.f72781b0
            r0.m()
            q8.Mb r0 = r1.f72779Z
            r0.m()
            q8.C2 r0 = r1.f72780a0
            r0.m()
            q8.Vf r0 = r1.f72857l0
            r0.m()
            q8.fc r0 = r1.f72782c0
            r0.m()
            return
        L11c:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L11c
            throw r0
    }

    @Override // p338q8.AbstractC5973k5
    public final void o0(int r5) {
            r4 = this;
            r4.f72785f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L13
            r2 = 32
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            r5 = 2
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L13:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            throw r5
    }

    @Override // p338q8.AbstractC5973k5
    public final void p0(java.lang.Float r5) {
            r4 = this;
            r4.f72790k0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 181(0xb5, float:2.54E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5973k5
    public final void q0(boolean r5) {
            r4 = this;
            r4.f72783d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 205(0xcd, float:2.87E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5973k5
    public final void r0(java.lang.CharSequence r5) {
            r4 = this;
            r4.f72789j0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L14
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 346(0x15a, float:4.85E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5973k5
    public final void s0(java.lang.String r5) {
            r4 = this;
            r4.f72788i0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 347(0x15b, float:4.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5973k5
    public final void t0(java.lang.String r5) {
            r4 = this;
            r4.f72787h0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L14
            r2 = 2048(0x800, double:1.012E-320)
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 348(0x15c, float:4.88E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5973k5
    public final void u0(java.lang.String r5) {
            r4 = this;
            r4.f72786g0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 349(0x15d, float:4.89E-43)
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
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L3e
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.lc r0 = r4.f72781b0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Mb r0 = r4.f72779Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.C2 r0 = r4.f72780a0
            boolean r0 = r0.v()
            if (r0 == 0) goto L2a
            return r1
        L2a:
            q8.Vf r0 = r4.f72857l0
            boolean r0 = r0.v()
            if (r0 == 0) goto L33
            return r1
        L33:
            q8.fc r4 = r4.f72782c0
            boolean r4 = r4.v()
            if (r4 == 0) goto L3c
            return r1
        L3c:
            r4 = 0
            return r4
        L3e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // p338q8.AbstractC5973k5
    public final void v0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 3
            r4.m0(r0, r5)
            r4.f72784e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72858m0     // Catch: java.lang.Throwable -> L18
            r2 = 8
            long r0 = r0 | r2
            r4.f72858m0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 418(0x1a2, float:5.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4096(0x1000, double:2.0237E-320)
            r2.f72858m0 = r0     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            q8.lc r0 = r2.f72781b0
            r0.x()
            q8.Mb r0 = r2.f72779Z
            r0.x()
            q8.C2 r0 = r2.f72780a0
            r0.x()
            q8.Vf r0 = r2.f72857l0
            r0.x()
            q8.fc r0 = r2.f72782c0
            r0.x()
            r2.b0()
            return
        L23:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r0
    }
}
