package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I6 extends p338q8.H6 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70152b0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70153a0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.I6.f70152b0 = r0
            r1 = 2131363377(0x7f0a0631, float:1.8346561E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f70153a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70153a0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r2) goto Lb
            androidx.lifecycle.H r3 = (androidx.lifecycle.H) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f70153a0     // Catch: java.lang.Throwable -> L23
            r2 = 0
            r7.f70153a0 = r2     // Catch: java.lang.Throwable -> L23
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L23
            androidx.lifecycle.H<java.lang.String> r4 = r7.f70095Z
            r5 = 3
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1a
            if (r4 == 0) goto L1a
            java.lang.Object r1 = r4.getValue()
            java.lang.String r1 = (java.lang.String) r1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            if (r0 == 0) goto L22
            com.apple.android.music.common.views.CustomTextView r7 = r7.f70093X
            I2.e.a(r7, r1)
        L22:
            return
        L23:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L23
            throw r0
    }

    @Override // p338q8.H6
    public final void o0(androidx.lifecycle.H<java.lang.String> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f70095Z = r5
            monitor-enter(r4)
            long r0 = r4.f70153a0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70153a0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 424(0x1a8, float:5.94E-43)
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
            long r0 = r4.f70153a0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f70153a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
