package p338q8;

/* JADX INFO: renamed from: q8.r9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6095r9 extends p338q8.AbstractC6079q9 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73381Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 278(0x116, float:3.9E-43)
            if (r0 != r2) goto Lb
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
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
            long r0 = r7.f73381Z     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r7.f73381Z = r2     // Catch: java.lang.Throwable -> L17
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            java.lang.CharSequence r4 = r7.f73284Y
            r5 = 3
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            com.apple.android.music.common.views.CustomTextView r7 = r7.f73283X
            I2.e.a(r7, r4)
        L16:
            return
        L17:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // p338q8.AbstractC6079q9
    public final void o0(java.lang.CharSequence r5) {
            r4 = this;
            r4.f73284Y = r5
            monitor-enter(r4)
            long r0 = r4.f73381Z     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73381Z = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 278(0x116, float:3.9E-43)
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
            long r0 = r4.f73381Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f73381Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
