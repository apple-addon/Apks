package p338q8;

/* JADX INFO: renamed from: q8.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6088r2 extends p338q8.AbstractC6072q2 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.connect.view.ConnectPostView f73351Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73352a0;

    public C6088r2(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r2 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r5.<init>(r6, r7, r0)
            r3 = -1
            r5.f73352a0 = r3
            r6 = 0
            r6 = r2[r6]
            com.apple.android.music.connect.view.ConnectPostView r6 = (com.apple.android.music.connect.view.ConnectPostView) r6
            r5.f73351Z = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73352a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73352a0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73242Y = r7
            monitor-enter(r5)
            long r6 = r5.f73352a0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f73352a0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L26
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r0
        L26:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L45
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73241X = r7
            monitor-enter(r5)
            long r6 = r5.f73352a0     // Catch: java.lang.Throwable -> L42
            r3 = 1
            long r6 = r6 | r3
            r5.f73352a0 = r6     // Catch: java.lang.Throwable -> L42
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L42
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L42:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L42
            throw r6
        L45:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f73352a0     // Catch: java.lang.Throwable -> L25
            r2 = 0
            r9.f73352a0 = r2     // Catch: java.lang.Throwable -> L25
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            com.apple.android.music.common.R0 r4 = r9.f73242Y
            com.apple.android.music.model.CollectionItemView r5 = r9.f73241X
            r6 = 10
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 9
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L1d
            com.apple.android.music.connect.view.ConnectPostView r1 = r9.f73351Z
            r1.setController(r4)
        L1d:
            if (r0 == 0) goto L24
            com.apple.android.music.connect.view.ConnectPostView r9 = r9.f73351Z
            r9.setPostCollectionItem(r5)
        L24:
            return
        L25:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73352a0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f73352a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
