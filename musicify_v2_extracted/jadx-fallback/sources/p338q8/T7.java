package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T7 extends p338q8.S7 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71174k0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.RelativeLayout f71175c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71176d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71177e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71178f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71179g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.c f71180h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f71181i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f71182j0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.T7.f71174k0 = r0
            r1 = 2131363589(0x7f0a0705, float:1.8346991E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public T7(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.T7.f71174k0
            r1 = 7
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 1
            r3 = r0[r1]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r4 = 6
            r4 = r0[r4]
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r5.<init>(r6, r7, r3)
            r3 = -1
            r5.f71182j0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            android.view.View r6 = r5.f71087b0
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r5.f71175c0 = r6
            r6.setTag(r2)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f71176d0 = r3
            r3.setTag(r2)
            r3 = 3
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f71177e0 = r3
            r3.setTag(r2)
            r3 = 4
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f71178f0 = r3
            r3.setTag(r2)
            r3 = 5
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f71179g0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f71180h0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r1)
            r5.f71181i0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71182j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71182j0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71182j0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71182j0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f71182j0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f71182j0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f71182j0     // Catch: java.lang.Throwable -> L45
            r0 = 64
            long r4 = r4 | r0
            r2.f71182j0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71084Y
            int r0 = r1.f71085Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f71083X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71084Y
            int r1 = r2.f71085Z
            com.apple.android.music.model.CollectionItemView r2 = r2.f71083X
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71085Z = r6
            monitor-enter(r5)
            long r6 = r5.f71182j0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71182j0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71083X = r7
            monitor-enter(r5)
            long r6 = r5.f71182j0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f71182j0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 402(0x192, float:5.63E-43)
            if (r2 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71086a0 = r6
            monitor-enter(r5)
            long r6 = r5.f71182j0     // Catch: java.lang.Throwable -> L5b
            r3 = 4
            long r6 = r6 | r3
            r5.f71182j0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 95
            if (r2 != r6) goto L79
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71084Y = r7
            monitor-enter(r5)
            long r6 = r5.f71182j0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f71182j0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r43 = this;
            r1 = r43
            monitor-enter(r43)
            long r2 = r1.f71182j0     // Catch: java.lang.Throwable -> L234
            r4 = 0
            r1.f71182j0 = r4     // Catch: java.lang.Throwable -> L234
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L234
            com.apple.android.music.model.CollectionItemView r9 = r1.f71083X
            boolean r0 = r1.f71086a0
            r6 = 245(0xf5, double:1.21E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 1
            r17 = 129(0x81, double:6.37E-322)
            r10 = 1048576(0x100000, double:5.180654E-318)
            r12 = 145(0x91, double:7.16E-322)
            r19 = 161(0xa1, double:7.95E-322)
            r14 = 4096(0x1000, double:2.0237E-320)
            r21 = 8192(0x2000, double:4.0474E-320)
            r23 = 193(0xc1, double:9.54E-322)
            r8 = 0
            r25 = 197(0xc5, double:9.73E-322)
            r16 = 0
            r27 = 0
            if (r6 == 0) goto Lab
            long r28 = r2 & r23
            int r6 = (r28 > r4 ? 1 : (r28 == r4 ? 0 : -1))
            if (r6 == 0) goto L4b
            if (r9 == 0) goto L39
            java.lang.String r28 = r9.getSubTitle()
            goto L3b
        L39:
            r28 = r8
        L3b:
            if (r28 != 0) goto L40
            r29 = r7
            goto L42
        L40:
            r29 = r16
        L42:
            if (r6 == 0) goto L4f
            if (r29 == 0) goto L49
            long r2 = r2 | r21
            goto L4f
        L49:
            long r2 = r2 | r14
            goto L4f
        L4b:
            r28 = r8
            r29 = r16
        L4f:
            long r30 = r2 & r19
            int r6 = (r30 > r4 ? 1 : (r30 == r4 ? 0 : -1))
            if (r6 == 0) goto L5c
            if (r9 == 0) goto L5c
            java.lang.String r6 = r9.getTitle()
            goto L5d
        L5c:
            r6 = r8
        L5d:
            long r30 = r2 & r12
            int r30 = (r30 > r4 ? 1 : (r30 == r4 ? 0 : -1))
            if (r30 == 0) goto L6a
            if (r9 == 0) goto L6a
            java.lang.String r30 = r9.getImageUrl()
            goto L6c
        L6a:
            r30 = r8
        L6c:
            long r31 = r2 & r25
            int r31 = (r31 > r4 ? 1 : (r31 == r4 ? 0 : -1))
            if (r31 == 0) goto L97
            if (r9 == 0) goto L7f
            int r32 = r9.getContentType()
            r41 = r4
            r4 = r32
            r32 = r41
            goto L83
        L7f:
            r32 = r4
            r4 = r16
        L83:
            r5 = 33
            if (r4 != r5) goto L89
            r5 = r7
            goto L8b
        L89:
            r5 = r16
        L8b:
            if (r31 == 0) goto L9c
            if (r5 == 0) goto L95
            r34 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2 | r34
            goto L9c
        L95:
            long r2 = r2 | r10
            goto L9c
        L97:
            r32 = r4
            r4 = r16
            r5 = r4
        L9c:
            long r34 = r2 & r17
            int r31 = (r34 > r32 ? 1 : (r34 == r32 ? 0 : -1))
            if (r31 == 0) goto La8
            if (r9 == 0) goto La8
            float r27 = r9.getImageAspectRatio()
        La8:
            r36 = r27
            goto Lb8
        Lab:
            r32 = r4
            r6 = r8
            r28 = r6
            r30 = r28
            r4 = r16
            r5 = r4
            r29 = r5
            goto La8
        Lb8:
            long r10 = r10 & r2
            int r10 = (r10 > r32 ? 1 : (r10 == r32 ? 0 : -1))
            if (r10 == 0) goto Lc8
            if (r9 == 0) goto Lc3
            int r4 = r9.getContentType()
        Lc3:
            r10 = 6
            if (r4 != r10) goto Lc8
            r10 = r7
            goto Lca
        Lc8:
            r10 = r16
        Lca:
            long r34 = r2 & r25
            int r11 = (r34 > r32 ? 1 : (r34 == r32 ? 0 : -1))
            r34 = 65536(0x10000, double:3.2379E-319)
            if (r11 == 0) goto Le3
            if (r5 == 0) goto Ld6
            r10 = r7
        Ld6:
            if (r11 == 0) goto Le5
            if (r10 == 0) goto Le0
            r37 = 131072(0x20000, double:6.4758E-319)
            long r2 = r2 | r37
            goto Le5
        Le0:
            long r2 = r2 | r34
            goto Le5
        Le3:
            r10 = r16
        Le5:
            long r34 = r2 & r34
            int r5 = (r34 > r32 ? 1 : (r34 == r32 ? 0 : -1))
            if (r5 == 0) goto Lf7
            if (r9 == 0) goto Lf1
            int r4 = r9.getContentType()
        Lf1:
            r5 = 30
            if (r4 != r5) goto Lf7
            r5 = r7
            goto Lf9
        Lf7:
            r5 = r16
        Lf9:
            long r34 = r2 & r25
            int r11 = (r34 > r32 ? 1 : (r34 == r32 ? 0 : -1))
            r34 = 1024(0x400, double:5.06E-321)
            if (r11 == 0) goto L10f
            if (r10 == 0) goto L104
            r5 = r7
        L104:
            if (r11 == 0) goto L111
            if (r5 == 0) goto L10c
            r10 = 2048(0x800, double:1.012E-320)
            long r2 = r2 | r10
            goto L111
        L10c:
            long r2 = r2 | r34
            goto L111
        L10f:
            r5 = r16
        L111:
            long r10 = r2 & r34
            int r10 = (r10 > r32 ? 1 : (r10 == r32 ? 0 : -1))
            r37 = 512(0x200, double:2.53E-321)
            if (r10 == 0) goto L127
            r11 = r0 ^ 1
            if (r10 == 0) goto L129
            if (r0 != 0) goto L122
            long r2 = r2 | r37
            goto L129
        L122:
            r39 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r39
            goto L129
        L127:
            r11 = r16
        L129:
            long r37 = r2 & r37
            int r0 = (r37 > r32 ? 1 : (r37 == r32 ? 0 : -1))
            if (r0 == 0) goto L13b
            if (r9 == 0) goto L135
            int r4 = r9.getContentType()
        L135:
            r0 = 9
            if (r4 != r0) goto L13b
            r0 = r7
            goto L13d
        L13b:
            r0 = r16
        L13d:
            long r34 = r2 & r34
            int r4 = (r34 > r32 ? 1 : (r34 == r32 ? 0 : -1))
            if (r4 == 0) goto L146
            if (r11 == 0) goto L146
            goto L148
        L146:
            r0 = r16
        L148:
            long r10 = r2 & r25
            int r4 = (r10 > r32 ? 1 : (r10 == r32 ? 0 : -1))
            r10 = 262144(0x40000, double:1.295163E-318)
            if (r4 == 0) goto L15f
            if (r5 == 0) goto L154
            r0 = r7
        L154:
            if (r4 == 0) goto L161
            if (r0 == 0) goto L15d
            r4 = 524288(0x80000, double:2.590327E-318)
            long r2 = r2 | r4
            goto L161
        L15d:
            long r2 = r2 | r10
            goto L161
        L15f:
            r0 = r16
        L161:
            long r4 = r2 & r10
            int r4 = (r4 > r32 ? 1 : (r4 == r32 ? 0 : -1))
            if (r4 == 0) goto L180
            if (r9 == 0) goto L16d
            java.lang.String r28 = r9.getSubTitle()
        L16d:
            if (r28 != 0) goto L172
            r29 = r7
            goto L174
        L172:
            r29 = r16
        L174:
            long r4 = r2 & r23
            int r4 = (r4 > r32 ? 1 : (r4 == r32 ? 0 : -1))
            if (r4 == 0) goto L180
            if (r29 == 0) goto L17f
            long r2 = r2 | r21
            goto L180
        L17f:
            long r2 = r2 | r14
        L180:
            long r4 = r2 & r25
            int r4 = (r4 > r32 ? 1 : (r4 == r32 ? 0 : -1))
            if (r4 == 0) goto L19b
            if (r0 == 0) goto L189
            goto L18b
        L189:
            r7 = r29
        L18b:
            if (r4 == 0) goto L197
            if (r7 == 0) goto L194
            r4 = 32768(0x8000, double:1.61895E-319)
        L192:
            long r2 = r2 | r4
            goto L197
        L194:
            r4 = 16384(0x4000, double:8.095E-320)
            goto L192
        L197:
            if (r7 == 0) goto L19b
            r16 = 8
        L19b:
            r0 = r16
            long r4 = r2 & r23
            int r4 = (r4 > r32 ? 1 : (r4 == r32 ? 0 : -1))
            if (r4 == 0) goto L1ab
            if (r29 == 0) goto L1a7
            java.lang.String r28 = ""
        L1a7:
            android.text.Spanned r8 = android.text.Html.fromHtml(r28)
        L1ab:
            r5 = r8
            long r7 = r2 & r12
            int r7 = (r7 > r32 ? 1 : (r7 == r32 ? 0 : -1))
            if (r7 == 0) goto L1ce
            androidx.databinding.f r7 = r1.f30570k
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            android.view.View r8 = r1.f71087b0
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.CIRCLE
            r13 = 0
            r14 = 0
            r10 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r21 = r2
            r2 = r6
            r6 = r7
            r7 = r8
            r8 = r30
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L1d1
        L1ce:
            r21 = r2
            r2 = r6
        L1d1:
            long r6 = r21 & r17
            int r3 = (r6 > r32 ? 1 : (r6 == r32 ? 0 : -1))
            if (r3 == 0) goto L200
            androidx.databinding.f r3 = r1.f30570k
            q8.W2 r3 = r3.p()
            android.view.View r6 = r1.f71087b0
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r7 = r36
            r3.v(r6, r7, r9)
            androidx.databinding.f r3 = r1.f30570k
            q8.W2 r3 = r3.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71178f0
            r3.E(r6, r9)
            androidx.databinding.f r3 = r1.f30570k
            q8.W2 r3 = r3.p()
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71179g0
            r3.J(r6, r9)
        L200:
            r6 = 128(0x80, double:6.3E-322)
            long r6 = r21 & r6
            int r3 = (r6 > r32 ? 1 : (r6 == r32 ? 0 : -1))
            if (r3 == 0) goto L216
            android.widget.RelativeLayout r3 = r1.f71175c0
            U8.b r6 = r1.f71181i0
            r3.setOnClickListener(r6)
            android.widget.RelativeLayout r3 = r1.f71175c0
            U8.c r6 = r1.f71180h0
            r3.setOnLongClickListener(r6)
        L216:
            long r6 = r21 & r19
            int r3 = (r6 > r32 ? 1 : (r6 == r32 ? 0 : -1))
            if (r3 == 0) goto L221
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71176d0
            I2.e.a(r3, r2)
        L221:
            if (r4 == 0) goto L228
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71177e0
            I2.e.a(r2, r5)
        L228:
            long r2 = r21 & r25
            int r2 = (r2 > r32 ? 1 : (r2 == r32 ? 0 : -1))
            if (r2 == 0) goto L233
            com.apple.android.music.common.views.CustomTextView r1 = r1.f71177e0
            r1.setVisibility(r0)
        L233:
            return
        L234:
            r0 = move-exception
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L234
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71182j0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f71182j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
