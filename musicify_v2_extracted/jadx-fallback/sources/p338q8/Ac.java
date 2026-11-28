package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ac extends p338q8.AbstractC6234zc {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69568d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69569c0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Ac.f69568d0 = r0
            r1 = 2131362099(0x7f0a0133, float:1.834397E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364410(0x7f0a0a3a, float:1.8348656E38)
            r2 = 3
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 273(0x111, float:3.83E-43)
            if (r0 != r2) goto Lb
            java.lang.String r3 = (java.lang.String) r3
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
            long r0 = r7.f69569c0     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r7.f69569c0 = r2     // Catch: java.lang.Throwable -> L17
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = r7.f74088b0
            r5 = 3
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            com.apple.android.music.common.views.CustomTextView r7 = r7.f74085Y
            I2.e.a(r7, r4)
        L16:
            return
        L17:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // p338q8.AbstractC6234zc
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f74088b0 = r5
            monitor-enter(r4)
            long r0 = r4.f69569c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69569c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 273(0x111, float:3.83E-43)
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
            long r0 = r4.f69569c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69569c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
