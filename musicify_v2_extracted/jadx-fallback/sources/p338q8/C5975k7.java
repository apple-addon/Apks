package p338q8;

/* JADX INFO: renamed from: q8.k7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5975k7 extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72792Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72792Z     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72792Z = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72792Z     // Catch: java.lang.Throwable -> L23
            r0 = 4
            long r4 = r4 | r0
            r2.f72792Z = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f72792Z     // Catch: java.lang.Throwable -> L34
            r0 = 8
            long r4 = r4 | r0
            r2.f72792Z = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r6) goto Lb
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r1
        Lb:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L2a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f71883Y = r7
            monitor-enter(r5)
            long r6 = r5.f72792Z     // Catch: java.lang.Throwable -> L27
            r3 = 1
            long r6 = r6 | r3
            r5.f72792Z = r6     // Catch: java.lang.Throwable -> L27
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L27:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            throw r6
        L2a:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f72792Z     // Catch: java.lang.Throwable -> L3d
            r4 = 0
            r1.f72792Z = r4     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = r1.f71883Y
            r9 = r0
            com.apple.android.music.model.CollectionItemView r9 = (com.apple.android.music.model.CollectionItemView) r9
            r6 = 29
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L23
            if (r9 == 0) goto L23
            java.lang.String r2 = r9.getImageUrl()
            java.lang.String[] r3 = r9.getImageUrls()
            r8 = r2
            r12 = r3
            goto L26
        L23:
            r2 = 0
            r8 = r2
            r12 = r8
        L26:
            if (r0 == 0) goto L3c
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            java.lang.Object r0 = r1.f71882X
            r7 = r0
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r15 = 0
            r16 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L3c:
            return
        L3d:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L3d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72792Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f72792Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
