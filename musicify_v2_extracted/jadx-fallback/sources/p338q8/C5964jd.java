package p338q8;

/* JADX INFO: renamed from: q8.jd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5964jd extends p338q8.AbstractC5948id {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72737l0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p338q8.AbstractC5897fd f72738j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72739k0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C5964jd.f72737l0 = r0
            java.lang.String r1 = "small_list_d_item"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560253(0x7f0d073d, float:1.8745873E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5964jd(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5964jd.f72737l0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r0, r2)
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f72739k0 = r10
            r10 = 1
            r10 = r0[r10]
            q8.fd r10 = (p338q8.AbstractC5897fd) r10
            r3.f72738j0 = r10
            if (r10 == 0) goto L21
            r10.l = r3
        L21:
            r10 = 0
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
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
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72739k0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72739k0 = r4     // Catch: java.lang.Throwable -> L14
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
            long r4 = r3.f72739k0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72739k0 = r4     // Catch: java.lang.Throwable -> L25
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72648f0 = r5
            monitor-enter(r4)
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> L1d
            r2 = 4
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> L1d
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> L3c
            r2 = 8
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> L3c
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> L5b
            r2 = 16
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> L5b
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> L7a
            r2 = 32
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> L7a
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> L95
            r2 = 64
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> L95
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> Lb0
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> Lb0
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> Lcf
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> Lcf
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
            long r5 = r4.f72739k0     // Catch: java.lang.Throwable -> Led
            r2 = 2
            long r5 = r5 | r2
            r4.f72739k0 = r5     // Catch: java.lang.Throwable -> Led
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
            long r2 = r1.f72739k0     // Catch: java.lang.Throwable -> L85
            r4 = 0
            r1.f72739k0 = r4     // Catch: java.lang.Throwable -> L85
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L85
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
            long r2 = r2 & r20
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r15 == 0) goto L4e
            q8.fd r3 = r1.f72738j0
            r3.o0(r7)
        L4e:
            if (r18 == 0) goto L55
            q8.fd r3 = r1.f72738j0
            r3.q0(r10)
        L55:
            if (r2 == 0) goto L5c
            q8.fd r2 = r1.f72738j0
            r2.r0(r12)
        L5c:
            if (r17 == 0) goto L63
            q8.fd r2 = r1.f72738j0
            r2.s0(r9)
        L63:
            if (r14 == 0) goto L6a
            q8.fd r2 = r1.f72738j0
            r2.t0(r6)
        L6a:
            if (r13 == 0) goto L71
            q8.fd r2 = r1.f72738j0
            r2.v0(r0)
        L71:
            if (r19 == 0) goto L78
            q8.fd r0 = r1.f72738j0
            r0.w0(r11)
        L78:
            if (r16 == 0) goto L7f
            q8.fd r0 = r1.f72738j0
            r0.setPosition(r8)
        L7f:
            q8.fd r0 = r1.f72738j0
            r0.m()
            return
        L85:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L85
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72739k0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.fd r4 = r4.f72738j0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 512(0x200, double:2.53E-321)
            r2.f72739k0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.fd r0 = r2.f72738j0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
