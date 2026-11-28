package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Zf extends p338q8.Mf {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.download.views.DownloadProgressButton f71776d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71777e0;

    public Zf(androidx.databinding.f r11, android.view.View r12) {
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
            r3.f71777e0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            android.widget.LinearLayout r10 = r3.f70604X
            r10.setTag(r1)
            android.view.View r10 = r3.f70606Z
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r10.setTag(r1)
            r10 = 0
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r10.setTag(r1)
            r10 = 5
            r10 = r0[r10]
            com.apple.android.music.download.views.DownloadProgressButton r10 = (com.apple.android.music.download.views.DownloadProgressButton) r10
            r3.f71776d0 = r10
            r10.setTag(r1)
            android.view.View r10 = r3.f70607a0
            com.apple.android.music.common.views.TintableImageView r10 = (com.apple.android.music.common.views.TintableImageView) r10
            r10.setTag(r1)
            android.view.View r10 = r3.f70608b0
            com.apple.android.music.download.views.DownloadProgressButton r10 = (com.apple.android.music.download.views.DownloadProgressButton) r10
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            r3.x()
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
            long r4 = r2.f71777e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71777e0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71777e0     // Catch: java.lang.Throwable -> L23
            r0 = 4
            long r4 = r4 | r0
            r2.f71777e0 = r4     // Catch: java.lang.Throwable -> L23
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 95
            r1 = 1
            if (r0 != r6) goto La
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f70605Y = r7
            return r1
        La:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L29
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
            r5.n0(r0, r7)
            r5.f70609c0 = r7
            monitor-enter(r5)
            long r6 = r5.f71777e0     // Catch: java.lang.Throwable -> L26
            r3 = 1
            long r6 = r6 | r3
            r5.f71777e0 = r6     // Catch: java.lang.Throwable -> L26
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
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.f71777e0     // Catch: java.lang.Throwable -> L12e
            r4 = 0
            r1.f71777e0 = r4     // Catch: java.lang.Throwable -> L12e
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L12e
            com.apple.android.music.model.CollectionItemView r0 = r1.f70609c0
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
            r6 = 13
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 9
            r11 = 0
            if (r8 == 0) goto Lea
            long r12 = r2 & r9
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 8
            if (r8 == 0) goto Lc2
            int r13 = com.apple.android.music.common.PageHeaderActionButton.f40611y
            r13 = 1
            if (r0 != 0) goto L28
        L26:
            r14 = r11
            goto L3b
        L28:
            boolean r14 = r0.isDownloading()
            if (r14 == 0) goto L26
            boolean r14 = r0.isLoading()
            if (r14 != 0) goto L26
            boolean r14 = r0.isInLibrary()
            if (r14 == 0) goto L26
            r14 = r13
        L3b:
            if (r0 != 0) goto L3f
        L3d:
            r15 = r11
            goto L56
        L3f:
            boolean r15 = r0.isInLibrary()
            if (r15 != 0) goto L3d
            boolean r15 = r0.isLoading()
            if (r15 != 0) goto L3d
            int r15 = r0.getContentType()
            boolean r15 = F9.o.r(r15)
            if (r15 == 0) goto L3d
            r15 = r13
        L56:
            if (r0 != 0) goto L5c
        L58:
            r16 = r4
        L5a:
            r13 = r11
            goto L89
        L5c:
            boolean r16 = r0.isInLibrary()
            if (r16 == 0) goto L58
            boolean r16 = r0.isDownloaded()
            if (r16 != 0) goto L58
            boolean r16 = r0.isDownloading()
            if (r16 != 0) goto L58
            boolean r16 = r0.isLoading()
            if (r16 != 0) goto L58
            r16 = r4
            boolean r4 = r0 instanceof com.apple.android.music.model.Playlist
            if (r4 == 0) goto L89
            r4 = r0
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            int r4 = r4.getLibraryTrackCount()
            if (r4 > 0) goto L89
            int r4 = r0.getTrackCount()
            if (r4 <= 0) goto L5a
        L89:
            if (r8 == 0) goto L94
            if (r14 == 0) goto L91
            r4 = 512(0x200, double:2.53E-321)
        L8f:
            long r2 = r2 | r4
            goto L94
        L91:
            r4 = 256(0x100, double:1.265E-321)
            goto L8f
        L94:
            long r4 = r2 & r9
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto La3
            if (r15 == 0) goto La0
            r4 = 128(0x80, double:6.3E-322)
        L9e:
            long r2 = r2 | r4
            goto La3
        La0:
            r4 = 64
            goto L9e
        La3:
            long r4 = r2 & r9
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto Lb2
            if (r13 == 0) goto Laf
            r4 = 2048(0x800, double:1.012E-320)
        Lad:
            long r2 = r2 | r4
            goto Lb2
        Laf:
            r4 = 1024(0x400, double:5.06E-321)
            goto Lad
        Lb2:
            if (r14 == 0) goto Lb6
            r4 = r11
            goto Lb7
        Lb6:
            r4 = r12
        Lb7:
            if (r15 == 0) goto Lbb
            r5 = r11
            goto Lbc
        Lbb:
            r5 = r12
        Lbc:
            if (r13 == 0) goto Lc0
            r8 = r11
            goto Lc8
        Lc0:
            r8 = r12
            goto Lc8
        Lc2:
            r16 = r4
            r4 = r11
            r5 = r4
            r8 = r5
            r14 = r8
        Lc8:
            if (r0 == 0) goto Lcf
            boolean r13 = r0.isLoading()
            goto Ld0
        Lcf:
            r13 = r11
        Ld0:
            long r18 = r2 & r6
            int r15 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r15 == 0) goto Le0
            if (r13 == 0) goto Ldd
            r18 = 32
        Lda:
            long r2 = r2 | r18
            goto Le0
        Ldd:
            r18 = 16
            goto Lda
        Le0:
            if (r13 == 0) goto Le3
            goto Le4
        Le3:
            r11 = r12
        Le4:
            r20 = r11
            r11 = r5
            r5 = r20
            goto Lf1
        Lea:
            r16 = r4
            r4 = r11
            r5 = r4
            r8 = r5
            r13 = r8
            r14 = r13
        Lf1:
            long r9 = r9 & r2
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 == 0) goto L11e
            androidx.databinding.f r9 = r1.f30570k
            q8.W2 r9 = r9.p()
            android.widget.LinearLayout r10 = r1.f70604X
            r12 = -1
            r9.a(r12, r10, r0)
            android.view.View r0 = r1.f70606Z
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r0.setVisibility(r11)
            android.view.View r0 = r1.f70607a0
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r0.setVisibility(r8)
            android.view.View r0 = r1.f70608b0
            com.apple.android.music.download.views.DownloadProgressButton r0 = (com.apple.android.music.download.views.DownloadProgressButton) r0
            r0.setVisibility(r4)
            android.view.View r0 = r1.f70608b0
            com.apple.android.music.download.views.DownloadProgressButton r0 = (com.apple.android.music.download.views.DownloadProgressButton) r0
            r0.setLoading(r14)
        L11e:
            long r2 = r2 & r6
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L12d
            com.apple.android.music.download.views.DownloadProgressButton r0 = r1.f71776d0
            r0.setVisibility(r5)
            com.apple.android.music.download.views.DownloadProgressButton r0 = r1.f71776d0
            r0.setLoading(r13)
        L12d:
            return
        L12e:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L12e
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71777e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71777e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
