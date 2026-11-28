package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R3 extends p338q8.Q3 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final android.view.View f70986Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70987a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70988b0;

    public R3(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f70988b0 = r3
            r6 = r0[r2]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r1)
            r6 = 1
            r6 = r0[r6]
            android.view.View r6 = (android.view.View) r6
            r5.f70986Z = r6
            r6.setTag(r1)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f70987a0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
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
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f70864Y = r6
            monitor-enter(r4)
            long r5 = r4.f70988b0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f70988b0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L3b
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f70863X = r5
            monitor-enter(r4)
            long r5 = r4.f70988b0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f70988b0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f70988b0     // Catch: java.lang.Throwable -> L41
            r2 = 0
            r12.f70988b0 = r2     // Catch: java.lang.Throwable -> L41
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L41
            java.lang.String r4 = r12.f70864Y
            int r5 = r12.f70863X
            r6 = 6
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L29
            if (r5 != 0) goto L19
            r5 = 1
            goto L1a
        L19:
            r5 = r9
        L1a:
            if (r8 == 0) goto L25
            if (r5 == 0) goto L22
            r10 = 16
        L20:
            long r0 = r0 | r10
            goto L25
        L22:
            r10 = 8
            goto L20
        L25:
            if (r5 == 0) goto L29
            r9 = 8
        L29:
            long r5 = r0 & r6
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L34
            android.view.View r5 = r12.f70986Z
            r5.setVisibility(r9)
        L34:
            r5 = 5
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L40
            com.apple.android.music.common.views.CustomTextView r12 = r12.f70987a0
            I2.e.a(r12, r4)
        L40:
            return
        L41:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L41
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70988b0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f70988b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
