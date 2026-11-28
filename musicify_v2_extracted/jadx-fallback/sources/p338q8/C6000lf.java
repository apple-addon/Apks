package p338q8;

/* JADX INFO: renamed from: q8.lf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6000lf extends p338q8.E1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.download.views.DownloadProgressButton f72927c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72928d0;

    public C6000lf(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 2
            r2 = r0[r2]
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r2 = 1
            r2 = r0[r2]
            r7 = r2
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r2 = 3
            r2 = r0[r2]
            r8 = r2
            com.apple.android.music.common.views.TintableImageView r8 = (com.apple.android.music.common.views.TintableImageView) r8
            r2 = 4
            r2 = r0[r2]
            r9 = r2
            com.apple.android.music.download.views.DownloadProgressButton r9 = (com.apple.android.music.download.views.DownloadProgressButton) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f72928d0 = r10
            android.view.View r10 = r3.f69834a0
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r10.setTag(r1)
            android.view.View r10 = r3.f69831X
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r10.setTag(r1)
            r10 = 0
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r10.setTag(r1)
            r10 = 5
            r10 = r0[r10]
            com.apple.android.music.download.views.DownloadProgressButton r10 = (com.apple.android.music.download.views.DownloadProgressButton) r10
            r3.f72927c0 = r10
            r10.setTag(r1)
            java.lang.Object r10 = r3.f69835b0
            com.apple.android.music.common.views.TintableImageView r10 = (com.apple.android.music.common.views.TintableImageView) r10
            r10.setTag(r1)
            java.lang.Object r10 = r3.f69832Y
            com.apple.android.music.download.views.DownloadProgressButton r10 = (com.apple.android.music.download.views.DownloadProgressButton) r10
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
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
    public final boolean j0(int r4, java.lang.Object r5) {
            r3 = this;
            r0 = 56
            if (r0 != r4) goto L20
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            r3.f69833Z = r4
            monitor-enter(r3)
            long r4 = r3.f72928d0     // Catch: java.lang.Throwable -> L1d
            r1 = 1
            long r4 = r4 | r1
            r3.f72928d0 = r4     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            r3.notifyPropertyChanged(r0)
            r3.b0()
            r3 = 1
            return r3
        L1d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r4
        L20:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f72928d0     // Catch: java.lang.Throwable -> Lce
            r4 = 0
            r1.f72928d0 = r4     // Catch: java.lang.Throwable -> Lce
            monitor-exit(r17)     // Catch: java.lang.Throwable -> Lce
            int r0 = r1.f69833Z
            r6 = 3
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L95
            r10 = 3
            r11 = 1
            if (r0 != r10) goto L1b
            r10 = r11
            goto L1c
        L1b:
            r10 = r9
        L1c:
            if (r0 != r11) goto L20
            r12 = r11
            goto L21
        L20:
            r12 = r9
        L21:
            if (r0 != 0) goto L25
            r13 = r11
            goto L26
        L25:
            r13 = r9
        L26:
            r14 = 4
            if (r0 != r14) goto L2b
            r14 = r11
            goto L2c
        L2b:
            r14 = r9
        L2c:
            r15 = 2
            if (r0 != r15) goto L30
            goto L31
        L30:
            r11 = r9
        L31:
            if (r8 == 0) goto L3c
            if (r10 == 0) goto L39
            r15 = 128(0x80, double:6.3E-322)
        L37:
            long r2 = r2 | r15
            goto L3c
        L39:
            r15 = 64
            goto L37
        L3c:
            long r15 = r2 & r6
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L4b
            if (r12 == 0) goto L48
            r15 = 32
        L46:
            long r2 = r2 | r15
            goto L4b
        L48:
            r15 = 16
            goto L46
        L4b:
            long r15 = r2 & r6
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L5a
            if (r13 == 0) goto L57
            r15 = 2048(0x800, double:1.012E-320)
        L55:
            long r2 = r2 | r15
            goto L5a
        L57:
            r15 = 1024(0x400, double:5.06E-321)
            goto L55
        L5a:
            long r15 = r2 & r6
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L69
            if (r14 == 0) goto L66
            r15 = 512(0x200, double:2.53E-321)
        L64:
            long r2 = r2 | r15
            goto L69
        L66:
            r15 = 256(0x100, double:1.265E-321)
            goto L64
        L69:
            long r15 = r2 & r6
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L78
            if (r11 == 0) goto L75
            r15 = 8
        L73:
            long r2 = r2 | r15
            goto L78
        L75:
            r15 = 4
            goto L73
        L78:
            r0 = 8
            if (r10 == 0) goto L7e
            r8 = r9
            goto L7f
        L7e:
            r8 = r0
        L7f:
            if (r12 == 0) goto L83
            r10 = r9
            goto L84
        L83:
            r10 = r0
        L84:
            if (r13 == 0) goto L88
            r12 = r9
            goto L89
        L88:
            r12 = r0
        L89:
            if (r14 == 0) goto L8d
            r13 = r9
            goto L8e
        L8d:
            r13 = r0
        L8e:
            if (r11 == 0) goto L91
            goto L92
        L91:
            r9 = r0
        L92:
            r0 = r9
            r9 = r8
            goto L9b
        L95:
            r0 = r9
            r10 = r0
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
        L9b:
            long r2 = r2 & r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lcd
            android.view.View r2 = r1.f69834a0
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r2.setVisibility(r9)
            android.view.View r2 = r1.f69831X
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r2.setVisibility(r12)
            com.apple.android.music.download.views.DownloadProgressButton r2 = r1.f72927c0
            r2.setVisibility(r13)
            com.apple.android.music.download.views.DownloadProgressButton r2 = r1.f72927c0
            r2.setLoading(r14)
            java.lang.Object r2 = r1.f69835b0
            com.apple.android.music.common.views.TintableImageView r2 = (com.apple.android.music.common.views.TintableImageView) r2
            r2.setVisibility(r10)
            java.lang.Object r2 = r1.f69832Y
            com.apple.android.music.download.views.DownloadProgressButton r2 = (com.apple.android.music.download.views.DownloadProgressButton) r2
            r2.setVisibility(r0)
            java.lang.Object r0 = r1.f69832Y
            com.apple.android.music.download.views.DownloadProgressButton r0 = (com.apple.android.music.download.views.DownloadProgressButton) r0
            r0.setLoading(r11)
        Lcd:
            return
        Lce:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> Lce
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72928d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f72928d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
