package p338q8;

/* JADX INFO: renamed from: q8.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5906g5 extends p338q8.AbstractC5889f5 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72416f0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72417e0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5906g5.f72416f0 = r0
            r1 = 2131364108(0x7f0a090c, float:1.8348044E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362827(0x7f0a040b, float:1.8345446E38)
            r2 = 4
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
            r0 = 441(0x1b9, float:6.18E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        Lb:
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f72417e0     // Catch: java.lang.Throwable -> L25
            r2 = 0
            r9.f72417e0 = r2     // Catch: java.lang.Throwable -> L25
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = r9.f72315c0
            java.lang.String r5 = r9.f72316d0
            r6 = 5
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 6
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1d
            com.apple.android.music.common.views.CustomTextView r0 = r9.f72313a0
            I2.e.a(r0, r5)
        L1d:
            if (r6 == 0) goto L24
            com.apple.android.music.common.views.CustomTextView r9 = r9.f72314b0
            I2.e.a(r9, r4)
        L24:
            return
        L25:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            throw r0
    }

    @Override // p338q8.AbstractC5889f5
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72316d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72417e0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72417e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 424(0x1a8, float:5.94E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5889f5
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f72315c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72417e0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72417e0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72417e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72417e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
