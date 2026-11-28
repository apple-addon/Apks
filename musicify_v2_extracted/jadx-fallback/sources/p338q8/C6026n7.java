package p338q8;

/* JADX INFO: renamed from: q8.n7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6026n7 extends p338q8.AbstractC6035o {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73045c0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73046b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6026n7.f73045c0 = r0
            r1 = 2131363659(0x7f0a074b, float:1.8347133E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363627(0x7f0a072b, float:1.8347068E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L59
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73046b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73046b0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73046b0     // Catch: java.lang.Throwable -> L23
            r0 = 4
            long r4 = r4 | r0
            r2.f73046b0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73046b0     // Catch: java.lang.Throwable -> L34
            r0 = 8
            long r4 = r4 | r0
            r2.f73046b0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73046b0     // Catch: java.lang.Throwable -> L45
            r0 = 16
            long r4 = r4 | r0
            r2.f73046b0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f73046b0     // Catch: java.lang.Throwable -> L56
            r0 = 32
            long r4 = r4 | r0
            r2.f73046b0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r6) goto Lb
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r1
        Lb:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L2a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f73095a0 = r7
            monitor-enter(r5)
            long r6 = r5.f73046b0     // Catch: java.lang.Throwable -> L27
            r3 = 1
            long r6 = r6 | r3
            r5.f73046b0 = r6     // Catch: java.lang.Throwable -> L27
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L27:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            throw r6
        L2a:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f73046b0     // Catch: java.lang.Throwable -> Ld4
            r4 = 0
            r1.f73046b0 = r4     // Catch: java.lang.Throwable -> Ld4
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Ld4
            java.io.Serializable r0 = r1.f73095a0
            r9 = r0
            com.apple.android.music.model.CollectionItemView r9 = (com.apple.android.music.model.CollectionItemView) r9
            r6 = 125(0x7d, double:6.2E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r17 = 65
            r6 = 77
            r19 = 81
            r10 = 97
            r8 = 0
            r12 = 0
            r13 = 0
            if (r0 == 0) goto L6d
            long r14 = r2 & r10
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 == 0) goto L3d
            if (r9 == 0) goto L2e
            java.lang.String r14 = r9.getSubTitle()
            goto L2f
        L2e:
            r14 = r12
        L2f:
            if (r14 != 0) goto L32
            r8 = 1
        L32:
            if (r0 == 0) goto L3e
            if (r8 == 0) goto L3a
            r15 = 256(0x100, double:1.265E-321)
        L38:
            long r2 = r2 | r15
            goto L3e
        L3a:
            r15 = 128(0x80, double:6.3E-322)
            goto L38
        L3d:
            r14 = r12
        L3e:
            long r15 = r2 & r19
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L4b
            if (r9 == 0) goto L4b
            java.lang.String r0 = r9.getTitle()
            goto L4c
        L4b:
            r0 = r12
        L4c:
            long r15 = r2 & r6
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L5d
            if (r9 == 0) goto L5d
            java.lang.String r15 = r9.getImageUrl()
            java.lang.String[] r16 = r9.getImageUrls()
            goto L60
        L5d:
            r15 = r12
            r16 = r15
        L60:
            long r21 = r2 & r17
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L72
            if (r9 == 0) goto L72
            float r13 = r9.getImageAspectRatio()
            goto L72
        L6d:
            r0 = r12
            r14 = r0
            r15 = r14
            r16 = r15
        L72:
            long r10 = r10 & r2
            int r21 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r21 == 0) goto L7f
            if (r8 == 0) goto L7b
            java.lang.String r14 = ""
        L7b:
            android.text.Spanned r12 = android.text.Html.fromHtml(r14)
        L7f:
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto La6
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            java.lang.Object r7 = r1.f73092X
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.SQUARE
            r8 = r13
            r13 = 0
            r14 = 0
            r10 = 0
            r22 = r8
            r8 = r15
            r15 = 0
            r23 = r12
            r12 = r16
            r16 = 0
            r24 = r4
            r4 = r22
            r5 = r23
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto Laa
        La6:
            r24 = r4
            r5 = r12
            r4 = r13
        Laa:
            long r6 = r2 & r17
            int r6 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r6 == 0) goto Lbd
            androidx.databinding.f r6 = r1.f30570k
            q8.W2 r6 = r6.p()
            java.lang.Object r7 = r1.f73092X
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r6.v(r7, r4, r9)
        Lbd:
            long r2 = r2 & r19
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto Lca
            java.lang.Object r2 = r1.f73093Y
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            I2.e.a(r2, r0)
        Lca:
            if (r21 == 0) goto Ld3
            java.lang.Object r0 = r1.f73094Z
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r5)
        Ld3:
            return
        Ld4:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Ld4
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73046b0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f73046b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
