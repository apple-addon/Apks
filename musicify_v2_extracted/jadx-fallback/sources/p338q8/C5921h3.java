package p338q8;

/* JADX INFO: renamed from: q8.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5921h3 extends p338q8.AbstractC5904g3 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72513c0;

    public C5921h3(androidx.databinding.f r10, android.view.View[] r11) {
            r9 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.G(r10, r11, r0, r1)
            r2 = 0
            r5 = r11[r2]
            r2 = r0[r2]
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r2 = 1
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r2 = 2
            r0 = r0[r2]
            r8 = r0
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = r9
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f72513c0 = r9
            android.widget.ImageView r9 = r3.f72409X
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f72410Y
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f72411Z
            r9.setTag(r1)
            r3.i0(r11)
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
            r0 = 340(0x154, float:4.76E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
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
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f72513c0     // Catch: java.lang.Throwable -> L25
            r2 = 0
            r9.f72513c0 = r2     // Catch: java.lang.Throwable -> L25
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            android.graphics.drawable.Drawable r4 = r9.f72412a0
            java.lang.String r5 = r9.f72413b0
            r6 = 5
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 6
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L1d
            android.widget.ImageView r1 = r9.f72409X
            r1.setImageDrawable(r4)
        L1d:
            if (r0 == 0) goto L24
            com.apple.android.music.common.views.CustomTextView r9 = r9.f72410Y
            I2.e.a(r9, r5)
        L24:
            return
        L25:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            throw r0
    }

    @Override // p338q8.AbstractC5904g3
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72413b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72513c0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72513c0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5904g3
    public final void p0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f72412a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72513c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72513c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 340(0x154, float:4.76E-43)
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
            long r0 = r4.f72513c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72513c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
