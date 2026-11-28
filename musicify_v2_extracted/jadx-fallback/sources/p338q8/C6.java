package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6 extends p338q8.B6 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69706a0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69707Z;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6.f69706a0 = r0
            r1 = 2131362096(0x7f0a0130, float:1.8343963E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362094(0x7f0a012e, float:1.8343959E38)
            r2 = 3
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f69707Z     // Catch: java.lang.Throwable -> L36
            r2 = 0
            r6.f69707Z = r2     // Catch: java.lang.Throwable -> L36
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L36
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L35
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r1 = 4
            if (r0 < r1) goto L35
            com.apple.android.music.common.views.CustomTextView r0 = r6.f69611X
            android.content.res.Resources r1 = r0.getResources()
            com.apple.android.music.common.views.CustomTextView r6 = r6.f69611X
            android.content.res.Resources r6 = r6.getResources()
            r2 = 2132017696(0x7f140220, float:1.9673678E38)
            java.lang.String r6 = r6.getString(r2)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r2 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.String r6 = r1.getString(r2, r6)
            r0.setContentDescription(r6)
        L35:
            return
        L36:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L36
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69707Z     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1
            r2.f69707Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
