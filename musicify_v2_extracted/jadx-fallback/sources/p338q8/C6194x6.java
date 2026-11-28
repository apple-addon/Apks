package p338q8;

/* JADX INFO: renamed from: q8.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6194x6 extends p338q8.AbstractC6160v6 implements U8.b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73829q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73830r0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p338q8.Oc f73831h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f73832i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p338q8.Qc f73833j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.PageHeaderActionButton f73834k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.common.views.TintableImageView f73835l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f73836m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.b f73837n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final U8.b f73838o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73839p0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 15
            r0.<init>(r1)
            p338q8.C6194x6.f73829q0 = r0
            java.lang.String r1 = "shows_bookmark_bar"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 10
            int[] r2 = new int[]{r2}
            r3 = 2131560237(0x7f0d072d, float:1.874584E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "shows_header_page_bottom"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 11
            int[] r2 = new int[]{r2}
            r3 = 2131560238(0x7f0d072e, float:1.8745843E38)
            int[] r3 = new int[]{r3}
            r4 = 4
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6194x6.f73830r0 = r0
            r1 = 2131363353(0x7f0a0619, float:1.8346512E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131363364(0x7f0a0624, float:1.8346535E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131363365(0x7f0a0625, float:1.8346537E38)
            r2 = 14
            r0.put(r1, r2)
            return
    }

    public C6194x6(androidx.databinding.f r15, android.view.View r16) {
            r14 = this;
            r2 = r16
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6194x6.f73829q0
            android.util.SparseIntArray r1 = p338q8.C6194x6.f73830r0
            r3 = 15
            java.lang.Object[] r11 = androidx.databinding.ViewDataBinding.C(r15, r2, r3, r0, r1)
            r0 = 5
            r0 = r11[r0]
            r4 = r0
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r0 = 12
            r0 = r11[r0]
            androidx.constraintlayout.widget.Guideline r0 = (androidx.constraintlayout.widget.Guideline) r0
            r0 = 13
            r0 = r11[r0]
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r0 = 14
            r0 = r11[r0]
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r12 = 1
            r0 = r11[r12]
            r5 = r0
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r0 = 6
            r0 = r11[r0]
            r6 = r0
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r0 = 0
            r0 = r11[r0]
            r7 = r0
            android.view.View r7 = (android.view.View) r7
            r13 = 3
            r0 = r11[r13]
            r9 = r0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r0 = 7
            r0 = r11[r0]
            r10 = r0
            com.apple.android.music.common.views.ExpandCollapseTextView r10 = (com.apple.android.music.common.views.ExpandCollapseTextView) r10
            r3 = 0
            r8 = 0
            r0 = r14
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = -1
            r14.f73839p0 = r3
            java.lang.Class<q8.w0> r15 = p338q8.InterfaceC6171w0.class
            r14.k(r15)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f73683Y
            r1 = 0
            r15.setTag(r1)
            android.widget.FrameLayout r15 = r14.f73684Z
            r15.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f73685a0
            r15.setTag(r1)
            android.view.View r15 = r14.f73686b0
            r15.setTag(r1)
            android.widget.ImageView r15 = r14.f73688d0
            r15.setTag(r1)
            r15 = 10
            r15 = r11[r15]
            q8.Oc r15 = (p338q8.Oc) r15
            r14.f73831h0 = r15
            if (r15 == 0) goto L78
            r15.l = r14
        L78:
            r15 = 2
            r3 = r11[r15]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r14.f73832i0 = r3
            r3.setTag(r1)
            r3 = 4
            r3 = r11[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3.setTag(r1)
            r3 = 11
            r3 = r11[r3]
            q8.Qc r3 = (p338q8.Qc) r3
            r14.f73833j0 = r3
            if (r3 == 0) goto L96
            r3.l = r14
        L96:
            r3 = 8
            r3 = r11[r3]
            com.apple.android.music.common.PageHeaderActionButton r3 = (com.apple.android.music.common.PageHeaderActionButton) r3
            r14.f73834k0 = r3
            r3.setTag(r1)
            r3 = 9
            r3 = r11[r3]
            com.apple.android.music.common.views.TintableImageView r3 = (com.apple.android.music.common.views.TintableImageView) r3
            r14.f73835l0 = r3
            r3.setTag(r1)
            com.apple.android.music.common.views.ExpandCollapseTextView r3 = r14.f73689e0
            r3.setTag(r1)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r14)
            U8.b r1 = new U8.b
            r1.<init>(r14, r13)
            r14.f73836m0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r14, r12)
            r14.f73837n0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r14, r15)
            r14.f73838o0 = r1
            r14.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L39
        L6:
            com.apple.android.music.model.TvEpisode r6 = (com.apple.android.music.model.TvEpisode) r6
            if (r5 != 0) goto L39
            monitor-enter(r3)
            long r4 = r3.f73839p0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73839p0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            com.apple.android.music.model.BaseShow r6 = (com.apple.android.music.model.BaseShow) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73839p0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73839p0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r4 = 190(0xbe, float:2.66E-43)
            if (r5 != r4) goto L39
            monitor-enter(r3)
            long r4 = r3.f73839p0     // Catch: java.lang.Throwable -> L36
            r1 = 32
            long r4 = r4 | r1
            r3.f73839p0 = r4     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            return r0
        L36:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
        L39:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L1e
            r0 = 2
            if (r3 == r0) goto L14
            r0 = 3
            if (r3 == r0) goto La
            goto L27
        La:
            com.apple.android.music.common.R0 r3 = r1.f73690f0
            com.apple.android.music.model.BaseShow r1 = r1.f73691g0
            if (r3 == 0) goto L27
            r3.f(r2, r1)
            return
        L14:
            com.apple.android.music.common.R0 r3 = r1.f73690f0
            com.apple.android.music.model.BaseShow r1 = r1.f73691g0
            if (r3 == 0) goto L27
            r3.t(r2, r1)
            return
        L1e:
            com.apple.android.music.common.R0 r3 = r1.f73690f0
            com.apple.android.music.model.BaseShow r1 = r1.f73691g0
            if (r3 == 0) goto L27
            r3.b(r2, r1)
        L27:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.BaseShow r7 = (com.apple.android.music.model.BaseShow) r7
            r5.n0(r0, r7)
            r5.f73691g0 = r7
            monitor-enter(r5)
            long r6 = r5.f73839p0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f73839p0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 219(0xdb, float:3.07E-43)
            if (r2 != r6) goto L2a
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r1
        L2a:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L34
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r1
        L34:
            r2 = 95
            if (r2 != r6) goto L4f
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73690f0 = r7
            monitor-enter(r5)
            long r6 = r5.f73839p0     // Catch: java.lang.Throwable -> L4c
            r3 = 16
            long r6 = r6 | r3
            r5.f73839p0 = r6     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L4c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4c
            throw r6
        L4f:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r42 = this;
            r1 = r42
            monitor-enter(r42)
            long r2 = r1.f73839p0     // Catch: java.lang.Throwable -> L1f3
            r4 = 0
            r1.f73839p0 = r4     // Catch: java.lang.Throwable -> L1f3
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L1f3
            com.apple.android.music.model.BaseShow r7 = r1.f73691g0
            r8 = 99
            long r8 = r8 & r2
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r10 = 256(0x100, double:1.265E-321)
            r12 = 97
            r14 = 65536(0x10000, double:3.2379E-319)
            r16 = 67
            r18 = 65
            r6 = 1
            r20 = 0
            r21 = 0
            if (r0 == 0) goto Ld7
            long r22 = r2 & r18
            int r0 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r0 == 0) goto L70
            if (r7 == 0) goto L38
            java.lang.String r22 = r7.getDescription()
            java.lang.String r23 = r7.getExtraInfo()
            java.lang.String r24 = r7.getTitle()
            goto L3e
        L38:
            r22 = r20
            r23 = r22
            r24 = r23
        L3e:
            if (r22 != 0) goto L43
            r25 = r6
            goto L45
        L43:
            r25 = r21
        L45:
            if (r23 != 0) goto L4a
            r26 = r6
            goto L4c
        L4a:
            r26 = r21
        L4c:
            if (r0 == 0) goto L58
            if (r25 == 0) goto L55
            r27 = 1024(0x400, double:5.06E-321)
        L52:
            long r2 = r2 | r27
            goto L58
        L55:
            r27 = 512(0x200, double:2.53E-321)
            goto L52
        L58:
            long r27 = r2 & r18
            int r0 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r0 == 0) goto L68
            if (r26 == 0) goto L65
            r27 = 4096(0x1000, double:2.0237E-320)
        L62:
            long r2 = r2 | r27
            goto L68
        L65:
            r27 = 2048(0x800, double:1.012E-320)
            goto L62
        L68:
            if (r26 == 0) goto L6d
            r0 = 8
            goto L7a
        L6d:
            r0 = r21
            goto L7a
        L70:
            r22 = r20
            r23 = r22
            r24 = r23
            r0 = r21
            r25 = r0
        L7a:
            long r26 = r2 & r16
            int r26 = (r26 > r4 ? 1 : (r26 == r4 ? 0 : -1))
            if (r26 == 0) goto La5
            if (r7 == 0) goto L8d
            int r27 = r7.getContentType()
            r40 = r4
            r4 = r27
            r27 = r40
            goto L91
        L8d:
            r27 = r4
            r4 = r21
        L91:
            r5 = 27
            if (r4 != r5) goto L97
            r4 = r6
            goto L99
        L97:
            r4 = r21
        L99:
            if (r26 == 0) goto La9
            if (r4 == 0) goto L9f
            long r2 = r2 | r14
            goto La9
        L9f:
            r29 = 32768(0x8000, double:1.61895E-319)
            long r2 = r2 | r29
            goto La9
        La5:
            r27 = r4
            r4 = r21
        La9:
            long r29 = r2 & r12
            int r5 = (r29 > r27 ? 1 : (r29 == r27 ? 0 : -1))
            if (r5 == 0) goto Ld2
            if (r7 == 0) goto Lba
            int r26 = r7.getContentType()
            r8 = r26
        Lb7:
            r29 = 128(0x80, double:6.3E-322)
            goto Lbd
        Lba:
            r8 = r21
            goto Lb7
        Lbd:
            r9 = 30
            if (r8 != r9) goto Lc3
            r8 = r6
            goto Lc5
        Lc3:
            r8 = r21
        Lc5:
            if (r5 == 0) goto Lca
            if (r8 == 0) goto Lcf
            long r2 = r2 | r10
        Lca:
            r5 = r23
            r9 = r24
            goto Le6
        Lcf:
            long r2 = r2 | r29
            goto Lca
        Ld2:
            r29 = 128(0x80, double:6.3E-322)
            r8 = r21
            goto Lca
        Ld7:
            r27 = r4
            r29 = 128(0x80, double:6.3E-322)
            r5 = r20
            r9 = r5
            r22 = r9
            r0 = r21
            r4 = r0
            r8 = r4
            r25 = r8
        Le6:
            long r10 = r10 & r2
            int r10 = (r10 > r27 ? 1 : (r10 == r27 ? 0 : -1))
            if (r10 == 0) goto Lfa
            if (r7 == 0) goto Lfa
            java.lang.String r10 = "subscriptionCover"
            java.lang.String r11 = "subscriptionHero"
            java.lang.String[] r10 = new java.lang.String[]{r10, r11}
            java.lang.String r10 = r7.getImageUrlWithEditorialType(r10)
            goto Lfc
        Lfa:
            r10 = r20
        Lfc:
            long r23 = r2 & r18
            int r11 = (r23 > r27 ? 1 : (r23 == r27 ? 0 : -1))
            if (r11 == 0) goto L107
            if (r25 == 0) goto L109
            java.lang.String r22 = ""
            goto L109
        L107:
            r22 = r20
        L109:
            long r23 = r2 & r29
            int r11 = (r23 > r27 ? 1 : (r23 == r27 ? 0 : -1))
            if (r11 == 0) goto L116
            if (r7 == 0) goto L116
            java.lang.String r11 = r7.getImageUrl()
            goto L118
        L116:
            r11 = r20
        L118:
            long r14 = r14 & r2
            int r14 = (r14 > r27 ? 1 : (r14 == r27 ? 0 : -1))
            if (r14 == 0) goto L148
            if (r7 == 0) goto L123
            r15 = r7
            com.apple.android.music.model.TvEpisode r15 = (com.apple.android.music.model.TvEpisode) r15
            goto L125
        L123:
            r15 = r20
        L125:
            r1.n0(r6, r15)
            if (r15 == 0) goto L12f
            com.apple.android.music.model.TvEpisode$VideoSubType r15 = r15.getVideoSubType()
            goto L131
        L12f:
            r15 = r20
        L131:
            com.apple.android.music.model.TvEpisode$VideoSubType r6 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER
            if (r15 != r6) goto L137
            r6 = 1
            goto L139
        L137:
            r6 = r21
        L139:
            if (r14 == 0) goto L144
            if (r6 == 0) goto L141
            r14 = 16384(0x4000, double:8.095E-320)
        L13f:
            long r2 = r2 | r14
            goto L144
        L141:
            r14 = 8192(0x2000, double:4.0474E-320)
            goto L13f
        L144:
            if (r6 == 0) goto L148
            r6 = 4
            goto L14a
        L148:
            r6 = r21
        L14a:
            long r12 = r12 & r2
            int r23 = (r12 > r27 ? 1 : (r12 == r27 ? 0 : -1))
            if (r23 == 0) goto L156
            if (r8 == 0) goto L154
            r20 = r10
            goto L156
        L154:
            r20 = r11
        L156:
            r31 = r20
            long r10 = r2 & r16
            int r17 = (r10 > r27 ? 1 : (r10 == r27 ? 0 : -1))
            if (r17 == 0) goto L162
            if (r4 == 0) goto L162
            r21 = r6
        L162:
            r4 = r21
            long r10 = r2 & r18
            int r6 = (r10 > r27 ? 1 : (r10 == r27 ? 0 : -1))
            if (r6 == 0) goto L1a6
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73683Y
            I2.e.a(r6, r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73683Y
            r5.setVisibility(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73685a0
            I2.e.a(r0, r9)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            android.view.View r5 = r1.f73686b0
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r0.r(r5, r7)
            q8.Oc r0 = r1.f73831h0
            r0.o0(r7)
            q8.Qc r0 = r1.f73833j0
            r0.o0(r7)
            com.apple.android.music.common.PageHeaderActionButton r6 = r1.f73834k0
            r13 = 0
            r14 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r0 = r22
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.common.views.ExpandCollapseTextView r5 = r1.f73689e0
            I2.e.a(r5, r0)
        L1a6:
            r5 = 64
            long r2 = r2 & r5
            int r0 = (r2 > r27 ? 1 : (r2 == r27 ? 0 : -1))
            if (r0 == 0) goto L1c2
            android.widget.ImageView r0 = r1.f73688d0
            U8.b r2 = r1.f73837n0
            r0.setOnClickListener(r2)
            com.apple.android.music.common.PageHeaderActionButton r0 = r1.f73834k0
            U8.b r2 = r1.f73838o0
            r0.setOnClickListener(r2)
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73835l0
            U8.b r2 = r1.f73836m0
            r0.setOnClickListener(r2)
        L1c2:
            if (r23 == 0) goto L1e1
            androidx.databinding.f r0 = r1.f30570k
            r29 = r0
            q8.w0 r29 = (p338q8.InterfaceC6171w0) r29
            com.apple.android.music.common.CustomImageView r0 = r1.f73832i0
            j7.a r33 = p199j7.a.SPECIFIC_RECTANGLE
            r36 = 0
            r37 = 0
            r32 = 0
            r34 = 0
            r35 = 0
            r38 = 0
            r39 = 0
            r30 = r0
            p338q8.G0.m(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
        L1e1:
            if (r17 == 0) goto L1e8
            com.apple.android.music.common.PageHeaderActionButton r0 = r1.f73834k0
            r0.setVisibility(r4)
        L1e8:
            q8.Oc r0 = r1.f73831h0
            r0.m()
            q8.Qc r0 = r1.f73833j0
            r0.m()
            return
        L1f3:
            r0 = move-exception
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L1f3
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73839p0     // Catch: java.lang.Throwable -> Lc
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
            q8.Oc r0 = r4.f73831h0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Qc r4 = r4.f73833j0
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
            r0 = 64
            r2.f73839p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Oc r0 = r2.f73831h0
            r0.x()
            q8.Qc r0 = r2.f73833j0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
