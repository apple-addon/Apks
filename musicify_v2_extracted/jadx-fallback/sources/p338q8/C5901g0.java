package p338q8;

/* JADX INFO: renamed from: q8.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5901g0 extends p338q8.AbstractC5884f0 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72401k0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72402j0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5901g0.f72401k0 = r0
            r1 = 2131363356(0x7f0a061c, float:1.8346519E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362069(0x7f0a0115, float:1.8343908E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362770(0x7f0a03d2, float:1.834533E38)
            r2 = 9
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
            r1 = 68
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f72287g0 = r6
            monitor-enter(r4)
            long r5 = r4.f72402j0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72402j0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 146(0x92, float:2.05E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f72286f0 = r6
            monitor-enter(r4)
            long r5 = r4.f72402j0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f72402j0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 423(0x1a7, float:5.93E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f72285e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72402j0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f72402j0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L6d
            java.lang.String r6 = (java.lang.String) r6
            r4.f72284d0 = r6
            monitor-enter(r4)
            long r5 = r4.f72402j0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f72402j0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 55
            if (r1 != r5) goto L88
            java.lang.String r6 = (java.lang.String) r6
            r4.f72289i0 = r6
            monitor-enter(r4)
            long r5 = r4.f72402j0     // Catch: java.lang.Throwable -> L85
            r2 = 16
            long r5 = r5 | r2
            r4.f72402j0 = r5     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L85:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r5
        L88:
            r1 = 54
            if (r1 != r5) goto La3
            java.lang.String r6 = (java.lang.String) r6
            r4.f72288h0 = r6
            monitor-enter(r4)
            long r5 = r4.f72402j0     // Catch: java.lang.Throwable -> La0
            r2 = 32
            long r5 = r5 | r2
            r4.f72402j0 = r5     // Catch: java.lang.Throwable -> La0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La0
            throw r5
        La3:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f72402j0     // Catch: java.lang.Throwable -> L60
            r4 = 0
            r1.f72402j0 = r4     // Catch: java.lang.Throwable -> L60
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = r1.f72287g0
            java.lang.String r6 = r1.f72286f0
            java.lang.String r7 = r1.f72285e0
            java.lang.String r8 = r1.f72284d0
            java.lang.String r9 = r1.f72289i0
            java.lang.String r10 = r1.f72288h0
            r11 = 65
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 66
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 68
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 72
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 80
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 96
            long r2 = r2 & r16
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L3c
            com.apple.android.music.common.views.CustomTextButton r2 = r1.f72278X
            I2.e.a(r2, r10)
        L3c:
            if (r15 == 0) goto L43
            com.apple.android.music.common.views.CustomTextButton r2 = r1.f72279Y
            I2.e.a(r2, r9)
        L43:
            if (r11 == 0) goto L4a
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72280Z
            I2.e.a(r2, r0)
        L4a:
            if (r12 == 0) goto L51
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72281a0
            I2.e.a(r0, r6)
        L51:
            if (r13 == 0) goto L58
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72282b0
            I2.e.a(r0, r7)
        L58:
            if (r14 == 0) goto L5f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72283c0
            I2.e.a(r0, r8)
        L5f:
            return
        L60:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L60
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72402j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72402j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
