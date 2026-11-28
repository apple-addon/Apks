package p338q8;

/* JADX INFO: renamed from: q8.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6158v4 extends p338q8.I2 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73678d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73679c0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6158v4.f73678d0 = r0
            r1 = 2131361940(0x7f0a0094, float:1.8343647E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362404(0x7f0a0264, float:1.8344588E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363474(0x7f0a0692, float:1.8346758E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362466(0x7f0a02a2, float:1.8344713E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131363621(0x7f0a0725, float:1.8347056E38)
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 318(0x13e, float:4.46E-43)
            r1 = 1
            if (r0 != r5) goto L8
            java.lang.String r6 = (java.lang.String) r6
            return r1
        L8:
            r0 = 445(0x1bd, float:6.24E-43)
            if (r0 != r5) goto Lf
            java.lang.Integer r6 = (java.lang.Integer) r6
            return r1
        Lf:
            r0 = 276(0x114, float:3.87E-43)
            if (r0 != r5) goto L2a
            java.lang.String r6 = (java.lang.String) r6
            r4.f70144b0 = r6
            monitor-enter(r4)
            long r5 = r4.f73679c0     // Catch: java.lang.Throwable -> L27
            r2 = 4
            long r5 = r5 | r2
            r4.f73679c0 = r5     // Catch: java.lang.Throwable -> L27
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L27:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            throw r5
        L2a:
            r0 = 317(0x13d, float:4.44E-43)
            if (r0 != r5) goto L31
            java.lang.String r6 = (java.lang.String) r6
            return r1
        L31:
            r0 = 62
            if (r0 != r5) goto L4c
            java.lang.String r6 = (java.lang.String) r6
            r4.f70141Y = r6
            monitor-enter(r4)
            long r5 = r4.f73679c0     // Catch: java.lang.Throwable -> L49
            r2 = 16
            long r5 = r5 | r2
            r4.f73679c0 = r5     // Catch: java.lang.Throwable -> L49
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L49
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L49:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L49
            throw r5
        L4c:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f73679c0     // Catch: java.lang.Throwable -> L5a
            r2 = 0
            r13.f73679c0 = r2     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r4 = r13.f70144b0
            java.lang.String r4 = (java.lang.String) r4
            java.io.Serializable r5 = r13.f70141Y
            java.lang.String r5 = (java.lang.String) r5
            r6 = 48
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L2d
            if (r5 != 0) goto L1d
            r10 = 1
            goto L1e
        L1d:
            r10 = r9
        L1e:
            if (r8 == 0) goto L29
            if (r10 == 0) goto L26
            r11 = 128(0x80, double:6.3E-322)
        L24:
            long r0 = r0 | r11
            goto L29
        L26:
            r11 = 64
            goto L24
        L29:
            if (r10 == 0) goto L2d
            r9 = 8
        L2d:
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L40
            android.view.View r6 = r13.f70142Z
            com.apple.android.music.common.views.CustomTextButton r6 = (com.apple.android.music.common.views.CustomTextButton) r6
            r6.setVisibility(r9)
            android.view.View r6 = r13.f70142Z
            com.apple.android.music.common.views.CustomTextButton r6 = (com.apple.android.music.common.views.CustomTextButton) r6
            I2.e.a(r6, r5)
        L40:
            r5 = 36
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4e
            android.view.View r0 = r13.f70140X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r4)
        L4e:
            java.lang.Object r13 = r13.f70143a0
            androidx.databinding.p r13 = (androidx.databinding.p) r13
            androidx.databinding.ViewDataBinding r13 = r13.f30595b
            if (r13 == 0) goto L59
            r13.m()
        L59:
            return
        L5a:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73679c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73679c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
