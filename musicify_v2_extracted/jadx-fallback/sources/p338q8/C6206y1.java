package p338q8;

/* JADX INFO: renamed from: q8.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6206y1 extends p338q8.AbstractC6189x1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.google.android.material.card.MaterialCardView f73895e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73896f0;

    public C6206y1(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r3 = 2
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r4.<init>(r5, r6, r2, r3)
            r2 = -1
            r4.f73896f0 = r2
            com.apple.android.music.common.views.CustomTextView r5 = r4.f73814X
            r5.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r5 = r4.f73815Y
            r5.setTag(r1)
            r5 = 0
            r5 = r0[r5]
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r5.setTag(r1)
            r5 = 1
            r5 = r0[r5]
            com.google.android.material.card.MaterialCardView r5 = (com.google.android.material.card.MaterialCardView) r5
            r4.f73895e0 = r5
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 296(0x128, float:4.15E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.s0(r3)
            return r1
        Lf:
            r0 = 103(0x67, float:1.44E-43)
            if (r0 != r3) goto L19
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        L19:
            r0 = 66
            if (r0 != r3) goto L27
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        L27:
            r0 = 104(0x68, float:1.46E-43)
            if (r0 != r3) goto L35
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.q0(r3)
            return r1
        L35:
            r0 = 295(0x127, float:4.13E-43)
            if (r0 != r3) goto L3f
            java.lang.String r4 = (java.lang.String) r4
            r2.r0(r4)
            return r1
        L3f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f73896f0     // Catch: java.lang.Throwable -> L4f
            r2 = 0
            r15.f73896f0 = r2     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L4f
            int r4 = r15.f73817a0
            java.lang.String r5 = r15.f73820d0
            int r6 = r15.f73816Z
            int r7 = r15.f73818b0
            java.lang.String r8 = r15.f73819c0
            r9 = 33
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 34
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 36
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r12 = 40
            long r12 = r12 & r0
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r13 = 48
            long r0 = r0 & r13
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto L32
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73814X
            I2.e.a(r1, r5)
        L32:
            if (r12 == 0) goto L39
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73814X
            r1.setTextColor(r7)
        L39:
            if (r0 == 0) goto L40
            com.apple.android.music.common.views.CustomTextView r0 = r15.f73815Y
            I2.e.a(r0, r8)
        L40:
            if (r9 == 0) goto L47
            com.apple.android.music.common.views.CustomTextView r0 = r15.f73815Y
            r0.setTextColor(r4)
        L47:
            if (r11 == 0) goto L4e
            com.google.android.material.card.MaterialCardView r15 = r15.f73895e0
            r15.setCardBackgroundColor(r6)
        L4e:
            return
        L4f:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L4f
            throw r0
    }

    @Override // p338q8.AbstractC6189x1
    public final void o0(int r5) {
            r4 = this;
            r4.f73816Z = r5
            monitor-enter(r4)
            long r0 = r4.f73896f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73896f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 66
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6189x1
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f73820d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73896f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73896f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 103(0x67, float:1.44E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6189x1
    public final void q0(int r5) {
            r4 = this;
            r4.f73818b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73896f0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73896f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 104(0x68, float:1.46E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6189x1
    public final void r0(java.lang.String r5) {
            r4 = this;
            r4.f73819c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73896f0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73896f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 295(0x127, float:4.13E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6189x1
    public final void s0(int r5) {
            r4 = this;
            r4.f73817a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73896f0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73896f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 296(0x128, float:4.15E-43)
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
            long r0 = r4.f73896f0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f73896f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
