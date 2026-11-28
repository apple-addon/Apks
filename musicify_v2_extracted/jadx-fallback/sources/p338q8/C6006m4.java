package p338q8;

/* JADX INFO: renamed from: q8.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6006m4 extends p338q8.AbstractC5989l4 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72941e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72942f0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72943d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6006m4.f72941e0 = r0
            java.lang.String r1 = "fragment_amplify_code_loading_with_code_input"
            java.lang.String r2 = "fragment_amplify_dialog_error"
            java.lang.String r3 = "fragment_amplify_code_loading"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            r2 = 2
            r3 = 3
            r4 = 1
            int[] r2 = new int[]{r4, r2, r3}
            r3 = 2131558966(0x7f0d0236, float:1.8743263E38)
            r4 = 2131558967(0x7f0d0237, float:1.8743265E38)
            r5 = 2131558965(0x7f0d0235, float:1.874326E38)
            int[] r3 = new int[]{r5, r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6006m4.f72942f0 = r0
            r1 = 2131361992(0x7f0a00c8, float:1.8343752E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L9
            goto L3c
        L9:
            q8.f4 r6 = (p338q8.AbstractC5888f4) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f72943d0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f72943d0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            q8.j4 r6 = (p338q8.AbstractC5955j4) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f72943d0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f72943d0 = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        L2b:
            q8.h4 r6 = (p338q8.AbstractC5922h4) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f72943d0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f72943d0 = r4     // Catch: java.lang.Throwable -> L39
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            return r0
        L39:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4
        L3c:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 299(0x12b, float:4.19E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        Lf:
            r0 = 133(0x85, float:1.86E-43)
            if (r0 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L1d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f72943d0     // Catch: java.lang.Throwable -> L43
            r2 = 0
            r9.f72943d0 = r2     // Catch: java.lang.Throwable -> L43
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L43
            boolean r4 = r9.f72853b0
            boolean r5 = r9.f72854c0
            r6 = 40
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 48
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L22
            q8.h4 r1 = r9.f72850Y
            r1.p0(r4)
            q8.f4 r1 = r9.f72852a0
            r1.p0(r4)
        L22:
            if (r0 == 0) goto L33
            q8.h4 r0 = r9.f72850Y
            r0.o0(r5)
            q8.j4 r0 = r9.f72851Z
            r0.o0(r5)
            q8.f4 r0 = r9.f72852a0
            r0.o0(r5)
        L33:
            q8.f4 r0 = r9.f72852a0
            r0.m()
            q8.h4 r0 = r9.f72850Y
            r0.m()
            q8.j4 r9 = r9.f72851Z
            r9.m()
            return
        L43:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L43
            throw r0
    }

    @Override // p338q8.AbstractC5989l4
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72854c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72943d0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72943d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 133(0x85, float:1.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5989l4
    public final void p0(boolean r5) {
            r4 = this;
            r4.f72853b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72943d0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72943d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 299(0x12b, float:4.19E-43)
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
            long r0 = r4.f72943d0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.f4 r0 = r4.f72852a0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.h4 r0 = r4.f72850Y
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.j4 r4 = r4.f72851Z
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f72943d0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.f4 r0 = r2.f72852a0
            r0.x()
            q8.h4 r0 = r2.f72850Y
            r0.x()
            q8.j4 r0 = r2.f72851Z
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
