package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ja extends p338q8.Ia {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70281g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70282f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Ja.f70281g0 = r0
            r1 = 2131362114(0x7f0a0142, float:1.8344E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364606(0x7f0a0afe, float:1.8349054E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362143(0x7f0a015f, float:1.8344058E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364419(0x7f0a0a43, float:1.8348675E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362644(0x7f0a0354, float:1.8345074E38)
            r2 = 8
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
            r0 = 180(0xb4, float:2.52E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.o0(r3)
            return r1
        Lf:
            r0 = 291(0x123, float:4.08E-43)
            if (r0 != r3) goto L19
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        L19:
            r0 = 197(0xc5, float:2.76E-43)
            if (r0 != r3) goto L27
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r1
        L27:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L31
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L31:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f70282f0     // Catch: java.lang.Throwable -> L5d
            r2 = 0
            r13.f70282f0 = r2     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5d
            float r4 = r13.f70165b0
            java.lang.String r5 = r13.f70167d0
            int r6 = r13.f70168e0
            java.lang.String r7 = r13.f70166c0
            r8 = 17
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 18
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 20
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 == 0) goto L2c
            android.view.View r11 = r13.f30564d
            android.content.Context r11 = r11.getContext()
            int r6 = r11.getColor(r6)
            goto L2d
        L2c:
            r6 = 0
        L2d:
            r11 = 24
            long r0 = r0 & r11
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 == 0) goto L3e
            com.google.android.material.card.MaterialCardView r1 = r13.f70161X
            p338q8.I8.z(r1, r4)
            com.google.android.material.card.MaterialCardView r1 = r13.f70161X
            p338q8.I8.y(r1, r4)
        L3e:
            if (r9 == 0) goto L45
            com.apple.android.music.common.views.CustomTextView r1 = r13.f70162Y
            I2.e.a(r1, r5)
        L45:
            if (r0 == 0) goto L4c
            com.apple.android.music.common.views.CustomTextView r0 = r13.f70163Z
            I2.e.a(r0, r7)
        L4c:
            if (r10 == 0) goto L5c
            com.google.android.material.progressindicator.LinearProgressIndicator r13 = r13.f70164a0
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r13, r0)
            int[] r0 = new int[]{r6}
            r13.setIndicatorColor(r0)
        L5c:
            return
        L5d:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5d
            throw r0
    }

    @Override // p338q8.Ia
    public final void o0(float r5) {
            r4 = this;
            r4.f70165b0 = r5
            monitor-enter(r4)
            long r0 = r4.f70282f0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70282f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ia
    public final void p0(int r5) {
            r4 = this;
            r4.f70168e0 = r5
            monitor-enter(r4)
            long r0 = r4.f70282f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70282f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ia
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f70167d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70282f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70282f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ia
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f70166c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70282f0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70282f0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f70282f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70282f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
