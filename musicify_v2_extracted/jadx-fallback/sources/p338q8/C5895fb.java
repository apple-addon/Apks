package p338q8;

/* JADX INFO: renamed from: q8.fb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5895fb extends p338q8.AbstractC5878eb {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72346c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72346c0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72346c0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72346c0     // Catch: java.lang.Throwable -> L23
            r0 = 64
            long r4 = r4 | r0
            r2.f72346c0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 272(0x110, float:3.81E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.p0(r3)
            return r1
        Lf:
            r0 = 170(0xaa, float:2.38E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L19:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L23
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        L23:
            r0 = 95
            if (r0 != r3) goto L2c
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f72246a0 = r4
            return r1
        L2c:
            r0 = 174(0xae, float:2.44E-43)
            if (r0 != r3) goto L36
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L36:
            r0 = 92
            if (r0 != r3) goto L40
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L40:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f72346c0     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            r13.f72346c0 = r2     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6f
            float r4 = r13.f72247b0
            com.apple.android.music.model.CollectionItemView r5 = r13.f72245Z
            r6 = 130(0x82, double:6.4E-322)
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L26
            int r11 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r11 != 0) goto L1b
            r9 = 1
        L1b:
            if (r8 == 0) goto L26
            if (r9 == 0) goto L23
            r11 = 512(0x200, double:2.53E-321)
        L21:
            long r0 = r0 | r11
            goto L26
        L23:
            r11 = 256(0x100, double:1.265E-321)
            goto L21
        L26:
            r11 = 193(0xc1, double:9.54E-322)
            long r11 = r11 & r0
            int r8 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r8 == 0) goto L34
            if (r5 == 0) goto L34
            java.lang.String r11 = r5.getDescription()
            goto L35
        L34:
            r11 = 0
        L35:
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L4a
            if (r9 == 0) goto L49
            com.apple.android.music.common.views.CustomTextView r4 = r13.f72244Y
            android.content.res.Resources r4 = r4.getResources()
            r7 = 2131166628(0x7f0705a4, float:1.7947507E38)
            float r4 = r4.getDimension(r7)
        L49:
            r10 = r4
        L4a:
            if (r8 == 0) goto L51
            com.apple.android.music.common.views.CustomTextView r4 = r13.f72243X
            I2.e.a(r4, r11)
        L51:
            if (r6 == 0) goto L5c
            com.apple.android.music.common.views.CustomTextView r4 = r13.f72244Y
            float r6 = r4.getLineSpacingMultiplier()
            r4.setLineSpacing(r10, r6)
        L5c:
            r6 = 129(0x81, double:6.37E-322)
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6e
            androidx.databinding.f r0 = r13.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r13 = r13.f72244Y
            r0.c(r13, r5)
        L6e:
            return
        L6f:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6f
            throw r0
    }

    @Override // p338q8.AbstractC5878eb
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72245Z = r5
            monitor-enter(r4)
            long r0 = r4.f72346c0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72346c0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC5878eb
    public final void p0(float r5) {
            r4 = this;
            r4.f72247b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72346c0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72346c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 272(0x110, float:3.81E-43)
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
            long r0 = r4.f72346c0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72346c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
