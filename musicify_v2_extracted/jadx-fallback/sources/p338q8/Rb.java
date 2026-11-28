package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Rb extends p338q8.Qb {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71023q0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f71024o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71025p0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Rb.f71023q0 = r0
            r1 = 2131364607(0x7f0a0aff, float:1.8349056E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362144(0x7f0a0160, float:1.834406E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363721(0x7f0a0789, float:1.8347259E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362070(0x7f0a0116, float:1.834391E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363460(0x7f0a0684, float:1.834673E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362224(0x7f0a01b0, float:1.8344223E38)
            r2 = 11
            r0.put(r1, r2)
            return
    }

    public Rb(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.Rb.f71023q0
            r1 = 12
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 9
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 7
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 11
            r1 = r0[r1]
            androidx.constraintlayout.widget.Barrier r1 = (androidx.constraintlayout.widget.Barrier) r1
            r1 = 1
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 10
            r1 = r0[r1]
            android.widget.Space r1 = (android.widget.Space) r1
            r1 = 8
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.collection.mediaapi.model.PreviewProgressView r7 = (com.apple.android.music.collection.mediaapi.model.PreviewProgressView) r7
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomCheckBox r8 = (com.apple.android.music.common.views.CustomCheckBox) r8
            r1 = 4
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 3
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r1 = 6
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f71025p0 = r11
            com.apple.android.music.common.CustomImageView r11 = r3.f70925X
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r3.f71024o0 = r11
            r11.setTag(r2)
            com.apple.android.music.collection.mediaapi.model.PreviewProgressView r11 = r3.f70926Y
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomCheckBox r11 = r3.f70927Z
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70928a0
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70929b0
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            r3.x()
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
            r1 = 253(0xfd, float:3.55E-43)
            if (r1 != r5) goto L1c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70938k0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f70930c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L56
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70941n0 = r5
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 247(0xf7, float:3.46E-43)
            if (r1 != r5) goto L75
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70939l0 = r5
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L90
            java.lang.String r6 = (java.lang.String) r6
            r4.f70936i0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L8d
            r2 = 16
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto Lab
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70934g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> La8
            r2 = 32
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r1 = 26
            if (r1 != r5) goto Lc6
            java.lang.String r6 = (java.lang.String) r6
            r4.f70931d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> Lc3
            r2 = 64
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto Le5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f70937j0 = r5
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> Le2
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            throw r5
        Le5:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L100
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70933f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> Lfd
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lfd:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            throw r5
        L100:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L11b
            java.lang.String r6 = (java.lang.String) r6
            r4.f70935h0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L118
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L118
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L118:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            throw r5
        L11b:
            r1 = 338(0x152, float:4.74E-43)
            if (r1 != r5) goto L13a
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f70940m0 = r5
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L137
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L137
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L137
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L137:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L137
            throw r5
        L13a:
            r1 = 84
            if (r1 != r5) goto L155
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70932e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71025p0     // Catch: java.lang.Throwable -> L152
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f71025p0 = r5     // Catch: java.lang.Throwable -> L152
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L152
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L152:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L152
            throw r5
        L155:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r35 = this;
            r1 = r35
            monitor-enter(r35)
            long r2 = r1.f71025p0     // Catch: java.lang.Throwable -> L1aa
            r4 = 0
            r1.f71025p0 = r4     // Catch: java.lang.Throwable -> L1aa
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L1aa
            java.lang.Boolean r6 = r1.f70938k0
            java.lang.String r9 = r1.f70930c0
            boolean r7 = r1.f70941n0
            boolean r8 = r1.f70939l0
            java.lang.String r10 = r1.f70936i0
            java.lang.Integer r15 = r1.f70934g0
            java.lang.String r11 = r1.f70931d0
            int r12 = r1.f70937j0
            java.lang.Boolean r13 = r1.f70933f0
            java.lang.String r14 = r1.f70935h0
            r22 = r4
            float r4 = r1.f70940m0
            java.lang.Integer r5 = r1.f70932e0
            r24 = 4097(0x1001, double:2.024E-320)
            long r16 = r2 & r24
            int r16 = (r16 > r22 ? 1 : (r16 == r22 ? 0 : -1))
            r17 = 0
            if (r16 == 0) goto L33
            boolean r6 = androidx.databinding.ViewDataBinding.f0(r6)
            goto L35
        L33:
            r6 = r17
        L35:
            r26 = 4104(0x1008, double:2.0276E-320)
            long r18 = r2 & r26
            int r16 = (r18 > r22 ? 1 : (r18 == r22 ? 0 : -1))
            r18 = 8
            if (r16 == 0) goto L53
            if (r16 == 0) goto L4d
            if (r8 == 0) goto L49
            r19 = 262144(0x40000, double:1.295163E-318)
        L46:
            long r2 = r2 | r19
            goto L4d
        L49:
            r19 = 131072(0x20000, double:6.4758E-319)
            goto L46
        L4d:
            if (r8 == 0) goto L50
            goto L53
        L50:
            r8 = r18
            goto L55
        L53:
            r8 = r17
        L55:
            r19 = 4112(0x1010, double:2.0316E-320)
            long r28 = r2 & r19
            int r16 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r16 == 0) goto L7b
            if (r10 != 0) goto L62
            r21 = 1
            goto L64
        L62:
            r21 = r17
        L64:
            if (r16 == 0) goto L72
            if (r21 == 0) goto L6e
            r28 = 81920(0x14000, double:4.0474E-319)
        L6b:
            long r2 = r2 | r28
            goto L72
        L6e:
            r28 = 40960(0xa000, double:2.0237E-319)
            goto L6b
        L72:
            if (r21 == 0) goto L76
            r17 = r18
        L76:
            r30 = r17
            r17 = r21
            goto L7d
        L7b:
            r30 = r17
        L7d:
            r28 = 4160(0x1040, double:2.0553E-320)
            long r28 = r2 & r28
            int r16 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            r28 = 6400(0x1900, double:3.162E-320)
            long r28 = r2 & r28
            int r18 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            r28 = 5120(0x1400, double:2.5296E-320)
            long r28 = r2 & r28
            int r28 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            long r19 = r2 & r19
            int r29 = (r19 > r22 ? 1 : (r19 == r22 ? 0 : -1))
            if (r29 == 0) goto L9e
            if (r17 == 0) goto L99
            java.lang.String r10 = ""
        L99:
            android.text.Spanned r10 = android.text.Html.fromHtml(r10)
            goto L9f
        L9e:
            r10 = 0
        L9f:
            if (r16 == 0) goto La6
            com.apple.android.music.common.CustomImageView r0 = r1.f70925X
            r0.setBackgroundColor(r11)
        La6:
            r16 = 4258(0x10a2, double:2.1037E-320)
            long r16 = r2 & r16
            int r0 = (r16 > r22 ? 1 : (r16 == r22 ? 0 : -1))
            if (r0 == 0) goto Lde
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            r17 = r8
            com.apple.android.music.common.CustomImageView r8 = r1.f70925X
            r11 = r13
            j7.a r13 = p199j7.a.SPECIFIC_RECTANGLE
            r16 = r12
            r12 = 0
            r19 = r14
            r14 = 0
            r20 = r10
            r10 = 0
            r21 = r11
            r11 = 0
            r31 = r17
            r17 = 0
            r32 = r7
            r7 = r0
            r0 = r32
            r33 = r2
            r3 = r31
            r31 = r33
            r2 = r19
            r19 = r5
            r5 = r20
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto Le8
        Lde:
            r31 = r2
            r19 = r5
            r0 = r7
            r3 = r8
            r5 = r10
            r21 = r13
            r2 = r14
        Le8:
            if (r18 == 0) goto L123
            androidx.constraintlayout.widget.ConstraintLayout r7 = r1.f71024o0
            android.view.animation.PathInterpolator r8 = p338q8.T1.f71163a
            java.lang.String r8 = "view"
            kotlin.jvm.internal.l.g(r7, r8)
            android.content.Context r8 = r7.getContext()
            java.lang.String r9 = "getContext(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            I.H0 r9 = new I.H0
            r10 = 7
            r9.<init>(r10)
            r18 = 2131100644(0x7f0603e4, float:1.7813675E38)
            r17 = r21
            r21 = 16
            r16 = r8
            r20 = r9
            int r8 = p338q8.T1.e(r16, r17, r18, r19, r20, r21)
            r11 = r17
            r9 = r19
            r7.setBackgroundColor(r8)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70928a0
            p338q8.T1.k(r7, r11, r9)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70929b0
            p338q8.T1.o(r7, r11, r9)
            goto L125
        L123:
            r11 = r21
        L125:
            long r7 = r31 & r26
            int r7 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r7 == 0) goto L130
            com.apple.android.music.collection.mediaapi.model.PreviewProgressView r7 = r1.f70926Y
            r7.setVisibility(r3)
        L130:
            if (r28 == 0) goto L139
            com.apple.android.music.collection.mediaapi.model.PreviewProgressView r3 = r1.f70926Y
            java.text.DateFormat r7 = p338q8.G0.f69971a
            r3.setPreviewProgress(r4)
        L139:
            r3 = 4352(0x1100, double:2.15E-320)
            long r3 = r31 & r3
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 == 0) goto L176
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.f70927Z
            android.view.animation.PathInterpolator r4 = p338q8.T1.f71163a
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r3, r4)
            android.content.Context r4 = r3.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.l.f(r4, r7)
            com.apple.android.music.player2.A0 r7 = new com.apple.android.music.player2.A0
            r10 = 7
            r7.<init>(r10)
            r18 = 2131099919(0x7f06010f, float:1.7812205E38)
            r21 = 24
            r19 = 0
            r16 = r4
            r20 = r7
            r17 = r11
            int r4 = p338q8.T1.e(r16, r17, r18, r19, r20, r21)
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
            r3.setButtonTintList(r4)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70929b0
            p338q8.T1.j(r3, r11)
        L176:
            long r3 = r31 & r24
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 == 0) goto L181
            com.apple.android.music.common.views.CustomCheckBox r3 = r1.f70927Z
            I2.a.a(r3, r6)
        L181:
            if (r29 == 0) goto L18f
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70928a0
            I2.e.a(r3, r5)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70928a0
            r4 = r30
            r3.setVisibility(r4)
        L18f:
            r3 = 4608(0x1200, double:2.2767E-320)
            long r3 = r31 & r3
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 == 0) goto L19c
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70929b0
            I2.e.a(r3, r2)
        L19c:
            r3 = 4612(0x1204, double:2.2786E-320)
            long r3 = r31 & r3
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 == 0) goto L1a9
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70929b0
            p338q8.T1.b(r1, r0, r2)
        L1a9:
            return
        L1aa:
            r0 = move-exception
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L1aa
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71025p0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4096(0x1000, double:2.0237E-320)
            r2.f71025p0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
