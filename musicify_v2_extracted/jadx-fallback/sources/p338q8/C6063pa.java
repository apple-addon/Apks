package p338q8;

/* JADX INFO: renamed from: q8.pa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6063pa extends p338q8.AbstractC6046oa {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73198m0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73199n0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f73200l0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 9
            r0.<init>(r1)
            p338q8.C6063pa.f73198m0 = r0
            java.lang.String r1 = "layout_currently_playing_header"
            java.lang.String r2 = "layout_player_buttons"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 2
            r3 = 3
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559404(0x7f0d03ec, float:1.8744151E38)
            r4 = 2131559407(0x7f0d03ef, float:1.8744157E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "constraint_player_media_controls"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131558881(0x7f0d01e1, float:1.874309E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6063pa.f73199n0 = r0
            r1 = 2131364439(0x7f0a0a57, float:1.8348715E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364440(0x7f0a0a58, float:1.8348717E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364152(0x7f0a0938, float:1.8348133E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364121(0x7f0a0919, float:1.834807E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L67
            if (r4 == r0) goto L56
            r1 = 2
            if (r4 == r1) goto L45
            r1 = 3
            if (r4 == r1) goto L34
            r1 = 4
            if (r4 == r1) goto L23
            r1 = 5
            if (r4 == r1) goto L12
            goto L78
        L12:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f73200l0     // Catch: java.lang.Throwable -> L20
            r1 = 32
            long r4 = r4 | r1
            r3.f73200l0 = r4     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            return r0
        L20:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r4
        L23:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f73200l0     // Catch: java.lang.Throwable -> L31
            r1 = 16
            long r4 = r4 | r1
            r3.f73200l0 = r4     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            return r0
        L31:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r4
        L34:
            q8.t2 r6 = (p338q8.AbstractC6122t2) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f73200l0     // Catch: java.lang.Throwable -> L42
            r1 = 8
            long r4 = r4 | r1
            r3.f73200l0 = r4     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            return r0
        L42:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r4
        L45:
            q8.d8 r6 = (p338q8.AbstractC5858d8) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f73200l0     // Catch: java.lang.Throwable -> L53
            r1 = 4
            long r4 = r4 | r1
            r3.f73200l0 = r4     // Catch: java.lang.Throwable -> L53
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L53
            return r0
        L53:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L53
            throw r4
        L56:
            q8.h8 r6 = (p338q8.AbstractC5926h8) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f73200l0     // Catch: java.lang.Throwable -> L64
            r1 = 2
            long r4 = r4 | r1
            r3.f73200l0 = r4     // Catch: java.lang.Throwable -> L64
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L64
            return r0
        L64:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L64
            throw r4
        L67:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f73200l0     // Catch: java.lang.Throwable -> L75
            r1 = 1
            long r4 = r4 | r1
            r3.f73200l0 = r4     // Catch: java.lang.Throwable -> L75
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            return r0
        L75:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            throw r4
        L78:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 330(0x14a, float:4.62E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.r0(r4)
            return r1
        Lb:
            r0 = 95
            if (r0 != r3) goto L15
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L15:
            r0 = 91
            if (r0 != r3) goto L1f
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L1f:
            r0 = 92
            if (r0 != r3) goto L29
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L29:
            r0 = 21
            if (r0 != r3) goto L33
            java.lang.String r4 = (java.lang.String) r4
            r2.setArtistId(r4)
            return r1
        L33:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f73200l0     // Catch: java.lang.Throwable -> L77
            r2 = 0
            r15.f73200l0 = r2     // Catch: java.lang.Throwable -> L77
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L77
            com.apple.android.music.player.Y0 r4 = r15.f73146j0
            com.apple.android.music.player.e1 r5 = r15.f73143g0
            com.apple.android.music.model.CollectionItemView r6 = r15.f73145i0
            com.apple.android.music.model.PlaybackItem r7 = r15.f73144h0
            java.lang.String r8 = r15.f73147k0
            r9 = 257(0x101, double:1.27E-321)
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 320(0x140, double:1.58E-321)
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 272(0x110, double:1.344E-321)
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r12 = 288(0x120, double:1.423E-321)
            long r12 = r12 & r0
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r13 = 384(0x180, double:1.897E-321)
            long r0 = r0 & r13
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 == 0) goto L37
            q8.d8 r1 = r15.f73136Z
            r1.o0(r6)
            q8.t2 r1 = r15.f73138b0
            r1.o0(r6)
        L37:
            if (r12 == 0) goto L43
            q8.d8 r1 = r15.f73136Z
            r1.p0(r7)
            q8.t2 r1 = r15.f73138b0
            r1.p0(r7)
        L43:
            if (r10 == 0) goto L54
            q8.d8 r1 = r15.f73136Z
            r1.q0(r5)
            q8.h8 r1 = r15.f73137a0
            r1.o0(r5)
            q8.t2 r1 = r15.f73138b0
            r1.q0(r5)
        L54:
            if (r0 == 0) goto L5b
            q8.d8 r0 = r15.f73136Z
            r0.setArtistId(r8)
        L5b:
            if (r9 == 0) goto L67
            q8.h8 r0 = r15.f73137a0
            r0.p0(r4)
            q8.t2 r0 = r15.f73138b0
            r0.w0(r4)
        L67:
            q8.d8 r0 = r15.f73136Z
            r0.m()
            q8.h8 r0 = r15.f73137a0
            r0.m()
            q8.t2 r15 = r15.f73138b0
            r15.m()
            return
        L77:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L77
            throw r0
    }

    @Override // p338q8.AbstractC6046oa
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 4
            r4.n0(r0, r5)
            r4.f73145i0 = r5
            monitor-enter(r4)
            long r0 = r4.f73200l0     // Catch: java.lang.Throwable -> L18
            r2 = 16
            long r0 = r0 | r2
            r4.f73200l0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6046oa
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 5
            r4.n0(r0, r5)
            r4.f73144h0 = r5
            monitor-enter(r4)
            long r0 = r4.f73200l0     // Catch: java.lang.Throwable -> L18
            r2 = 32
            long r0 = r0 | r2
            r4.f73200l0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6046oa
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f73143g0 = r5
            monitor-enter(r4)
            long r0 = r4.f73200l0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f73200l0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6046oa
    public final void r0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73146j0 = r5
            monitor-enter(r4)
            long r0 = r4.f73200l0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73200l0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6046oa
    public final void setArtistId(java.lang.String r5) {
            r4 = this;
            r4.f73147k0 = r5
            monitor-enter(r4)
            long r0 = r4.f73200l0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f73200l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 21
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
            long r0 = r4.f73200l0     // Catch: java.lang.Throwable -> Lc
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
            q8.d8 r0 = r4.f73136Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.h8 r0 = r4.f73137a0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.t2 r4 = r4.f73138b0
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f73200l0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.d8 r0 = r2.f73136Z
            r0.x()
            q8.h8 r0 = r2.f73137a0
            r0.x()
            q8.t2 r0 = r2.f73138b0
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
