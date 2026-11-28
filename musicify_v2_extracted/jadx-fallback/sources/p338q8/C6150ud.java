package p338q8;

/* JADX INFO: renamed from: q8.ud, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6150ud extends p338q8.AbstractC6116sd {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73658Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73658Z     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73658Z = r3     // Catch: java.lang.Throwable -> L12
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
            r0 = 92
            if (r0 != r2) goto Lb
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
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
            long r0 = r7.f73658Z     // Catch: java.lang.Throwable -> L29
            r2 = 0
            r7.f73658Z = r2     // Catch: java.lang.Throwable -> L29
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L29
            com.apple.android.music.model.CollectionItemView r4 = r7.f73487Y
            r5 = 3
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L28
            androidx.databinding.f r0 = r7.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r1 = r7.f73486X
            r0.H(r1, r4)
            androidx.databinding.f r0 = r7.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r7 = r7.f73486X
            r1 = 0
            r0.d(r7, r4, r1)
        L28:
            return
        L29:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L29
            throw r0
    }

    @Override // p338q8.AbstractC6116sd
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73487Y = r5
            monitor-enter(r4)
            long r0 = r4.f73658Z     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73658Z = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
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
            long r0 = r4.f73658Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f73658Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
