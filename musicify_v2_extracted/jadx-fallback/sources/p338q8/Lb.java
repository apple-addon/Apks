package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Lb extends p338q8.Kb {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70444f0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70445e0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Lb.f70444f0 = r0
            r1 = 2131362114(0x7f0a0142, float:1.8344E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364606(0x7f0a0afe, float:1.8349054E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362143(0x7f0a015f, float:1.8344058E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364419(0x7f0a0a43, float:1.8348675E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362644(0x7f0a0354, float:1.8345074E38)
            r2 = 7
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 343(0x157, float:4.8E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Float r4 = (java.lang.Float) r4
            r2.r0(r4)
            return r1
        Lb:
            r0 = 180(0xb4, float:2.52E-43)
            if (r0 != r3) goto L19
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.o0(r3)
            return r1
        L19:
            r0 = 291(0x123, float:4.08E-43)
            if (r0 != r3) goto L23
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        L23:
            r0 = 197(0xc5, float:2.76E-43)
            if (r0 != r3) goto L31
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r1
        L31:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f70445e0     // Catch: java.lang.Throwable -> L99
            r4 = 0
            r1.f70445e0 = r4     // Catch: java.lang.Throwable -> L99
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L99
            java.lang.Float r0 = r1.f70355c0
            float r6 = r1.f70353a0
            java.lang.String r7 = r1.f70354b0
            int r8 = r1.f70356d0
            r9 = 17
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L42
            r13 = 1
            if (r0 == 0) goto L20
            r14 = r13
            goto L21
        L20:
            r14 = r12
        L21:
            float r0 = androidx.databinding.ViewDataBinding.c0(r0)
            if (r11 == 0) goto L30
            if (r14 == 0) goto L2d
            r15 = 64
        L2b:
            long r2 = r2 | r15
            goto L30
        L2d:
            r15 = 32
            goto L2b
        L30:
            if (r14 == 0) goto L34
            r11 = r12
            goto L36
        L34:
            r11 = 8
        L36:
            r14 = 0
            int r14 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r14 > 0) goto L3c
            goto L3d
        L3c:
            r13 = r12
        L3d:
            int r0 = java.lang.Math.round(r0)
            goto L45
        L42:
            r0 = r12
            r11 = r0
            r13 = r11
        L45:
            r14 = 18
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 20
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 24
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L61
            android.view.View r12 = r1.f30564d
            android.content.Context r12 = r12.getContext()
            int r12 = r12.getColor(r8)
        L61:
            if (r14 == 0) goto L6d
            com.google.android.material.card.MaterialCardView r8 = r1.f70350X
            p338q8.I8.z(r8, r6)
            com.google.android.material.card.MaterialCardView r8 = r1.f70350X
            p338q8.I8.y(r8, r6)
        L6d:
            if (r15 == 0) goto L74
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70351Y
            I2.e.a(r6, r7)
        L74:
            long r2 = r2 & r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L88
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = r1.f70352Z
            r2.setIndeterminate(r13)
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = r1.f70352Z
            r2.setVisibility(r11)
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = r1.f70352Z
            p338q8.Q0.a(r2, r0)
        L88:
            if (r16 == 0) goto L98
            com.google.android.material.progressindicator.LinearProgressIndicator r0 = r1.f70352Z
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r0, r1)
            int[] r1 = new int[]{r12}
            r0.setIndicatorColor(r1)
        L98:
            return
        L99:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L99
            throw r0
    }

    @Override // p338q8.Kb
    public final void o0(float r5) {
            r4 = this;
            r4.f70353a0 = r5
            monitor-enter(r4)
            long r0 = r4.f70445e0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70445e0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Kb
    public final void p0(int r5) {
            r4 = this;
            r4.f70356d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70445e0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70445e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 197(0xc5, float:2.76E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Kb
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f70354b0 = r5
            monitor-enter(r4)
            long r0 = r4.f70445e0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70445e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 291(0x123, float:4.08E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Kb
    public final void r0(java.lang.Float r5) {
            r4 = this;
            r4.f70355c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70445e0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70445e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 343(0x157, float:4.8E-43)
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
            long r0 = r4.f70445e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70445e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
