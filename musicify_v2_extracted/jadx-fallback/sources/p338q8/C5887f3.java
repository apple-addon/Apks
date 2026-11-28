package p338q8;

/* JADX INFO: renamed from: q8.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5887f3 extends p338q8.AbstractC5870e3 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72305d0;

    public C5887f3(androidx.databinding.f r11, android.view.View[] r12) {
            r10 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.G(r11, r12, r0, r1)
            r2 = 0
            r4 = r12[r2]
            r3 = 1
            r3 = r0[r3]
            r7 = r3
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r3 = 2
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = 3
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r0 = r0[r2]
            r5 = r0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r3 = r10
            r6 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f72305d0 = r10
            com.apple.android.music.common.views.CustomTextView r10 = r3.f72220X
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f72221Y
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f72222Z
            r10.setTag(r1)
            android.widget.ImageView r10 = r3.f72223a0
            r10.setTag(r1)
            r3.i0(r12)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 198(0xc6, float:2.77E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 151(0x97, float:2.12E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r10 = this;
            monitor-enter(r10)
            long r0 = r10.f72305d0     // Catch: java.lang.Throwable -> L32
            r2 = 0
            r10.f72305d0 = r2     // Catch: java.lang.Throwable -> L32
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r10.f72224b0
            java.lang.String r5 = r10.f72225c0
            r6 = 5
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 6
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 == 0) goto L1d
            com.apple.android.music.common.views.CustomTextView r6 = r10.f72220X
            I2.e.a(r6, r4)
        L1d:
            r8 = 4
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2a
            com.apple.android.music.common.views.CustomTextView r0 = r10.f72220X
            r1 = -1
            r0.setTextColor(r1)
        L2a:
            if (r7 == 0) goto L31
            com.apple.android.music.common.views.CustomTextView r10 = r10.f72221Y
            I2.e.a(r10, r5)
        L31:
            return
        L32:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L32
            throw r0
    }

    @Override // p338q8.AbstractC5870e3
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72225c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72305d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72305d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 151(0x97, float:2.12E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5870e3
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f72224b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72305d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72305d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 198(0xc6, float:2.77E-43)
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
            long r0 = r4.f72305d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f72305d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
