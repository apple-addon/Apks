package p338q8;

/* JADX INFO: renamed from: q8.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6003m1 extends p338q8.AbstractC5986l1 implements U8.a.InterfaceC0232a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomCheckBox f72933f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.a f72934g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72935h0;

    public C6003m1(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r2 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r5.<init>(r6, r7, r0)
            r3 = -1
            r5.f72935h0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 0
            r6 = r2[r6]
            com.apple.android.music.common.views.CustomCheckBox r6 = (com.apple.android.music.common.views.CustomCheckBox) r6
            r5.f72933f0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            U8.a r6 = new U8.a
            r6.<init>(r5, r0)
            r5.f72934g0 = r6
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
            long r3 = r2.f72935h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72935h0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.a.InterfaceC0232a
    public final void i(int r2, android.widget.CompoundButton r3, boolean r4) {
            r1 = this;
            com.apple.android.music.common.R0 r2 = r1.f72829Y
            com.apple.android.music.model.CollectionItemView r0 = r1.f72828X
            int r1 = r1.f72832b0
            if (r2 == 0) goto Lb
            r2.e(r3, r4, r0, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72830Z = r6
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 13
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72831a0 = r6
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 0
            r2 = 75
            if (r2 != r6) goto L5e
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72828X = r7
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> L5b
            r3 = 1
            long r6 = r6 | r3
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 76
            if (r2 != r6) goto L7d
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72832b0 = r6
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> L7a
            r3 = 8
            long r6 = r6 | r3
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L7a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r6
        L7d:
            r2 = 77
            if (r2 != r6) goto L9c
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72834d0 = r6
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> L99
            r3 = 16
            long r6 = r6 | r3
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> L99
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L99
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L99:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L99
            throw r6
        L9c:
            r2 = 95
            if (r2 != r6) goto Lb7
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72829Y = r7
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> Lb4
            r3 = 32
            long r6 = r6 | r3
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lb4:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            throw r6
        Lb7:
            r2 = 233(0xe9, float:3.27E-43)
            if (r2 != r6) goto Ld6
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72833c0 = r6
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> Ld3
            r3 = 64
            long r6 = r6 | r3
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> Ld3
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld3
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Ld3:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld3
            throw r6
        Ld6:
            r2 = 206(0xce, float:2.89E-43)
            if (r2 != r6) goto Lf5
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72835e0 = r6
            monitor-enter(r5)
            long r6 = r5.f72935h0     // Catch: java.lang.Throwable -> Lf2
            r3 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r3
            r5.f72935h0 = r6     // Catch: java.lang.Throwable -> Lf2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf2
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lf2:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf2
            throw r6
        Lf5:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f72935h0     // Catch: java.lang.Throwable -> Lba
            r4 = 0
            r1.f72935h0 = r4     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lba
            boolean r0 = r1.f72830Z
            boolean r6 = r1.f72831a0
            com.apple.android.music.model.CollectionItemView r7 = r1.f72828X
            int r8 = r1.f72834d0
            boolean r9 = r1.f72833c0
            boolean r10 = r1.f72835e0
            r11 = 263(0x107, double:1.3E-321)
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L29
            if (r13 == 0) goto L29
            if (r0 == 0) goto L26
            r13 = 4096(0x1000, double:2.0237E-320)
        L24:
            long r2 = r2 | r13
            goto L29
        L26:
            r13 = 2048(0x800, double:1.012E-320)
            goto L24
        L29:
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 1024(0x400, double:5.06E-321)
            r16 = 0
            if (r13 == 0) goto L41
            if (r0 == 0) goto L36
            r6 = 1
        L36:
            if (r13 == 0) goto L43
            if (r6 == 0) goto L3c
            long r2 = r2 | r14
            goto L43
        L3c:
            r17 = 512(0x200, double:2.53E-321)
            long r2 = r2 | r17
            goto L43
        L41:
            r6 = r16
        L43:
            long r13 = r2 & r14
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 0
            if (r0 == 0) goto L5d
            if (r7 == 0) goto L50
            int r16 = r7.getContentType()
        L50:
            r0 = r16
            android.view.View r7 = r1.f30564d
            android.content.Context r7 = r7.getContext()
            java.lang.String r0 = com.apple.android.music.utils.L0.b(r7, r0)
            goto L5e
        L5d:
            r0 = r13
        L5e:
            long r11 = r11 & r2
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r7 == 0) goto L75
            if (r6 == 0) goto L67
        L65:
            r13 = r0
            goto L75
        L67:
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72933f0
            android.content.res.Resources r0 = r0.getResources()
            r6 = 2132019472(0x7f140910, float:1.967728E38)
            java.lang.String r0 = r0.getString(r6)
            goto L65
        L75:
            r11 = 320(0x140, double:1.58E-321)
            long r11 = r11 & r2
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 == 0) goto L87
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomCheckBox r6 = r1.f72933f0
            r0.D(r6, r9)
        L87:
            if (r7 == 0) goto L93
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r0 < r6) goto L93
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72933f0
            r0.setContentDescription(r13)
        L93:
            r6 = 384(0x180, double:1.897E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L9f
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72933f0
            r0.setEnabled(r10)
        L9f:
            r6 = 272(0x110, double:1.344E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto Lab
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72933f0
            r0.setVisibility(r8)
        Lab:
            r6 = 256(0x100, double:1.265E-321)
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb9
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72933f0
            U8.a r1 = r1.f72934g0
            r0.setOnCheckedChangeListener(r1)
        Lb9:
            return
        Lba:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lba
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72935h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f72935h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
