package p338q8;

/* JADX INFO: renamed from: q8.m8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6010m8 extends p338q8.AbstractC5993l8 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72957d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72958c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6010m8.f72957d0 = r0
            java.lang.String r1 = "library_button_b"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131559410(0x7f0d03f2, float:1.8744163E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.n8 r5 = (p338q8.AbstractC6027n8) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72958c0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72958c0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 212(0xd4, float:2.97E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72875b0 = r5
            monitor-enter(r4)
            long r5 = r4.f72958c0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f72958c0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 310(0x136, float:4.34E-43)
            if (r1 != r5) goto L2e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.o0(r5)
            return r0
        L2e:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f72958c0     // Catch: java.lang.Throwable -> L7c
            r2 = 0
            r12.f72958c0 = r2     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L7c
            boolean r4 = r12.f72875b0
            boolean r5 = r12.f72874a0
            r6 = 12
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L24
            if (r8 == 0) goto L20
            if (r5 == 0) goto L1d
            r10 = 32
        L1b:
            long r0 = r0 | r10
            goto L20
        L1d:
            r10 = 16
            goto L1b
        L20:
            if (r5 == 0) goto L24
            r5 = 4
            goto L25
        L24:
            r5 = r9
        L25:
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L2f
            com.apple.android.music.common.views.CustomTextView r6 = r12.f72871X
            r6.setVisibility(r5)
        L2f:
            r5 = 8
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L6a
            q8.n8 r5 = r12.f72873Z
            android.view.View r6 = r12.f30564d
            android.content.Context r6 = r6.getContext()
            r7 = 2131231949(0x7f0804cd, float:1.8079993E38)
            android.graphics.drawable.Drawable r6 = Bj.a.f(r6, r7)
            r5.o0(r6)
            q8.n8 r5 = r12.f72873Z
            android.view.View r6 = r12.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2132019915(0x7f140acb, float:1.9678178E38)
            java.lang.String r6 = r6.getString(r7)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.p0(r6)
            q8.n8 r5 = r12.f72873Z
            r5.r0(r9)
            q8.n8 r5 = r12.f72873Z
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.s0(r6)
        L6a:
            r5 = 10
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L76
            q8.n8 r0 = r12.f72873Z
            r0.q0(r4)
        L76:
            q8.n8 r12 = r12.f72873Z
            r12.m()
            return
        L7c:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L7c
            throw r0
    }

    @Override // p338q8.AbstractC5993l8
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72874a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72958c0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72958c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 310(0x136, float:4.34E-43)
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
            long r0 = r4.f72958c0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.n8 r4 = r4.f72873Z
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 8
            r2.f72958c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.n8 r0 = r2.f72873Z
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
