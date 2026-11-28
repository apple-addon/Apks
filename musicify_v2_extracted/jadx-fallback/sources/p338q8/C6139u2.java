package p338q8;

/* JADX INFO: renamed from: q8.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6139u2 extends p338q8.AbstractC6122t2 implements U8.b.a {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73595E0 = null;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73596F0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.b f73597A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final U8.b f73598B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final U8.b f73599C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f73600D0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.b f73601y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.b f73602z0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 15
            r0.<init>(r1)
            p338q8.C6139u2.f73595E0 = r0
            java.lang.String r1 = "player_progress_seek_bar"
            java.lang.String r2 = "player_live_radio_seek_bar"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 12
            r3 = 13
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559598(0x7f0d04ae, float:1.8744545E38)
            r4 = 2131559597(0x7f0d04ad, float:1.8744543E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6139u2.f73596F0 = r0
            r1 = 2131364304(0x7f0a09d0, float:1.8348441E38)
            r2 = 14
            r0.put(r1, r2)
            return
    }

    public C6139u2(androidx.databinding.f r22, android.view.View r23) {
            r21 = this;
            r2 = r23
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6139u2.f73595E0
            android.util.SparseIntArray r1 = p338q8.C6139u2.f73596F0
            r3 = 15
            r4 = r22
            java.lang.Object[] r16 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r0 = 6
            r0 = r16[r0]
            r3 = r0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r0 = 13
            r0 = r16[r0]
            q8.nb r0 = (p338q8.AbstractC6030nb) r0
            r1 = 8
            r1 = r16[r1]
            r5 = r1
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r5 = (com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton) r5
            r1 = 3
            r6 = r16[r1]
            com.apple.android.music.common.views.TintableImageView r6 = (com.apple.android.music.common.views.TintableImageView) r6
            r7 = 10
            r7 = r16[r7]
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r8 = 1
            r9 = r16[r8]
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r10 = 4
            r11 = r16[r10]
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r12 = 5
            r13 = r16[r12]
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r14 = 2
            r15 = r16[r14]
            com.apple.android.music.common.views.TintableImageView r15 = (com.apple.android.music.common.views.TintableImageView) r15
            r17 = 11
            r17 = r16[r17]
            com.apple.android.music.common.views.CustomTextView r17 = (com.apple.android.music.common.views.CustomTextView) r17
            r18 = 12
            r18 = r16[r18]
            q8.pb r18 = (p338q8.AbstractC6064pb) r18
            r19 = 9
            r19 = r16[r19]
            android.widget.LinearLayout r19 = (android.widget.LinearLayout) r19
            r20 = 14
            r20 = r16[r20]
            android.widget.ImageView r20 = (android.widget.ImageView) r20
            r20 = 7
            r20 = r16[r20]
            android.widget.ImageView r20 = (android.widget.ImageView) r20
            r1 = r4
            r8 = r9
            r9 = r11
            r10 = r13
            r11 = r15
            r12 = r17
            r13 = r18
            r14 = r19
            r15 = r20
            r4 = r0
            r0 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r3 = -1
            r0.f73600D0 = r3
            java.lang.Class<q8.kb> r1 = p338q8.InterfaceC5979kb.class
            r0.k(r1)
            android.widget.ImageView r1 = r0.f73509X
            r3 = 0
            r1.setTag(r3)
            q8.nb r1 = r0.f73510Y
            if (r1 == 0) goto L86
            r1.l = r0
        L86:
            r1 = 0
            r1 = r16[r1]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1.setTag(r3)
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r1 = r0.f73511Z
            r1.setTag(r3)
            com.apple.android.music.common.views.TintableImageView r1 = r0.f73512a0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f73513b0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f73514c0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f73515d0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f73516e0
            r1.setTag(r3)
            com.apple.android.music.common.views.TintableImageView r1 = r0.f73517f0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f73518g0
            r1.setTag(r3)
            q8.pb r1 = r0.f73519h0
            if (r1 == 0) goto Lbc
            r1.l = r0
        Lbc:
            android.widget.LinearLayout r1 = r0.f73520i0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f73521j0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r2 = 2
            r1.<init>(r0, r2)
            r0.f73601y0 = r1
            U8.b r1 = new U8.b
            r2 = 5
            r1.<init>(r0, r2)
            r0.f73602z0 = r1
            U8.b r1 = new U8.b
            r2 = 3
            r1.<init>(r0, r2)
            r0.f73597A0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f73598B0 = r1
            U8.b r1 = new U8.b
            r2 = 4
            r1.<init>(r0, r2)
            r0.f73599C0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L78
            if (r4 == r0) goto L43
            r1 = 2
            if (r4 == r1) goto L32
            r1 = 3
            if (r4 == r1) goto L21
            r1 = 4
            if (r4 == r1) goto L10
            goto L89
        L10:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L89
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L1e
            r1 = 16
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            return r0
        L1e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            throw r4
        L21:
            q8.pb r6 = (p338q8.AbstractC6064pb) r6
            if (r5 != 0) goto L89
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L2f
            r1 = 8
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            return r0
        L2f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            throw r4
        L32:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L89
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L40
            r1 = 4
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L40
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            return r0
        L40:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            throw r4
        L43:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L54
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L51
            r1 = 2
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L51
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            return r0
        L51:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            throw r4
        L54:
            r4 = 275(0x113, float:3.85E-43)
            if (r5 != r4) goto L66
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L63
            r1 = 131072(0x20000, double:6.4758E-319)
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L63
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            return r0
        L63:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            throw r4
        L66:
            r4 = 326(0x146, float:4.57E-43)
            if (r5 != r4) goto L89
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L75
            r1 = 262144(0x40000, double:1.295163E-318)
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L75
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            return r0
        L75:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            throw r4
        L78:
            q8.nb r6 = (p338q8.AbstractC6030nb) r6
            if (r5 != 0) goto L89
            monitor-enter(r3)
            long r4 = r3.f73600D0     // Catch: java.lang.Throwable -> L86
            r1 = 1
            long r4 = r4 | r1
            r3.f73600D0 = r4     // Catch: java.lang.Throwable -> L86
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L86
            return r0
        L86:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L86
            throw r4
        L89:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r3, int r4) {
            r2 = this;
            r0 = 1
            if (r4 == r0) goto L46
            r0 = 2
            if (r4 == r0) goto L3c
            r0 = 3
            if (r4 == r0) goto L32
            r0 = 4
            android.view.View r1 = r2.f30564d
            if (r4 == r0) goto L1e
            r3 = 5
            if (r4 == r3) goto L12
            goto L4f
        L12:
            com.apple.android.music.player.e1 r2 = r2.f73522k0
            if (r2 == 0) goto L4f
            android.content.Context r2 = r1.getContext()
            com.apple.android.music.player.e1.M0(r2)
            return
        L1e:
            com.apple.android.music.player.e1 r4 = r2.f73522k0
            android.view.View$OnClickListener r2 = r2.f73531t0
            if (r2 != 0) goto L2e
            if (r4 == 0) goto L4f
            android.content.Context r2 = r1.getContext()
            com.apple.android.music.player.e1.L0(r2)
            return
        L2e:
            r2.onClick(r3)
            return
        L32:
            com.apple.android.music.player.e1 r3 = r2.f73522k0
            com.apple.android.music.model.PlaybackItem r2 = r2.f73523l0
            if (r3 == 0) goto L4f
            r3.C0(r2)
            return
        L3c:
            com.apple.android.music.player.e1 r3 = r2.f73522k0
            com.apple.android.music.model.PlaybackItem r2 = r2.f73523l0
            if (r3 == 0) goto L4f
            r3.E0(r2)
            return
        L46:
            com.apple.android.music.player.e1 r3 = r2.f73522k0
            com.apple.android.music.model.PlaybackItem r2 = r2.f73523l0
            if (r3 == 0) goto L4f
            r3.D0(r2)
        L4f:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 42
            if (r1 != r5) goto L1c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73528q0 = r6
            monitor-enter(r4)
            long r5 = r4.f73600D0     // Catch: java.lang.Throwable -> L19
            r2 = 32
            long r5 = r5 | r2
            r4.f73600D0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 279(0x117, float:3.91E-43)
            if (r1 != r5) goto L26
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.s0(r6)
            return r0
        L26:
            r1 = 306(0x132, float:4.29E-43)
            if (r1 != r5) goto L30
            java.lang.String r6 = (java.lang.String) r6
            r4.t0(r6)
            return r0
        L30:
            r1 = 307(0x133, float:4.3E-43)
            if (r1 != r5) goto L3a
            java.lang.String r6 = (java.lang.String) r6
            r4.u0(r6)
            return r0
        L3a:
            r1 = 374(0x176, float:5.24E-43)
            if (r1 != r5) goto L44
            java.lang.Float r6 = (java.lang.Float) r6
            r4.x0(r6)
            return r0
        L44:
            r1 = 40
            if (r1 != r5) goto L5f
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73529r0 = r6
            monitor-enter(r4)
            long r5 = r4.f73600D0     // Catch: java.lang.Throwable -> L5c
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f73600D0 = r5     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L5c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5c
            throw r5
        L5f:
            r1 = 147(0x93, float:2.06E-43)
            if (r1 != r5) goto L69
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.r0(r6)
            return r0
        L69:
            r1 = 330(0x14a, float:4.62E-43)
            if (r1 != r5) goto L73
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            r4.w0(r6)
            return r0
        L73:
            r1 = 453(0x1c5, float:6.35E-43)
            if (r1 != r5) goto L8e
            android.content.res.ColorStateList r6 = (android.content.res.ColorStateList) r6
            r4.f73526o0 = r6
            monitor-enter(r4)
            long r5 = r4.f73600D0     // Catch: java.lang.Throwable -> L8b
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f73600D0 = r5     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8b
            throw r5
        L8e:
            r1 = 92
            if (r1 != r5) goto L98
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            r4.p0(r6)
            return r0
        L98:
            r1 = 325(0x145, float:4.55E-43)
            if (r1 != r5) goto La2
            java.lang.String r6 = (java.lang.String) r6
            r4.v0(r6)
            return r0
        La2:
            r1 = 316(0x13c, float:4.43E-43)
            if (r1 != r5) goto Lbd
            android.content.res.ColorStateList r6 = (android.content.res.ColorStateList) r6
            r4.f73527p0 = r6
            monitor-enter(r4)
            long r5 = r4.f73600D0     // Catch: java.lang.Throwable -> Lba
            r2 = 16384(0x4000, double:8.095E-320)
            long r5 = r5 | r2
            r4.f73600D0 = r5     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lba
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lba:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lba
            throw r5
        Lbd:
            r1 = 91
            if (r1 != r5) goto Lc7
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r0
        Lc7:
            r1 = 324(0x144, float:4.54E-43)
            if (r1 != r5) goto Lce
            java.lang.Integer r6 = (java.lang.Integer) r6
            return r0
        Lce:
            r1 = 95
            if (r1 != r5) goto Ld8
            com.apple.android.music.player.e1 r6 = (com.apple.android.music.player.e1) r6
            r4.q0(r6)
            return r0
        Ld8:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r63 = this;
            r1 = r63
            monitor-enter(r63)
            long r2 = r1.f73600D0     // Catch: java.lang.Throwable -> L530
            r4 = 0
            r1.f73600D0 = r4     // Catch: java.lang.Throwable -> L530
            monitor-exit(r63)     // Catch: java.lang.Throwable -> L530
            java.lang.Integer r0 = r1.f73528q0
            java.lang.String r6 = r1.f73532u0
            java.lang.String r7 = r1.f73533v0
            java.lang.Float r8 = r1.f73535x0
            java.lang.Integer r9 = r1.f73529r0
            java.lang.Boolean r10 = r1.f73530s0
            com.apple.android.music.player.Y0 r11 = r1.f73525n0
            android.content.res.ColorStateList r12 = r1.f73526o0
            com.apple.android.music.model.PlaybackItem r13 = r1.f73523l0
            java.lang.String r14 = r1.f73534w0
            android.content.res.ColorStateList r15 = r1.f73527p0
            r16 = r4
            com.apple.android.music.model.CollectionItemView r4 = r1.f73524m0
            com.apple.android.music.player.e1 r5 = r1.f73522k0
            r18 = 524320(0x80020, double:2.590485E-318)
            long r20 = r2 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            r21 = 0
            r22 = r0
            if (r20 == 0) goto L4c
            int r23 = androidx.databinding.ViewDataBinding.e0(r22)
            if (r23 == 0) goto L3c
            r23 = 1
            goto L3e
        L3c:
            r23 = r21
        L3e:
            if (r20 == 0) goto L4e
            if (r23 == 0) goto L48
            r24 = 134217728(0x8000000, double:6.63123685E-316)
        L45:
            long r2 = r2 | r24
            goto L4e
        L48:
            r24 = 67108864(0x4000000, double:3.3156184E-316)
            goto L45
        L4c:
            r23 = r21
        L4e:
            r24 = 524416(0x80080, double:2.59096E-318)
            long r26 = r2 & r24
            int r20 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r20 == 0) goto L82
            if (r6 != 0) goto L5b
            r6 = 1
            goto L5d
        L5b:
            r6 = r21
        L5d:
            if (r20 == 0) goto L6f
            if (r6 == 0) goto L69
            r26 = 2199056809984(0x20002000000, double:1.0864784230663E-311)
        L66:
            long r2 = r2 | r26
            goto L6f
        L69:
            r26 = 1099528404992(0x10001000000, double:5.43239211533E-312)
            goto L66
        L6f:
            r20 = 8
            if (r6 == 0) goto L76
            r26 = r21
            goto L78
        L76:
            r26 = r20
        L78:
            if (r6 == 0) goto L7b
            goto L7d
        L7b:
            r20 = r21
        L7d:
            r6 = r20
            r0 = r26
            goto L85
        L82:
            r0 = r21
            r6 = r0
        L85:
            r26 = 524800(0x80200, double:2.592857E-318)
            long r28 = r2 & r26
            int r28 = (r28 > r16 ? 1 : (r28 == r16 ? 0 : -1))
            if (r28 == 0) goto La1
            if (r8 != 0) goto L93
            r29 = 1
            goto L95
        L93:
            r29 = r21
        L95:
            if (r28 == 0) goto La3
            if (r29 == 0) goto L9e
            r30 = 562949953421312(0x2000000000000, double:2.781342323134E-309)
        L9b:
            long r2 = r2 | r30
            goto La3
        L9e:
            r30 = 281474976710656(0x1000000000000, double:1.390671161567E-309)
            goto L9b
        La1:
            r29 = r21
        La3:
            r30 = 525312(0x80400, double:2.595386E-318)
            long r32 = r2 & r30
            int r28 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            if (r28 == 0) goto Lc5
            int r32 = androidx.databinding.ViewDataBinding.e0(r9)
            if (r32 == 0) goto Lb5
            r32 = 1
            goto Lb7
        Lb5:
            r32 = r21
        Lb7:
            if (r28 == 0) goto Lc7
            if (r32 == 0) goto Lc1
            r33 = 536870912(0x20000000, double:2.65249474E-315)
        Lbe:
            long r2 = r2 | r33
            goto Lc7
        Lc1:
            r33 = 268435456(0x10000000, double:1.32624737E-315)
            goto Lbe
        Lc5:
            r32 = r21
        Lc7:
            r33 = 526340(0x80804, double:2.600465E-318)
            long r35 = r2 & r33
            int r28 = (r35 > r16 ? 1 : (r35 == r16 ? 0 : -1))
            r35 = 17592186044416(0x100000000000, double:8.691694759794E-311)
            if (r28 == 0) goto Le8
            boolean r10 = androidx.databinding.ViewDataBinding.f0(r10)
            if (r28 == 0) goto Lea
            if (r10 == 0) goto Le5
            r37 = 35184372088832(0x200000000000, double:1.73833895195875E-310)
            long r2 = r2 | r37
            goto Lea
        Le5:
            long r2 = r2 | r35
            goto Lea
        Le8:
            r10 = r21
        Lea:
            r37 = 917526(0xe0016, double:4.53318E-318)
            long r37 = r2 & r37
            int r28 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            r37 = 917506(0xe0002, double:4.53308E-318)
            r39 = 655362(0xa0002, double:3.23792E-318)
            if (r28 == 0) goto L13a
            long r41 = r2 & r37
            int r28 = (r41 > r16 ? 1 : (r41 == r16 ? 0 : -1))
            if (r28 == 0) goto L13a
            r41 = r2
            if (r11 == 0) goto L108
            int r2 = r11.f46307d
            boolean r3 = r11.f46304a
            goto L10b
        L108:
            r2 = r21
            r3 = r2
        L10b:
            long r43 = r41 & r39
            int r28 = (r43 > r16 ? 1 : (r43 == r16 ? 0 : -1))
            if (r28 == 0) goto L121
            if (r3 == 0) goto L11b
            r43 = 8796093022208(0x80000000000, double:4.345847379897E-311)
        L118:
            long r41 = r41 | r43
            goto L121
        L11b:
            r43 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            goto L118
        L121:
            long r43 = r41 & r39
            int r28 = (r43 > r16 ? 1 : (r43 == r16 ? 0 : -1))
            if (r28 == 0) goto L135
            if (r3 == 0) goto L12c
            r28 = 4
            goto L12e
        L12c:
            r28 = r21
        L12e:
            r62 = r28
            r28 = r3
            r3 = r62
            goto L141
        L135:
            r28 = r3
            r3 = r21
            goto L141
        L13a:
            r41 = r2
            r2 = r21
            r3 = r2
            r28 = r3
        L141:
            r43 = 528384(0x81000, double:2.610564E-318)
            long r45 = r41 & r43
            int r45 = (r45 > r16 ? 1 : (r45 == r16 ? 0 : -1))
            if (r45 == 0) goto L163
            if (r12 != 0) goto L14f
            r46 = 1
            goto L151
        L14f:
            r46 = r21
        L151:
            if (r45 == 0) goto L165
            if (r46 == 0) goto L15d
            r47 = 42951770112(0xa00200000, double:2.12209940404E-313)
        L15a:
            long r41 = r41 | r47
            goto L165
        L15d:
            r47 = 21475885056(0x500100000, double:1.061049702E-313)
            goto L15a
        L163:
            r46 = r21
        L165:
            r47 = 524310(0x80016, double:2.590436E-318)
            long r49 = r41 & r47
            int r45 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            r49 = 70368744177664(0x400000000000, double:3.4766779039175E-310)
            r51 = 524292(0x80004, double:2.590347E-318)
            r53 = 0
            if (r45 == 0) goto L19d
            long r54 = r41 & r51
            int r45 = (r54 > r16 ? 1 : (r54 == r16 ? 0 : -1))
            if (r45 == 0) goto L19d
            if (r13 == 0) goto L185
            java.lang.String r54 = r13.getId()
            goto L187
        L185:
            r54 = r53
        L187:
            if (r54 == 0) goto L18c
            r54 = 1
            goto L18e
        L18c:
            r54 = r21
        L18e:
            if (r45 == 0) goto L19f
            if (r54 == 0) goto L19a
            r55 = 140737488355328(0x800000000000, double:6.953355807835E-310)
            long r41 = r41 | r55
            goto L19f
        L19a:
            long r41 = r41 | r49
            goto L19f
        L19d:
            r54 = r21
        L19f:
            r55 = 540672(0x84000, double:2.671275E-318)
            long r57 = r41 & r55
            int r45 = (r57 > r16 ? 1 : (r57 == r16 ? 0 : -1))
            if (r45 == 0) goto L1bf
            if (r15 != 0) goto L1ad
            r57 = 1
            goto L1af
        L1ad:
            r57 = r21
        L1af:
            if (r45 == 0) goto L1c1
            if (r57 == 0) goto L1bb
            r58 = 2155872256(0x80800000, double:1.0651424185E-314)
        L1b8:
            long r41 = r41 | r58
            goto L1c1
        L1bb:
            r58 = 1077936128(0x40400000, double:5.325712093E-315)
            goto L1b8
        L1bf:
            r57 = r21
        L1c1:
            long r58 = r41 & r43
            int r45 = (r58 > r16 ? 1 : (r58 == r16 ? 0 : -1))
            if (r45 == 0) goto L206
            r45 = r8
            if (r46 == 0) goto L1db
            com.apple.android.music.common.views.TintableImageView r8 = r1.f73512a0
            android.content.Context r8 = r8.getContext()
            r59 = r9
            r9 = 2131100613(0x7f0603c5, float:1.7813612E38)
            android.content.res.ColorStateList r8 = p235l2.a.b(r8, r9)
            goto L1e1
        L1db:
            r59 = r9
            r9 = 2131100613(0x7f0603c5, float:1.7813612E38)
            r8 = r12
        L1e1:
            if (r46 == 0) goto L1f3
            android.widget.ImageView r9 = r1.f73514c0
            android.content.Context r9 = r9.getContext()
            r60 = r8
            r8 = 2131100613(0x7f0603c5, float:1.7813612E38)
            android.content.res.ColorStateList r9 = p235l2.a.b(r9, r8)
            goto L1f7
        L1f3:
            r60 = r8
            r8 = r9
            r9 = r12
        L1f7:
            if (r46 == 0) goto L203
            com.apple.android.music.common.views.TintableImageView r12 = r1.f73517f0
            android.content.Context r12 = r12.getContext()
            android.content.res.ColorStateList r12 = p235l2.a.b(r12, r8)
        L203:
            r8 = r60
            goto L20e
        L206:
            r45 = r8
            r59 = r9
            r8 = r53
            r9 = r8
            r12 = r9
        L20e:
            long r60 = r41 & r55
            int r46 = (r60 > r16 ? 1 : (r60 == r16 ? 0 : -1))
            if (r46 == 0) goto L248
            r46 = r10
            if (r57 == 0) goto L228
            android.widget.ImageView r10 = r1.f73516e0
            android.content.Context r10 = r10.getContext()
            r60 = r15
            r15 = 2131100618(0x7f0603ca, float:1.7813623E38)
            android.content.res.ColorStateList r10 = p235l2.a.b(r10, r15)
            goto L22f
        L228:
            r60 = r15
            r15 = 2131100618(0x7f0603ca, float:1.7813623E38)
            r10 = r60
        L22f:
            if (r57 == 0) goto L241
            android.widget.ImageView r15 = r1.f73515d0
            android.content.Context r15 = r15.getContext()
            r57 = r10
            r10 = 2131100618(0x7f0603ca, float:1.7813623E38)
            android.content.res.ColorStateList r15 = p235l2.a.b(r15, r10)
            goto L245
        L241:
            r57 = r10
            r15 = r60
        L245:
            r10 = r57
            goto L24d
        L248:
            r46 = r10
            r10 = r53
            r15 = r10
        L24d:
            long r57 = r41 & r18
            int r57 = (r57 > r16 ? 1 : (r57 == r16 ? 0 : -1))
            if (r57 == 0) goto L274
            if (r23 == 0) goto L262
            int r22 = r22.intValue()
            r23 = r22
            r22 = r5
            r5 = r23
            r23 = r14
            goto L26f
        L262:
            r22 = r5
            android.widget.ImageView r5 = r1.f73521j0
            r23 = r14
            r14 = 2131100624(0x7f0603d0, float:1.7813635E38)
            int r5 = androidx.databinding.ViewDataBinding.p(r5, r14)
        L26f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L27a
        L274:
            r22 = r5
            r23 = r14
            r5 = r53
        L27a:
            long r57 = r41 & r30
            int r14 = (r57 > r16 ? 1 : (r57 == r16 ? 0 : -1))
            if (r14 == 0) goto L299
            if (r32 == 0) goto L289
            int r14 = r59.intValue()
            r32 = r5
            goto L294
        L289:
            android.widget.ImageView r14 = r1.f73509X
            r32 = r5
            r5 = 2131100734(0x7f06043e, float:1.7813858E38)
            int r14 = androidx.databinding.ViewDataBinding.p(r14, r5)
        L294:
            java.lang.Integer r53 = java.lang.Integer.valueOf(r14)
            goto L29b
        L299:
            r32 = r5
        L29b:
            long r49 = r41 & r49
            int r5 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            if (r5 == 0) goto L2b0
            if (r13 == 0) goto L2a8
            long r49 = r13.getPersistentId()
            goto L2aa
        L2a8:
            r49 = r16
        L2aa:
            int r5 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            if (r5 == 0) goto L2b0
            r5 = 1
            goto L2b2
        L2b0:
            r5 = r21
        L2b2:
            long r49 = r41 & r35
            int r14 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            r49 = 2251799813685248(0x8000000000000, double:1.1125369292536007E-308)
            if (r14 == 0) goto L2d9
            if (r14 == 0) goto L2d9
            gc.d r14 = p144gc.d.d()
            r57 = r5
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            r14.getClass()
            boolean r5 = p144gc.d.c(r5)
            if (r5 != 0) goto L2d4
            long r41 = r41 | r49
            goto L2db
        L2d4:
            r58 = 1125899906842624(0x4000000000000, double:5.562684646268003E-309)
            long r41 = r41 | r58
            goto L2db
        L2d9:
            r57 = r5
        L2db:
            long r58 = r41 & r26
            int r5 = (r58 > r16 ? 1 : (r58 == r16 ? 0 : -1))
            if (r5 == 0) goto L2f6
            if (r29 == 0) goto L2f1
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r14 = 2131166490(0x7f07051a, float:1.7947227E38)
            float r5 = r5.getDimension(r14)
            goto L2f7
        L2f1:
            float r5 = r45.floatValue()
            goto L2f7
        L2f6:
            r5 = 0
        L2f7:
            long r58 = r41 & r51
            int r14 = (r58 > r16 ? 1 : (r58 == r16 ? 0 : -1))
            if (r14 == 0) goto L304
            if (r54 == 0) goto L301
            r57 = 1
        L301:
            r14 = r57
            goto L306
        L304:
            r14 = r21
        L306:
            long r49 = r41 & r49
            int r29 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            if (r29 == 0) goto L313
            if (r13 == 0) goto L313
            boolean r29 = r13.hasOfflineLyrics()
            goto L315
        L313:
            r29 = r21
        L315:
            long r49 = r41 & r35
            int r45 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            r49 = 137438953472(0x2000000000, double:6.7903865311E-313)
            if (r45 == 0) goto L374
            gc.d r54 = p144gc.d.d()
            r57 = r5
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            r54.getClass()
            boolean r5 = p144gc.d.c(r5)
            if (r5 != 0) goto L336
            goto L338
        L336:
            r29 = r21
        L338:
            if (r45 == 0) goto L34a
            if (r29 == 0) goto L344
            r58 = 549755813888(0x8000000000, double:2.716154612436E-312)
        L341:
            long r41 = r41 | r58
            goto L34a
        L344:
            r58 = 274877906944(0x4000000000, double:1.35807730622E-312)
            goto L341
        L34a:
            if (r29 == 0) goto L34e
            r5 = 1
            goto L361
        L34e:
            gc.d r5 = p144gc.d.d()
            r29 = r5
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            r29.getClass()
            boolean r5 = p144gc.d.c(r5)
        L361:
            long r58 = r41 & r35
            int r29 = (r58 > r16 ? 1 : (r58 == r16 ? 0 : -1))
            if (r29 == 0) goto L378
            if (r5 == 0) goto L36c
            long r41 = r41 | r49
            goto L378
        L36c:
            r58 = 68719476736(0x1000000000, double:3.39519326554E-313)
            long r41 = r41 | r58
            goto L378
        L374:
            r57 = r5
            r5 = r21
        L378:
            long r49 = r41 & r49
            int r29 = (r49 > r16 ? 1 : (r49 == r16 ? 0 : -1))
            if (r29 == 0) goto L383
            boolean r29 = com.apple.android.music.player.f1.i(r13)
            goto L385
        L383:
            r29 = r21
        L385:
            long r35 = r41 & r35
            int r35 = (r35 > r16 ? 1 : (r35 == r16 ? 0 : -1))
            if (r35 == 0) goto L38e
            if (r5 == 0) goto L38e
            goto L390
        L38e:
            r29 = r21
        L390:
            long r33 = r41 & r33
            int r5 = (r33 > r16 ? 1 : (r33 == r16 ? 0 : -1))
            if (r5 == 0) goto L39d
            if (r46 == 0) goto L39b
            r21 = 1
            goto L39d
        L39b:
            r21 = r29
        L39d:
            r29 = r5
            r5 = r21
            long r30 = r41 & r30
            int r21 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            r30 = r5
            r5 = 21
            if (r21 == 0) goto L3bf
            r21 = r10
            int r10 = androidx.databinding.ViewDataBinding.f30553L
            if (r10 < r5) goto L3c1
            android.widget.ImageView r10 = r1.f73509X
            int r31 = r53.intValue()
            android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r31)
            r10.setImageTintList(r5)
            goto L3c1
        L3bf:
            r21 = r10
        L3c1:
            long r26 = r41 & r26
            int r5 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r5 == 0) goto L3d9
            q8.nb r5 = r1.f73510Y
            java.lang.Float r10 = java.lang.Float.valueOf(r57)
            r5.o0(r10)
            q8.pb r5 = r1.f73519h0
            java.lang.Float r10 = java.lang.Float.valueOf(r57)
            r5.p0(r10)
        L3d9:
            r26 = 524290(0x80002, double:2.590337E-318)
            long r26 = r41 & r26
            int r5 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r5 == 0) goto L3ec
            q8.nb r5 = r1.f73510Y
            r5.p0(r11)
            q8.pb r5 = r1.f73519h0
            r5.q0(r11)
        L3ec:
            long r24 = r41 & r24
            int r5 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            if (r5 == 0) goto L401
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r5 = r1.f73511Z
            r5.setVisibility(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73518g0
            r0.setVisibility(r6)
            android.widget.LinearLayout r0 = r1.f73520i0
            r0.setVisibility(r6)
        L401:
            r5 = 524288(0x80000, double:2.590327E-318)
            long r5 = r41 & r5
            int r0 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r0 == 0) goto L42d
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73512a0
            U8.b r5 = r1.f73597A0
            r0.setOnClickListener(r5)
            android.widget.ImageView r0 = r1.f73514c0
            U8.b r5 = r1.f73598B0
            r0.setOnClickListener(r5)
            android.widget.ImageView r0 = r1.f73515d0
            U8.b r5 = r1.f73599C0
            r0.setOnClickListener(r5)
            android.widget.ImageView r0 = r1.f73516e0
            U8.b r5 = r1.f73602z0
            r0.setOnClickListener(r5)
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73517f0
            U8.b r5 = r1.f73601y0
            r0.setOnClickListener(r5)
        L42d:
            long r5 = r41 & r43
            int r0 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r0 == 0) goto L448
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 21
            if (r0 < r5) goto L448
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73512a0
            r0.setImageTintList(r8)
            android.widget.ImageView r0 = r1.f73514c0
            r0.setImageTintList(r9)
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73517f0
            r0.setImageTintList(r12)
        L448:
            long r5 = r41 & r39
            int r0 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r0 == 0) goto L458
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73512a0
            r0.setVisibility(r3)
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73517f0
            r0.setVisibility(r3)
        L458:
            long r5 = r41 & r47
            int r0 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r0 == 0) goto L478
            androidx.databinding.f r0 = r1.f30570k
            q8.kb r0 = r0.o()
            com.apple.android.music.common.views.TintableImageView r3 = r1.f73512a0
            com.apple.android.music.player.E0 r0 = (com.apple.android.music.player.E0) r0
            r0.Q(r3, r11, r13, r4)
            androidx.databinding.f r0 = r1.f30570k
            q8.kb r0 = r0.o()
            com.apple.android.music.common.views.TintableImageView r3 = r1.f73517f0
            com.apple.android.music.player.E0 r0 = (com.apple.android.music.player.E0) r0
            r0.Q(r3, r11, r13, r4)
        L478:
            r3 = 524544(0x80100, double:2.59159E-318)
            long r3 = r41 & r3
            int r0 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r0 == 0) goto L486
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73513b0
            I2.e.a(r0, r7)
        L486:
            long r3 = r41 & r51
            int r0 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r0 == 0) goto L491
            android.widget.ImageView r0 = r1.f73514c0
            r0.setEnabled(r14)
        L491:
            long r3 = r41 & r37
            int r0 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r0 == 0) goto L4cb
            android.widget.ImageView r0 = r1.f73514c0
            if (r2 != 0) goto L49c
            goto L4cb
        L49c:
            r3 = 1
            if (r2 != r3) goto L4af
            if (r28 == 0) goto L4a8
            r2 = 2131232289(0x7f080621, float:1.8080683E38)
            r3 = 2132019923(0x7f140ad3, float:1.9678195E38)
            goto L4b5
        L4a8:
            r2 = 2131232276(0x7f080614, float:1.8080657E38)
            r3 = 2132019127(0x7f1407b7, float:1.967658E38)
            goto L4b5
        L4af:
            r2 = 2131232277(0x7f080615, float:1.8080659E38)
            r3 = 2132019153(0x7f1407d1, float:1.9676633E38)
        L4b5:
            android.content.Context r4 = r0.getContext()
            android.graphics.drawable.Drawable r2 = r4.getDrawable(r2)
            r0.setImageDrawable(r2)
            android.content.res.Resources r2 = r0.getResources()
            java.lang.String r2 = r2.getString(r3)
            r0.setContentDescription(r2)
        L4cb:
            long r2 = r41 & r55
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L4e3
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 21
            if (r0 < r5) goto L4e3
            android.widget.ImageView r0 = r1.f73515d0
            r0.setImageTintList(r15)
            android.widget.ImageView r0 = r1.f73516e0
            r2 = r21
            r0.setImageTintList(r2)
        L4e3:
            if (r29 == 0) goto L4ec
            android.widget.ImageView r0 = r1.f73515d0
            r2 = r30
            r0.setEnabled(r2)
        L4ec:
            r2 = 532480(0x82000, double:2.6308E-318)
            long r2 = r41 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L4fc
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73518g0
            r2 = r23
            I2.e.a(r0, r2)
        L4fc:
            r2 = 589824(0x90000, double:2.91412E-318)
            long r2 = r41 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L50c
            q8.pb r0 = r1.f73519h0
            r2 = r22
            r0.o0(r2)
        L50c:
            long r2 = r41 & r18
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L525
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 21
            if (r0 < r5) goto L525
            android.widget.ImageView r0 = r1.f73521j0
            int r2 = r32.intValue()
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r0.setImageTintList(r2)
        L525:
            q8.pb r0 = r1.f73519h0
            r0.m()
            q8.nb r0 = r1.f73510Y
            r0.m()
            return
        L530:
            r0 = move-exception
            monitor-exit(r63)     // Catch: java.lang.Throwable -> L530
            throw r0
    }

    @Override // p338q8.AbstractC6122t2
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 4
            r4.n0(r0, r5)
            r4.f73524m0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L18
            r2 = 16
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 91
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC6122t2
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f73523l0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6122t2
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f73522k0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L15
            r2 = 65536(0x10000, double:3.2379E-319)
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L15
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L15
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L15:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L15
            throw r5
    }

    @Override // p338q8.AbstractC6122t2
    public final void r0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73530s0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L14
            r2 = 2048(0x800, double:1.012E-320)
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 147(0x93, float:2.06E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6122t2
    public final void s0(android.view.View.OnClickListener r5) {
            r4 = this;
            r4.f73531t0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 279(0x117, float:3.91E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6122t2
    public final void t0(java.lang.String r5) {
            r4 = this;
            r4.f73532u0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 306(0x132, float:4.29E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6122t2
    public final void u0(java.lang.String r5) {
            r4 = this;
            r4.f73533v0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 307(0x133, float:4.3E-43)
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
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> Lc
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
            q8.pb r0 = r4.f73519h0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.nb r4 = r4.f73510Y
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

    @Override // p338q8.AbstractC6122t2
    public final void v0(java.lang.String r5) {
            r4 = this;
            r4.f73534w0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L14
            r2 = 8192(0x2000, double:4.0474E-320)
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 325(0x145, float:4.55E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6122t2
    public final void w0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 1
            r4.n0(r0, r5)
            r4.f73525n0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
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
            r0 = 524288(0x80000, double:2.590327E-318)
            r2.f73600D0 = r0     // Catch: java.lang.Throwable -> L15
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            q8.pb r0 = r2.f73519h0
            r0.x()
            q8.nb r0 = r2.f73510Y
            r0.x()
            r2.b0()
            return
        L15:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // p338q8.AbstractC6122t2
    public final void x0(java.lang.Float r5) {
            r4 = this;
            r4.f73535x0 = r5
            monitor-enter(r4)
            long r0 = r4.f73600D0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f73600D0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 374(0x176, float:5.24E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }
}
