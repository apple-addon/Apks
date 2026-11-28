package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B2 extends p338q8.A2 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69592g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69593h0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f69594f0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 8
            r0.<init>(r1)
            p338q8.B2.f69592g0 = r0
            java.lang.String r1 = "library_artist_details_with_no_content"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131559409(0x7f0d03f1, float:1.8744161E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.B2.f69593h0 = r0
            r1 = 2131362670(0x7f0a036e, float:1.8345127E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131363546(0x7f0a06da, float:1.8346904E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363530(0x7f0a06ca, float:1.8346871E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362773(0x7f0a03d5, float:1.8345336E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364099(0x7f0a0903, float:1.8348025E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.l8 r5 = (p338q8.AbstractC5993l8) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69594f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69594f0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 310(0x136, float:4.34E-43)
            if (r0 != r2) goto Lf
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            r1.o0(r2)
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f69594f0     // Catch: java.lang.Throwable -> L1c
            r2 = 0
            r7.f69594f0 = r2     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L1c
            boolean r4 = r7.f69535e0
            r5 = 6
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            q8.l8 r0 = r7.f69528X
            r0.o0(r4)
        L16:
            q8.l8 r7 = r7.f69528X
            r7.m()
            return
        L1c:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L1c
            throw r0
    }

    @Override // p338q8.A2
    public final void o0(boolean r5) {
            r4 = this;
            r4.f69535e0 = r5
            monitor-enter(r4)
            long r0 = r4.f69594f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69594f0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f69594f0     // Catch: java.lang.Throwable -> Lc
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
            q8.l8 r4 = r4.f69528X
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
            r0 = 4
            r2.f69594f0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.l8 r0 = r2.f69528X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
