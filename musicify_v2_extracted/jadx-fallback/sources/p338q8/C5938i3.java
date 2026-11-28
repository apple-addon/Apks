package p338q8;

/* JADX INFO: renamed from: q8.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5938i3 extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72581a0;

    public C5938i3(androidx.databinding.f r10, android.view.View[] r11) {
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
            r3.f72581a0 = r9
            java.lang.Object r9 = r3.f72574X
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r9.setTag(r1)
            java.lang.Object r9 = r3.f72575Y
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r9.setTag(r1)
            java.lang.Object r9 = r3.f72576Z
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f72581a0 = r0     // Catch: java.lang.Throwable -> L7
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72581a0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1
            r2.f72581a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
