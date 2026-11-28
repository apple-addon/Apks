package p338q8;

/* JADX INFO: renamed from: q8.o8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6044o8 extends p338q8.AbstractC6027n8 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.widget.ImageView f73126g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73127h0;

    public C6044o8(androidx.databinding.f r5, android.view.View r6) {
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
            r4.f73127h0 = r2
            android.widget.LinearLayout r5 = r4.f73047X
            r5.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r5 = r4.f73048Y
            r5.setTag(r1)
            r5 = 1
            r5 = r0[r5]
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r4.f73126g0 = r5
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r4, java.lang.Object r5) {
            r3 = this;
            r0 = 1
            if (r0 != r4) goto L1a
            java.lang.String r5 = (java.lang.String) r5
            r3.f73052c0 = r5
            monitor-enter(r3)
            long r4 = r3.f73127h0     // Catch: java.lang.Throwable -> L17
            r1 = 1
            long r4 = r4 | r1
            r3.f73127h0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            r3.notifyPropertyChanged(r0)
            r3.b0()
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            r1 = 212(0xd4, float:2.97E-43)
            if (r1 != r4) goto L28
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            r3.q0(r4)
            return r0
        L28:
            r1 = 58
            if (r1 != r4) goto L32
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            r3.o0(r5)
            return r0
        L32:
            r1 = 231(0xe7, float:3.24E-43)
            if (r1 != r4) goto L40
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            r3.r0(r4)
            return r0
        L40:
            r1 = 65
            if (r1 != r4) goto L4a
            java.lang.String r5 = (java.lang.String) r5
            r3.p0(r5)
            return r0
        L4a:
            r1 = 364(0x16c, float:5.1E-43)
            if (r1 != r4) goto L54
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r3.s0(r5)
            return r0
        L54:
            r1 = 95
            if (r1 != r4) goto L5d
            com.apple.android.music.common.R0 r5 = (com.apple.android.music.common.R0) r5
            r3.f73054e0 = r5
            return r0
        L5d:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f73127h0     // Catch: java.lang.Throwable -> L13f
            r4 = 0
            r1.f73127h0 = r4     // Catch: java.lang.Throwable -> L13f
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L13f
            java.lang.String r0 = r1.f73052c0
            boolean r6 = r1.f73053d0
            android.graphics.drawable.Drawable r7 = r1.f73049Z
            boolean r8 = r1.f73055f0
            java.lang.String r9 = r1.f73050a0
            java.lang.Boolean r10 = r1.f73051b0
            r11 = 138(0x8a, double:6.8E-322)
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 532480(0x82000, double:2.6308E-318)
            if (r13 == 0) goto L2c
            if (r13 == 0) goto L2c
            if (r8 == 0) goto L27
            long r2 = r2 | r14
            goto L2c
        L27:
            r16 = 266240(0x41000, double:1.3154E-318)
            long r2 = r2 | r16
        L2c:
            r16 = 144(0x90, double:7.1E-322)
            long r18 = r2 & r16
            int r13 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = r4
            if (r13 == 0) goto L40
            android.widget.LinearLayout r4 = r1.f73047X
            p338q8.G0.k(r4, r9)
            if (r13 == 0) goto L40
            r4 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r4
        L40:
            r4 = 160(0xa0, double:7.9E-322)
            long r20 = r2 & r4
            int r13 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            r20 = r4
            r4 = 0
            if (r13 == 0) goto L6d
            boolean r5 = androidx.databinding.ViewDataBinding.f0(r10)
            if (r13 == 0) goto L5d
            if (r5 == 0) goto L59
            r22 = 131072(0x20000, double:6.4758E-319)
        L56:
            long r2 = r2 | r22
            goto L5d
        L59:
            r22 = 65536(0x10000, double:3.2379E-319)
            goto L56
        L5d:
            if (r5 == 0) goto L6d
            android.widget.ImageView r5 = r1.f73126g0
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2131427459(0x7f0b0083, float:1.8476535E38)
            int r5 = r5.getInteger(r10)
            goto L6e
        L6d:
            r5 = r4
        L6e:
            long r13 = r2 & r14
            int r10 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            r13 = 0
            if (r10 == 0) goto Lce
            r14 = 8192(0x2000, double:4.0474E-320)
            long r22 = r2 & r14
            int r10 = (r22 > r18 ? 1 : (r22 == r18 ? 0 : -1))
            if (r10 == 0) goto L87
            if (r6 == 0) goto L84
            r22 = 512(0x200, double:2.53E-321)
        L81:
            long r2 = r2 | r22
            goto L87
        L84:
            r22 = 256(0x100, double:1.265E-321)
            goto L81
        L87:
            r22 = 524288(0x80000, double:2.590327E-318)
            long r24 = r2 & r22
            int r10 = (r24 > r18 ? 1 : (r24 == r18 ? 0 : -1))
            if (r10 == 0) goto L9a
            if (r6 == 0) goto L97
            r24 = 2048(0x800, double:1.012E-320)
        L94:
            long r2 = r2 | r24
            goto L9a
        L97:
            r24 = 1024(0x400, double:5.06E-321)
            goto L94
        L9a:
            long r14 = r14 & r2
            int r10 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r10 == 0) goto Lb3
            android.widget.LinearLayout r10 = r1.f73047X
            android.content.Context r10 = r10.getContext()
            if (r6 == 0) goto Laf
            r14 = 2131231660(0x7f0803ac, float:1.8079407E38)
        Laa:
            android.graphics.drawable.Drawable r10 = Bj.a.f(r10, r14)
            goto Lb4
        Laf:
            r14 = 2131231659(0x7f0803ab, float:1.8079405E38)
            goto Laa
        Lb3:
            r10 = r13
        Lb4:
            long r14 = r2 & r22
            int r14 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r14 == 0) goto Lcc
            if (r6 == 0) goto Lc6
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73048Y
            r14 = 2131099737(0x7f060059, float:1.7811836E38)
        Lc1:
            int r6 = androidx.databinding.ViewDataBinding.p(r6, r14)
            goto Ld0
        Lc6:
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73048Y
            r14 = 2131099738(0x7f06005a, float:1.7811838E38)
            goto Lc1
        Lcc:
            r6 = r4
            goto Ld0
        Lce:
            r6 = r4
            r10 = r13
        Ld0:
            long r11 = r11 & r2
            int r11 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r11 == 0) goto Lf4
            if (r8 == 0) goto Ld9
        Ld7:
            r13 = r10
            goto Le7
        Ld9:
            android.widget.LinearLayout r10 = r1.f73047X
            android.content.Context r10 = r10.getContext()
            r12 = 2131231658(0x7f0803aa, float:1.8079403E38)
            android.graphics.drawable.Drawable r10 = Bj.a.f(r10, r12)
            goto Ld7
        Le7:
            if (r8 == 0) goto Lea
            goto Lf5
        Lea:
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73048Y
            r8 = 2131099736(0x7f060058, float:1.7811834E38)
            int r6 = androidx.databinding.ViewDataBinding.p(r6, r8)
            goto Lf5
        Lf4:
            r6 = r4
        Lf5:
            if (r11 == 0) goto L101
            android.widget.LinearLayout r8 = r1.f73047X
            r8.setBackground(r13)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f73048Y
            r8.setTextColor(r6)
        L101:
            long r10 = r2 & r16
            int r6 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r6 == 0) goto L111
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73048Y
            I2.e.a(r6, r9)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73048Y
            r6.setVisibility(r4)
        L111:
            r8 = 129(0x81, double:6.37E-322)
            long r8 = r8 & r2
            int r4 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r4 == 0) goto L122
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r4 < r6) goto L122
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73048Y
            r4.setContentDescription(r0)
        L122:
            r8 = 132(0x84, double:6.5E-322)
            long r8 = r8 & r2
            int r0 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r0 == 0) goto L12e
            android.widget.ImageView r0 = r1.f73126g0
            r0.setImageDrawable(r7)
        L12e:
            long r2 = r2 & r20
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto L13e
            android.widget.ImageView r0 = r1.f73126g0
            java.text.DateFormat r1 = p338q8.G0.f69971a
            if (r0 == 0) goto L13e
            float r1 = (float) r5
            r0.setRotationY(r1)
        L13e:
            return
        L13f:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L13f
            throw r0
    }

    @Override // p338q8.AbstractC6027n8
    public final void o0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f73049Z = r5
            monitor-enter(r4)
            long r0 = r4.f73127h0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73127h0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6027n8
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f73050a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73127h0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73127h0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6027n8
    public final void q0(boolean r5) {
            r4 = this;
            r4.f73053d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73127h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73127h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 212(0xd4, float:2.97E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6027n8
    public final void r0(boolean r5) {
            r4 = this;
            r4.f73055f0 = r5
            monitor-enter(r4)
            long r0 = r4.f73127h0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73127h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 231(0xe7, float:3.24E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6027n8
    public final void s0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73051b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73127h0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f73127h0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f73127h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73127h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
