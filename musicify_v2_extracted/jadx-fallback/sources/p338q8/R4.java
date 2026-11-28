package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R4 extends p338q8.Q4 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70989m0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70990l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.R4.f70989m0 = r0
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
            long r4 = r3.f70990l0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f70990l0 = r4     // Catch: java.lang.Throwable -> L17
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
            long r4 = r3.f70990l0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f70990l0 = r4     // Catch: java.lang.Throwable -> L28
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
            long r4 = r3.f70990l0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f70990l0 = r4     // Catch: java.lang.Throwable -> L39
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
            if (r0 != r3) goto L15
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.q0(r4)
            return r1
        L15:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L1e
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.f70875h0 = r4
            return r1
        L1e:
            r0 = 51
            if (r0 != r3) goto L28
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            r2.o0(r4)
            return r1
        L28:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f70990l0     // Catch: java.lang.Throwable -> Lbf
            r4 = 0
            r1.f70990l0 = r4     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Lbf
            androidx.lifecycle.H<java.lang.Integer> r0 = r1.f70876i0
            androidx.lifecycle.H<java.lang.Integer> r6 = r1.f70877j0
            android.content.res.ColorStateList r7 = r1.f70878k0
            r8 = 19
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 0
            r12 = 0
            r13 = 0
            if (r10 == 0) goto L49
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L25
        L24:
            r0 = r11
        L25:
            if (r6 == 0) goto L2e
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L2f
        L2e:
            r6 = r11
        L2f:
            int r0 = androidx.databinding.ViewDataBinding.e0(r0)
            int r6 = androidx.databinding.ViewDataBinding.e0(r6)
            float r10 = (float) r0
            float r6 = (float) r6
            float r10 = r10 + r6
            eightbitlab.com.blurview.BlurView r6 = r1.f70869b0
            android.content.res.Resources r6 = r6.getResources()
            r14 = 2131166215(0x7f070407, float:1.794667E38)
            float r6 = r6.getDimension(r14)
            float r6 = r6 + r10
            goto L4b
        L49:
            r6 = r12
            r0 = r13
        L4b:
            r14 = 24
            long r16 = r2 & r14
            int r10 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r16 = r4
            r4 = 1
            if (r10 == 0) goto L65
            if (r7 != 0) goto L59
            r13 = r4
        L59:
            if (r10 == 0) goto L65
            if (r13 == 0) goto L62
            r18 = 64
        L5f:
            long r2 = r2 | r18
            goto L65
        L62:
            r18 = 32
            goto L5f
        L65:
            long r14 = r14 & r2
            int r5 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r5 == 0) goto L7a
            if (r13 == 0) goto L79
            com.google.android.material.bottomnavigation.BottomNavigationView r7 = r1.f70867Z
            android.content.Context r7 = r7.getContext()
            r10 = 2131100672(0x7f060400, float:1.7813732E38)
            android.content.res.ColorStateList r7 = p235l2.a.b(r7, r10)
        L79:
            r11 = r7
        L7a:
            r13 = 16
            long r13 = r13 & r2
            int r7 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r7 == 0) goto L91
            int r7 = androidx.databinding.ViewDataBinding.f30553L
            r10 = 21
            if (r7 < r10) goto L91
            eightbitlab.com.blurview.BlurView r7 = r1.f70866Y
            r7.setClipToOutline(r4)
            eightbitlab.com.blurview.BlurView r7 = r1.f70869b0
            r7.setClipToOutline(r4)
        L91:
            if (r5 == 0) goto La7
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = r1.f70867Z
            java.lang.String r5 = "view"
            kotlin.jvm.internal.l.g(r4, r5)
            r4.setItemIconTintList(r11)
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = r1.f70867Z
            java.lang.String r5 = "view"
            kotlin.jvm.internal.l.g(r4, r5)
            r4.setItemTextColor(r11)
        La7:
            r4 = 17
            long r4 = r4 & r2
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto Lb4
            com.google.android.material.bottomnavigation.BottomNavigationView r4 = r1.f70867Z
            float r0 = (float) r0
            p338q8.G0.A(r4, r12, r0)
        Lb4:
            long r2 = r2 & r8
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto Lbe
            eightbitlab.com.blurview.BlurView r0 = r1.f70869b0
            p338q8.G0.A(r0, r12, r6)
        Lbe:
            return
        Lbf:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Lbf
            throw r0
    }

    @Override // p338q8.Q4
    public final void o0(android.content.res.ColorStateList r5) {
            r4 = this;
            r4.f70878k0 = r5
            monitor-enter(r4)
            long r0 = r4.f70990l0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70990l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 51
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Q4
    public final void p0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f70876i0 = r5
            monitor-enter(r4)
            long r0 = r4.f70990l0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70990l0 = r0     // Catch: java.lang.Throwable -> L18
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
    public final void q0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f70877j0 = r5
            monitor-enter(r4)
            long r0 = r4.f70990l0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f70990l0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 298(0x12a, float:4.18E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Q4
    public final void r0(androidx.lifecycle.H<java.lang.Integer> r1) {
            r0 = this;
            r0.f70875h0 = r1
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70990l0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70990l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
