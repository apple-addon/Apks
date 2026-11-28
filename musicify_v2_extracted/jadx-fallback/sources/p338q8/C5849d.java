package p338q8;

/* JADX INFO: renamed from: q8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5849d extends p338q8.AbstractC5832c {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72094l0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p338q8.Wa f72095i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final android.widget.Space f72096j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72097k0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C5849d.f72094l0 = r0
            java.lang.String r1 = "paragraph_a2_body"
            java.lang.String r2 = "paragraph_a2_description"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 3
            r3 = 4
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559585(0x7f0d04a1, float:1.8744518E38)
            r4 = 2131559587(0x7f0d04a3, float:1.8744522E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5849d(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5849d.f72094l0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 3
            r1 = r0[r1]
            q8.Ra r1 = (p338q8.Ra) r1
            r3 = 1
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f72097k0 = r3
            q8.Ra r6 = r5.f71950X
            if (r6 == 0) goto L1f
            r6.l = r5
        L1f:
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 4
            r6 = r0[r6]
            q8.Wa r6 = (p338q8.Wa) r6
            r5.f72095i0 = r6
            if (r6 == 0) goto L32
            r6.l = r5
        L32:
            r6 = 2
            r6 = r0[r6]
            android.widget.Space r6 = (android.widget.Space) r6
            r5.f72096j0 = r6
            r6.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r6 = r5.f71951Y
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.Ra r5 = (p338q8.Ra) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72097k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72097k0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 170(0xaa, float:2.38E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71954b0 = r5
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 134(0x86, float:1.88E-43)
            if (r1 != r5) goto L3b
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f71960h0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 229(0xe5, float:3.21E-43)
            if (r1 != r5) goto L56
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f71956d0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 221(0xdd, float:3.1E-43)
            if (r1 != r5) goto L71
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f71959g0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> L6e
            r2 = 16
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r5
        L71:
            r1 = 179(0xb3, float:2.51E-43)
            if (r1 != r5) goto L8c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71955c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> L89
            r2 = 32
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L89:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            r1 = 47
            if (r1 != r5) goto La7
            java.lang.String r6 = (java.lang.String) r6
            r4.f71957e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> La4
            r2 = 64
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> La4
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La4:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            throw r5
        La7:
            r1 = 152(0x98, float:2.13E-43)
            if (r1 != r5) goto Lc2
            java.lang.String r6 = (java.lang.String) r6
            r4.f71958f0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> Lbf
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbf
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lbf:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbf
            throw r5
        Lc2:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Ldd
            java.lang.String r6 = (java.lang.String) r6
            r4.f71952Z = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> Lda
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> Lda
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lda
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lda:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lda
            throw r5
        Ldd:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto Lf8
            java.lang.String r6 = (java.lang.String) r6
            r4.f71953a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72097k0     // Catch: java.lang.Throwable -> Lf5
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f72097k0 = r5     // Catch: java.lang.Throwable -> Lf5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf5:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            throw r5
        Lf8:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f72097k0     // Catch: java.lang.Throwable -> Lce
            r4 = 0
            r1.f72097k0 = r4     // Catch: java.lang.Throwable -> Lce
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lce
            boolean r0 = r1.f71954b0
            android.view.View$OnClickListener r6 = r1.f71960h0
            java.lang.Boolean r7 = r1.f71956d0
            java.lang.Boolean r8 = r1.f71959g0
            java.lang.String r9 = r1.f71955c0
            java.lang.String r10 = r1.f71957e0
            java.lang.String r11 = r1.f71958f0
            java.lang.String r12 = r1.f71952Z
            java.lang.String r13 = r1.f71953a0
            r14 = 1056(0x420, double:5.217E-321)
            long r16 = r2 & r14
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 0
            if (r16 == 0) goto L3e
            if (r9 == 0) goto L2b
            r18 = 1
            goto L2d
        L2b:
            r18 = r17
        L2d:
            if (r16 == 0) goto L39
            if (r18 == 0) goto L36
            r19 = 4096(0x1000, double:2.0237E-320)
        L33:
            long r2 = r2 | r19
            goto L39
        L36:
            r19 = 2048(0x800, double:1.012E-320)
            goto L33
        L39:
            if (r18 == 0) goto L3c
            goto L3e
        L3c:
            r17 = 8
        L3e:
            r23 = r4
            r4 = r17
            r16 = r23
            r18 = 1088(0x440, double:5.375E-321)
            long r18 = r2 & r18
            int r5 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            r18 = 1152(0x480, double:5.69E-321)
            long r18 = r2 & r18
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            r19 = 1280(0x500, double:6.324E-321)
            long r19 = r2 & r19
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            r20 = 1536(0x600, double:7.59E-321)
            long r20 = r2 & r20
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            r21 = 1028(0x404, double:5.08E-321)
            long r21 = r2 & r21
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto L6c
            r21 = r14
            q8.Ra r14 = r1.f71950X
            r14.o0(r6)
            goto L6e
        L6c:
            r21 = r14
        L6e:
            r14 = 1026(0x402, double:5.07E-321)
            long r14 = r14 & r2
            int r6 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r6 == 0) goto L7f
            q8.Ra r6 = r1.f71950X
            r6.p0(r0)
            q8.Wa r0 = r1.f72095i0
            r0.getClass()
        L7f:
            r14 = 1040(0x410, double:5.14E-321)
            long r14 = r14 & r2
            int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r0 == 0) goto L8b
            q8.Ra r0 = r1.f71950X
            r0.q0(r8)
        L8b:
            if (r20 == 0) goto L92
            q8.Ra r0 = r1.f71950X
            r0.setText(r13)
        L92:
            r13 = 1032(0x408, double:5.1E-321)
            long r13 = r13 & r2
            int r0 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r0 == 0) goto L9e
            q8.Wa r0 = r1.f72095i0
            r0.r0(r7)
        L9e:
            if (r5 == 0) goto La5
            q8.Wa r0 = r1.f72095i0
            r0.o0(r10)
        La5:
            if (r18 == 0) goto Lac
            q8.Wa r0 = r1.f72095i0
            r0.p0(r11)
        Lac:
            long r2 = r2 & r21
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto Lbc
            q8.Wa r0 = r1.f72095i0
            r0.q0(r9)
            android.widget.Space r0 = r1.f72096j0
            r0.setVisibility(r4)
        Lbc:
            if (r19 == 0) goto Lc3
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71951Y
            I2.e.a(r0, r12)
        Lc3:
            q8.Ra r0 = r1.f71950X
            r0.m()
            q8.Wa r0 = r1.f72095i0
            r0.m()
            return
        Lce:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lce
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72097k0     // Catch: java.lang.Throwable -> Lc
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
            q8.Ra r0 = r4.f71950X
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Wa r4 = r4.f72095i0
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f72097k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ra r0 = r2.f71950X
            r0.x()
            q8.Wa r0 = r2.f72095i0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
