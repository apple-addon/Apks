package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X1 extends p338q8.W1 implements U8.b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71482l0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f71483i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f71484j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f71485k0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.X1.f71482l0 = r0
            r1 = 2131362114(0x7f0a0142, float:1.8344E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364606(0x7f0a0afe, float:1.8349054E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362143(0x7f0a015f, float:1.8344058E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364419(0x7f0a0a43, float:1.8348675E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362644(0x7f0a0354, float:1.8345074E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public X1(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            android.util.SparseIntArray r0 = p338q8.X1.f71482l0
            r1 = 10
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r1, r2, r0)
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            com.google.android.material.card.MaterialCardView r6 = (com.google.android.material.card.MaterialCardView) r6
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r1 = 5
            r1 = r0[r1]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1 = 7
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 2
            r3 = r0[r1]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r11 = 1
            r3 = r0[r11]
            r10 = r3
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = 9
            r3 = r0[r3]
            androidx.constraintlayout.widget.Guideline r3 = (androidx.constraintlayout.widget.Guideline) r3
            r3 = 8
            r3 = r0[r3]
            androidx.constraintlayout.widget.Guideline r3 = (androidx.constraintlayout.widget.Guideline) r3
            r3 = 6
            r0 = r0[r3]
            androidx.constraintlayout.widget.Guideline r0 = (androidx.constraintlayout.widget.Guideline) r0
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r12 = -1
            r3.f71485k0 = r12
            com.google.android.material.card.MaterialCardView r12 = r3.f71405X
            r12.setTag(r2)
            android.widget.ImageView r12 = r3.f71406Y
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f71407Z
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f71408a0
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f71409b0
            r12.setTag(r2)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r11)
            r3.f71483i0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r3, r1)
            r3.f71484j0 = r12
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto Lf
            r0 = 2
            if (r3 == r0) goto L7
            goto L16
        L7:
            android.view.View$OnClickListener r1 = r1.f71415h0
            if (r1 == 0) goto L16
            r1.onClick(r2)
            return
        Lf:
            android.view.View$OnClickListener r1 = r1.f71414g0
            if (r1 == 0) goto L16
            r1.onClick(r2)
        L16:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 180(0xb4, float:2.52E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.r0(r3)
            return r1
        Lf:
            r0 = 112(0x70, float:1.57E-43)
            if (r0 != r3) goto L19
            android.view.View$OnClickListener r4 = (android.view.View.OnClickListener) r4
            r2.q0(r4)
            return r1
        L19:
            r0 = 12
            if (r0 != r3) goto L23
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        L23:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L2d
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L2d:
            r0 = 108(0x6c, float:1.51E-43)
            if (r0 != r3) goto L37
            java.lang.String r4 = (java.lang.String) r4
            r2.setDescription(r4)
            return r1
        L37:
            r0 = 8
            if (r0 != r3) goto L41
            android.view.View$OnClickListener r4 = (android.view.View.OnClickListener) r4
            r2.o0(r4)
            return r1
        L41:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f71485k0     // Catch: java.lang.Throwable -> L5b
            r2 = 0
            r14.f71485k0 = r2     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L5b
            float r4 = r14.f71410c0
            java.lang.String r5 = r14.f71413f0
            java.lang.String r6 = r14.f71411d0
            java.lang.String r7 = r14.f71412e0
            r8 = 65
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 68
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 72
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 80
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r8 == 0) goto L30
            com.google.android.material.card.MaterialCardView r8 = r14.f71405X
            p338q8.I8.z(r8, r4)
            com.google.android.material.card.MaterialCardView r8 = r14.f71405X
            p338q8.I8.y(r8, r4)
        L30:
            r12 = 64
            long r0 = r0 & r12
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L45
            android.widget.ImageView r0 = r14.f71406Y
            U8.b r1 = r14.f71484j0
            r0.setOnClickListener(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r14.f71407Z
            U8.b r1 = r14.f71483i0
            r0.setOnClickListener(r1)
        L45:
            if (r9 == 0) goto L4c
            com.apple.android.music.common.views.CustomTextView r0 = r14.f71407Z
            I2.e.a(r0, r5)
        L4c:
            if (r11 == 0) goto L53
            com.apple.android.music.common.views.CustomTextView r0 = r14.f71408a0
            I2.e.a(r0, r7)
        L53:
            if (r10 == 0) goto L5a
            com.apple.android.music.common.views.CustomTextView r14 = r14.f71409b0
            I2.e.a(r14, r6)
        L5a:
            return
        L5b:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L5b
            throw r0
    }

    @Override // p338q8.W1
    public final void o0(android.view.View.OnClickListener r5) {
            r4 = this;
            r4.f71414g0 = r5
            monitor-enter(r4)
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71485k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 8
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.W1
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f71413f0 = r5
            monitor-enter(r4)
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71485k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 12
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.W1
    public final void q0(android.view.View.OnClickListener r5) {
            r4 = this;
            r4.f71415h0 = r5
            monitor-enter(r4)
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71485k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 112(0x70, float:1.57E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.W1
    public final void r0(float r5) {
            r4 = this;
            r4.f71410c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71485k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 180(0xb4, float:2.52E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.W1
    public final void setDescription(java.lang.String r5) {
            r4 = this;
            r4.f71412e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71485k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 108(0x6c, float:1.51E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.W1
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f71411d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71485k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f71485k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71485k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
