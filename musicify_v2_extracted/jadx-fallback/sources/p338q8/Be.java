package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Be extends p338q8.Ae {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.download.views.SwipingDownloadProgressButton f69675b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69676c0;

    public Be(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f69676c0 = r3
            r6 = r0[r2]
            com.apple.android.music.download.views.SwipingDownloadProgressButton r6 = (com.apple.android.music.download.views.SwipingDownloadProgressButton) r6
            r5.f69675b0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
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
            r0 = 56
            if (r0 != r3) goto L39
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r1
        L39:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f69676c0     // Catch: java.lang.Throwable -> Ld1
            r4 = 0
            r1.f69676c0 = r4     // Catch: java.lang.Throwable -> Ld1
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Ld1
            boolean r0 = r1.f69575X
            boolean r6 = r1.f69576Y
            float r7 = r1.f69577Z
            int r8 = r1.f69578a0
            r9 = 31
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            r13 = 4
            r14 = 24
            r16 = 20
            r18 = 0
            if (r11 == 0) goto La1
            long r19 = r2 & r16
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L66
            r19 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            int r5 = com.apple.android.music.common.SwipingTrackActionButton.f40699Q
            java.lang.String r5 = "context"
            kotlin.jvm.internal.l.g(r4, r5)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 != 0) goto L4c
            r5 = 2132019916(0x7f140acc, float:1.967818E38)
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.l.d(r4)
            r21 = r9
        L49:
            r18 = r4
            goto L6a
        L4c:
            r5 = 100
            float r5 = (float) r5
            float r5 = r5 * r7
            int r5 = (int) r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r21 = r9
            r9 = 2132019130(0x7f1407ba, float:1.9676586E38)
            java.lang.String r4 = r4.getString(r9, r5)
            kotlin.jvm.internal.l.d(r4)
            goto L49
        L66:
            r19 = r4
            r21 = r9
        L6a:
            int r4 = com.apple.android.music.common.SwipingTrackActionButton.f40699Q
            r4 = 1
            if (r0 != 0) goto L80
            if (r6 == 0) goto L72
            goto L80
        L72:
            if (r8 != r13) goto L75
            goto L7e
        L75:
            r0 = 3
            if (r8 != r0) goto L79
            goto L80
        L79:
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L80
        L7e:
            r0 = r4
            goto L81
        L80:
            r0 = r12
        L81:
            if (r11 == 0) goto L8c
            if (r0 == 0) goto L89
            r5 = 64
        L87:
            long r2 = r2 | r5
            goto L8c
        L89:
            r5 = 32
            goto L87
        L8c:
            if (r0 == 0) goto L90
            r0 = r12
            goto L92
        L90:
            r0 = 8
        L92:
            long r5 = r2 & r14
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L9b
            if (r8 != r13) goto L9b
            r12 = r4
        L9b:
            r4 = r12
            r12 = r0
            r0 = r4
        L9e:
            r4 = r18
            goto La7
        La1:
            r19 = r4
            r21 = r9
            r0 = r12
            goto L9e
        La7:
            long r5 = r2 & r16
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto Lbb
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            if (r5 < r13) goto Lb6
            com.apple.android.music.download.views.SwipingDownloadProgressButton r5 = r1.f69675b0
            r5.setContentDescription(r4)
        Lb6:
            com.apple.android.music.download.views.SwipingDownloadProgressButton r4 = r1.f69675b0
            r4.setDownloadProgress(r7)
        Lbb:
            long r4 = r2 & r21
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto Lc6
            com.apple.android.music.download.views.SwipingDownloadProgressButton r4 = r1.f69675b0
            r4.setVisibility(r12)
        Lc6:
            long r2 = r2 & r14
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto Ld0
            com.apple.android.music.download.views.SwipingDownloadProgressButton r1 = r1.f69675b0
            r1.setLoading(r0)
        Ld0:
            return
        Ld1:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Ld1
            throw r0
    }

    @Override // p338q8.Ae
    public final void o0(boolean r5) {
            r4 = this;
            r4.f69576Y = r5
            monitor-enter(r4)
            long r0 = r4.f69676c0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69676c0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ae
    public final void p0(int r5) {
            r4 = this;
            r4.f69578a0 = r5
            monitor-enter(r4)
            long r0 = r4.f69676c0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f69676c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 56
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Ae
    public final void q0(boolean r5) {
            r4 = this;
            r4.f69575X = r5
            monitor-enter(r4)
            long r0 = r4.f69676c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69676c0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ae
    public final void setProgress(float r5) {
            r4 = this;
            r4.f69577Z = r5
            monitor-enter(r4)
            long r0 = r4.f69676c0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69676c0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f69676c0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f69676c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
