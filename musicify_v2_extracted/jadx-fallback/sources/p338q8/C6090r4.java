package p338q8;

/* JADX INFO: renamed from: q8.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6090r4 extends p338q8.AbstractC6074q4 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73354m0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f73355l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6090r4.f73354m0 = r0
            r1 = 2131361914(0x7f0a007a, float:1.8343594E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362555(0x7f0a02fb, float:1.8344894E38)
            r2 = 8
            r0.put(r1, r2)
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
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73355l0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73355l0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73355l0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73355l0 = r4     // Catch: java.lang.Throwable -> L25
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 11
            r1 = 1
            if (r0 != r3) goto Lb
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 337(0x151, float:4.72E-43)
            if (r0 != r3) goto L15
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.s0(r4)
            return r1
        L15:
            r0 = 345(0x159, float:4.83E-43)
            if (r0 != r3) goto L1f
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.t0(r4)
            return r1
        L1f:
            r0 = 10
            if (r0 != r3) goto L29
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.o0(r4)
            return r1
        L29:
            r0 = 300(0x12c, float:4.2E-43)
            if (r0 != r3) goto L33
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.r0(r4)
            return r1
        L33:
            r0 = 203(0xcb, float:2.84E-43)
            if (r0 != r3) goto L41
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        L41:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f73355l0     // Catch: java.lang.Throwable -> L16a
            r4 = 0
            r1.f73355l0 = r4     // Catch: java.lang.Throwable -> L16a
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L16a
            androidx.lifecycle.H<java.lang.String> r0 = r1.f73257k0
            android.graphics.drawable.Drawable r6 = r1.f73253g0
            androidx.lifecycle.H<java.lang.String> r7 = r1.f73254h0
            android.graphics.drawable.Drawable r8 = r1.f73256j0
            android.graphics.drawable.Drawable r9 = r1.f73252f0
            boolean r10 = r1.f73255i0
            r11 = 65
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            if (r13 == 0) goto L28
            if (r0 == 0) goto L28
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L29
        L28:
            r0 = r14
        L29:
            r15 = 68
            long r17 = r2 & r15
            int r13 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r17 = 1
            r18 = 0
            if (r13 == 0) goto L48
            if (r6 != 0) goto L3a
            r19 = r17
            goto L3c
        L3a:
            r19 = r18
        L3c:
            if (r13 == 0) goto L4a
            if (r19 == 0) goto L45
            r20 = 16384(0x4000, double:8.095E-320)
        L42:
            long r2 = r2 | r20
            goto L4a
        L45:
            r20 = 8192(0x2000, double:4.0474E-320)
            goto L42
        L48:
            r19 = r18
        L4a:
            r20 = 66
            long r22 = r2 & r20
            int r13 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            r22 = 8
            if (r13 == 0) goto L75
            if (r7 == 0) goto L5d
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            goto L5e
        L5d:
            r7 = r14
        L5e:
            boolean r23 = android.text.TextUtils.isEmpty(r7)
            if (r13 == 0) goto L70
            if (r23 == 0) goto L6c
            r24 = 262144(0x40000, double:1.295163E-318)
        L69:
            long r2 = r2 | r24
            goto L70
        L6c:
            r24 = 131072(0x20000, double:6.4758E-319)
            goto L69
        L70:
            if (r23 == 0) goto L76
            r13 = r22
            goto L78
        L75:
            r7 = r14
        L76:
            r13 = r18
        L78:
            r23 = 72
            long r25 = r2 & r23
            int r25 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r25 == 0) goto L93
            if (r8 != 0) goto L85
            r26 = r17
            goto L87
        L85:
            r26 = r18
        L87:
            if (r25 == 0) goto L95
            if (r26 == 0) goto L90
            r27 = 256(0x100, double:1.265E-321)
        L8d:
            long r2 = r2 | r27
            goto L95
        L90:
            r27 = 128(0x80, double:6.3E-322)
            goto L8d
        L93:
            r26 = r18
        L95:
            r27 = 80
            long r29 = r2 & r27
            int r25 = (r29 > r4 ? 1 : (r29 == r4 ? 0 : -1))
            if (r25 == 0) goto Lae
            if (r9 != 0) goto La0
            goto La2
        La0:
            r17 = r18
        La2:
            if (r25 == 0) goto Lb0
            if (r17 == 0) goto Lab
            r29 = 1024(0x400, double:5.06E-321)
        La8:
            long r2 = r2 | r29
            goto Lb0
        Lab:
            r29 = 512(0x200, double:2.53E-321)
            goto La8
        Lae:
            r17 = r18
        Lb0:
            r29 = 96
            long r31 = r2 & r29
            int r25 = (r31 > r4 ? 1 : (r31 == r4 ? 0 : -1))
            if (r25 == 0) goto Ld5
            if (r25 == 0) goto Lc6
            if (r10 == 0) goto Lc2
            r31 = 69632(0x11000, double:3.4403E-319)
        Lbf:
            long r2 = r2 | r31
            goto Lc6
        Lc2:
            r31 = 34816(0x8800, double:1.72014E-319)
            goto Lbf
        Lc6:
            if (r10 == 0) goto Lca
            r22 = r18
        Lca:
            if (r10 == 0) goto Lce
            r18 = 4
        Lce:
            r31 = r4
            r4 = r18
            r10 = r22
            goto Lda
        Ld5:
            r31 = r4
            r4 = r18
            r10 = r4
        Lda:
            long r22 = r2 & r23
            int r5 = (r22 > r31 ? 1 : (r22 == r31 ? 0 : -1))
            if (r5 == 0) goto Lf5
            if (r26 == 0) goto Lf2
            android.widget.ImageView r8 = r1.f73246Z
            android.content.Context r8 = r8.getContext()
            r22 = r11
            r11 = 2131231515(0x7f08031b, float:1.8079113E38)
            android.graphics.drawable.Drawable r8 = Bj.a.f(r8, r11)
            goto Lf8
        Lf2:
            r22 = r11
            goto Lf8
        Lf5:
            r22 = r11
            r8 = r14
        Lf8:
            long r11 = r2 & r27
            int r11 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r11 == 0) goto L10e
            if (r17 == 0) goto L10f
            android.widget.ImageView r9 = r1.f73249c0
            android.content.Context r9 = r9.getContext()
            r12 = 2131231991(0x7f0804f7, float:1.8080079E38)
            android.graphics.drawable.Drawable r9 = Bj.a.f(r9, r12)
            goto L10f
        L10e:
            r9 = r14
        L10f:
            long r15 = r15 & r2
            int r12 = (r15 > r31 ? 1 : (r15 == r31 ? 0 : -1))
            if (r12 == 0) goto L124
            if (r19 == 0) goto L123
            android.widget.ImageView r6 = r1.f73250d0
            android.content.Context r6 = r6.getContext()
            r14 = 2131231983(0x7f0804ef, float:1.8080062E38)
            android.graphics.drawable.Drawable r6 = Bj.a.f(r6, r14)
        L123:
            r14 = r6
        L124:
            long r15 = r2 & r29
            int r6 = (r15 > r31 ? 1 : (r15 == r31 ? 0 : -1))
            if (r6 == 0) goto L139
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f73244X
            r6.setVisibility(r10)
            android.widget.ImageView r6 = r1.f73249c0
            r6.setVisibility(r4)
            android.widget.ImageView r6 = r1.f73250d0
            r6.setVisibility(r4)
        L139:
            if (r5 == 0) goto L140
            android.widget.ImageView r4 = r1.f73246Z
            r4.setImageDrawable(r8)
        L140:
            long r4 = r2 & r22
            int r4 = (r4 > r31 ? 1 : (r4 == r31 ? 0 : -1))
            if (r4 == 0) goto L14b
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73247a0
            I2.e.a(r4, r0)
        L14b:
            if (r11 == 0) goto L152
            android.widget.ImageView r0 = r1.f73249c0
            r0.setImageDrawable(r9)
        L152:
            if (r12 == 0) goto L159
            android.widget.ImageView r0 = r1.f73250d0
            r0.setImageDrawable(r14)
        L159:
            long r2 = r2 & r20
            int r0 = (r2 > r31 ? 1 : (r2 == r31 ? 0 : -1))
            if (r0 == 0) goto L169
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73251e0
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73251e0
            r0.setVisibility(r13)
        L169:
            return
        L16a:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L16a
            throw r0
    }

    @Override // p338q8.AbstractC6074q4
    public final void o0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f73256j0 = r5
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73355l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 10
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6074q4
    public final void p0(androidx.lifecycle.H<java.lang.String> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f73257k0 = r5
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73355l0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 11
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC6074q4
    public final void q0(boolean r5) {
            r4 = this;
            r4.f73255i0 = r5
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f73355l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 203(0xcb, float:2.84E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6074q4
    public final void r0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f73252f0 = r5
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73355l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 300(0x12c, float:4.2E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6074q4
    public final void s0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f73253g0 = r5
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73355l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 337(0x151, float:4.72E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6074q4
    public final void t0(androidx.lifecycle.H<java.lang.String> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f73254h0 = r5
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f73355l0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 345(0x159, float:4.83E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73355l0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73355l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
