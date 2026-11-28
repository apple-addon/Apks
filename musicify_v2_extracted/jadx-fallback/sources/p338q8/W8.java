package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W8 extends p338q8.V8 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71438f0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71439e0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.W8.f71438f0 = r0
            r1 = 2131364607(0x7f0a0aff, float:1.8349056E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364175(0x7f0a094f, float:1.834818E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364539(0x7f0a0abb, float:1.8348918E38)
            r2 = 6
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
            r1 = 423(0x1a7, float:5.93E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71352c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71439e0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f71439e0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f71351b0 = r6
            monitor-enter(r4)
            long r5 = r4.f71439e0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f71439e0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 173(0xad, float:2.42E-43)
            if (r1 != r5) goto L56
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71353d0 = r5
            monitor-enter(r4)
            long r5 = r4.f71439e0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f71439e0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f71439e0     // Catch: java.lang.Throwable -> Ldd
            r4 = 0
            r1.f71439e0 = r4     // Catch: java.lang.Throwable -> Ldd
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Ldd
            java.lang.String r0 = r1.f71352c0
            java.lang.String r6 = r1.f71351b0
            boolean r7 = r1.f71353d0
            r8 = 9
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 0
            if (r10 == 0) goto L2f
            boolean r13 = android.text.TextUtils.isEmpty(r0)
            if (r10 == 0) goto L2a
            if (r13 != 0) goto L27
            r14 = 512(0x200, double:2.53E-321)
        L25:
            long r2 = r2 | r14
            goto L2a
        L27:
            r14 = 256(0x100, double:1.265E-321)
            goto L25
        L2a:
            if (r13 != 0) goto L2d
            goto L2f
        L2d:
            r10 = r11
            goto L30
        L2f:
            r10 = r12
        L30:
            r13 = 10
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 0
            if (r15 == 0) goto L7a
            if (r6 != 0) goto L3f
            r17 = 1
            goto L41
        L3f:
            r17 = r12
        L41:
            boolean r18 = android.text.TextUtils.isEmpty(r6)
            r19 = r4
            android.widget.ImageView r4 = r1.f71347X
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017729(0x7f140241, float:1.9673745E38)
            r21 = r8
            java.lang.Object[] r8 = new java.lang.Object[]{r6}
            java.lang.String r4 = r4.getString(r5, r8)
            if (r15 == 0) goto L65
            if (r17 == 0) goto L62
            r8 = 32
        L60:
            long r2 = r2 | r8
            goto L65
        L62:
            r8 = 16
            goto L60
        L65:
            long r8 = r2 & r13
            int r5 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r5 == 0) goto L74
            if (r18 == 0) goto L71
            r8 = 128(0x80, double:6.3E-322)
        L6f:
            long r2 = r2 | r8
            goto L74
        L71:
            r8 = 64
            goto L6f
        L74:
            if (r18 == 0) goto L78
            r5 = r11
            goto L83
        L78:
            r5 = r12
            goto L83
        L7a:
            r19 = r4
            r21 = r8
            r5 = r12
            r17 = r5
            r4 = r16
        L83:
            r8 = 12
            long r23 = r2 & r8
            int r15 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r15 == 0) goto L9c
            if (r15 == 0) goto L97
            if (r7 == 0) goto L94
            r23 = 2048(0x800, double:1.012E-320)
        L91:
            long r2 = r2 | r23
            goto L97
        L94:
            r23 = 1024(0x400, double:5.06E-321)
            goto L91
        L97:
            if (r7 == 0) goto L9a
            goto L9b
        L9a:
            r11 = r12
        L9b:
            r12 = r11
        L9c:
            long r13 = r13 & r2
            int r7 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r7 == 0) goto La9
            if (r17 == 0) goto La5
            java.lang.String r6 = ""
        La5:
            android.text.Spanned r16 = android.text.Html.fromHtml(r6)
        La9:
            r6 = r16
            if (r7 == 0) goto Lc1
            int r7 = androidx.databinding.ViewDataBinding.f30553L
            r11 = 4
            if (r7 < r11) goto Lb7
            android.widget.ImageView r7 = r1.f71347X
            r7.setContentDescription(r4)
        Lb7:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71350a0
            I2.e.a(r4, r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71350a0
            r4.setVisibility(r5)
        Lc1:
            long r4 = r2 & r8
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto Lcc
            android.widget.ImageView r4 = r1.f71347X
            r4.setVisibility(r12)
        Lcc:
            long r2 = r2 & r21
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto Ldc
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71349Z
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71349Z
            r0.setVisibility(r10)
        Ldc:
            return
        Ldd:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Ldd
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71439e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71439e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
