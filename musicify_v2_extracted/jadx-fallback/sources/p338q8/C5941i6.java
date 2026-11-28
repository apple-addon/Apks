package p338q8;

/* JADX INFO: renamed from: q8.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5941i6 extends p338q8.AbstractC5924h6 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72588i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72589j0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72590h0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.C5941i6.f72588i0 = r0
            java.lang.String r1 = "header_b_common"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131559338(0x7f0d03aa, float:1.8744017E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5941i6.f72589j0 = r0
            r1 = 2131363382(0x7f0a0636, float:1.8346571E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363452(0x7f0a067c, float:1.8346713E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.j6 r5 = (p338q8.AbstractC5957j6) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72590h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72590h0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f72529b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72590h0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r5 = r5 | r2
            r4.f72590h0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f72533f0 = r6
            monitor-enter(r4)
            long r5 = r4.f72590h0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r5 = r5 | r2
            r4.f72590h0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 421(0x1a5, float:5.9E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f72530c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72590h0     // Catch: java.lang.Throwable -> L4f
            r2 = 8
            long r5 = r5 | r2
            r4.f72590h0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L6d
            java.lang.String r6 = (java.lang.String) r6
            r4.f72534g0 = r6
            monitor-enter(r4)
            long r5 = r4.f72590h0     // Catch: java.lang.Throwable -> L6a
            r2 = 16
            long r5 = r5 | r2
            r4.f72590h0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 359(0x167, float:5.03E-43)
            if (r1 != r5) goto L8c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72531d0 = r5
            monitor-enter(r4)
            long r5 = r4.f72590h0     // Catch: java.lang.Throwable -> L89
            r2 = 32
            long r5 = r5 | r2
            r4.f72590h0 = r5     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L89:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            r1 = 384(0x180, float:5.38E-43)
            if (r1 != r5) goto Lab
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72532e0 = r5
            monitor-enter(r4)
            long r5 = r4.f72590h0     // Catch: java.lang.Throwable -> La8
            r2 = 64
            long r5 = r5 | r2
            r4.f72590h0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f72590h0     // Catch: java.lang.Throwable -> Ld5
            r4 = 0
            r1.f72590h0 = r4     // Catch: java.lang.Throwable -> Ld5
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r8 = r1.f72529b0
            java.lang.String r0 = r1.f72533f0
            java.lang.String r11 = r1.f72530c0
            java.lang.String r6 = r1.f72534g0
            boolean r7 = r1.f72531d0
            boolean r9 = r1.f72532e0
            r12 = 136(0x88, double:6.7E-322)
            long r14 = r2 & r12
            int r10 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 8
            r15 = 0
            if (r10 == 0) goto L38
            if (r11 != 0) goto L26
            r16 = 1
            goto L28
        L26:
            r16 = r15
        L28:
            if (r10 == 0) goto L34
            if (r16 == 0) goto L31
            r17 = 512(0x200, double:2.53E-321)
        L2e:
            long r2 = r2 | r17
            goto L34
        L31:
            r17 = 256(0x100, double:1.265E-321)
            goto L2e
        L34:
            if (r16 == 0) goto L38
            r10 = r14
            goto L39
        L38:
            r10 = r15
        L39:
            r16 = 144(0x90, double:7.1E-322)
            long r18 = r2 & r16
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r18 == 0) goto L56
            boolean r19 = android.text.TextUtils.isEmpty(r6)
            if (r18 == 0) goto L51
            if (r19 == 0) goto L4e
            r20 = 2048(0x800, double:1.012E-320)
        L4b:
            long r2 = r2 | r20
            goto L51
        L4e:
            r20 = 1024(0x400, double:5.06E-321)
            goto L4b
        L51:
            if (r19 == 0) goto L54
            goto L55
        L54:
            r14 = r15
        L55:
            r15 = r14
        L56:
            r18 = 160(0xa0, double:7.9E-322)
            long r18 = r2 & r18
            int r14 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 192(0xc0, double:9.5E-322)
            long r18 = r2 & r18
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 132(0x84, double:6.5E-322)
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r20 = r4
            if (r19 == 0) goto L71
            q8.j6 r4 = r1.f72525X
            r4.setDescription(r0)
        L71:
            if (r14 == 0) goto L78
            q8.j6 r0 = r1.f72525X
            r0.o0(r7)
        L78:
            if (r18 == 0) goto L7f
            q8.j6 r0 = r1.f72525X
            r0.p0(r9)
        L7f:
            long r4 = r2 & r16
            int r0 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r0 == 0) goto L91
            q8.j6 r0 = r1.f72525X
            r0.setTitle(r6)
            q8.j6 r0 = r1.f72525X
            android.view.View r0 = r0.f30564d
            r0.setVisibility(r15)
        L91:
            long r4 = r2 & r12
            int r0 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r0 == 0) goto Lb4
            com.apple.android.music.common.CustomImageView r0 = r1.f72527Z
            r0.setVisibility(r10)
            androidx.databinding.f r0 = r1.f30570k
            r9 = r0
            q8.w0 r9 = (p338q8.InterfaceC6171w0) r9
            com.apple.android.music.common.CustomImageView r10 = r1.f72527Z
            j7.a r13 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.i0 r14 = com.apple.android.music.EnumC3607i0.CIRCLE
            r18 = 0
            r19 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            p338q8.G0.m(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        Lb4:
            r4 = 130(0x82, double:6.4E-322)
            long r2 = r2 & r4
            int r0 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r0 == 0) goto Lcf
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f72528a0
            j7.a r10 = p199j7.a.SPECIFIC_RECTANGLE
            r15 = 0
            r16 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lcf:
            q8.j6 r0 = r1.f72525X
            r0.m()
            return
        Ld5:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Ld5
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72590h0     // Catch: java.lang.Throwable -> Lc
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
            q8.j6 r4 = r4.f72525X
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72590h0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.j6 r0 = r2.f72525X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
