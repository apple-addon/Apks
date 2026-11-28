package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class bg extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71948a0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71949Z;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.bg.f71948a0 = r0
            r1 = 2131362176(0x7f0a0180, float:1.8344125E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364145(0x7f0a0931, float:1.8348119E38)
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f71949Z     // Catch: java.lang.Throwable -> L46
            r2 = 0
            r7.f71949Z = r2     // Catch: java.lang.Throwable -> L46
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L46
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L45
            java.lang.Object r0 = r7.f71882X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = androidx.databinding.ViewDataBinding.p(r0, r1)
            r0.setTextColor(r1)
            androidx.databinding.f r0 = r7.f30570k
            q8.W2 r1 = r0.p()
            java.lang.Object r0 = r7.f71883Y
            r2 = r0
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            android.content.res.Resources r0 = r2.getResources()
            r3 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = r0.getDimension(r3)
            java.lang.Object r7 = r7.f71883Y
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            android.content.res.Resources r7 = r7.getResources()
            float r4 = r7.getDimension(r3)
            r5 = 0
            r6 = 0
            r3 = r0
            r1.u(r2, r3, r4, r5, r6)
        L45:
            return
        L46:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L46
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71949Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f71949Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
