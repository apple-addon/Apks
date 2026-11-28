package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J1 extends p338q8.I1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70212c0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70213b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.J1.f70212c0 = r0
            r1 = 2131362013(0x7f0a00dd, float:1.8343795E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362529(0x7f0a02e1, float:1.8344841E38)
            r2 = 4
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 190(0xbe, float:2.66E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.setImageUrl(r4)
            return r1
        Lb:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f70213b0     // Catch: java.lang.Throwable -> L53
            r2 = 0
            r15.f70213b0 = r2     // Catch: java.lang.Throwable -> L53
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = r15.f70139a0
            java.lang.String r4 = r15.f70138Z
            r7 = 5
            long r9 = r0 & r7
            int r5 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r9 = 0
            if (r5 == 0) goto L2a
            if (r6 == 0) goto L19
            r10 = 1
            goto L1a
        L19:
            r10 = r9
        L1a:
            if (r5 == 0) goto L25
            if (r10 == 0) goto L22
            r11 = 16
        L20:
            long r0 = r0 | r11
            goto L25
        L22:
            r11 = 8
            goto L20
        L25:
            if (r10 == 0) goto L28
            goto L2a
        L28:
            r9 = 8
        L2a:
            r10 = 6
            long r10 = r10 & r0
            int r5 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r5 == 0) goto L36
            com.apple.android.music.common.views.Monogram r5 = r15.f70136X
            r5.setUserName(r4)
        L36:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L52
            com.apple.android.music.common.CustomImageView r0 = r15.f70137Y
            r0.setVisibility(r9)
            androidx.databinding.f r0 = r15.f30570k
            r4 = r0
            q8.w0 r4 = (p338q8.InterfaceC6171w0) r4
            com.apple.android.music.common.CustomImageView r5 = r15.f70137Y
            r13 = 0
            r14 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            p338q8.G0.m(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L52:
            return
        L53:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L53
            throw r0
    }

    @Override // p338q8.I1
    public final void setImageUrl(java.lang.String r5) {
            r4 = this;
            r4.f70139a0 = r5
            monitor-enter(r4)
            long r0 = r4.f70213b0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70213b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 190(0xbe, float:2.66E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.I1
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f70138Z = r5
            monitor-enter(r4)
            long r0 = r4.f70213b0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70213b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f70213b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70213b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
