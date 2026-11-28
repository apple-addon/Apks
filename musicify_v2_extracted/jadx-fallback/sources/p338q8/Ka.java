package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ka extends p338q8.AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final android.util.SparseIntArray f70347Z = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final android.widget.RelativeLayout f70348X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70349Y;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Ka.f70347Z = r0
            r1 = 2131362172(0x7f0a017c, float:1.8344117E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131362175(0x7f0a017f, float:1.8344123E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364248(0x7f0a0998, float:1.8348328E38)
            r2 = 3
            r0.put(r1, r2)
            return
    }

    public Ka(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.Ka.f70347Z
            r1 = 4
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 1
            r1 = r0[r1]
            android.widget.ImageButton r1 = (android.widget.ImageButton) r1
            r1 = 2
            r1 = r0[r1]
            android.widget.ImageButton r1 = (android.widget.ImageButton) r1
            r1 = 3
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomSearchView r1 = (com.apple.android.music.common.views.CustomSearchView) r1
            r1 = 0
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f70349Y = r3
            r6 = r0[r1]
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r5.f70348X = r6
            r6.setTag(r2)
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f70349Y     // Catch: java.lang.Throwable -> L20
            r2 = 0
            r6.f70349Y = r2     // Catch: java.lang.Throwable -> L20
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L20
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1f
            android.widget.RelativeLayout r6 = r6.f70348X
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = r0.getDimension(r1)
            p338q8.G0.r(r6, r0, r0)
        L1f:
            return
        L20:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L20
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70349Y     // Catch: java.lang.Throwable -> Lc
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
            r2.f70349Y = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
