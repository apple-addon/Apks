package p338q8;

/* JADX INFO: renamed from: q8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5917h extends p338q8.AbstractC5900g {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72493k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72494l0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72495j0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 8
            r0.<init>(r1)
            p338q8.C5917h.f72493k0 = r0
            java.lang.String r1 = "small_list_h_item_centered"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1}
            r2 = 2
            r3 = 3
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560268(0x7f0d074c, float:1.8745903E38)
            int[] r3 = new int[]{r3, r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5917h.f72494l0 = r0
            r1 = 2131361941(0x7f0a0095, float:1.8343649E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131361940(0x7f0a0094, float:1.8343647E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131361933(0x7f0a008d, float:1.8343632E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131361937(0x7f0a0091, float:1.834364E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L3f
            if (r4 == r0) goto L2e
            r1 = 2
            if (r4 == r1) goto L1d
            r1 = 3
            if (r4 == r1) goto Lc
            goto L50
        Lc:
            q8.Ld r6 = (p338q8.Ld) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72495j0     // Catch: java.lang.Throwable -> L1a
            r1 = 8
            long r4 = r4 | r1
            r3.f72495j0 = r4     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
        L1d:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72495j0     // Catch: java.lang.Throwable -> L2b
            r1 = 4
            long r4 = r4 | r1
            r3.f72495j0 = r4     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            return r0
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L2e:
            q8.Ld r6 = (p338q8.Ld) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72495j0     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            long r4 = r4 | r1
            r3.f72495j0 = r4     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            return r0
        L3c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r4
        L3f:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72495j0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            long r4 = r4 | r1
            r3.f72495j0 = r4     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            return r0
        L4d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r4
        L50:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 322(0x142, float:4.51E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.q0(r3)
            return r1
        Lf:
            r0 = 95
            if (r0 != r3) goto L19
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.o0(r4)
            return r1
        L19:
            r0 = 321(0x141, float:4.5E-43)
            if (r0 != r3) goto L23
            java.util.List r4 = (java.util.List) r4
            r2.p0(r4)
            return r1
        L23:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f72495j0     // Catch: java.lang.Throwable -> L9a
            r4 = 0
            r1.f72495j0 = r4     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L9a
            int r0 = r1.f72399g0
            com.apple.android.music.common.R0 r6 = r1.f72400h0
            java.util.List<com.apple.android.music.model.CollectionItemView> r7 = r1.f72398f0
            r8 = 144(0x90, double:7.1E-322)
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L1b
            int r10 = r0 + 1
            goto L1c
        L1b:
            r10 = r9
        L1c:
            r11 = 160(0xa0, double:7.9E-322)
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 197(0xc5, double:9.73E-322)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 196(0xc4, double:9.7E-322)
            r15 = 193(0xc1, double:9.54E-322)
            r17 = 0
            if (r12 == 0) goto L60
            long r18 = r2 & r15
            int r12 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r12 == 0) goto L44
            if (r7 == 0) goto L3e
            r12 = 1
            java.lang.Object r12 = androidx.databinding.ViewDataBinding.t(r12, r7)
            com.apple.android.music.model.CollectionItemView r12 = (com.apple.android.music.model.CollectionItemView) r12
            goto L40
        L3e:
            r12 = r17
        L40:
            r1.n0(r9, r12)
            goto L46
        L44:
            r12 = r17
        L46:
            long r18 = r2 & r13
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r18 == 0) goto L5d
            if (r7 == 0) goto L56
            java.lang.Object r7 = androidx.databinding.ViewDataBinding.t(r9, r7)
            r17 = r7
            com.apple.android.music.model.CollectionItemView r17 = (com.apple.android.music.model.CollectionItemView) r17
        L56:
            r7 = r17
            r9 = 2
            r1.n0(r9, r7)
            goto L63
        L5d:
            r7 = r17
            goto L63
        L60:
            r7 = r17
            r12 = r7
        L63:
            long r13 = r13 & r2
            int r9 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r9 == 0) goto L6d
            q8.Ld r9 = r1.f72392Z
            r9.o0(r7)
        L6d:
            if (r11 == 0) goto L79
            q8.Ld r7 = r1.f72392Z
            r7.p0(r6)
            q8.Ld r7 = r1.f72393a0
            r7.p0(r6)
        L79:
            if (r8 == 0) goto L85
            q8.Ld r6 = r1.f72392Z
            r6.setPosition(r0)
            q8.Ld r0 = r1.f72393a0
            r0.setPosition(r10)
        L85:
            long r2 = r2 & r15
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L8f
            q8.Ld r0 = r1.f72393a0
            r0.o0(r12)
        L8f:
            q8.Ld r0 = r1.f72392Z
            r0.m()
            q8.Ld r0 = r1.f72393a0
            r0.m()
            return
        L9a:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L9a
            throw r0
    }

    @Override // p338q8.AbstractC5900g
    public final void o0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f72400h0 = r5
            monitor-enter(r4)
            long r0 = r4.f72495j0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f72495j0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5900g
    public final void p0(java.util.List<com.apple.android.music.model.CollectionItemView> r5) {
            r4 = this;
            r4.f72398f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72495j0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f72495j0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 321(0x141, float:4.5E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5900g
    public final void q0(int r5) {
            r4 = this;
            r4.f72399g0 = r5
            monitor-enter(r4)
            long r0 = r4.f72495j0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72495j0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 322(0x142, float:4.51E-43)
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
            long r0 = r4.f72495j0     // Catch: java.lang.Throwable -> Lc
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
            q8.Ld r0 = r4.f72392Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Ld r4 = r4.f72393a0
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72495j0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ld r0 = r2.f72392Z
            r0.x()
            q8.Ld r0 = r2.f72393a0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
