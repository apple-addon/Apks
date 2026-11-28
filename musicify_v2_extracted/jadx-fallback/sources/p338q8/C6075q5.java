package p338q8;

/* JADX INFO: renamed from: q8.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6075q5 extends p338q8.AbstractC6058p5 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73258d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73259e0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p338q8.Vf f73260b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73261c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6075q5.f73258d0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6075q5.f73259e0 = r0
            r1 = 2131364232(0x7f0a0988, float:1.8348295E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362814(0x7f0a03fe, float:1.834542E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364099(0x7f0a0903, float:1.8348025E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public C6075q5(androidx.databinding.f r9, android.view.View r10) {
            r8 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6075q5.f73258d0
            android.util.SparseIntArray r1 = p338q8.C6075q5.f73259e0
            r2 = 5
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r9, r10, r2, r0, r1)
            r1 = 3
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r1 = 4
            r1 = r0[r1]
            com.apple.android.music.common.views.Loader r1 = (com.apple.android.music.common.views.Loader) r1
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            r5 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = -1
            r2.f73261c0 = r8
            android.widget.RelativeLayout r8 = r2.f73181Y
            r9 = 0
            r8.setTag(r9)
            r8 = 1
            r8 = r0[r8]
            q8.Vf r8 = (p338q8.Vf) r8
            r2.f73260b0 = r8
            if (r8 == 0) goto L3b
            r8.l = r2
        L3b:
            r8 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r8, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 181(0xb5, float:2.54E-43)
            if (r0 != r2) goto La
            java.lang.Float r3 = (java.lang.Float) r3
            r1.f73183a0 = r3
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f73261c0 = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            q8.Vf r2 = r2.f73260b0
            r2.m()
            return
        Lc:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // p338q8.AbstractC6058p5
    public final void o0(java.lang.Float r1) {
            r0 = this;
            r0.f73183a0 = r1
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73261c0     // Catch: java.lang.Throwable -> Lc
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
            q8.Vf r4 = r4.f73260b0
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
            r0 = 2
            r2.f73261c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f73260b0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
