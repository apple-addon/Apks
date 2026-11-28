package p338q8;

/* JADX INFO: renamed from: q8.c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5840c7 extends p338q8.AbstractC6225z3 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71999Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72000Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72001a0;

    public C5840c7(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f72001a0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71999Y = r6
            r6.setTag(r1)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f72000Z = r6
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
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72001a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72001a0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72001a0     // Catch: java.lang.Throwable -> L23
            r0 = 2
            long r4 = r4 | r0
            r2.f72001a0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f72001a0     // Catch: java.lang.Throwable -> L34
            r0 = 4
            long r4 = r4 | r0
            r2.f72001a0 = r4     // Catch: java.lang.Throwable -> L34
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 0
            r1 = 92
            if (r1 != r5) goto L20
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.n0(r0, r6)
            r4.f74023X = r6
            monitor-enter(r4)
            long r5 = r4.f72001a0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f72001a0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            r4 = 1
            return r4
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f72001a0     // Catch: java.lang.Throwable -> L66
            r4 = 0
            r1.f72001a0 = r4     // Catch: java.lang.Throwable -> L66
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L66
            com.apple.android.music.model.CollectionItemView r0 = r1.f74023X
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 11
            r9 = 13
            r11 = 0
            r12 = 0
            if (r6 == 0) goto L4a
            long r13 = r2 & r9
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 == 0) goto L3c
            if (r0 == 0) goto L26
            java.lang.String r13 = r0.getSubTitle()
            goto L27
        L26:
            r13 = r11
        L27:
            if (r13 != 0) goto L2b
            r14 = 1
            goto L2c
        L2b:
            r14 = r12
        L2c:
            if (r6 == 0) goto L37
            if (r14 == 0) goto L34
            r15 = 32
        L32:
            long r2 = r2 | r15
            goto L37
        L34:
            r15 = 16
            goto L32
        L37:
            if (r14 == 0) goto L3d
            r12 = 8
            goto L3d
        L3c:
            r13 = r11
        L3d:
            long r14 = r2 & r7
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L4b
            if (r0 == 0) goto L4b
            java.lang.String r11 = r0.getTitle()
            goto L4b
        L4a:
            r13 = r11
        L4b:
            long r6 = r2 & r7
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L56
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71999Y
            I2.e.a(r0, r11)
        L56:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L65
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72000Z
            I2.e.a(r0, r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72000Z
            r0.setVisibility(r12)
        L65:
            return
        L66:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L66
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72001a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72001a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
