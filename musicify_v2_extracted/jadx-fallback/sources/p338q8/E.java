package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E extends p338q8.AbstractC6035o {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69823c0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69824b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.E.f69823c0 = r0
            r1 = 2131363479(0x7f0a0697, float:1.8346768E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362178(0x7f0a0182, float:1.834413E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362168(0x7f0a0178, float:1.8344109E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363480(0x7f0a0698, float:1.834677E38)
            r2 = 5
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
            r1 = 201(0xc9, float:2.82E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f73095a0 = r6
            monitor-enter(r4)
            long r5 = r4.f69824b0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f69824b0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f73094Z = r6
            monitor-enter(r4)
            long r5 = r4.f69824b0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f69824b0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 199(0xc7, float:2.79E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f73093Y = r6
            monitor-enter(r4)
            long r5 = r4.f69824b0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f69824b0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f69824b0     // Catch: java.lang.Throwable -> Lb3
            r4 = 0
            r1.f69824b0 = r4     // Catch: java.lang.Throwable -> Lb3
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lb3
            java.io.Serializable r0 = r1.f73095a0
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r6 = r1.f73094Z
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r1.f73093Y
            java.lang.String r7 = (java.lang.String) r7
            r8 = 15
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 32
            r13 = 1
            r14 = 0
            if (r10 == 0) goto L32
            if (r7 == 0) goto L26
            r15 = r13
            goto L27
        L26:
            r15 = r14
        L27:
            if (r10 == 0) goto L33
            if (r15 == 0) goto L2d
            long r2 = r2 | r11
            goto L33
        L2d:
            r16 = 16
            long r2 = r2 | r16
            goto L33
        L32:
            r15 = r14
        L33:
            long r10 = r2 & r11
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L3d
            if (r6 == 0) goto L3d
            r10 = r13
            goto L3e
        L3d:
            r10 = r14
        L3e:
            long r11 = r2 & r8
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r16 = 512(0x200, double:2.53E-321)
            if (r11 == 0) goto L55
            if (r15 == 0) goto L49
            goto L4a
        L49:
            r10 = r14
        L4a:
            if (r11 == 0) goto L56
            if (r10 == 0) goto L51
            long r2 = r2 | r16
            goto L56
        L51:
            r11 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r11
            goto L56
        L55:
            r10 = r14
        L56:
            long r11 = r2 & r16
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L5f
            if (r0 == 0) goto L5f
            goto L60
        L5f:
            r13 = r14
        L60:
            long r11 = r2 & r8
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r15 = 128(0x80, double:6.3E-322)
            if (r11 == 0) goto L74
            if (r10 == 0) goto L6b
            r14 = r13
        L6b:
            if (r11 == 0) goto L74
            if (r14 == 0) goto L71
            long r2 = r2 | r15
            goto L74
        L71:
            r10 = 64
            long r2 = r2 | r10
        L74:
            long r10 = r2 & r15
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L8f
            java.lang.Object r10 = r1.f73092X
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            android.content.res.Resources r10 = r10.getResources()
            r12 = 2132019999(0x7f140b1f, float:1.9678349E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r7, r6, r0}
            java.lang.String r0 = r10.getString(r12, r0)
            goto L90
        L8f:
            r0 = r11
        L90:
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto La9
            if (r14 == 0) goto L99
        L97:
            r11 = r0
            goto La9
        L99:
            java.lang.Object r0 = r1.f73092X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            android.content.res.Resources r0 = r0.getResources()
            r3 = 2132020000(0x7f140b20, float:1.967835E38)
            java.lang.String r0 = r0.getString(r3)
            goto L97
        La9:
            if (r2 == 0) goto Lb2
            java.lang.Object r0 = r1.f73092X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r11)
        Lb2:
            return
        Lb3:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lb3
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69824b0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f69824b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
