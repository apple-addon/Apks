package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G7 extends p338q8.F7 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70002o0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f70003g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70004h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70005i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70006j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70007k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f70008l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.c f70009m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f70010n0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.G7.f70002o0 = r0
            r1 = 2131363567(0x7f0a06ef, float:1.8346946E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public G7(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.G7.f70002o0
            r1 = 10
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 9
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = 2
            r3 = r0[r1]
            r7 = r3
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r10 = 1
            r3 = r0[r10]
            r9 = r3
            android.view.View r9 = (android.view.View) r9
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r11 = -1
            r3.f70010n0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r3.k(r11)
            android.view.View r11 = r3.f69924X
            r11.setTag(r2)
            android.widget.ImageView r11 = r3.f69925Y
            r11.setTag(r2)
            android.view.View r11 = r3.f69932f0
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r3.f70003g0 = r11
            r11.setTag(r2)
            r11 = 5
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f70004h0 = r11
            r11.setTag(r2)
            r11 = 6
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f70005i0 = r11
            r11.setTag(r2)
            r11 = 7
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f70006j0 = r11
            r11.setTag(r2)
            r11 = 8
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f70007k0 = r11
            r11.setTag(r2)
            android.view.View r11 = r3.f69931e0
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f70008l0 = r11
            U8.c r11 = new U8.c
            r11.<init>(r3, r1)
            r3.f70009m0 = r11
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L6a
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70010n0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70010n0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 271(0x10f, float:3.8E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70010n0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f70010n0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70010n0     // Catch: java.lang.Throwable -> L34
            r0 = 64
            long r4 = r4 | r0
            r2.f70010n0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f70010n0     // Catch: java.lang.Throwable -> L45
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f70010n0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f70010n0     // Catch: java.lang.Throwable -> L56
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f70010n0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L6a
            monitor-enter(r2)
            long r4 = r2.f70010n0     // Catch: java.lang.Throwable -> L67
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f70010n0 = r4     // Catch: java.lang.Throwable -> L67
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            return r3
        L67:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            throw r3
        L6a:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f69927a0
            int r0 = r1.f69928b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69926Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f69927a0
            int r1 = r2.f69928b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f69926Z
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
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f69926Z = r7
            monitor-enter(r5)
            long r6 = r5.f70010n0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f70010n0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69928b0 = r6
            monitor-enter(r5)
            long r6 = r5.f70010n0     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            long r6 = r6 | r3
            r5.f70010n0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 264(0x108, float:3.7E-43)
            if (r2 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f69929c0 = r6
            monitor-enter(r5)
            long r6 = r5.f70010n0     // Catch: java.lang.Throwable -> L5b
            r3 = 4
            long r6 = r6 | r3
            r5.f70010n0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 95
            if (r2 != r6) goto L79
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69927a0 = r7
            monitor-enter(r5)
            long r6 = r5.f70010n0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f70010n0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r2 = 175(0xaf, float:2.45E-43)
            if (r2 != r6) goto L98
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69930d0 = r6
            monitor-enter(r5)
            long r6 = r5.f70010n0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f70010n0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r47 = this;
            r1 = r47
            monitor-enter(r47)
            long r2 = r1.f70010n0     // Catch: java.lang.Throwable -> L343
            r4 = 0
            r1.f70010n0 = r4     // Catch: java.lang.Throwable -> L343
            monitor-exit(r47)     // Catch: java.lang.Throwable -> L343
            com.apple.android.music.model.CollectionItemView r9 = r1.f69926Z
            int r0 = r1.f69928b0
            boolean r6 = r1.f69929c0
            int r7 = r1.f69930d0
            r10 = 1989(0x7c5, double:9.827E-321)
            long r10 = r10 & r2
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r17 = 1217(0x4c1, double:6.013E-321)
            r19 = 1793(0x701, double:8.86E-321)
            r12 = 1025(0x401, double:5.064E-321)
            r16 = 0
            if (r8 == 0) goto Le6
            long r21 = r2 & r12
            int r8 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = r4
            if (r8 == 0) goto Lac
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            int r4 = p338q8.H7.N(r4, r9)
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            boolean r10 = r9 instanceof com.apple.android.music.model.Playlist
            if (r10 == 0) goto L4a
            r23 = r9
            com.apple.android.music.model.Playlist r23 = (com.apple.android.music.model.Playlist) r23
            java.util.Date r11 = r23.getLastModifiedDate()
            java.lang.String r5 = com.apple.android.music.utils.C4153i.k(r5, r11)
            goto L4b
        L4a:
            r5 = 0
        L4b:
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            java.lang.String r11 = p338q8.H7.M(r11, r9)
            r25 = r12
            android.view.View r12 = r1.f30564d
            android.content.Context r12 = r12.getContext()
            if (r10 == 0) goto L6b
            r10 = r9
            com.apple.android.music.model.Playlist r10 = (com.apple.android.music.model.Playlist) r10
            java.util.Date r10 = r10.getLastModifiedDate()
            java.lang.String r10 = com.apple.android.music.utils.C4153i.k(r12, r10)
            goto L6c
        L6b:
            r10 = 0
        L6c:
            if (r10 == 0) goto L77
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L77
            r10 = r16
            goto L79
        L77:
            r10 = 8
        L79:
            if (r9 == 0) goto L80
            float r12 = r9.getImageAspectRatio()
            goto L81
        L80:
            r12 = 0
        L81:
            if (r5 != 0) goto L85
            r13 = 1
            goto L87
        L85:
            r13 = r16
        L87:
            if (r11 != 0) goto L8c
            r23 = 1
            goto L8e
        L8c:
            r23 = r16
        L8e:
            if (r8 == 0) goto L9a
            if (r13 == 0) goto L97
            r27 = 4096(0x1000, double:2.0237E-320)
        L94:
            long r2 = r2 | r27
            goto L9a
        L97:
            r27 = 2048(0x800, double:1.012E-320)
            goto L94
        L9a:
            long r27 = r2 & r25
            int r8 = (r27 > r21 ? 1 : (r27 == r21 ? 0 : -1))
            if (r8 == 0) goto Lb7
            if (r23 == 0) goto La8
            r27 = 4194304(0x400000, double:2.0722615E-317)
        La5:
            long r2 = r2 | r27
            goto Lb7
        La8:
            r27 = 2097152(0x200000, double:1.036131E-317)
            goto La5
        Lac:
            r25 = r12
            r4 = r16
            r10 = r4
            r13 = r10
            r23 = r13
            r5 = 0
            r11 = 0
            r12 = 0
        Lb7:
            long r27 = r2 & r19
            int r8 = (r27 > r21 ? 1 : (r27 == r21 ? 0 : -1))
            if (r8 == 0) goto Lc8
            if (r9 == 0) goto Lc8
            boolean r8 = r9.isExplicit()
            java.lang.String r27 = r9.getTitle()
            goto Lcc
        Lc8:
            r8 = r16
            r27 = 0
        Lcc:
            long r28 = r2 & r17
            int r28 = (r28 > r21 ? 1 : (r28 == r21 ? 0 : -1))
            if (r28 == 0) goto Ldf
            if (r9 == 0) goto Ldf
            java.lang.String r28 = r9.getImageUrl()
            java.lang.String[] r29 = r9.getImageUrls()
            r30 = r27
            goto Lfa
        Ldf:
            r30 = r27
            r28 = 0
            r29 = 0
            goto Lfa
        Le6:
            r21 = r4
            r25 = r12
            r4 = r16
            r8 = r4
            r10 = r8
            r13 = r10
            r23 = r13
            r5 = 0
            r11 = 0
            r12 = 0
            r28 = 0
            r29 = 0
            r30 = 0
        Lfa:
            r31 = 1042(0x412, double:5.15E-321)
            long r33 = r2 & r31
            int r27 = (r33 > r21 ? 1 : (r33 == r21 ? 0 : -1))
            r33 = 1026(0x402, double:5.07E-321)
            if (r27 == 0) goto L14e
            long r35 = r2 & r33
            int r27 = (r35 > r21 ? 1 : (r35 == r21 ? 0 : -1))
            if (r27 == 0) goto L12d
            if (r0 != 0) goto L10f
            r35 = 1
            goto L111
        L10f:
            r35 = r16
        L111:
            if (r27 == 0) goto L11d
            if (r35 == 0) goto L11a
            r36 = 16384(0x4000, double:8.095E-320)
        L117:
            long r2 = r2 | r36
            goto L11d
        L11a:
            r36 = 8192(0x2000, double:4.0474E-320)
            goto L117
        L11d:
            if (r35 == 0) goto L12d
            androidx.constraintlayout.widget.ConstraintLayout r14 = r1.f70003g0
            android.content.res.Resources r14 = r14.getResources()
            r15 = 2131166626(0x7f0705a2, float:1.7947503E38)
            float r14 = r14.getDimension(r15)
            goto L12e
        L12d:
            r14 = 0
        L12e:
            if (r0 != r7) goto L132
            r7 = 1
            goto L134
        L132:
            r7 = r16
        L134:
            long r36 = r2 & r31
            int r15 = (r36 > r21 ? 1 : (r36 == r21 ? 0 : -1))
            if (r15 == 0) goto L146
            if (r7 == 0) goto L142
            r36 = 65536(0x10000, double:3.2379E-319)
        L13f:
            long r2 = r2 | r36
            goto L146
        L142:
            r36 = 32768(0x8000, double:1.61895E-319)
            goto L13f
        L146:
            if (r7 == 0) goto L14b
            r7 = 8
            goto L151
        L14b:
            r7 = r16
            goto L151
        L14e:
            r7 = r16
            r14 = 0
        L151:
            r36 = 1061(0x425, double:5.24E-321)
            long r38 = r2 & r36
            int r15 = (r38 > r21 ? 1 : (r38 == r21 ? 0 : -1))
            r38 = 1029(0x405, double:5.084E-321)
            r40 = 524288(0x80000, double:2.590327E-318)
            if (r15 == 0) goto L177
            if (r15 == 0) goto L16a
            if (r6 == 0) goto L168
            r42 = 1048576(0x100000, double:5.180654E-318)
            long r2 = r2 | r42
            goto L16a
        L168:
            long r2 = r2 | r40
        L16a:
            long r42 = r2 & r38
            int r15 = (r42 > r21 ? 1 : (r42 == r21 ? 0 : -1))
            if (r15 == 0) goto L177
            float r15 = p338q8.H7.P(r9, r6)
            r27 = r15
            goto L179
        L177:
            r27 = 0
        L179:
            long r42 = r2 & r25
            int r15 = (r42 > r21 ? 1 : (r42 == r21 ? 0 : -1))
            if (r15 == 0) goto L190
            if (r13 == 0) goto L183
            java.lang.String r5 = ""
        L183:
            if (r23 == 0) goto L187
            java.lang.String r11 = ""
        L187:
            android.text.Spanned r5 = android.text.Html.fromHtml(r5)
            android.text.Spanned r11 = android.text.Html.fromHtml(r11)
            goto L192
        L190:
            r5 = 0
            r11 = 0
        L192:
            long r40 = r2 & r40
            int r13 = (r40 > r21 ? 1 : (r40 == r21 ? 0 : -1))
            r23 = r8
            r8 = 2
            if (r13 == 0) goto L1bf
            if (r9 == 0) goto L1a4
            int r40 = r9.getLikeState()
            r15 = r40
            goto L1a6
        L1a4:
            r15 = r16
        L1a6:
            if (r15 != r8) goto L1aa
            r15 = 1
            goto L1ac
        L1aa:
            r15 = r16
        L1ac:
            if (r13 == 0) goto L1ba
            if (r15 == 0) goto L1b6
            r41 = 262144(0x40000, double:1.295163E-318)
        L1b3:
            long r2 = r2 | r41
            goto L1ba
        L1b6:
            r41 = 131072(0x20000, double:6.4758E-319)
            goto L1b3
        L1ba:
            if (r15 == 0) goto L1bd
            goto L1bf
        L1bd:
            r13 = 4
            goto L1c1
        L1bf:
            r13 = r16
        L1c1:
            long r36 = r2 & r36
            int r36 = (r36 > r21 ? 1 : (r36 == r21 ? 0 : -1))
            if (r36 == 0) goto L1d0
            if (r6 == 0) goto L1cc
            r24 = 8
            goto L1ce
        L1cc:
            r24 = r13
        L1ce:
            r16 = r24
        L1d0:
            long r31 = r2 & r31
            int r6 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r6 == 0) goto L1db
            android.view.View r6 = r1.f69924X
            r6.setVisibility(r7)
        L1db:
            long r6 = r2 & r25
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto L2aa
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            android.view.View r7 = r1.f69924X
            r13 = 0
            r15 = r14
            r14 = 0
            r24 = r8
            r8 = 0
            r25 = r10
            r10 = 0
            r26 = r11
            r11 = 0
            r31 = r12
            r12 = 0
            r32 = r15
            r15 = 0
            r37 = r16
            r16 = 0
            r41 = r2
            r44 = r23
            r2 = r24
            r45 = r27
            r3 = r31
            r46 = r37
            r23 = r0
            r0 = r26
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            android.view.View r6 = r1.f69932f0
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            int r7 = p338q8.H7.f70096c
            int r7 = r9.getContentType()
            r8 = 2131165640(0x7f0701c8, float:1.7945503E38)
            r10 = 6
            r11 = 2131165644(0x7f0701cc, float:1.794551E38)
            if (r7 == r2) goto L228
            r12 = 4
            if (r7 == r12) goto L228
            if (r7 == r10) goto L22a
        L228:
            r7 = r11
            goto L22b
        L22a:
            r7 = r8
        L22b:
            android.content.Context r12 = r6.getContext()
            android.content.res.Resources r12 = r12.getResources()
            float r7 = r12.getDimension(r7)
            android.view.ViewGroup$LayoutParams r12 = r6.getLayoutParams()
            int r7 = (int) r7
            r12.width = r7
            r6.setLayoutParams(r12)
            android.view.View r6 = r1.f69932f0
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            int r7 = r9.getContentType()
            if (r7 == r2) goto L250
            r12 = 4
            if (r7 == r12) goto L250
            if (r7 == r10) goto L251
        L250:
            r8 = r11
        L251:
            android.content.Context r2 = r6.getContext()
            android.content.res.Resources r2 = r2.getResources()
            float r2 = r2.getDimension(r8)
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            int r2 = (int) r2
            r7.height = r2
            r6.setLayoutParams(r7)
            android.view.View r2 = r1.f69932f0
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r2.setAspectRatio(r3)
            android.view.View r2 = r1.f69932f0
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r2.setBadgeContentItem(r9)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70004h0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70004h0
            r0.setVisibility(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70005i0
            p338q8.G0.w(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70005i0
            p338q8.G0.C(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70005i0
            p338q8.G0.t(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70006j0
            I2.e.a(r0, r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70006j0
            r10 = r25
            r0.setVisibility(r10)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            androidx.databinding.f r2 = r1.f30570k
            q8.w0 r2 = (p338q8.InterfaceC6171w0) r2
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70007k0
            r0.J(r2, r9)
            goto L2b6
        L2aa:
            r41 = r2
            r32 = r14
            r46 = r16
            r44 = r23
            r45 = r27
            r23 = r0
        L2b6:
            if (r36 == 0) goto L2bf
            android.widget.ImageView r0 = r1.f69925Y
            r2 = r46
            r0.setVisibility(r2)
        L2bf:
            r2 = 1024(0x400, double:5.06E-321)
            long r2 = r41 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L2dd
            android.view.View r0 = r1.f69932f0
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            r2 = 1
            r0.setSmallBadgeSize(r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f70003g0
            U8.b r2 = r1.f70008l0
            r0.setOnClickListener(r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f70003g0
            U8.c r2 = r1.f70009m0
            r0.setOnLongClickListener(r2)
        L2dd:
            long r2 = r41 & r17
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L2fb
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            android.view.View r0 = r1.f69932f0
            r7 = r0
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 0
            r8 = r28
            r12 = r29
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L2fb:
            long r2 = r41 & r33
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L316
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f70003g0
            r15 = r32
            I2.f.f(r0, r15)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            android.view.View r2 = r1.f69931e0
            r3 = r23
            r4 = 0
            r0.a(r3, r2, r4)
        L316:
            long r2 = r41 & r38
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L323
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f70003g0
            r15 = r45
            I2.f.c(r0, r15)
        L323:
            r2 = 1281(0x501, double:6.33E-321)
            long r2 = r41 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L333
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70005i0
            r2 = r30
            I2.e.a(r0, r2)
            goto L335
        L333:
            r2 = r30
        L335:
            long r3 = r41 & r19
            int r0 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r0 == 0) goto L342
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70005i0
            r8 = r44
            p338q8.T1.b(r0, r8, r2)
        L342:
            return
        L343:
            r0 = move-exception
            monitor-exit(r47)     // Catch: java.lang.Throwable -> L343
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70010n0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70010n0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
