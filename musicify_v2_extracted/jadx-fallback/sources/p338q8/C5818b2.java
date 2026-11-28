package p338q8;

/* JADX INFO: renamed from: q8.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5818b2 extends p338q8.AbstractC5801a2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71887l0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f71888k0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5818b2.f71887l0 = r0
            r1 = 2131362114(0x7f0a0142, float:1.8344E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364606(0x7f0a0afe, float:1.8349054E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362143(0x7f0a015f, float:1.8344058E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364419(0x7f0a0a43, float:1.8348675E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131362644(0x7f0a0354, float:1.8345074E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362141(0x7f0a015d, float:1.8344054E38)
            r2 = 11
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
            r1 = 383(0x17f, float:5.37E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71807i0 = r5
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f71805g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 189(0xbd, float:2.65E-43)
            if (r1 != r5) goto L56
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71803e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 428(0x1ac, float:6.0E-43)
            if (r1 != r5) goto L75
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f71808j0 = r5
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 180(0xb4, float:2.52E-43)
            if (r1 != r5) goto L94
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f71802d0 = r5
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 12
            if (r1 != r5) goto Laf
            java.lang.String r6 = (java.lang.String) r6
            r4.f71806h0 = r6
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> Lac
            r2 = 32
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Lca
            java.lang.String r6 = (java.lang.String) r6
            r4.f71804f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71888k0     // Catch: java.lang.Throwable -> Lc7
            r2 = 64
            long r5 = r5 | r2
            r4.f71888k0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r4 = 8
            if (r4 != r5) goto Ld1
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            return r0
        Ld1:
            r4 = 188(0xbc, float:2.63E-43)
            if (r4 != r5) goto Ld8
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            return r0
        Ld8:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r28 = this;
            r1 = r28
            monitor-enter(r28)
            long r2 = r1.f71888k0     // Catch: java.lang.Throwable -> L123
            r4 = 0
            r1.f71888k0 = r4     // Catch: java.lang.Throwable -> L123
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L123
            boolean r0 = r1.f71807i0
            java.lang.String r6 = r1.f71805g0
            java.lang.Integer r7 = r1.f71803e0
            int r8 = r1.f71808j0
            float r9 = r1.f71802d0
            java.lang.String r10 = r1.f71806h0
            java.lang.String r11 = r1.f71804f0
            r12 = 513(0x201, double:2.535E-321)
            long r14 = r2 & r12
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 4
            r16 = 0
            if (r14 == 0) goto L36
            if (r14 == 0) goto L31
            if (r0 == 0) goto L2d
            r17 = 131072(0x20000, double:6.4758E-319)
        L2a:
            long r2 = r2 | r17
            goto L31
        L2d:
            r17 = 65536(0x10000, double:3.2379E-319)
            goto L2a
        L31:
            if (r0 == 0) goto L34
            goto L36
        L34:
            r0 = r15
            goto L38
        L36:
            r0 = r16
        L38:
            r17 = 516(0x204, double:2.55E-321)
            long r19 = r2 & r17
            int r14 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r19 = 1
            if (r14 == 0) goto L75
            if (r7 != 0) goto L47
            r20 = r19
            goto L49
        L47:
            r20 = r16
        L49:
            if (r7 == 0) goto L4e
            r21 = r19
            goto L50
        L4e:
            r21 = r16
        L50:
            if (r14 == 0) goto L5c
            if (r20 == 0) goto L59
            r22 = 2048(0x800, double:1.012E-320)
        L56:
            long r2 = r2 | r22
            goto L5c
        L59:
            r22 = 1024(0x400, double:5.06E-321)
            goto L56
        L5c:
            long r22 = r2 & r17
            int r14 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r14 == 0) goto L6d
            if (r21 == 0) goto L6a
            r22 = 32768(0x8000, double:1.61895E-319)
        L67:
            long r2 = r2 | r22
            goto L6d
        L6a:
            r22 = 16384(0x4000, double:8.095E-320)
            goto L67
        L6d:
            if (r21 == 0) goto L72
            android.graphics.PorterDuff$Mode r14 = android.graphics.PorterDuff.Mode.SRC_IN
            goto L78
        L72:
            android.graphics.PorterDuff$Mode r14 = android.graphics.PorterDuff.Mode.SRC_ATOP
            goto L78
        L75:
            r14 = 0
            r20 = r16
        L78:
            r21 = 520(0x208, double:2.57E-321)
            long r23 = r2 & r21
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L9d
            if (r8 <= 0) goto L83
            goto L85
        L83:
            r19 = r16
        L85:
            if (r23 == 0) goto L91
            if (r19 == 0) goto L8e
            r23 = 8192(0x2000, double:4.0474E-320)
        L8b:
            long r2 = r2 | r23
            goto L91
        L8e:
            r23 = 4096(0x1000, double:2.0237E-320)
            goto L8b
        L91:
            if (r19 == 0) goto L96
            r19 = r16
            goto L98
        L96:
            r19 = 8
        L98:
            r23 = r4
            r4 = r19
            goto La1
        L9d:
            r23 = r4
            r4 = r16
        La1:
            r25 = 528(0x210, double:2.61E-321)
            long r25 = r2 & r25
            int r5 = (r25 > r23 ? 1 : (r25 == r23 ? 0 : -1))
            r25 = 544(0x220, double:2.69E-321)
            long r25 = r2 & r25
            int r19 = (r25 > r23 ? 1 : (r25 == r23 ? 0 : -1))
            r25 = 576(0x240, double:2.846E-321)
            long r25 = r2 & r25
            int r25 = (r25 > r23 ? 1 : (r25 == r23 ? 0 : -1))
            long r17 = r2 & r17
            int r17 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r17 == 0) goto Lc0
            if (r20 == 0) goto Lbc
            goto Lc0
        Lbc:
            int r16 = r7.intValue()
        Lc0:
            if (r5 == 0) goto Lcc
            com.google.android.material.card.MaterialCardView r5 = r1.f71796X
            p338q8.I8.z(r5, r9)
            com.google.android.material.card.MaterialCardView r5 = r1.f71796X
            p338q8.I8.y(r5, r9)
        Lcc:
            r26 = 514(0x202, double:2.54E-321)
            long r26 = r2 & r26
            int r5 = (r26 > r23 ? 1 : (r26 == r23 ? 0 : -1))
            if (r5 == 0) goto Ld9
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71797Y
            I2.e.a(r5, r6)
        Ld9:
            long r5 = r2 & r21
            int r5 = (r5 > r23 ? 1 : (r5 == r23 ? 0 : -1))
            if (r5 == 0) goto Leb
            android.widget.ImageView r5 = r1.f71798Z
            java.text.DateFormat r6 = p338q8.G0.f69971a
            r5.setImageResource(r8)
            android.widget.ImageView r5 = r1.f71798Z
            r5.setVisibility(r4)
        Leb:
            if (r17 == 0) goto L101
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 21
            if (r4 < r5) goto Lfc
            android.widget.ImageView r4 = r1.f71798Z
            android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r16)
            r4.setImageTintList(r5)
        Lfc:
            android.widget.ImageView r4 = r1.f71798Z
            r4.setImageTintMode(r14)
        L101:
            if (r25 == 0) goto L108
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71799a0
            I2.e.a(r4, r11)
        L108:
            if (r19 == 0) goto L118
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            if (r4 < r15) goto L113
            com.apple.android.music.common.views.CustomTextButton r4 = r1.f71800b0
            r4.setContentDescription(r10)
        L113:
            com.apple.android.music.common.views.CustomTextButton r4 = r1.f71800b0
            I2.e.a(r4, r10)
        L118:
            long r2 = r2 & r12
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L122
            android.widget.ImageView r1 = r1.f71801c0
            r1.setVisibility(r0)
        L122:
            return
        L123:
            r0 = move-exception
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L123
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71888k0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f71888k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
