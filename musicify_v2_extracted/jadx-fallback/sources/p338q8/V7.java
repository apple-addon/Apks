package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V7 extends p338q8.U7 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.RelativeLayout f71339d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71340e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71341f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71342g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71343h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f71344i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.c f71345j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f71346k0;

    public V7(androidx.databinding.f r7, android.view.View r8) {
            r6 = this;
            r0 = 7
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r7, r8, r0, r1, r1)
            r2 = 6
            r2 = r0[r2]
            android.view.View r2 = (android.view.View) r2
            r3 = 1
            r4 = r0[r3]
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r6.<init>(r8, r2, r7, r4)
            r4 = -1
            r6.f71346k0 = r4
            java.lang.Class<q8.w0> r7 = p338q8.InterfaceC6171w0.class
            r6.k(r7)
            android.view.View r7 = r6.f71243X
            r7.setTag(r1)
            com.apple.android.music.common.CustomImageView r7 = r6.f71244Y
            r7.setTag(r1)
            r7 = 0
            r7 = r0[r7]
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7
            r6.f71339d0 = r7
            r7.setTag(r1)
            r7 = 2
            r2 = r0[r7]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r6.f71340e0 = r2
            r2.setTag(r1)
            r2 = 3
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r6.f71341f0 = r2
            r2.setTag(r1)
            r2 = 4
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r6.f71342g0 = r2
            r2.setTag(r1)
            r2 = 5
            r0 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r6.f71343h0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r8.setTag(r0, r6)
            U8.b r8 = new U8.b
            r8.<init>(r6, r3)
            r6.f71344i0 = r8
            U8.c r8 = new U8.c
            r8.<init>(r6, r7)
            r6.f71345j0 = r8
            r6.x()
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
            long r4 = r2.f71346k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71346k0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71346k0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71346k0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71346k0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f71346k0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f71346k0     // Catch: java.lang.Throwable -> L45
            r0 = 64
            long r4 = r4 | r0
            r2.f71346k0 = r4     // Catch: java.lang.Throwable -> L45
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
            com.apple.android.music.common.R0 r3 = r1.f71246a0
            int r0 = r1.f71247b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71245Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71246a0
            int r1 = r2.f71247b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f71245Z
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        Lf:
            r0 = 92
            if (r0 != r3) goto L19
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L19:
            r0 = 402(0x192, float:5.63E-43)
            if (r0 != r3) goto L27
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        L27:
            r0 = 95
            if (r0 != r3) goto L31
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.p0(r4)
            return r1
        L31:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r42 = this;
            r1 = r42
            monitor-enter(r42)
            long r2 = r1.f71346k0     // Catch: java.lang.Throwable -> L271
            r4 = 0
            r1.f71346k0 = r4     // Catch: java.lang.Throwable -> L271
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L271
            int r0 = r1.f71247b0
            com.apple.android.music.model.CollectionItemView r9 = r1.f71245Z
            boolean r6 = r1.f71248c0
            r7 = 245(0xf5, double:1.21E-321)
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r10 = 129(0x81, double:6.37E-322)
            r12 = 1048576(0x100000, double:5.180654E-318)
            r14 = 145(0x91, double:7.16E-322)
            r17 = 161(0xa1, double:7.95E-322)
            r19 = 4096(0x1000, double:2.0237E-320)
            r21 = 8192(0x2000, double:4.0474E-320)
            r23 = 193(0xc1, double:9.54E-322)
            r25 = r4
            r4 = 0
            r27 = 197(0xc5, double:9.73E-322)
            r16 = 0
            if (r7 == 0) goto Laa
            long r29 = r2 & r23
            int r7 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r7 == 0) goto L4d
            if (r9 == 0) goto L3a
            java.lang.String r29 = r9.getSubTitle()
            goto L3c
        L3a:
            r29 = r4
        L3c:
            if (r29 != 0) goto L41
            r30 = 1
            goto L43
        L41:
            r30 = 0
        L43:
            if (r7 == 0) goto L51
            if (r30 == 0) goto L4a
            long r2 = r2 | r21
            goto L51
        L4a:
            long r2 = r2 | r19
            goto L51
        L4d:
            r29 = r4
            r30 = 0
        L51:
            long r31 = r2 & r17
            int r7 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r7 == 0) goto L5e
            if (r9 == 0) goto L5e
            java.lang.String r7 = r9.getTitle()
            goto L5f
        L5e:
            r7 = r4
        L5f:
            long r31 = r2 & r14
            int r31 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r31 == 0) goto L6c
            if (r9 == 0) goto L6c
            java.lang.String r31 = r9.getImageUrl()
            goto L6e
        L6c:
            r31 = r4
        L6e:
            long r32 = r2 & r27
            int r32 = (r32 > r25 ? 1 : (r32 == r25 ? 0 : -1))
            if (r32 == 0) goto L91
            if (r9 == 0) goto L7d
            int r33 = r9.getContentType()
            r5 = r33
            goto L7e
        L7d:
            r5 = 0
        L7e:
            r8 = 33
            if (r5 != r8) goto L84
            r8 = 1
            goto L85
        L84:
            r8 = 0
        L85:
            if (r32 == 0) goto L93
            if (r8 == 0) goto L8f
            r34 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2 | r34
            goto L93
        L8f:
            long r2 = r2 | r12
            goto L93
        L91:
            r5 = 0
            r8 = 0
        L93:
            long r34 = r2 & r10
            int r32 = (r34 > r25 ? 1 : (r34 == r25 ? 0 : -1))
            if (r32 == 0) goto L9f
            if (r9 == 0) goto L9f
            float r16 = r9.getImageAspectRatio()
        L9f:
            r40 = r10
            r10 = r16
            r11 = r29
            r16 = r30
            r29 = r40
            goto Lb7
        Laa:
            r7 = r4
            r31 = r7
            r29 = r10
            r10 = r16
            r5 = 0
            r8 = 0
            r16 = 0
            r11 = r31
        Lb7:
            long r12 = r12 & r2
            int r12 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r12 == 0) goto Lc7
            if (r9 == 0) goto Lc2
            int r5 = r9.getContentType()
        Lc2:
            r12 = 6
            if (r5 != r12) goto Lc7
            r12 = 1
            goto Lc8
        Lc7:
            r12 = 0
        Lc8:
            long r34 = r2 & r27
            int r13 = (r34 > r25 ? 1 : (r34 == r25 ? 0 : -1))
            r34 = 65536(0x10000, double:3.2379E-319)
            if (r13 == 0) goto Le1
            if (r8 == 0) goto Ld4
            r12 = 1
        Ld4:
            if (r13 == 0) goto Le2
            if (r12 == 0) goto Lde
            r36 = 131072(0x20000, double:6.4758E-319)
            long r2 = r2 | r36
            goto Le2
        Lde:
            long r2 = r2 | r34
            goto Le2
        Le1:
            r12 = 0
        Le2:
            long r34 = r2 & r34
            int r8 = (r34 > r25 ? 1 : (r34 == r25 ? 0 : -1))
            if (r8 == 0) goto Lf4
            if (r9 == 0) goto Lee
            int r5 = r9.getContentType()
        Lee:
            r8 = 30
            if (r5 != r8) goto Lf4
            r8 = 1
            goto Lf5
        Lf4:
            r8 = 0
        Lf5:
            long r34 = r2 & r27
            int r13 = (r34 > r25 ? 1 : (r34 == r25 ? 0 : -1))
            r34 = 1024(0x400, double:5.06E-321)
            if (r13 == 0) goto L10b
            if (r12 == 0) goto L100
            r8 = 1
        L100:
            if (r13 == 0) goto L10c
            if (r8 == 0) goto L108
            r12 = 2048(0x800, double:1.012E-320)
            long r2 = r2 | r12
            goto L10c
        L108:
            long r2 = r2 | r34
            goto L10c
        L10b:
            r8 = 0
        L10c:
            long r12 = r2 & r34
            int r12 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            r36 = 512(0x200, double:2.53E-321)
            if (r12 == 0) goto L122
            r13 = r6 ^ 1
            if (r12 == 0) goto L123
            if (r6 != 0) goto L11d
            long r2 = r2 | r36
            goto L123
        L11d:
            r38 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r38
            goto L123
        L122:
            r13 = 0
        L123:
            long r36 = r2 & r36
            int r6 = (r36 > r25 ? 1 : (r36 == r25 ? 0 : -1))
            if (r6 == 0) goto L135
            if (r9 == 0) goto L12f
            int r5 = r9.getContentType()
        L12f:
            r6 = 9
            if (r5 != r6) goto L135
            r5 = 1
            goto L136
        L135:
            r5 = 0
        L136:
            long r34 = r2 & r34
            int r6 = (r34 > r25 ? 1 : (r34 == r25 ? 0 : -1))
            if (r6 == 0) goto L13f
            if (r13 == 0) goto L13f
            goto L140
        L13f:
            r5 = 0
        L140:
            long r12 = r2 & r27
            int r6 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            r12 = 262144(0x40000, double:1.295163E-318)
            if (r6 == 0) goto L158
            if (r8 == 0) goto L14c
            r5 = 1
        L14c:
            if (r6 == 0) goto L159
            if (r5 == 0) goto L156
            r34 = 524288(0x80000, double:2.590327E-318)
            long r2 = r2 | r34
            goto L159
        L156:
            long r2 = r2 | r12
            goto L159
        L158:
            r5 = 0
        L159:
            long r12 = r12 & r2
            int r6 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r6 == 0) goto L178
            if (r9 == 0) goto L164
            java.lang.String r11 = r9.getSubTitle()
        L164:
            if (r11 != 0) goto L169
            r16 = 1
            goto L16b
        L169:
            r16 = 0
        L16b:
            long r12 = r2 & r23
            int r6 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r6 == 0) goto L178
            if (r16 == 0) goto L176
            long r2 = r2 | r21
            goto L178
        L176:
            long r2 = r2 | r19
        L178:
            long r12 = r2 & r27
            int r6 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r6 == 0) goto L195
            if (r5 == 0) goto L182
            r8 = 1
            goto L184
        L182:
            r8 = r16
        L184:
            if (r6 == 0) goto L190
            if (r8 == 0) goto L18d
            r5 = 32768(0x8000, double:1.61895E-319)
        L18b:
            long r2 = r2 | r5
            goto L190
        L18d:
            r5 = 16384(0x4000, double:8.095E-320)
            goto L18b
        L190:
            if (r8 == 0) goto L195
            r5 = 8
            goto L196
        L195:
            r5 = 0
        L196:
            long r12 = r2 & r23
            int r19 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r19 == 0) goto L1a5
            if (r16 == 0) goto L1a0
            java.lang.String r11 = ""
        L1a0:
            android.text.Spanned r6 = android.text.Html.fromHtml(r11)
            goto L1a6
        L1a5:
            r6 = r4
        L1a6:
            r11 = 130(0x82, double:6.4E-322)
            long r11 = r11 & r2
            int r8 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
            if (r8 == 0) goto L1b8
            androidx.databinding.f r8 = r1.f30570k
            q8.W2 r8 = r8.p()
            android.view.View r11 = r1.f71243X
            r8.a(r0, r11, r4)
        L1b8:
            long r11 = r2 & r29
            int r0 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
            if (r0 == 0) goto L21e
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.CustomImageView r4 = r1.f71244Y
            android.content.Context r8 = r4.getContext()
            boolean r8 = com.apple.android.music.utils.f1.j(r8)
            if (r8 == 0) goto L1f9
            int r0 = r0.z()
            android.content.Context r8 = r4.getContext()
            android.content.res.Resources r8 = r8.getResources()
            r11 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r8 = r8.getInteger(r11)
            int r0 = com.apple.android.music.utils.f1.o(r8, r0)
            android.view.ViewGroup$LayoutParams r8 = r4.getLayoutParams()
            r8.width = r0
            float r0 = (float) r0
            float r11 = r9.getImageAspectRatio()
            float r0 = r0 / r11
            int r0 = (int) r0
            r8.height = r0
            r4.setLayoutParams(r8)
        L1f9:
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.CustomImageView r4 = r1.f71244Y
            r0.v(r4, r10, r9)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71342g0
            r0.E(r4, r9)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            androidx.databinding.f r4 = r1.f30570k
            q8.w0 r4 = (p338q8.InterfaceC6171w0) r4
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71343h0
            r0.J(r4, r9)
        L21e:
            long r10 = r2 & r14
            int r0 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
            if (r0 == 0) goto L23c
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            r4 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f71244Y
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r8 = r6
            r6 = r0
            r0 = r8
            r8 = r31
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L23e
        L23c:
            r0 = r6
            r4 = r7
        L23e:
            r6 = 128(0x80, double:6.3E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r6 == 0) goto L253
            android.widget.RelativeLayout r6 = r1.f71339d0
            U8.b r7 = r1.f71344i0
            r6.setOnClickListener(r7)
            android.widget.RelativeLayout r6 = r1.f71339d0
            U8.c r7 = r1.f71345j0
            r6.setOnLongClickListener(r7)
        L253:
            long r6 = r2 & r17
            int r6 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r6 == 0) goto L25e
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71340e0
            I2.e.a(r6, r4)
        L25e:
            if (r19 == 0) goto L265
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71341f0
            I2.e.a(r4, r0)
        L265:
            long r2 = r2 & r27
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto L270
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71341f0
            r0.setVisibility(r5)
        L270:
            return
        L271:
            r0 = move-exception
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L271
            throw r0
    }

    @Override // p338q8.U7
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71245Z = r5
            monitor-enter(r4)
            long r0 = r4.f71346k0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71346k0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.U7
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71246a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71346k0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71346k0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.U7
    public final void q0(boolean r5) {
            r4 = this;
            r4.f71248c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71346k0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71346k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 402(0x192, float:5.63E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.U7
    public final void setPosition(int r5) {
            r4 = this;
            r4.f71247b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71346k0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71346k0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71346k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71346k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
