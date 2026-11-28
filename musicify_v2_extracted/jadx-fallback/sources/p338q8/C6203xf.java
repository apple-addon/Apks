package p338q8;

/* JADX INFO: renamed from: q8.xf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6203xf extends p338q8.I2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73890c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.Credits r5 = (com.apple.android.music.model.Credits) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73890c0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73890c0 = r3     // Catch: java.lang.Throwable -> L12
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
            r5.f70144b0 = r7
            return r1
        La:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L29
            com.apple.android.music.model.Credits r7 = (com.apple.android.music.model.Credits) r7
            r5.n0(r0, r7)
            r5.f70141Y = r7
            monitor-enter(r5)
            long r6 = r5.f73890c0     // Catch: java.lang.Throwable -> L26
            r3 = 1
            long r6 = r6 | r3
            r5.f73890c0 = r6     // Catch: java.lang.Throwable -> L26
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L26
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L26:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L26
            throw r6
        L29:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f73890c0     // Catch: java.lang.Throwable -> L3d
            r2 = 0
            r7.f73890c0 = r2     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3d
            java.io.Serializable r4 = r7.f70141Y
            com.apple.android.music.model.Credits r4 = (com.apple.android.music.model.Credits) r4
            r5 = 5
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L22
            if (r4 == 0) goto L22
            java.lang.String r1 = r4.getTitle()
            android.text.SpannableStringBuilder r2 = r4.getLeftCrew()
            android.text.SpannableStringBuilder r3 = r4.getRightCrew()
            goto L25
        L22:
            r1 = 0
            r2 = r1
            r3 = r2
        L25:
            if (r0 == 0) goto L3c
            android.view.View r0 = r7.f70140X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r1)
            android.view.View r0 = r7.f70142Z
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r2)
            java.lang.Object r7 = r7.f70143a0
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            I2.e.a(r7, r3)
        L3c:
            return
        L3d:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73890c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73890c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
