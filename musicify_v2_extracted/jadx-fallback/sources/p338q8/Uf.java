package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Uf extends p338q8.Tf {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71284i0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71285h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Uf.f71284i0 = r0
            r1 = 2131364676(0x7f0a0b44, float:1.8349196E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131361985(0x7f0a00c1, float:1.8343738E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362571(0x7f0a030b, float:1.8344926E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71207c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71285h0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f71285h0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f71209e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71285h0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f71285h0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 9
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f71210f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71285h0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f71285h0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L6d
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71211g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71285h0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f71285h0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L88
            java.lang.String r6 = (java.lang.String) r6
            r4.f71208d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71285h0     // Catch: java.lang.Throwable -> L85
            r2 = 16
            long r5 = r5 | r2
            r4.f71285h0 = r5     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L85:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r5
        L88:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f71285h0     // Catch: java.lang.Throwable -> Lb1
            r4 = 0
            r1.f71285h0 = r4     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r8 = r1.f71207c0
            java.lang.String r0 = r1.f71209e0
            java.lang.String r6 = r1.f71210f0
            java.lang.Integer r7 = r1.f71211g0
            java.lang.String r9 = r1.f71208d0
            r10 = 41
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r17 = 0
            if (r12 == 0) goto L24
            int r7 = androidx.databinding.ViewDataBinding.e0(r7)
            r15 = r7
            goto L26
        L24:
            r15 = r17
        L26:
            r18 = 32
            long r12 = r2 & r18
            int r7 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 2131034136(0x7f050018, float:1.7678781E38)
            if (r7 == 0) goto L46
            com.apple.android.music.common.views.CustomTextView r13 = r1.f71205a0
            android.content.res.Resources r13 = r13.getResources()
            boolean r13 = r13.getBoolean(r12)
            if (r7 == 0) goto L46
            if (r13 == 0) goto L43
            r13 = 128(0x80, double:6.3E-322)
        L41:
            long r2 = r2 | r13
            goto L46
        L43:
            r13 = 64
            goto L41
        L46:
            r13 = 34
            long r13 = r13 & r2
            int r20 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 36
            long r13 = r13 & r2
            int r7 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 48
            long r13 = r13 & r2
            int r21 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r7 == 0) goto L5c
            com.apple.android.music.common.views.CustomTextButton r7 = r1.f71202X
            I2.e.a(r7, r6)
        L5c:
            long r6 = r2 & r10
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L83
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71203Y
            r10 = r12
            j7.a r12 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.i0 r13 = com.apple.android.music.EnumC3607i0.SQUARE
            r11 = 0
            r14 = 0
            r16 = r9
            r9 = 0
            r22 = r10
            r10 = 0
            r23 = r16
            r16 = 0
            r24 = r4
            r5 = r22
            r4 = r23
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L87
        L83:
            r24 = r4
            r4 = r9
            r5 = r12
        L87:
            if (r20 == 0) goto L8e
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71205a0
            I2.e.a(r6, r0)
        L8e:
            long r2 = r2 & r18
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto La9
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71205a0
            android.content.res.Resources r2 = r0.getResources()
            boolean r2 = r2.getBoolean(r5)
            if (r2 == 0) goto La3
        La0:
            r2 = r17
            goto La6
        La3:
            r17 = 8
            goto La0
        La6:
            r0.setVisibility(r2)
        La9:
            if (r21 == 0) goto Lb0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71206b0
            I2.e.a(r0, r4)
        Lb0:
            return
        Lb1:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Lb1
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71285h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f71285h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
