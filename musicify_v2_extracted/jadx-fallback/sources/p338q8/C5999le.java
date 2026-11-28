package p338q8;

/* JADX INFO: renamed from: q8.le, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5999le extends p338q8.AbstractC6109s6 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72925g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72926f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5999le.f72925g0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363442(0x7f0a0672, float:1.8346693E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 65
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f73432e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72926f0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72926f0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 422(0x1a6, float:5.91E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f73431d0 = r6
            monitor-enter(r4)
            long r5 = r4.f72926f0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f72926f0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f73430c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72926f0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f72926f0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f72926f0     // Catch: java.lang.Throwable -> L5d
            r2 = 0
            r14.f72926f0 = r2     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L5d
            java.io.Serializable r4 = r14.f73432e0
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.f73431d0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r14.f73430c0
            java.lang.String r6 = (java.lang.String) r6
            r7 = 10
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L31
            if (r5 != 0) goto L21
            r11 = 1
            goto L22
        L21:
            r11 = r10
        L22:
            if (r9 == 0) goto L2d
            if (r11 == 0) goto L2a
            r12 = 32
        L28:
            long r0 = r0 | r12
            goto L2d
        L2a:
            r12 = 16
            goto L28
        L2d:
            if (r11 == 0) goto L31
            r10 = 8
        L31:
            r11 = 12
            long r11 = r11 & r0
            int r9 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r11 = 9
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L44
            android.view.View r11 = r14.f73426Y
            com.apple.android.music.common.views.CustomTextButton r11 = (com.apple.android.music.common.views.CustomTextButton) r11
            I2.e.a(r11, r4)
        L44:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L53
            com.apple.android.music.common.views.CustomTextView r0 = r14.f73425X
            I2.e.a(r0, r5)
            com.apple.android.music.common.views.CustomTextView r0 = r14.f73425X
            r0.setVisibility(r10)
        L53:
            if (r9 == 0) goto L5c
            java.lang.Object r14 = r14.f73429b0
            com.apple.android.music.common.views.CustomTextView r14 = (com.apple.android.music.common.views.CustomTextView) r14
            I2.e.a(r14, r6)
        L5c:
            return
        L5d:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L5d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72926f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72926f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
