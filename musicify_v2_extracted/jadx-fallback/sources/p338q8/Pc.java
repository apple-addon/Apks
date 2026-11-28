package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Pc extends p338q8.Oc {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f70842a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70843b0;

    public Pc(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 1
            r2 = r0[r2]
            android.widget.ProgressBar r2 = (android.widget.ProgressBar) r2
            r4.<init>(r5, r6, r2)
            r2 = -1
            r4.f70843b0 = r2
            android.widget.ProgressBar r5 = r4.f70757X
            r5.setTag(r1)
            r5 = 0
            r5 = r0[r5]
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r4.f70842a0 = r5
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseShow r5 = (com.apple.android.music.model.BaseShow) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f70843b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70843b0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 95
            r1 = 1
            if (r0 != r3) goto La
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f70759Z = r4
            return r1
        La:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L14
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        L14:
            r0 = 92
            if (r0 != r3) goto L1e
            com.apple.android.music.model.BaseShow r4 = (com.apple.android.music.model.BaseShow) r4
            r2.o0(r4)
            return r1
        L1e:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f70843b0     // Catch: java.lang.Throwable -> L45
            r2 = 0
            r13.f70843b0 = r2     // Catch: java.lang.Throwable -> L45
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L45
            com.apple.android.music.model.BaseShow r4 = r13.f70758Y
            r5 = 9
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L34
            if (r4 == 0) goto L1a
            int r4 = r4.getBookMarkPercentage()
            goto L1b
        L1a:
            r4 = r8
        L1b:
            if (r4 <= 0) goto L1f
            r9 = 1
            goto L20
        L1f:
            r9 = r8
        L20:
            if (r7 == 0) goto L2b
            if (r9 == 0) goto L28
            r10 = 32
        L26:
            long r0 = r0 | r10
            goto L2b
        L28:
            r10 = 16
            goto L26
        L2b:
            if (r9 == 0) goto L2e
            goto L30
        L2e:
            r8 = 8
        L30:
            r12 = r8
            r8 = r4
            r4 = r12
            goto L35
        L34:
            r4 = r8
        L35:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L44
            android.widget.ProgressBar r0 = r13.f70757X
            r0.setProgress(r8)
            android.widget.LinearLayout r13 = r13.f70842a0
            r13.setVisibility(r4)
        L44:
            return
        L45:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L45
            throw r0
    }

    @Override // p338q8.Oc
    public final void o0(com.apple.android.music.model.BaseShow r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70758Y = r5
            monitor-enter(r4)
            long r0 = r4.f70843b0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70843b0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70843b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70843b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
