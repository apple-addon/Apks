package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cb extends p338q8.Bb {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69721I0 = null;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69722J0 = null;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final p338q8.Rd f69723F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f69724G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public long f69725H0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 20
            r0.<init>(r1)
            p338q8.Cb.f69721I0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String r2 = "entitled_upcoming_badge"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 13
            r3 = 14
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            r4 = 2131558935(0x7f0d0217, float:1.87432E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Cb.f69722J0 = r0
            r1 = 2131363602(0x7f0a0712, float:1.8347017E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131362242(0x7f0a01c2, float:1.834426E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131362144(0x7f0a0160, float:1.834406E38)
            r2 = 16
            r0.put(r1, r2)
            r1 = 2131364420(0x7f0a0a44, float:1.8348677E38)
            r2 = 17
            r0.put(r1, r2)
            r1 = 2131362645(0x7f0a0355, float:1.8345076E38)
            r2 = 18
            r0.put(r1, r2)
            r1 = 2131362110(0x7f0a013e, float:1.8343991E38)
            r2 = 19
            r0.put(r1, r2)
            return
    }

    public Cb(androidx.databinding.f r20, android.view.View r21) {
            r19 = this;
            r2 = r21
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Cb.f69721I0
            android.util.SparseIntArray r1 = p338q8.Cb.f69722J0
            r3 = 20
            r4 = r20
            java.lang.Object[] r18 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r0 = 19
            r0 = r18[r0]
            androidx.constraintlayout.widget.Barrier r0 = (androidx.constraintlayout.widget.Barrier) r0
            r0 = 16
            r0 = r18[r0]
            androidx.constraintlayout.widget.Guideline r0 = (androidx.constraintlayout.widget.Guideline) r0
            r0 = 15
            r0 = r18[r0]
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            r0 = 1
            r0 = r18[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r1 = 11
            r1 = r18[r1]
            r5 = r1
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r1 = 7
            r1 = r18[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 6
            r1 = r18[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r1 = 18
            r1 = r18[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 8
            r1 = r18[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 2
            r1 = r18[r1]
            r9 = r1
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r1 = 5
            r1 = r18[r1]
            r10 = r1
            android.view.View r10 = (android.view.View) r10
            r1 = 4
            r1 = r18[r1]
            r11 = r1
            android.view.View r11 = (android.view.View) r11
            r1 = 12
            r1 = r18[r1]
            r12 = r1
            android.view.View r12 = (android.view.View) r12
            r1 = 0
            r1 = r18[r1]
            r13 = r1
            com.google.android.material.card.MaterialCardView r13 = (com.google.android.material.card.MaterialCardView) r13
            r1 = 17
            r1 = r18[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 10
            r1 = r18[r1]
            r14 = r1
            com.apple.android.music.common.views.CustomTextView r14 = (com.apple.android.music.common.views.CustomTextView) r14
            r1 = 9
            r1 = r18[r1]
            r15 = r1
            com.apple.android.music.common.views.CustomTextView r15 = (com.apple.android.music.common.views.CustomTextView) r15
            r1 = 14
            r1 = r18[r1]
            r16 = r1
            q8.D3 r16 = (p338q8.D3) r16
            r1 = 3
            r1 = r18[r1]
            r17 = r1
            android.view.TextureView r17 = (android.view.TextureView) r17
            r1 = r4
            r4 = r0
            r0 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f69724G0 = r3
            r0.f69725H0 = r3
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f69630Y
            r3 = 0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69631Z
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69632a0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69633b0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69634c0
            r1.setTag(r3)
            com.apple.android.music.common.CustomImageView r1 = r0.f69635d0
            r1.setTag(r3)
            android.view.View r1 = r0.f69636e0
            r1.setTag(r3)
            android.view.View r1 = r0.f69637f0
            r1.setTag(r3)
            r1 = 13
            r1 = r18[r1]
            q8.Rd r1 = (p338q8.Rd) r1
            r0.f69723F0 = r1
            if (r1 == 0) goto Lca
            r1.l = r0
        Lca:
            com.google.android.material.card.MaterialCardView r1 = r0.f69639h0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69640i0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69641j0
            r1.setTag(r3)
            q8.D3 r1 = r0.f69642k0
            if (r1 == 0) goto Ldf
            r1.l = r0
        Ldf:
            android.view.TextureView r1 = r0.f69643l0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.D3 r5 = (p338q8.D3) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69724G0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69724G0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69653v0 = r5
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 136(0x88, float:1.9E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f69644m0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 411(0x19b, float:5.76E-43)
            if (r1 != r5) goto L56
            java.lang.String r6 = (java.lang.String) r6
            r4.f69649r0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 113(0x71, float:1.58E-43)
            if (r1 != r5) goto L75
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69657z0 = r5
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L72
            r2 = 16
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 26
            if (r1 != r5) goto L90
            java.lang.String r6 = (java.lang.String) r6
            r4.f69646o0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L8d
            r2 = 32
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 236(0xec, float:3.31E-43)
            if (r1 != r5) goto Lab
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f69625B0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> La8
            r2 = 64
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto Lc6
            java.lang.String r6 = (java.lang.String) r6
            r4.f69645n0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> Lc3
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r1 = 412(0x19c, float:5.77E-43)
            if (r1 != r5) goto Le1
            java.lang.String r6 = (java.lang.String) r6
            r4.f69648q0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> Lde
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> Lde
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lde:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            throw r5
        Le1:
            r1 = 432(0x1b0, float:6.05E-43)
            if (r1 != r5) goto Lfc
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f69654w0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> Lf9
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf9:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            throw r5
        Lfc:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L117
            java.lang.String r6 = (java.lang.String) r6
            r4.f69650s0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L114
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L114
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L114
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L114:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L114
            throw r5
        L117:
            r1 = 460(0x1cc, float:6.45E-43)
            if (r1 != r5) goto L132
            java.lang.String r6 = (java.lang.String) r6
            r4.f69647p0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L12f
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L12f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L12f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12f
            throw r5
        L132:
            r1 = 222(0xde, float:3.11E-43)
            if (r1 != r5) goto L151
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69656y0 = r5
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L14e
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            throw r5
        L151:
            r1 = 41
            if (r1 != r5) goto L16c
            java.util.List r6 = (java.util.List) r6
            r4.f69628E0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L169
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L169
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L169
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L169:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L169
            throw r5
        L16c:
            r1 = 454(0x1c6, float:6.36E-43)
            if (r1 != r5) goto L187
            java.lang.String r6 = (java.lang.String) r6
            r4.f69627D0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L184
            r2 = 16384(0x4000, double:8.095E-320)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L184
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L184
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L184:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L184
            throw r5
        L187:
            r1 = 153(0x99, float:2.14E-43)
            if (r1 != r5) goto L1a3
            java.lang.String r6 = (java.lang.String) r6
            r4.f69624A0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L1a0
            r2 = 32768(0x8000, double:1.61895E-319)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L1a0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1a0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a0
            throw r5
        L1a3:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L1bf
            java.lang.String r6 = (java.lang.String) r6
            r4.f69652u0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L1bc
            r2 = 65536(0x10000, double:3.2379E-319)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L1bc
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1bc
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1bc:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1bc
            throw r5
        L1bf:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L1db
            java.lang.String r6 = (java.lang.String) r6
            r4.f69651t0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L1d8
            r2 = 131072(0x20000, double:6.4758E-319)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L1d8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d8
            throw r5
        L1db:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L1f7
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f69626C0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L1f4
            r2 = 262144(0x40000, double:1.295163E-318)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L1f4
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f4
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1f4:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f4
            throw r5
        L1f7:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L213
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f69655x0 = r6
            monitor-enter(r4)
            long r5 = r4.f69724G0     // Catch: java.lang.Throwable -> L210
            r2 = 524288(0x80000, double:2.590327E-318)
            long r5 = r5 | r2
            r4.f69724G0 = r5     // Catch: java.lang.Throwable -> L210
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L210
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L210:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L210
            throw r5
        L213:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r129 = this;
            r1 = r129
            monitor-enter(r129)
            long r2 = r1.f69724G0     // Catch: java.lang.Throwable -> L751
            r4 = 0
            r1.f69724G0 = r4     // Catch: java.lang.Throwable -> L751
            long r6 = r1.f69725H0     // Catch: java.lang.Throwable -> L751
            r1.f69725H0 = r4     // Catch: java.lang.Throwable -> L751
            monitor-exit(r129)     // Catch: java.lang.Throwable -> L751
            boolean r0 = r1.f69653v0
            java.lang.String r8 = r1.f69644m0
            java.lang.String r9 = r1.f69649r0
            boolean r10 = r1.f69657z0
            java.lang.String r11 = r1.f69646o0
            java.lang.Boolean r12 = r1.f69625B0
            java.lang.String r15 = r1.f69645n0
            java.lang.String r13 = r1.f69648q0
            java.lang.Integer r14 = r1.f69654w0
            r24 = r4
            java.lang.String r4 = r1.f69650s0
            java.lang.String r5 = r1.f69647p0
            r16 = r2
            boolean r2 = r1.f69656y0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r3 = r1.f69628E0
            r18 = r2
            java.lang.String r2 = r1.f69627D0
            r19 = r5
            java.lang.String r5 = r1.f69624A0
            r20 = r5
            java.lang.String r5 = r1.f69652u0
            r21 = r5
            java.lang.String r5 = r1.f69651t0
            r22 = r5
            java.lang.Integer r5 = r1.f69626C0
            r23 = r5
            java.lang.Integer r5 = r1.f69655x0
            r26 = 1049602(0x100402, double:5.185723E-318)
            long r28 = r16 & r26
            int r28 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            r29 = 36029346774777856(0x80008000000000, double:2.8484422066796095E-306)
            r31 = 72058693549555712(0x100010000000000, double:7.292902078643203E-304)
            r33 = 1049600(0x100400, double:5.185713E-318)
            r35 = 8
            r36 = r5
            if (r28 == 0) goto L85
            long r37 = r16 & r33
            int r28 = (r37 > r24 ? 1 : (r37 == r24 ? 0 : -1))
            if (r28 == 0) goto L85
            boolean r37 = android.text.TextUtils.isEmpty(r4)
            if (r28 == 0) goto L71
            if (r37 == 0) goto L6f
            long r16 = r16 | r31
            goto L71
        L6f:
            long r16 = r16 | r29
        L71:
            if (r37 == 0) goto L76
            r28 = r35
            goto L78
        L76:
            r28 = 0
        L78:
            if (r37 == 0) goto L7d
            r37 = 1065353216(0x3f800000, float:1.0)
            goto L80
        L7d:
            r37 = 1061997773(0x3f4ccccd, float:0.8)
        L80:
            r39 = r28
        L82:
            r40 = r37
            goto L8a
        L85:
            r37 = 0
            r39 = 0
            goto L82
        L8a:
            r37 = 1048584(0x100008, double:5.180693E-318)
            long r41 = r16 & r37
            int r28 = (r41 > r24 ? 1 : (r41 == r24 ? 0 : -1))
            r41 = 2
            r42 = 2
            r44 = 1
            r45 = 35184372088832(0x200000000000, double:1.73833895195875E-310)
            r47 = 4
            r49 = 70368744177664(0x400000000000, double:3.4766779039175E-310)
            if (r28 == 0) goto Lec
            boolean r51 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto Lae
            r52 = r44
            goto Lb0
        Lae:
            r52 = 0
        Lb0:
            if (r28 == 0) goto Lbd
            if (r51 == 0) goto Lb9
            long r16 = r16 | r49
            long r6 = r6 | r47
            goto Lbd
        Lb9:
            long r16 = r16 | r45
            long r6 = r6 | r42
        Lbd:
            long r53 = r16 & r37
            int r28 = (r53 > r24 ? 1 : (r53 == r24 ? 0 : -1))
            if (r28 == 0) goto Ld3
            if (r52 == 0) goto Lcd
            r53 = 17179869184(0x400000000, double:8.487983164E-314)
        Lca:
            long r16 = r16 | r53
            goto Ld3
        Lcd:
            r53 = 8589934592(0x200000000, double:4.243991582E-314)
            goto Lca
        Ld3:
            if (r51 == 0) goto Ld8
            r28 = r35
            goto Lda
        Ld8:
            r28 = 0
        Lda:
            if (r51 == 0) goto Ldf
            r51 = r41
            goto Le1
        Ldf:
            r51 = r44
        Le1:
            r5 = r28
            r127 = r6
            r6 = r51
            r7 = r52
            r51 = r127
            goto Lf1
        Lec:
            r51 = r6
            r5 = 0
            r6 = 0
            r7 = 0
        Lf1:
            r53 = 1246492(0x13051c, double:6.15849E-318)
            long r53 = r16 & r53
            int r53 = (r53 > r24 ? 1 : (r53 == r24 ? 0 : -1))
            r54 = 1246228(0x130414, double:6.157184E-318)
            r56 = 1048856(0x100118, double:5.182037E-318)
            r58 = 65536(0x10000, double:3.2379E-319)
            r60 = 4294967296(0x100000000, double:2.121995791E-314)
            if (r53 == 0) goto L12a
            long r62 = r16 & r54
            int r53 = (r62 > r24 ? 1 : (r62 == r24 ? 0 : -1))
            if (r53 == 0) goto L11a
            if (r10 == 0) goto L113
            long r16 = r16 | r60
            goto L11a
        L113:
            r62 = 2147483648(0x80000000, double:1.0609978955E-314)
            long r16 = r16 | r62
        L11a:
            long r62 = r16 & r56
            int r53 = (r62 > r24 ? 1 : (r62 == r24 ? 0 : -1))
            if (r53 == 0) goto L12a
            if (r10 == 0) goto L125
            long r51 = r51 | r58
            goto L12a
        L125:
            r62 = 32768(0x8000, double:1.61895E-319)
            long r51 = r51 | r62
        L12a:
            r62 = 1048608(0x100020, double:5.18081E-318)
            long r64 = r16 & r62
            int r53 = (r64 > r24 ? 1 : (r64 == r24 ? 0 : -1))
            if (r53 == 0) goto L138
            int r11 = com.apple.android.music.utils.F.o(r11)
            goto L139
        L138:
            r11 = 0
        L139:
            r64 = 1048640(0x100040, double:5.18097E-318)
            long r66 = r16 & r64
            int r53 = (r66 > r24 ? 1 : (r66 == r24 ? 0 : -1))
            if (r53 == 0) goto L158
            boolean r12 = androidx.databinding.ViewDataBinding.f0(r12)
            if (r53 == 0) goto L152
            if (r12 == 0) goto L14f
            r66 = 16
        L14c:
            long r51 = r51 | r66
            goto L152
        L14f:
            r66 = 8
            goto L14c
        L152:
            if (r12 == 0) goto L155
            goto L158
        L155:
            r12 = r35
            goto L159
        L158:
            r12 = 0
        L159:
            r66 = 1835136(0x1c0080, double:9.066777E-318)
            long r68 = r16 & r66
            int r53 = (r68 > r24 ? 1 : (r68 == r24 ? 0 : -1))
            if (r53 == 0) goto L167
            int r36 = androidx.databinding.ViewDataBinding.e0(r36)
            goto L169
        L167:
            r36 = 0
        L169:
            r68 = 1048832(0x100100, double:5.18192E-318)
            long r70 = r16 & r68
            int r53 = (r70 > r24 ? 1 : (r70 == r24 ? 0 : -1))
            r70 = 131072(0x20000, double:6.4758E-319)
            r72 = 576460752303423488(0x800000000000000, double:3.785766995733679E-270)
            r74 = 262144(0x40000, double:1.295163E-318)
            r76 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            r78 = 9007199254740992(0x20000000000000, double:4.450147717014403E-308)
            if (r53 == 0) goto L1be
            if (r13 != 0) goto L183
            r80 = r44
            goto L185
        L183:
            r80 = 0
        L185:
            boolean r81 = android.text.TextUtils.isEmpty(r13)
            if (r53 == 0) goto L194
            if (r80 == 0) goto L192
            r82 = 18014398509481984(0x40000000000000, double:1.7800590868057611E-307)
            long r16 = r16 | r82
            goto L194
        L192:
            long r16 = r16 | r78
        L194:
            long r82 = r16 & r68
            int r53 = (r82 > r24 ? 1 : (r82 == r24 ? 0 : -1))
            if (r53 == 0) goto L1a5
            if (r81 == 0) goto L1a1
            long r16 = r16 | r76
            long r51 = r51 | r74
            goto L1a5
        L1a1:
            long r16 = r16 | r72
            long r51 = r51 | r70
        L1a5:
            if (r81 == 0) goto L1a8
            goto L1aa
        L1a8:
            r41 = r44
        L1aa:
            if (r81 == 0) goto L1af
            r53 = r35
            goto L1b1
        L1af:
            r53 = 0
        L1b1:
            r127 = r41
            r41 = r7
            r7 = r127
            r127 = r53
            r53 = r9
            r9 = r127
            goto L1c6
        L1be:
            r41 = r7
            r53 = r9
            r7 = 0
            r9 = 0
            r80 = 0
        L1c6:
            r81 = 1049088(0x100200, double:5.183183E-318)
            long r83 = r16 & r81
            int r83 = (r83 > r24 ? 1 : (r83 == r24 ? 0 : -1))
            if (r83 == 0) goto L1f0
            if (r14 != 0) goto L1d4
            r84 = r44
            goto L1d6
        L1d4:
            r84 = 0
        L1d6:
            if (r83 == 0) goto L1f2
            if (r84 == 0) goto L1e6
            r85 = 4611967562127769600(0x4001001000400000, double:2.12503051944077)
            long r16 = r16 | r85
            r85 = 64
        L1e3:
            long r51 = r51 | r85
            goto L1f2
        L1e6:
            r85 = 2305983781063884800(0x2000800800200000, double:1.538294157029452E-154)
            long r16 = r16 | r85
            r85 = 32
            goto L1e3
        L1f0:
            r84 = 0
        L1f2:
            r85 = 1050624(0x100800, double:5.19077E-318)
            long r87 = r16 & r85
            int r83 = (r87 > r24 ? 1 : (r87 == r24 ? 0 : -1))
            if (r83 == 0) goto L21b
            boolean r19 = android.text.TextUtils.isEmpty(r19)
            if (r83 == 0) goto L20d
            if (r19 == 0) goto L209
            r87 = 1073741824(0x40000000, double:5.304989477E-315)
        L206:
            long r16 = r16 | r87
            goto L20d
        L209:
            r87 = 536870912(0x20000000, double:2.65249474E-315)
            goto L206
        L20d:
            if (r19 == 0) goto L212
            r19 = r35
            goto L214
        L212:
            r19 = 0
        L214:
            r127 = r19
            r19 = r10
            r10 = r127
            goto L21e
        L21b:
            r19 = r10
            r10 = 0
        L21e:
            r87 = 1052672(0x101000, double:5.20089E-318)
            long r89 = r16 & r87
            int r83 = (r89 > r24 ? 1 : (r89 == r24 ? 0 : -1))
            if (r83 == 0) goto L242
            if (r83 == 0) goto L234
            if (r18 == 0) goto L230
            r89 = 1
            long r51 = r51 | r89
            goto L234
        L230:
            r89 = -9223372036854775808
            long r16 = r16 | r89
        L234:
            if (r18 == 0) goto L239
            r18 = 0
            goto L23b
        L239:
            r18 = r35
        L23b:
            r127 = r18
            r18 = r13
            r13 = r127
            goto L245
        L242:
            r18 = r13
            r13 = 0
        L245:
            r89 = 1064960(0x104000, double:5.2616E-318)
            long r91 = r16 & r89
            int r83 = (r91 > r24 ? 1 : (r91 == r24 ? 0 : -1))
            if (r83 == 0) goto L26e
            boolean r91 = android.text.TextUtils.isEmpty(r2)
            if (r83 == 0) goto L260
            if (r91 == 0) goto L25c
            r92 = 16777216(0x1000000, double:8.289046E-317)
        L259:
            long r16 = r16 | r92
            goto L260
        L25c:
            r92 = 8388608(0x800000, double:4.144523E-317)
            goto L259
        L260:
            if (r91 == 0) goto L265
            r83 = r35
            goto L267
        L265:
            r83 = 0
        L267:
            r127 = r83
            r83 = r10
            r10 = r127
            goto L271
        L26e:
            r83 = r10
            r10 = 0
        L271:
            r91 = 1081344(0x108000, double:5.34255E-318)
            long r93 = r16 & r91
            int r93 = (r93 > r24 ? 1 : (r93 == r24 ? 0 : -1))
            r94 = 134217728(0x8000000, double:6.63123685E-316)
            r96 = 0
            if (r93 == 0) goto L2c8
            boolean r97 = android.text.TextUtils.isEmpty(r20)
            if (r93 == 0) goto L296
            if (r97 == 0) goto L28f
            r98 = 268435456(0x10000000, double:1.32624737E-315)
            long r16 = r16 | r98
            long r51 = r51 | r68
            goto L296
        L28f:
            long r16 = r16 | r94
            r98 = 524416(0x80080, double:2.59096E-318)
            long r51 = r51 | r98
        L296:
            r93 = r14
            if (r97 == 0) goto L2aa
            android.view.View r14 = r1.f69636e0
            android.content.Context r14 = r14.getContext()
            r98 = r15
            r15 = 2131232688(0x7f0807b0, float:1.8081492E38)
            android.graphics.drawable.Drawable r14 = Bj.a.f(r14, r15)
            goto L2ae
        L2aa:
            r98 = r15
            r14 = r96
        L2ae:
            if (r97 == 0) goto L2c0
            android.view.View r15 = r1.f69637f0
            android.content.Context r15 = r15.getContext()
            r99 = r14
            r14 = 2131232845(0x7f08084d, float:1.808181E38)
            android.graphics.drawable.Drawable r14 = Bj.a.f(r15, r14)
            goto L2c4
        L2c0:
            r99 = r14
            r14 = r96
        L2c4:
            r15 = r14
            r14 = r99
            goto L2d1
        L2c8:
            r93 = r14
            r98 = r15
            r14 = r96
            r15 = r14
            r97 = 0
        L2d1:
            r99 = 1114112(0x110000, double:5.504445E-318)
            long r101 = r16 & r99
            int r101 = (r101 > r24 ? 1 : (r101 == r24 ? 0 : -1))
            r102 = 144115188075855872(0x200000000000000, double:4.778309726736481E-299)
            r104 = 288230376151711744(0x400000000000000, double:2.0522684006491881E-289)
            if (r101 == 0) goto L316
            if (r21 != 0) goto L2e3
            r106 = r44
            goto L2e5
        L2e3:
            r106 = 0
        L2e5:
            boolean r107 = android.text.TextUtils.isEmpty(r21)
            if (r101 == 0) goto L2fb
            if (r106 == 0) goto L2f5
            r108 = 17592186044416(0x100000000000, double:8.691694759794E-311)
        L2f2:
            long r16 = r16 | r108
            goto L2fb
        L2f5:
            r108 = 8796093022208(0x80000000000, double:4.345847379897E-311)
            goto L2f2
        L2fb:
            long r108 = r16 & r99
            int r101 = (r108 > r24 ? 1 : (r108 == r24 ? 0 : -1))
            if (r101 == 0) goto L308
            if (r107 == 0) goto L306
            long r16 = r16 | r104
            goto L308
        L306:
            long r16 = r16 | r102
        L308:
            if (r107 == 0) goto L30d
            r101 = r35
            goto L30f
        L30d:
            r101 = 0
        L30f:
            r127 = r101
            r101 = r14
            r14 = r127
            goto L31b
        L316:
            r101 = r14
            r14 = 0
            r106 = 0
        L31b:
            r107 = 1179648(0x120000, double:5.828236E-318)
            long r109 = r16 & r107
            int r109 = (r109 > r24 ? 1 : (r109 == r24 ? 0 : -1))
            if (r109 == 0) goto L357
            boolean r110 = android.text.TextUtils.isEmpty(r22)
            if (r22 != 0) goto L32d
            r111 = r44
            goto L32f
        L32d:
            r111 = 0
        L32f:
            if (r109 == 0) goto L33b
            if (r110 == 0) goto L338
            r112 = 4096(0x1000, double:2.0237E-320)
        L335:
            long r51 = r51 | r112
            goto L33b
        L338:
            r112 = 2048(0x800, double:1.012E-320)
            goto L335
        L33b:
            if (r109 == 0) goto L349
            if (r111 == 0) goto L345
            r112 = 67108864(0x4000000, double:3.3156184E-316)
        L342:
            long r16 = r16 | r112
            goto L349
        L345:
            r112 = 33554432(0x2000000, double:1.6578092E-316)
            goto L342
        L349:
            if (r110 == 0) goto L34e
            r109 = r35
            goto L350
        L34e:
            r109 = 0
        L350:
            r127 = r109
            r109 = r10
            r10 = r127
            goto L35c
        L357:
            r109 = r10
            r10 = 0
            r111 = 0
        L35c:
            long r112 = r16 & r81
            int r110 = (r112 > r24 ? 1 : (r112 == r24 ? 0 : -1))
            if (r110 == 0) goto L3cc
            r110 = r15
            r15 = 2131100754(0x7f060452, float:1.7813898E38)
            r112 = r2
            if (r84 == 0) goto L372
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69632a0
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r15)
            goto L376
        L372:
            int r2 = r93.intValue()
        L376:
            r113 = r2
            if (r84 == 0) goto L381
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69640i0
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r15)
            goto L385
        L381:
            int r2 = r93.intValue()
        L385:
            r114 = r2
            if (r84 == 0) goto L390
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69641j0
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r15)
            goto L394
        L390:
            int r2 = r93.intValue()
        L394:
            r115 = r0
            if (r84 == 0) goto L39f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69631Z
            int r0 = androidx.databinding.ViewDataBinding.p(r0, r15)
            goto L3a3
        L39f:
            int r0 = r93.intValue()
        L3a3:
            if (r84 == 0) goto L3ae
            r84 = r0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69633b0
            int r0 = androidx.databinding.ViewDataBinding.p(r0, r15)
            goto L3b4
        L3ae:
            r84 = r0
            int r0 = r93.intValue()
        L3b4:
            r15 = 1056964608(0x3f000000, float:0.5)
            int r15 = com.apple.android.music.utils.F.e(r15, r2)
            r93 = r10
            r10 = r2
            r2 = r84
            r84 = r93
            r93 = r113
            r113 = r15
            r15 = r93
            r93 = r4
            r4 = r114
            goto L3dd
        L3cc:
            r115 = r0
            r112 = r2
            r110 = r15
            r93 = r4
            r84 = r10
            r0 = 0
            r2 = 0
            r4 = 0
            r10 = 0
            r15 = 0
            r113 = 0
        L3dd:
            long r116 = r16 & r60
            int r114 = (r116 > r24 ? 1 : (r116 == r24 ? 0 : -1))
            r116 = 2199023255552(0x20000000000, double:1.086461844974E-311)
            if (r114 == 0) goto L3fd
            boolean r118 = android.text.TextUtils.isEmpty(r8)
            r119 = r118 ^ 1
            if (r114 == 0) goto L3ff
            if (r118 != 0) goto L3fa
            r120 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r16 = r16 | r120
            goto L3ff
        L3fa:
            long r16 = r16 | r116
            goto L3ff
        L3fd:
            r119 = 0
        L3ff:
            long r78 = r16 & r78
            int r78 = (r78 > r24 ? 1 : (r78 == r24 ? 0 : -1))
            r120 = 2251799813685248(0x8000000000000, double:1.1125369292536007E-308)
            if (r78 != 0) goto L40d
            long r78 = r51 & r58
            int r78 = (r78 > r24 ? 1 : (r78 == r24 ? 0 : -1))
            if (r78 == 0) goto L43a
        L40d:
            long r78 = r51 & r58
            int r78 = (r78 > r24 ? 1 : (r78 == r24 ? 0 : -1))
            if (r78 == 0) goto L43a
            boolean r78 = android.text.TextUtils.isEmpty(r18)
            long r122 = r16 & r68
            int r79 = (r122 > r24 ? 1 : (r122 == r24 ? 0 : -1))
            if (r79 == 0) goto L428
            if (r78 == 0) goto L424
            long r16 = r16 | r76
            long r51 = r51 | r74
            goto L428
        L424:
            long r16 = r16 | r72
            long r51 = r51 | r70
        L428:
            r70 = r78 ^ 1
            long r71 = r51 & r58
            int r71 = (r71 > r24 ? 1 : (r71 == r24 ? 0 : -1))
            if (r71 == 0) goto L43c
            if (r78 != 0) goto L437
            r71 = 4503599627370496(0x10000000000000, double:2.2250738585072014E-308)
            long r16 = r16 | r71
            goto L43c
        L437:
            long r16 = r16 | r120
            goto L43c
        L43a:
            r70 = 0
        L43c:
            long r71 = r16 & r94
            int r71 = (r71 > r24 ? 1 : (r71 == r24 ? 0 : -1))
            if (r71 == 0) goto L44b
            int r20 = com.apple.android.music.utils.F.o(r20)
            java.lang.Integer r20 = java.lang.Integer.valueOf(r20)
            goto L44d
        L44b:
            r20 = r96
        L44d:
            long r71 = r16 & r107
            int r71 = (r71 > r24 ? 1 : (r71 == r24 ? 0 : -1))
            if (r71 == 0) goto L461
            if (r111 == 0) goto L458
            java.lang.String r71 = ""
            goto L45a
        L458:
            r71 = r22
        L45a:
            android.text.Spanned r71 = android.text.Html.fromHtml(r71)
            r124 = r71
            goto L463
        L461:
            r124 = r96
        L463:
            long r71 = r16 & r91
            int r71 = (r71 > r24 ? 1 : (r71 == r24 ? 0 : -1))
            if (r71 == 0) goto L472
            if (r97 == 0) goto L46d
            r20 = r96
        L46d:
            r71 = r3
            r3 = r20
            goto L476
        L472:
            r71 = r3
            r3 = r96
        L476:
            long r72 = r16 & r37
            int r20 = (r72 > r24 ? 1 : (r72 == r24 ? 0 : -1))
            if (r20 == 0) goto L48e
            if (r41 == 0) goto L481
            java.lang.String r41 = ""
            goto L483
        L481:
            r41 = r53
        L483:
            android.text.Spanned r41 = android.text.Html.fromHtml(r41)
            r127 = r41
            r41 = r12
            r12 = r127
            goto L492
        L48e:
            r41 = r12
            r12 = r96
        L492:
            long r72 = r16 & r99
            int r72 = (r72 > r24 ? 1 : (r72 == r24 ? 0 : -1))
            if (r72 == 0) goto L4aa
            if (r106 == 0) goto L49d
            java.lang.String r72 = ""
            goto L49f
        L49d:
            r72 = r21
        L49f:
            android.text.Spanned r72 = android.text.Html.fromHtml(r72)
            r127 = r72
            r72 = r3
            r3 = r127
            goto L4ae
        L4aa:
            r72 = r3
            r3 = r96
        L4ae:
            long r73 = r16 & r68
            int r73 = (r73 > r24 ? 1 : (r73 == r24 ? 0 : -1))
            if (r73 == 0) goto L4bc
            if (r80 == 0) goto L4b8
            java.lang.String r18 = ""
        L4b8:
            android.text.Spanned r96 = android.text.Html.fromHtml(r18)
        L4bc:
            r18 = r11
            r11 = r96
            long r73 = r16 & r120
            int r73 = (r73 > r24 ? 1 : (r73 == r24 ? 0 : -1))
            if (r73 == 0) goto L4da
            boolean r53 = android.text.TextUtils.isEmpty(r53)
            if (r20 == 0) goto L4d7
            if (r53 == 0) goto L4d3
            long r16 = r16 | r49
            long r51 = r51 | r47
            goto L4d7
        L4d3:
            long r16 = r16 | r45
            long r51 = r51 | r42
        L4d7:
            r20 = r53 ^ 1
            goto L4dc
        L4da:
            r20 = 0
        L4dc:
            long r42 = r16 & r116
            int r42 = (r42 > r24 ? 1 : (r42 == r24 ? 0 : -1))
            if (r42 == 0) goto L4f6
            boolean r42 = android.text.TextUtils.isEmpty(r93)
            long r45 = r16 & r33
            int r43 = (r45 > r24 ? 1 : (r45 == r24 ? 0 : -1))
            if (r43 == 0) goto L4f3
            if (r42 == 0) goto L4f1
            long r16 = r16 | r31
            goto L4f3
        L4f1:
            long r16 = r16 | r29
        L4f3:
            r29 = r42 ^ 1
            goto L4f8
        L4f6:
            r29 = 0
        L4f8:
            long r30 = r16 & r60
            int r30 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            r31 = 562949953421312(0x2000000000000, double:2.781342323134E-309)
            if (r30 == 0) goto L510
            if (r119 == 0) goto L504
            r29 = r44
        L504:
            if (r30 == 0) goto L512
            if (r29 == 0) goto L50d
            r42 = 1125899906842624(0x4000000000000, double:5.562684646268003E-309)
            long r16 = r16 | r42
            goto L512
        L50d:
            long r16 = r16 | r31
            goto L512
        L510:
            r29 = 0
        L512:
            long r42 = r51 & r58
            int r30 = (r42 > r24 ? 1 : (r42 == r24 ? 0 : -1))
            if (r30 == 0) goto L51d
            if (r70 == 0) goto L51f
            r20 = r44
            goto L51f
        L51d:
            r20 = 0
        L51f:
            long r42 = r16 & r56
            int r30 = (r42 > r24 ? 1 : (r42 == r24 ? 0 : -1))
            if (r30 == 0) goto L534
            if (r19 == 0) goto L528
            goto L52a
        L528:
            r20 = 0
        L52a:
            if (r20 == 0) goto L52f
            r20 = 0
            goto L531
        L52f:
            r20 = r35
        L531:
            r125 = r20
            goto L536
        L534:
            r125 = 0
        L536:
            long r30 = r16 & r31
            int r20 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            if (r20 == 0) goto L543
            boolean r20 = android.text.TextUtils.isEmpty(r22)
            r20 = r20 ^ 1
            goto L545
        L543:
            r20 = 0
        L545:
            long r30 = r16 & r60
            int r22 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            r30 = 137438953472(0x2000000000, double:6.7903865311E-313)
            if (r22 == 0) goto L563
            if (r29 == 0) goto L554
            r20 = r44
        L554:
            if (r22 == 0) goto L565
            if (r20 == 0) goto L560
            r42 = 274877906944(0x4000000000, double:1.35807730622E-312)
            long r16 = r16 | r42
            goto L565
        L560:
            long r16 = r16 | r30
            goto L565
        L563:
            r20 = 0
        L565:
            long r29 = r16 & r30
            int r22 = (r29 > r24 ? 1 : (r29 == r24 ? 0 : -1))
            if (r22 == 0) goto L581
            boolean r21 = android.text.TextUtils.isEmpty(r21)
            long r29 = r16 & r99
            int r22 = (r29 > r24 ? 1 : (r29 == r24 ? 0 : -1))
            if (r22 == 0) goto L57c
            if (r21 == 0) goto L57a
            long r16 = r16 | r104
            goto L57c
        L57a:
            long r16 = r16 | r102
        L57c:
            r21 = r21 ^ 1
        L57e:
            r29 = r16
            goto L584
        L581:
            r21 = 0
            goto L57e
        L584:
            long r16 = r29 & r60
            int r16 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r16 == 0) goto L590
            if (r20 == 0) goto L58d
            goto L592
        L58d:
            r44 = r21
            goto L592
        L590:
            r44 = 0
        L592:
            long r16 = r29 & r54
            int r31 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r31 == 0) goto L5a4
            if (r19 == 0) goto L59b
            goto L59d
        L59b:
            r44 = 0
        L59d:
            if (r44 == 0) goto L5a1
            r35 = 0
        L5a1:
            r126 = r35
            goto L5a6
        L5a4:
            r126 = 0
        L5a6:
            long r16 = r29 & r81
            int r16 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r16 == 0) goto L5d1
            r16 = r13
            com.apple.android.music.common.views.CustomTextView r13 = r1.f69631Z
            r13.setTextColor(r2)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69632a0
            r2.setTextColor(r15)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69633b0
            r2.setTextColor(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69640i0
            r0.setTextColor(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69641j0
            r0.setTextColor(r10)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69641j0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r113)
            r0.setExplicitBadgeColor(r2)
            goto L5d3
        L5d1:
            r16 = r13
        L5d3:
            long r19 = r29 & r99
            int r0 = (r19 > r24 ? 1 : (r19 == r24 ? 0 : -1))
            if (r0 == 0) goto L5e3
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69631Z
            I2.e.a(r0, r3)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69631Z
            r0.setVisibility(r14)
        L5e3:
            long r2 = r29 & r37
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L5f8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69632a0
            I2.e.a(r0, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69632a0
            r0.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69633b0
            r0.setMaxLines(r6)
        L5f8:
            long r2 = r29 & r68
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L60d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69632a0
            r0.setMaxLines(r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69633b0
            I2.e.a(r0, r11)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69633b0
            r0.setVisibility(r9)
        L60d:
            r2 = 1048580(0x100004, double:5.180674E-318)
            long r2 = r29 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L61b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69634c0
            I2.e.a(r0, r8)
        L61b:
            long r2 = r29 & r87
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L628
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69634c0
            r2 = r16
            r0.setVisibility(r2)
        L628:
            long r2 = r29 & r62
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L63f
            com.apple.android.music.common.CustomImageView r0 = r1.f69635d0
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r11 = r18
            r2.<init>(r11)
            r0.setBackground(r2)
            com.google.android.material.card.MaterialCardView r0 = r1.f69639h0
            r0.setCardBackgroundColor(r11)
        L63f:
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r2 = r29 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L64e
            com.apple.android.music.common.CustomImageView r0 = r1.f69635d0
            r2 = 0
            r0.setDefaultBackgroundVisible(r2)
        L64e:
            long r2 = r29 & r66
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L675
            androidx.databinding.f r0 = r1.f30570k
            r13 = r0
            q8.w0 r13 = (p338q8.InterfaceC6171w0) r13
            com.apple.android.music.common.CustomImageView r14 = r1.f69635d0
            j7.a r19 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.i0 r20 = com.apple.android.music.EnumC3607i0.SQUARE
            r17 = 0
            r18 = 0
            r16 = 0
            r21 = r23
            r23 = 0
            r22 = r36
            r15 = r98
            r0 = r101
            r2 = r110
            p338q8.G0.n(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto L679
        L675:
            r0 = r101
            r2 = r110
        L679:
            long r3 = r29 & r91
            int r3 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r3 == 0) goto L6ab
            android.view.View r3 = r1.f69636e0
            r3.setBackground(r0)
            android.view.View r0 = r1.f69636e0
            r3 = 17170445(0x106000d, float:2.461195E-38)
            int r3 = androidx.databinding.ViewDataBinding.p(r0, r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = r72
            p338q8.T1.q(r0, r3, r4)
            android.view.View r0 = r1.f69637f0
            r0.setBackground(r2)
            android.view.View r0 = r1.f69637f0
            r2 = 17170445(0x106000d, float:2.461195E-38)
            int r2 = androidx.databinding.ViewDataBinding.p(r0, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            p338q8.T1.q(r0, r4, r2)
        L6ab:
            if (r31 == 0) goto L6b4
            android.view.View r0 = r1.f69636e0
            r2 = r126
            r0.setVisibility(r2)
        L6b4:
            long r2 = r29 & r56
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L6c1
            android.view.View r0 = r1.f69637f0
            r2 = r125
            r0.setVisibility(r2)
        L6c1:
            long r2 = r29 & r64
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L6ce
            android.view.View r0 = r1.f69638g0
            r12 = r41
            r0.setVisibility(r12)
        L6ce:
            r2 = 1056768(0x102000, double:5.22113E-318)
            long r2 = r29 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L6de
            q8.Rd r0 = r1.f69723F0
            r2 = r71
            r0.q0(r2)
        L6de:
            long r2 = r29 & r33
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L700
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 11
            if (r0 < r2) goto L6f1
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69640i0
            r2 = r40
            r0.setAlpha(r2)
        L6f1:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69641j0
            r2 = r93
            I2.e.a(r0, r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69641j0
            r5 = r39
            r0.setVisibility(r5)
            goto L702
        L700:
            r2 = r93
        L702:
            long r3 = r29 & r107
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L716
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69640i0
            r3 = r124
            I2.e.a(r0, r3)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69640i0
            r3 = r84
            r0.setVisibility(r3)
        L716:
            long r3 = r29 & r26
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L723
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69641j0
            r3 = r115
            p338q8.T1.b(r0, r3, r2)
        L723:
            long r2 = r29 & r89
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L739
            q8.D3 r0 = r1.f69642k0
            r2 = r112
            r0.o0(r2)
            q8.D3 r0 = r1.f69642k0
            android.view.View r0 = r0.f30564d
            r2 = r109
            r0.setVisibility(r2)
        L739:
            long r2 = r29 & r85
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L746
            android.view.TextureView r0 = r1.f69643l0
            r2 = r83
            r0.setVisibility(r2)
        L746:
            q8.Rd r0 = r1.f69723F0
            r0.m()
            q8.D3 r0 = r1.f69642k0
            r0.m()
            return
        L751:
            r0 = move-exception
            monitor-exit(r129)     // Catch: java.lang.Throwable -> L751
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f69724G0     // Catch: java.lang.Throwable -> L26
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto L28
            long r4 = r6.f69725H0     // Catch: java.lang.Throwable -> L26
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L11
            goto L28
        L11:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L26
            q8.Rd r0 = r6.f69723F0
            boolean r0 = r0.v()
            if (r0 == 0) goto L1b
            return r1
        L1b:
            q8.D3 r6 = r6.f69642k0
            boolean r6 = r6.v()
            if (r6 == 0) goto L24
            return r1
        L24:
            r6 = 0
            return r6
        L26:
            r0 = move-exception
            goto L2a
        L28:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L26
            return r1
        L2a:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L26
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 1048576(0x100000, double:5.180654E-318)
            r2.f69724G0 = r0     // Catch: java.lang.Throwable -> L19
            r0 = 0
            r2.f69725H0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.Rd r0 = r2.f69723F0
            r0.x()
            q8.D3 r0 = r2.f69642k0
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
