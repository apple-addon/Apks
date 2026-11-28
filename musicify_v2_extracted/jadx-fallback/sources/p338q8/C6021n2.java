package p338q8;

/* JADX INFO: renamed from: q8.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6021n2 extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f73028Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73029a0;

    public C6021n2(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f73029a0 = r3
            r6 = 0
            r6 = r0[r6]
            com.google.android.flexbox.FlexboxLayout r6 = (com.google.android.flexbox.FlexboxLayout) r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f73028Z = r6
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
            com.apple.android.music.model.ConnectPost r5 = (com.apple.android.music.model.ConnectPost) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73029a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73029a0 = r3     // Catch: java.lang.Throwable -> L12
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
            r0 = 95
            r1 = 1
            if (r0 != r6) goto La
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71883Y = r7
            return r1
        La:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r6) goto L14
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r1
        L14:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L33
            com.apple.android.music.model.ConnectPost r7 = (com.apple.android.music.model.ConnectPost) r7
            r5.n0(r0, r7)
            r5.f71882X = r7
            monitor-enter(r5)
            long r6 = r5.f73029a0     // Catch: java.lang.Throwable -> L30
            r3 = 1
            long r6 = r6 | r3
            r5.f73029a0 = r6     // Catch: java.lang.Throwable -> L30
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L30:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            throw r6
        L33:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f73029a0     // Catch: java.lang.Throwable -> L2a
            r4 = 0
            r1.f73029a0 = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r0 = r1.f71882X
            r9 = r0
            com.apple.android.music.model.ConnectPost r9 = (com.apple.android.music.model.ConnectPost) r9
            r6 = 9
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L29
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f73028Z
            r15 = 0
            r16 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L29:
            return
        L2a:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L2a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73029a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73029a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
