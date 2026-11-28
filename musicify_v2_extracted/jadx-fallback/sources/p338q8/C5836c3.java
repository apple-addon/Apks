package p338q8;

/* JADX INFO: renamed from: q8.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5836c3 extends p338q8.AbstractC5819b3 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.download.views.DownloadProgressButton f71975c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71976d0;

    public C5836c3(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r2 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r5.<init>(r6, r7, r0)
            r3 = -1
            r5.f71976d0 = r3
            r6 = 0
            r6 = r2[r6]
            com.apple.android.music.download.views.DownloadProgressButton r6 = (com.apple.android.music.download.views.DownloadProgressButton) r6
            r5.f71975c0 = r6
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
            goto L26
        L3:
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71976d0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71976d0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 277(0x115, float:3.88E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71976d0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f71976d0 = r4     // Catch: java.lang.Throwable -> L23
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
            r0 = 219(0xdb, float:3.07E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        Lf:
            r0 = 13
            if (r0 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L1d:
            r0 = 343(0x157, float:4.8E-43)
            if (r0 != r3) goto L2b
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.setProgress(r3)
            return r1
        L2b:
            r0 = 95
            if (r0 != r3) goto L34
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f71890Y = r4
            return r1
        L34:
            r0 = 344(0x158, float:4.82E-43)
            if (r0 != r3) goto L3e
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            r2.r0(r4)
            return r1
        L3e:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f71976d0     // Catch: java.lang.Throwable -> Lcc
            r4 = 0
            r1.f71976d0 = r4     // Catch: java.lang.Throwable -> Lcc
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lcc
            boolean r0 = r1.f71891Z
            boolean r6 = r1.f71892a0
            float r7 = r1.f71893b0
            com.apple.android.music.model.BaseContentItem r8 = r1.f71889X
            r9 = 79
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 72
            if (r11 == 0) goto L2d
            long r14 = r2 & r12
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L2d
            android.view.View r14 = r1.f30564d
            android.content.Context r14 = r14.getContext()
            java.lang.String r14 = com.apple.android.music.common.TrackActionButton.i(r7, r14)
            goto L2e
        L2d:
            r14 = 0
        L2e:
            r15 = 111(0x6f, double:5.5E-322)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 97
            r18 = -1082130432(0xffffffffbf800000, float:-1.0)
            r19 = 73
            r21 = 0
            r22 = 0
            if (r15 == 0) goto L8f
            if (r11 == 0) goto L57
            boolean r0 = com.apple.android.music.common.TrackActionButton.j(r8, r0, r6, r7)
            if (r11 == 0) goto L51
            if (r0 == 0) goto L4e
            r23 = 256(0x100, double:1.265E-321)
        L4b:
            long r2 = r2 | r23
            goto L51
        L4e:
            r23 = 128(0x80, double:6.3E-322)
            goto L4b
        L51:
            if (r0 == 0) goto L54
            goto L57
        L54:
            r0 = 8
            goto L59
        L57:
            r0 = r22
        L59:
            long r23 = r2 & r19
            int r6 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r6 == 0) goto L7c
            if (r8 == 0) goto L66
            float r11 = r8.getProgress()
            goto L68
        L66:
            r11 = r21
        L68:
            int r11 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r11 != 0) goto L6e
            r11 = 1
            goto L70
        L6e:
            r11 = r22
        L70:
            if (r6 == 0) goto L7e
            if (r11 == 0) goto L79
            r23 = 1024(0x400, double:5.06E-321)
        L76:
            long r2 = r2 | r23
            goto L7e
        L79:
            r23 = 512(0x200, double:2.53E-321)
            goto L76
        L7c:
            r11 = r22
        L7e:
            long r23 = r2 & r16
            int r6 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r6 == 0) goto L8a
            if (r8 == 0) goto L8a
            boolean r22 = r8.isLoading()
        L8a:
            r6 = r22
            r22 = r11
            goto L92
        L8f:
            r0 = r22
            r6 = r0
        L92:
            long r19 = r2 & r19
            int r8 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r8 == 0) goto L9d
            if (r22 == 0) goto L9f
            r7 = r18
            goto L9f
        L9d:
            r7 = r21
        L9f:
            long r11 = r2 & r12
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto Laf
            int r11 = androidx.databinding.ViewDataBinding.f30553L
            r12 = 4
            if (r11 < r12) goto Laf
            com.apple.android.music.download.views.DownloadProgressButton r11 = r1.f71975c0
            r11.setContentDescription(r14)
        Laf:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto Lb9
            com.apple.android.music.download.views.DownloadProgressButton r9 = r1.f71975c0
            r9.setVisibility(r0)
        Lb9:
            if (r8 == 0) goto Lc0
            com.apple.android.music.download.views.DownloadProgressButton r0 = r1.f71975c0
            r0.setDownloadProgress(r7)
        Lc0:
            long r2 = r2 & r16
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lcb
            com.apple.android.music.download.views.DownloadProgressButton r0 = r1.f71975c0
            r0.setLoading(r6)
        Lcb:
            return
        Lcc:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lcc
            throw r0
    }

    @Override // p338q8.AbstractC5819b3
    public final void o0(boolean r5) {
            r4 = this;
            r4.f71892a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71976d0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71976d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 13
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5819b3
    public final void p0(com.apple.android.music.common.R0 r1) {
            r0 = this;
            r0.f71890Y = r1
            return
    }

    @Override // p338q8.AbstractC5819b3
    public final void q0(boolean r5) {
            r4 = this;
            r4.f71891Z = r5
            monitor-enter(r4)
            long r0 = r4.f71976d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71976d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 219(0xdb, float:3.07E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5819b3
    public final void r0(com.apple.android.music.model.BaseContentItem r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71889X = r5
            monitor-enter(r4)
            long r0 = r4.f71976d0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71976d0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 344(0x158, float:4.82E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC5819b3
    public final void setProgress(float r5) {
            r4 = this;
            r4.f71893b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71976d0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71976d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 343(0x157, float:4.8E-43)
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
            long r0 = r4.f71976d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f71976d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
