package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Df extends p338q8.Cf {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69821i0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69822h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Df.f69821i0 = r0
            r1 = 2131363523(0x7f0a06c3, float:1.8346857E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364386(0x7f0a0a22, float:1.8348608E38)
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
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f69742d0 = r6
            monitor-enter(r4)
            long r5 = r4.f69822h0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f69822h0 = r5     // Catch: java.lang.Throwable -> L19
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
            r4.f69744f0 = r6
            monitor-enter(r4)
            long r5 = r4.f69822h0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f69822h0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 100
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f69745g0 = r6
            monitor-enter(r4)
            long r5 = r4.f69822h0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f69822h0 = r5     // Catch: java.lang.Throwable -> L4f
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
            r4.f69743e0 = r6
            monitor-enter(r4)
            long r5 = r4.f69822h0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f69822h0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f69822h0     // Catch: java.lang.Throwable -> La8
            r4 = 0
            r1.f69822h0 = r4     // Catch: java.lang.Throwable -> La8
            monitor-exit(r19)     // Catch: java.lang.Throwable -> La8
            java.lang.String r8 = r1.f69742d0
            java.lang.String r0 = r1.f69744f0
            java.lang.String r6 = r1.f69745g0
            java.lang.String r7 = r1.f69743e0
            r9 = 18
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 1
            r13 = 0
            if (r11 == 0) goto L33
            if (r0 != 0) goto L20
            r14 = r12
            goto L21
        L20:
            r14 = r13
        L21:
            if (r11 == 0) goto L2c
            if (r14 == 0) goto L29
            r15 = 320(0x140, double:1.58E-321)
        L27:
            long r2 = r2 | r15
            goto L2c
        L29:
            r15 = 160(0xa0, double:7.9E-322)
            goto L27
        L2c:
            if (r14 == 0) goto L31
            r11 = 8
            goto L35
        L31:
            r11 = r13
            goto L35
        L33:
            r11 = r13
            r14 = r11
        L35:
            r15 = 20
            long r17 = r2 & r15
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L4e
            if (r6 != 0) goto L40
            goto L41
        L40:
            r12 = r13
        L41:
            if (r17 == 0) goto L49
            if (r12 == 0) goto L4b
            r17 = 1024(0x400, double:5.06E-321)
        L47:
            long r2 = r2 | r17
        L49:
            r13 = r12
            goto L4e
        L4b:
            r17 = 512(0x200, double:2.53E-321)
            goto L47
        L4e:
            r17 = 24
            long r17 = r2 & r17
            int r12 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L63
            if (r14 == 0) goto L5e
            java.lang.String r0 = ""
        L5e:
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            goto L64
        L63:
            r0 = r10
        L64:
            long r14 = r2 & r15
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L72
            if (r13 == 0) goto L6e
            java.lang.String r6 = ""
        L6e:
            android.text.Spanned r10 = android.text.Html.fromHtml(r6)
        L72:
            if (r14 == 0) goto L79
            com.apple.android.music.common.views.CustomTextView r6 = r1.f69736X
            I2.e.a(r6, r10)
        L79:
            if (r9 == 0) goto L85
            com.apple.android.music.common.views.CustomTextView r6 = r1.f69738Z
            I2.e.a(r6, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69738Z
            r0.setVisibility(r11)
        L85:
            if (r12 == 0) goto L8c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69740b0
            I2.e.a(r0, r7)
        L8c:
            r6 = 17
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La7
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f69741c0
            j7.a r12 = p199j7.a.SPECIFIC_RECTANGLE
            r13 = 0
            r14 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 1
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        La7:
            return
        La8:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> La8
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69822h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f69822h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
