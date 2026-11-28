package p338q8;

/* JADX INFO: renamed from: q8.ne, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6033ne extends p338q8.AbstractC6016me {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73086g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73087f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6033ne.f73086g0 = r0
            r1 = 2131364171(0x7f0a094b, float:1.8348172E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364173(0x7f0a094d, float:1.8348176E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseCollectionItemView r5 = (com.apple.android.music.model.BaseCollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73087f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73087f0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.BaseCollectionItemView r7 = (com.apple.android.music.model.BaseCollectionItemView) r7
            r5.n0(r0, r7)
            r5.f72985c0 = r7
            monitor-enter(r5)
            long r6 = r5.f73087f0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f73087f0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 455(0x1c7, float:6.38E-43)
            if (r2 != r6) goto L3b
            java.lang.String r7 = (java.lang.String) r7
            r5.f72986d0 = r7
            monitor-enter(r5)
            long r6 = r5.f73087f0     // Catch: java.lang.Throwable -> L38
            r3 = 2
            long r6 = r6 | r3
            r5.f73087f0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r2 = 211(0xd3, float:2.96E-43)
            if (r2 != r6) goto L56
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r5.f72987e0 = r7
            monitor-enter(r5)
            long r6 = r5.f73087f0     // Catch: java.lang.Throwable -> L53
            r3 = 4
            long r6 = r6 | r3
            r5.f73087f0 = r6     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L53:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            throw r6
        L56:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f73087f0     // Catch: java.lang.Throwable -> L1c5
            r4 = 0
            r1.f73087f0 = r4     // Catch: java.lang.Throwable -> L1c5
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L1c5
            com.apple.android.music.model.BaseCollectionItemView r0 = r1.f72985c0
            java.lang.String r6 = r1.f72986d0
            java.lang.Boolean r8 = r1.f72987e0
            r9 = 11
            long r11 = r2 & r9
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r11 = 1
            r13 = 0
            if (r7 == 0) goto L34
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getTitle()
            goto L22
        L21:
            r0 = 0
        L22:
            if (r0 != 0) goto L26
            r14 = r11
            goto L27
        L26:
            r14 = r13
        L27:
            if (r7 == 0) goto L36
            if (r14 == 0) goto L30
            r15 = 131072(0x20000, double:6.4758E-319)
        L2e:
            long r2 = r2 | r15
            goto L36
        L30:
            r15 = 65536(0x10000, double:3.2379E-319)
            goto L2e
        L34:
            r14 = r13
            r0 = 0
        L36:
            r15 = 12
            long r17 = r2 & r15
            int r7 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r17 = 557600(0x88220, double:2.75491E-318)
            if (r7 == 0) goto L52
            if (r8 == 0) goto L44
            goto L45
        L44:
            r11 = r13
        L45:
            if (r7 == 0) goto L53
            if (r11 == 0) goto L4c
            long r2 = r2 | r17
            goto L53
        L4c:
            r19 = 278800(0x44110, double:1.377455E-318)
            long r2 = r2 | r19
            goto L53
        L52:
            r11 = r13
        L53:
            long r17 = r2 & r17
            int r7 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r7 == 0) goto L10c
            boolean r7 = androidx.databinding.ViewDataBinding.f0(r8)
            r17 = 32
            long r19 = r2 & r17
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L6f
            if (r7 == 0) goto L6c
            r19 = 128(0x80, double:6.3E-322)
        L69:
            long r2 = r2 | r19
            goto L6f
        L6c:
            r19 = 64
            goto L69
        L6f:
            r19 = 512(0x200, double:2.53E-321)
            long r21 = r2 & r19
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L81
            if (r7 == 0) goto L7e
            r21 = 2048(0x800, double:1.012E-320)
        L7b:
            long r2 = r2 | r21
            goto L81
        L7e:
            r21 = 1024(0x400, double:5.06E-321)
            goto L7b
        L81:
            r21 = 524288(0x80000, double:2.590327E-318)
            long r23 = r2 & r21
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L94
            if (r7 == 0) goto L91
            r23 = 8192(0x2000, double:4.0474E-320)
        L8e:
            long r2 = r2 | r23
            goto L94
        L91:
            r23 = 4096(0x1000, double:2.0237E-320)
            goto L8e
        L94:
            r23 = 32768(0x8000, double:1.61895E-319)
            long r25 = r2 & r23
            int r25 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r25 == 0) goto La9
            if (r7 == 0) goto La5
            r25 = 2097152(0x200000, double:1.036131E-317)
        La2:
            long r2 = r2 | r25
            goto La9
        La5:
            r25 = 1048576(0x100000, double:5.180654E-318)
            goto La2
        La9:
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r25 = r4
            r4 = 17170443(0x106000b, float:2.4611944E-38)
            r5 = 17170444(0x106000c, float:2.4611947E-38)
            if (r17 == 0) goto Lc7
            r17 = r9
            android.widget.ImageView r9 = r1.f72982Z
            if (r7 == 0) goto Lc2
            int r9 = androidx.databinding.ViewDataBinding.p(r9, r5)
            goto Lca
        Lc2:
            int r9 = androidx.databinding.ViewDataBinding.p(r9, r4)
            goto Lca
        Lc7:
            r17 = r9
            r9 = r13
        Lca:
            long r19 = r2 & r19
            int r10 = (r19 > r25 ? 1 : (r19 == r25 ? 0 : -1))
            if (r10 == 0) goto Lde
            com.apple.android.music.common.views.CustomTextView r10 = r1.f72984b0
            if (r7 == 0) goto Ld9
            int r10 = androidx.databinding.ViewDataBinding.p(r10, r5)
            goto Ldf
        Ld9:
            int r10 = androidx.databinding.ViewDataBinding.p(r10, r4)
            goto Ldf
        Lde:
            r10 = r13
        Ldf:
            long r19 = r2 & r21
            int r19 = (r19 > r25 ? 1 : (r19 == r25 ? 0 : -1))
            if (r19 == 0) goto Lf3
            android.widget.ImageView r12 = r1.f72981Y
            if (r7 == 0) goto Lee
            int r12 = androidx.databinding.ViewDataBinding.p(r12, r5)
            goto Lf4
        Lee:
            int r12 = androidx.databinding.ViewDataBinding.p(r12, r4)
            goto Lf4
        Lf3:
            r12 = r13
        Lf4:
            long r20 = r2 & r23
            int r20 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r20 == 0) goto L10a
            if (r7 == 0) goto L103
            android.widget.ImageView r4 = r1.f72980X
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r5)
            goto L114
        L103:
            android.widget.ImageView r5 = r1.f72980X
            int r4 = androidx.databinding.ViewDataBinding.p(r5, r4)
            goto L114
        L10a:
            r4 = r13
            goto L114
        L10c:
            r25 = r4
            r17 = r9
            r4 = r13
            r9 = r4
            r10 = r9
            r12 = r10
        L114:
            long r15 = r15 & r2
            int r5 = (r15 > r25 ? 1 : (r15 == r25 ? 0 : -1))
            if (r5 == 0) goto L142
            r7 = 2131099697(0x7f060031, float:1.7811755E38)
            if (r11 == 0) goto L11f
            goto L125
        L11f:
            android.widget.ImageView r9 = r1.f72982Z
            int r9 = androidx.databinding.ViewDataBinding.p(r9, r7)
        L125:
            if (r11 == 0) goto L128
            goto L12e
        L128:
            com.apple.android.music.common.views.CustomTextView r10 = r1.f72984b0
            int r10 = androidx.databinding.ViewDataBinding.p(r10, r7)
        L12e:
            if (r11 == 0) goto L131
            goto L137
        L131:
            android.widget.ImageView r4 = r1.f72980X
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r7)
        L137:
            if (r11 == 0) goto L13a
            goto L140
        L13a:
            android.widget.ImageView r11 = r1.f72981Y
            int r12 = androidx.databinding.ViewDataBinding.p(r11, r7)
        L140:
            r15 = r10
            goto L146
        L142:
            r4 = r13
            r9 = r4
            r12 = r9
            r15 = r12
        L146:
            long r2 = r2 & r17
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L151
            if (r14 == 0) goto L14f
            goto L152
        L14f:
            r6 = r0
            goto L152
        L151:
            r6 = 0
        L152:
            if (r5 == 0) goto L1bd
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 21
            if (r0 < r3) goto L175
            android.widget.ImageView r0 = r1.f72980X
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r4)
            r0.setImageTintList(r3)
            android.widget.ImageView r0 = r1.f72981Y
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r12)
            r0.setImageTintList(r3)
            android.widget.ImageView r0 = r1.f72982Z
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r9)
            r0.setImageTintList(r3)
        L175:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f72983a0
            android.view.animation.PathInterpolator r3 = p338q8.T1.f71163a
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.g(r0, r3)
            android.content.Context r7 = r0.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r7, r3)
            Cc.a r11 = new Cc.a
            r3 = 12
            r11.<init>(r3)
            r9 = 2131099915(0x7f06010b, float:1.7812197E38)
            r12 = 24
            r10 = 0
            int r3 = p338q8.T1.e(r7, r8, r9, r10, r11, r12)
            android.graphics.drawable.GradientDrawable r4 = new android.graphics.drawable.GradientDrawable
            r4.<init>()
            r4.setShape(r13)
            r4.setColor(r3)
            android.content.Context r3 = r0.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r5 = 2131165398(0x7f0700d6, float:1.7945012E38)
            float r3 = r3.getDimension(r5)
            r4.setCornerRadius(r3)
            r0.setBackground(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72984b0
            r0.setTextColor(r15)
        L1bd:
            if (r2 == 0) goto L1c4
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72984b0
            I2.e.a(r0, r6)
        L1c4:
            return
        L1c5:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L1c5
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73087f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73087f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
