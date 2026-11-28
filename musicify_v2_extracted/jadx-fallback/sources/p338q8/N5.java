package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N5 extends p338q8.M5 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70632o0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.widget.FrameLayout f70633g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.widget.ImageView f70634h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final android.widget.LinearLayout f70635i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70636j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70637k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f70638l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.c f70639m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f70640n0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.N5.f70632o0 = r0
            r1 = 2131363588(0x7f0a0704, float:1.834699E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public N5(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.N5.f70632o0
            r1 = 11
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 5
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r1 = 8
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 10
            r1 = r0[r1]
            com.apple.android.music.common.SquareFrameLayout r1 = (com.apple.android.music.common.SquareFrameLayout) r1
            r1 = 7
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 1
            r3 = r0[r1]
            r10 = r3
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f70640n0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r3.k(r11)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70515X
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70516Y
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70517Z
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r3.f70633g0 = r11
            r11.setTag(r2)
            r11 = 2
            r12 = r0[r11]
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r3.f70634h0 = r12
            r12.setTag(r2)
            r12 = 3
            r12 = r0[r12]
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            r3.f70635i0 = r12
            r12.setTag(r2)
            r12 = 6
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f70636j0 = r12
            r12.setTag(r2)
            r12 = 9
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f70637k0 = r12
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f70518a0
            r12.setTag(r2)
            com.apple.android.music.common.CustomImageView r12 = r3.f70519b0
            r12.setTag(r2)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r1)
            r3.f70638l0 = r12
            U8.c r12 = new U8.c
            r12.<init>(r3, r11)
            r3.f70639m0 = r12
            r3.x()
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
            long r4 = r2.f70640n0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70640n0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70640n0     // Catch: java.lang.Throwable -> L23
            r0 = 64
            long r4 = r4 | r0
            r2.f70640n0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70640n0     // Catch: java.lang.Throwable -> L34
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f70640n0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f70640n0     // Catch: java.lang.Throwable -> L45
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f70640n0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f70640n0     // Catch: java.lang.Throwable -> L56
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f70640n0 = r4     // Catch: java.lang.Throwable -> L56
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f70521d0
            int r0 = r1.f70522e0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70520c0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70521d0
            int r1 = r2.f70522e0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70520c0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 294(0x126, float:4.12E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        Lb:
            r0 = 92
            if (r0 != r5) goto L15
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r1
        L15:
            r0 = 235(0xeb, float:3.3E-43)
            if (r0 != r5) goto L1f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            return r1
        L1f:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r5) goto L2d
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.setPosition(r5)
            return r1
        L2d:
            r0 = 239(0xef, float:3.35E-43)
            if (r0 != r5) goto L4c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70523f0 = r5
            monitor-enter(r4)
            long r5 = r4.f70640n0     // Catch: java.lang.Throwable -> L49
            r2 = 16
            long r5 = r5 | r2
            r4.f70640n0 = r5     // Catch: java.lang.Throwable -> L49
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L49
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L49:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L49
            throw r5
        L4c:
            r0 = 95
            if (r0 != r5) goto L56
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r1
        L56:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r38 = this;
            r1 = r38
            monitor-enter(r38)
            long r2 = r1.f70640n0     // Catch: java.lang.Throwable -> L33e
            r4 = 0
            r1.f70640n0 = r4     // Catch: java.lang.Throwable -> L33e
            monitor-exit(r38)     // Catch: java.lang.Throwable -> L33e
            com.apple.android.music.model.CollectionItemView r9 = r1.f70520c0
            boolean r0 = r1.f70523f0
            r6 = 2001(0x7d1, double:9.886E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r17 = 1217(0x4c1, double:6.013E-321)
            r10 = 65536(0x10000, double:3.2379E-319)
            r19 = 1793(0x701, double:8.86E-321)
            r14 = 1025(0x401, double:5.064E-321)
            r16 = 0
            r21 = r4
            r4 = 0
            r5 = 0
            if (r6 == 0) goto Lef
            long r23 = r2 & r19
            int r6 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r6 == 0) goto L3d
            if (r9 == 0) goto L35
            boolean r6 = r9.isExplicit()
            java.lang.String r23 = r9.getTitle()
            goto L38
        L35:
            r6 = r4
            r23 = r16
        L38:
            boolean r24 = com.apple.android.music.collection.mediaapi.controller.b.p(r9)
            goto L42
        L3d:
            r6 = r4
            r24 = r6
            r23 = r16
        L42:
            long r25 = r2 & r14
            int r25 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            if (r25 == 0) goto Lb7
            if (r9 == 0) goto L60
            boolean r5 = r9.isHiddenOnSocialProfile()
            int r26 = r9.getPositionInPlaylist()
            int r27 = r9.getContentType()
            float r28 = r9.getImageAspectRatio()
            r7 = r27
        L5c:
            r29 = 262144(0x40000, double:1.295163E-318)
            goto L68
        L60:
            r7 = r4
            r26 = r7
            r28 = r5
            r5 = r26
            goto L5c
        L68:
            if (r25 == 0) goto L74
            if (r5 == 0) goto L71
            r31 = 4096(0x1000, double:2.0237E-320)
        L6e:
            long r2 = r2 | r31
            goto L74
        L71:
            r31 = 2048(0x800, double:1.012E-320)
            goto L6e
        L74:
            if (r5 == 0) goto L78
            r5 = r4
            goto L7a
        L78:
            r5 = 8
        L7a:
            r8 = 12
            if (r7 != r8) goto L80
            r7 = 1
            goto L81
        L80:
            r7 = r4
        L81:
            long r31 = r2 & r14
            int r8 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r8 == 0) goto L90
            if (r7 == 0) goto L8b
            long r2 = r2 | r10
            goto L90
        L8b:
            r31 = 32768(0x8000, double:1.61895E-319)
            long r2 = r2 | r31
        L90:
            r31 = 9217(0x2401, double:4.554E-320)
            long r31 = r2 & r31
            int r8 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r8 == 0) goto La2
            if (r7 == 0) goto L9d
            long r2 = r2 | r29
            goto La2
        L9d:
            r31 = 131072(0x20000, double:6.4758E-319)
            long r2 = r2 | r31
        La2:
            r31 = 2098177(0x200401, double:1.036637E-317)
            long r31 = r2 & r31
            int r8 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r8 == 0) goto Lc1
            if (r7 == 0) goto Lb3
            r31 = 1048576(0x100000, double:5.180654E-318)
        Lb0:
            long r2 = r2 | r31
            goto Lc1
        Lb3:
            r31 = 524288(0x80000, double:2.590327E-318)
            goto Lb0
        Lb7:
            r29 = 262144(0x40000, double:1.295163E-318)
            r7 = r4
            r26 = r7
            r28 = r5
            r5 = r26
        Lc1:
            long r31 = r2 & r17
            int r8 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r8 == 0) goto Le0
            if (r9 == 0) goto Le0
            java.lang.String r8 = r9.getImageUrl()
            java.lang.String[] r25 = r9.getImageUrls()
            r27 = r23
            r23 = r8
            r8 = r27
            r36 = r10
            r10 = r26
            r26 = r36
            r33 = r24
            goto L103
        Le0:
            r36 = r10
            r10 = r26
            r26 = r36
            r25 = r16
            r8 = r23
            r33 = r24
            r23 = r25
            goto L103
        Lef:
            r29 = 262144(0x40000, double:1.295163E-318)
            r6 = r4
            r7 = r6
            r33 = r7
            r28 = r5
            r26 = r10
            r8 = r16
            r23 = r8
            r25 = r23
            r5 = r33
            r10 = r5
        L103:
            r31 = 2031616(0x1f0000, double:1.0037517E-317)
            long r31 = r2 & r31
            int r11 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r11 == 0) goto L1ec
            r31 = 655360(0xa0000, double:3.23791E-318)
            long r31 = r2 & r31
            int r11 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r11 == 0) goto L11c
            if (r9 == 0) goto L11c
            java.lang.String r11 = r9.getTitle()
            goto L11e
        L11c:
            r11 = r16
        L11e:
            long r29 = r2 & r29
            int r24 = (r29 > r21 ? 1 : (r29 == r21 ? 0 : -1))
            if (r24 == 0) goto L15f
            java.text.DateFormat r24 = p338q8.G0.f69971a
            boolean r12 = r9 instanceof com.apple.android.music.model.Editor
            if (r12 == 0) goto L15a
            r12 = r9
            com.apple.android.music.model.Editor r12 = (com.apple.android.music.model.Editor) r12
            java.util.Date r29 = r12.getStartTime()
            if (r29 == 0) goto L15a
            java.util.Date r29 = r12.getEndTime()
            if (r29 == 0) goto L15a
            java.util.Date r29 = r12.getEndTime()
            long r29 = r29.getTime()
            long r31 = java.lang.System.currentTimeMillis()
            int r29 = (r29 > r31 ? 1 : (r29 == r31 ? 0 : -1))
            if (r29 <= 0) goto L15a
            java.util.Date r13 = r12.getStartTime()
            java.util.Date r12 = r12.getEndTime()
            r30 = r14
            int[] r14 = new int[r4]
            java.lang.String r12 = com.apple.android.music.utils.L0.d(r13, r12, r4, r14)
            goto L163
        L15a:
            r30 = r14
            java.lang.String r12 = ""
            goto L163
        L15f:
            r30 = r14
            r12 = r16
        L163:
            r13 = 1114112(0x110000, double:5.504445E-318)
            long r13 = r13 & r2
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 == 0) goto L1e7
            java.text.DateFormat r13 = p338q8.G0.f69971a
            boolean r13 = r9 instanceof com.apple.android.music.model.Editor
            if (r13 == 0) goto L1d7
            r13 = r9
            com.apple.android.music.model.Editor r13 = (com.apple.android.music.model.Editor) r13
            java.util.Date r14 = r13.getStartTime()
            if (r14 == 0) goto L1d7
            java.util.Date r14 = r13.getEndTime()
            if (r14 == 0) goto L1d7
            java.util.Date r14 = r13.getEndTime()
            long r14 = r14.getTime()
            long r34 = java.lang.System.currentTimeMillis()
            int r14 = (r14 > r34 ? 1 : (r14 == r34 ? 0 : -1))
            if (r14 <= 0) goto L1d7
            java.util.Date r14 = r13.getStartTime()
            long r14 = r14.getTime()
            boolean r14 = android.text.format.DateUtils.isToday(r14)
            if (r14 == 0) goto L1ae
            com.apple.android.music.AppleMusicApplication r13 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r13 = com.apple.android.music.AppleMusicApplication.a.a()
            r14 = 2132020011(0x7f140b2b, float:1.9678373E38)
            java.lang.String r13 = r13.getString(r14)
            r32 = r5
            goto L1c9
        L1ae:
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.Date r13 = r13.getStartTime()
            r32 = r5
            long r4 = r13.getTime()
            r13 = 65560(0x10018, float:9.1869E-41)
            java.lang.String r4 = android.text.format.DateUtils.formatDateTime(r14, r4, r13)
            java.lang.String r13 = r4.toUpperCase()
        L1c9:
            com.apple.android.music.AppleMusicApplication.a.a()
            boolean r4 = com.apple.android.music.utils.C4153i.e()
            if (r4 == 0) goto L1db
            java.lang.String r13 = r13.toUpperCase()
            goto L1db
        L1d7:
            r32 = r5
            java.lang.String r13 = ""
        L1db:
            long r4 = r2 & r26
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L1e5
            if (r13 == 0) goto L1e5
            r4 = 1
            goto L1f5
        L1e5:
            r4 = 0
            goto L1f5
        L1e7:
            r32 = r5
            r13 = r16
            goto L1e5
        L1ec:
            r32 = r5
            r30 = r14
            r11 = r16
            r12 = r11
            r13 = r12
            goto L1e5
        L1f5:
            long r26 = r2 & r30
            int r5 = (r26 > r21 ? 1 : (r26 == r21 ? 0 : -1))
            if (r5 == 0) goto L246
            if (r7 == 0) goto L1fe
            goto L1ff
        L1fe:
            r4 = 0
        L1ff:
            if (r7 == 0) goto L202
            goto L203
        L202:
            r12 = r11
        L203:
            if (r7 == 0) goto L206
            r11 = r13
        L206:
            if (r5 == 0) goto L213
            if (r4 == 0) goto L20f
            r13 = 16777216(0x1000000, double:8.289046E-317)
        L20d:
            long r2 = r2 | r13
            goto L213
        L20f:
            r13 = 8388608(0x800000, double:4.144523E-317)
            goto L20d
        L213:
            if (r4 == 0) goto L218
            r24 = 0
            goto L21a
        L218:
            r24 = 8
        L21a:
            if (r12 != 0) goto L21e
            r4 = 1
            goto L21f
        L21e:
            r4 = 0
        L21f:
            if (r11 != 0) goto L223
            r13 = 1
            goto L224
        L223:
            r13 = 0
        L224:
            long r14 = r2 & r30
            int r5 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            if (r5 == 0) goto L233
            if (r4 == 0) goto L230
            r14 = 16384(0x4000, double:8.095E-320)
        L22e:
            long r2 = r2 | r14
            goto L233
        L230:
            r14 = 8192(0x2000, double:4.0474E-320)
            goto L22e
        L233:
            long r14 = r2 & r30
            int r5 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            if (r5 == 0) goto L23f
            if (r13 == 0) goto L242
            r14 = 4194304(0x400000, double:2.0722615E-317)
        L23e:
            long r2 = r2 | r14
        L23f:
            r15 = r24
            goto L24c
        L242:
            r14 = 2097152(0x200000, double:1.036131E-317)
            goto L23e
        L246:
            r11 = r16
            r12 = r11
            r4 = 0
            r13 = 0
            r15 = 0
        L24c:
            long r26 = r2 & r30
            int r5 = (r26 > r21 ? 1 : (r26 == r21 ? 0 : -1))
            if (r5 == 0) goto L265
            if (r4 == 0) goto L256
            java.lang.String r12 = ""
        L256:
            if (r13 == 0) goto L25a
            java.lang.String r11 = ""
        L25a:
            android.text.Spanned r16 = android.text.Html.fromHtml(r12)
            android.text.Spanned r4 = android.text.Html.fromHtml(r11)
            r7 = r16
            goto L268
        L265:
            r4 = r16
            r7 = r4
        L268:
            if (r5 == 0) goto L2da
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70515X
            I2.e.a(r5, r4)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70516Y
            I2.e.a(r4, r7)
            android.widget.ImageView r4 = r1.f70634h0
            r5 = r32
            r4.setVisibility(r5)
            android.widget.LinearLayout r4 = r1.f70635i0
            r4.setVisibility(r15)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70636j0
            r4.j(r5, r10)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70637k0
            r4.E(r5, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70518a0
            p338q8.G0.t(r4, r9)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            androidx.databinding.f r5 = r1.f30570k
            q8.w0 r5 = (p338q8.InterfaceC6171w0) r5
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70518a0
            r4.e(r5, r7, r9)
            androidx.databinding.f r4 = r1.f30570k
            q8.w0 r4 = (p338q8.InterfaceC6171w0) r4
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70518a0
            r13 = 0
            r14 = 0
            r16 = r8
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r5 = r16
            r16 = 0
            r26 = r6
            r6 = r4
            r4 = r26
            r26 = r2
            r2 = r28
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.common.CustomImageView r3 = r1.f70519b0
            r3.setBadgeContentItem(r9)
            androidx.databinding.f r3 = r1.f30570k
            q8.W2 r3 = r3.p()
            com.apple.android.music.common.CustomImageView r6 = r1.f70519b0
            r3.v(r6, r2, r9)
            goto L2de
        L2da:
            r26 = r2
            r4 = r6
            r5 = r8
        L2de:
            r2 = 1041(0x411, double:5.143E-321)
            long r2 = r26 & r2
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L2f1
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70517Z
            r2.d(r3, r9, r0)
        L2f1:
            r2 = 1024(0x400, double:5.06E-321)
            long r2 = r26 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L307
            android.widget.FrameLayout r0 = r1.f70633g0
            U8.b r2 = r1.f70638l0
            r0.setOnClickListener(r2)
            android.widget.FrameLayout r0 = r1.f70633g0
            U8.c r2 = r1.f70639m0
            r0.setOnLongClickListener(r2)
        L307:
            r2 = 1281(0x501, double:6.33E-321)
            long r2 = r26 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L314
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70518a0
            I2.e.a(r0, r5)
        L314:
            long r2 = r26 & r19
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L321
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70518a0
            r2 = r33
            p338q8.T1.a(r0, r4, r2, r5)
        L321:
            long r2 = r26 & r17
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L33d
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70519b0
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.SQUARE
            r13 = 0
            r14 = 0
            r10 = 0
            r15 = 0
            r16 = 0
            r8 = r23
            r12 = r25
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L33d:
            return
        L33e:
            r0 = move-exception
            monitor-exit(r38)     // Catch: java.lang.Throwable -> L33e
            throw r0
    }

    @Override // p338q8.M5
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70520c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70640n0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70640n0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.M5
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f70521d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70640n0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f70640n0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.M5
    public final void setPosition(int r5) {
            r4 = this;
            r4.f70522e0 = r5
            monitor-enter(r4)
            long r0 = r4.f70640n0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70640n0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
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
            long r0 = r4.f70640n0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f70640n0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
