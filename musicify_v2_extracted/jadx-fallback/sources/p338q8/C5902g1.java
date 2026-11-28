package p338q8;

/* JADX INFO: renamed from: q8.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5902g1 extends p338q8.AbstractC5885f1 implements U8.b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.ImageView f72403f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f72404g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72405h0;

    public C5902g1(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r3 = 2
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r4.<init>(r5, r6, r2, r3)
            r2 = -1
            r4.f72405h0 = r2
            android.widget.LinearLayout r5 = r4.f72290X
            r5.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r5 = r4.f72291Y
            r5.setTag(r1)
            r5 = 1
            r0 = r0[r5]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4.f72403f0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r5)
            r4.f72404g0 = r6
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.common.R0 r0 = r0.f72297e0
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            if (r0 != r3) goto L9
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r0
        L9:
            r1 = 58
            if (r1 != r3) goto L13
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.p0(r4)
            return r0
        L13:
            r1 = 231(0xe7, float:3.24E-43)
            if (r1 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r0
        L1d:
            r1 = 65
            if (r1 != r3) goto L27
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r0
        L27:
            r1 = 364(0x16c, float:5.1E-43)
            if (r1 != r3) goto L31
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.t0(r4)
            return r0
        L31:
            r1 = 95
            if (r1 != r3) goto L3b
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.r0(r4)
            return r0
        L3b:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r3) goto L45
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.s0(r4)
            return r0
        L45:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f72405h0     // Catch: java.lang.Throwable -> L16e
            r4 = 0
            r1.f72405h0 = r4     // Catch: java.lang.Throwable -> L16e
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L16e
            java.lang.String r0 = r1.f72295c0
            android.graphics.drawable.Drawable r6 = r1.f72292Z
            java.lang.String r7 = r1.f72293a0
            java.lang.Boolean r8 = r1.f72294b0
            java.lang.Boolean r9 = r1.f72296d0
            r10 = 136(0x88, double:6.7E-322)
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L27
            android.widget.LinearLayout r13 = r1.f72290X
            p338q8.G0.k(r13, r7)
            if (r12 == 0) goto L27
            r12 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r12
        L27:
            r12 = 144(0x90, double:7.1E-322)
            long r14 = r2 & r12
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 0
            if (r14 == 0) goto L52
            boolean r8 = androidx.databinding.ViewDataBinding.f0(r8)
            if (r14 == 0) goto L42
            if (r8 == 0) goto L3e
            r16 = 524288(0x80000, double:2.590327E-318)
        L3b:
            long r2 = r2 | r16
            goto L42
        L3e:
            r16 = 262144(0x40000, double:1.295163E-318)
            goto L3b
        L42:
            if (r8 == 0) goto L52
            android.widget.ImageView r8 = r1.f72403f0
            android.content.res.Resources r8 = r8.getResources()
            r14 = 2131427459(0x7f0b0083, float:1.8476535E38)
            int r8 = r8.getInteger(r14)
            goto L53
        L52:
            r8 = r15
        L53:
            r16 = 192(0xc0, double:9.5E-322)
            long r18 = r2 & r16
            int r14 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 34816(0x8800, double:1.72014E-319)
            if (r14 == 0) goto L71
            if (r9 == 0) goto L63
            r20 = 1
            goto L65
        L63:
            r20 = r15
        L65:
            if (r14 == 0) goto L73
            if (r20 == 0) goto L6c
            long r2 = r2 | r18
            goto L73
        L6c:
            r21 = 17408(0x4400, double:8.6007E-320)
            long r2 = r2 | r21
            goto L73
        L71:
            r20 = r15
        L73:
            long r18 = r2 & r18
            int r14 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 0
            if (r14 == 0) goto Le8
            boolean r9 = androidx.databinding.ViewDataBinding.f0(r9)
            r21 = 32768(0x8000, double:1.61895E-319)
            long r23 = r2 & r21
            int r14 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r14 == 0) goto L92
            if (r9 == 0) goto L8f
            r23 = 512(0x200, double:2.53E-321)
        L8c:
            long r2 = r2 | r23
            goto L92
        L8f:
            r23 = 256(0x100, double:1.265E-321)
            goto L8c
        L92:
            r23 = 2048(0x800, double:1.012E-320)
            long r25 = r2 & r23
            int r14 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r14 == 0) goto La4
            if (r9 == 0) goto La1
            r25 = 8192(0x2000, double:4.0474E-320)
        L9e:
            long r2 = r2 | r25
            goto La4
        La1:
            r25 = 4096(0x1000, double:2.0237E-320)
            goto L9e
        La4:
            long r21 = r2 & r21
            int r14 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r14 == 0) goto Lcc
            if (r9 == 0) goto Lbc
            android.widget.LinearLayout r14 = r1.f72290X
            android.content.Context r14 = r14.getContext()
            r21 = r4
            r4 = 2131231660(0x7f0803ac, float:1.8079407E38)
            android.graphics.drawable.Drawable r4 = Bj.a.f(r14, r4)
            goto Ld0
        Lbc:
            r21 = r4
            android.widget.LinearLayout r4 = r1.f72290X
            android.content.Context r4 = r4.getContext()
            r5 = 2131231659(0x7f0803ab, float:1.8079405E38)
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r5)
            goto Ld0
        Lcc:
            r21 = r4
            r4 = r18
        Ld0:
            long r23 = r2 & r23
            int r5 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r5 == 0) goto Le6
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72291Y
            if (r9 == 0) goto Le2
            r9 = 2131099737(0x7f060059, float:1.7811836E38)
        Ldd:
            int r5 = androidx.databinding.ViewDataBinding.p(r5, r9)
            goto Led
        Le2:
            r9 = 2131099738(0x7f06005a, float:1.7811838E38)
            goto Ldd
        Le6:
            r5 = r15
            goto Led
        Le8:
            r21 = r4
            r5 = r15
            r4 = r18
        Led:
            long r16 = r2 & r16
            int r9 = (r16 > r21 ? 1 : (r16 == r21 ? 0 : -1))
            if (r9 == 0) goto L115
            if (r20 == 0) goto Lf6
            goto Lff
        Lf6:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72291Y
            r14 = 2131099736(0x7f060058, float:1.7811834E38)
            int r5 = androidx.databinding.ViewDataBinding.p(r5, r14)
        Lff:
            if (r20 == 0) goto L104
        L101:
            r18 = r4
            goto L112
        L104:
            android.widget.LinearLayout r4 = r1.f72290X
            android.content.Context r4 = r4.getContext()
            r14 = 2131231658(0x7f0803aa, float:1.8079403E38)
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r14)
            goto L101
        L112:
            r4 = r18
            goto L117
        L115:
            r5 = r15
            goto L112
        L117:
            if (r9 == 0) goto L123
            android.widget.LinearLayout r9 = r1.f72290X
            r9.setBackground(r4)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72291Y
            r4.setTextColor(r5)
        L123:
            r4 = 129(0x81, double:6.37E-322)
            long r4 = r4 & r2
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L134
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 4
            if (r4 < r5) goto L134
            android.widget.LinearLayout r4 = r1.f72290X
            r4.setContentDescription(r0)
        L134:
            r4 = 128(0x80, double:6.3E-322)
            long r4 = r4 & r2
            int r0 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r0 == 0) goto L142
            android.widget.LinearLayout r0 = r1.f72290X
            U8.b r4 = r1.f72404g0
            r0.setOnClickListener(r4)
        L142:
            long r4 = r2 & r10
            int r0 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r0 == 0) goto L152
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72291Y
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72291Y
            r0.setVisibility(r15)
        L152:
            r4 = 130(0x82, double:6.4E-322)
            long r4 = r4 & r2
            int r0 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r0 == 0) goto L15e
            android.widget.ImageView r0 = r1.f72403f0
            r0.setImageDrawable(r6)
        L15e:
            long r2 = r2 & r12
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L16d
            android.widget.ImageView r0 = r1.f72403f0
            java.text.DateFormat r1 = p338q8.G0.f69971a
            if (r0 == 0) goto L16d
            float r1 = (float) r8
            r0.setRotationY(r1)
        L16d:
            return
        L16e:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L16e
            throw r0
    }

    @Override // p338q8.AbstractC5885f1
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72295c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> L13
            r2 = 1
            long r0 = r0 | r2
            r4.f72405h0 = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            r5 = 1
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L13:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            throw r5
    }

    @Override // p338q8.AbstractC5885f1
    public final void p0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f72292Z = r5
            monitor-enter(r4)
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72405h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 58
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5885f1
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f72293a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72405h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 65
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5885f1
    public final void r0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f72297e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f72405h0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5885f1
    public final void s0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72296d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f72405h0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5885f1
    public final void t0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72294b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72405h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 364(0x16c, float:5.1E-43)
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
            long r0 = r4.f72405h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72405h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
