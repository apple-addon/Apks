package p338q8;

/* JADX INFO: renamed from: q8.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5903g2 extends p338q8.AbstractC5817b1 implements U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.ConnectSharedContentImageView f72406a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final U8.b f72407b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72408c0;

    public C5903g2(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f72408c0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.ConnectSharedContentImageView r6 = (com.apple.android.music.common.ConnectSharedContentImageView) r6
            r5.f72406a0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f72407b0 = r6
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
            long r3 = r2.f72408c0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72408c0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71885Y
            int r0 = r1.f71886Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f71884X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f72408c0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f72408c0 = r6     // Catch: java.lang.Throwable -> L19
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
            if (r1 != r6) goto L3b
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f72408c0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f72408c0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f72408c0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f72408c0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f72408c0     // Catch: java.lang.Throwable -> L63
            r4 = 0
            r1.f72408c0 = r4     // Catch: java.lang.Throwable -> L63
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L63
            com.apple.android.music.model.CollectionItemView r0 = r1.f71884X
            r6 = 9
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L2c
            if (r0 == 0) goto L1f
            java.lang.String r7 = r0.getImageUrl()
            float r8 = r0.getImageAspectRatio()
        L1f:
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            java.lang.String r0 = p338q8.C6105s2.H(r9, r0)
            r11 = r7
            r7 = r0
            goto L2d
        L2c:
            r11 = r7
        L2d:
            if (r6 == 0) goto L54
            com.apple.android.music.common.ConnectSharedContentImageView r0 = r1.f72406a0
            r0.setAspectRatio(r8)
            androidx.databinding.f r0 = r1.f30570k
            r9 = r0
            q8.w0 r9 = (p338q8.InterfaceC6171w0) r9
            com.apple.android.music.common.ConnectSharedContentImageView r10 = r1.f72406a0
            r16 = 0
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            p338q8.G0.m(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r0 < r6) goto L54
            com.apple.android.music.common.ConnectSharedContentImageView r0 = r1.f72406a0
            r0.setContentDescription(r7)
        L54:
            r6 = 8
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L62
            com.apple.android.music.common.ConnectSharedContentImageView r0 = r1.f72406a0
            U8.b r1 = r1.f72407b0
            r0.setOnClickListener(r1)
        L62:
            return
        L63:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L63
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72408c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72408c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
