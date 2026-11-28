package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S4 extends p338q8.Q4 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71070m0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f71071l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.S4.f71070m0 = r0
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364509(0x7f0a0a9d, float:1.8348857E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364604(0x7f0a0afc, float:1.834905E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364030(0x7f0a08be, float:1.8347886E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364037(0x7f0a08c5, float:1.83479E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L9
            goto L3c
        L9:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f71071l0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f71071l0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f71071l0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f71071l0 = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        L2b:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f71071l0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f71071l0 = r4     // Catch: java.lang.Throwable -> L39
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            return r0
        L39:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4
        L3c:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 297(0x129, float:4.16E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 298(0x12a, float:4.18E-43)
            if (r0 != r3) goto L14
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.f70877j0 = r4
            return r1
        L14:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L1e
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.r0(r4)
            return r1
        L1e:
            r0 = 51
            if (r0 != r3) goto L27
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            r2.f70878k0 = r4
            return r1
        L27:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f71071l0     // Catch: java.lang.Throwable -> L72
            r2 = 0
            r12.f71071l0 = r2     // Catch: java.lang.Throwable -> L72
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L72
            androidx.lifecycle.H<java.lang.Integer> r4 = r12.f70876i0
            androidx.lifecycle.H<java.lang.Integer> r5 = r12.f70875h0
            r6 = 17
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L33
            if (r4 == 0) goto L1e
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L1f
        L1e:
            r4 = r7
        L1f:
            int r4 = androidx.databinding.ViewDataBinding.e0(r4)
            float r4 = (float) r4
            eightbitlab.com.blurview.BlurView r9 = r12.f70869b0
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2131166215(0x7f070407, float:1.794667E38)
            float r9 = r9.getDimension(r10)
            float r9 = r9 + r4
            goto L34
        L33:
            r9 = r8
        L34:
            r10 = 20
            long r10 = r10 & r0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 == 0) goto L49
            if (r5 == 0) goto L44
            java.lang.Object r5 = r5.getValue()
            r7 = r5
            java.lang.Integer r7 = (java.lang.Integer) r7
        L44:
            int r5 = androidx.databinding.ViewDataBinding.e0(r7)
            goto L4a
        L49:
            r5 = 0
        L4a:
            r10 = 16
            long r0 = r0 & r10
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L62
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r1 = 21
            if (r0 < r1) goto L62
            eightbitlab.com.blurview.BlurView r0 = r12.f70869b0
            r1 = 1
            r0.setClipToOutline(r1)
            eightbitlab.com.blurview.BlurView r0 = r12.f70873f0
            r0.setClipToOutline(r1)
        L62:
            if (r6 == 0) goto L69
            eightbitlab.com.blurview.BlurView r0 = r12.f70869b0
            p338q8.G0.A(r0, r8, r9)
        L69:
            if (r4 == 0) goto L71
            androidx.compose.ui.platform.ComposeView r12 = r12.f70874g0
            float r0 = (float) r5
            p338q8.G0.A(r12, r0, r8)
        L71:
            return
        L72:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L72
            throw r0
    }

    @Override // p338q8.Q4
    public final void o0(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f70878k0 = r1
            return
    }

    @Override // p338q8.Q4
    public final void p0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f70876i0 = r5
            monitor-enter(r4)
            long r0 = r4.f71071l0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71071l0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 297(0x129, float:4.16E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Q4
    public final void q0(androidx.lifecycle.H<java.lang.Integer> r1) {
            r0 = this;
            r0.f70877j0 = r1
            return
    }

    @Override // p338q8.Q4
    public final void r0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 2
            r4.m0(r0, r5)
            r4.f70875h0 = r5
            monitor-enter(r4)
            long r0 = r4.f71071l0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71071l0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 418(0x1a2, float:5.86E-43)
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
            long r0 = r4.f71071l0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f71071l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
