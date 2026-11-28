package p338q8;

/* JADX INFO: renamed from: q8.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6125t5 extends p338q8.AbstractC6108s5 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73541c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73542d0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p338q8.Vf f73543a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73544b0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6125t5.f73541c0 = r0
            java.lang.String r1 = "library_details_search_bar"
            java.lang.String r2 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 1
            r3 = 2
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559414(0x7f0d03f6, float:1.8744171E38)
            r4 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6125t5.f73542d0 = r0
            r1 = 2131363351(0x7f0a0617, float:1.8346508E38)
            r2 = 3
            r0.put(r1, r2)
            return
    }

    public C6125t5(androidx.databinding.f r9, android.view.View r10) {
            r8 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6125t5.f73541c0
            android.util.SparseIntArray r1 = p338q8.C6125t5.f73542d0
            r2 = 4
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r9, r10, r2, r0, r1)
            r1 = 3
            r1 = r0[r1]
            r5 = r1
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = (com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView) r5
            r1 = 1
            r1 = r0[r1]
            r6 = r1
            q8.u8 r6 = (p338q8.AbstractC6145u8) r6
            r1 = 0
            r1 = r0[r1]
            r7 = r1
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r2 = r8
            r3 = r9
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = -1
            r2.f73544b0 = r8
            q8.u8 r8 = r2.f73423Y
            if (r8 == 0) goto L2b
            r8.l = r2
        L2b:
            r8 = 2
            r8 = r0[r8]
            q8.Vf r8 = (p338q8.Vf) r8
            r2.f73543a0 = r8
            if (r8 == 0) goto L36
            r8.l = r2
        L36:
            androidx.constraintlayout.widget.ConstraintLayout r8 = r2.f73424Z
            r9 = 0
            r8.setTag(r9)
            r8 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r8, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.u8 r5 = (p338q8.AbstractC6145u8) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73544b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73544b0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f73544b0     // Catch: java.lang.Throwable -> L30
            r2 = 0
            r6.f73544b0 = r2     // Catch: java.lang.Throwable -> L30
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L30
            r4 = 2
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L25
            q8.u8 r0 = r6.f73423Y
            android.view.View r1 = r6.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166503(0x7f070527, float:1.7947253E38)
            float r1 = r1.getDimension(r2)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.o0(r1)
        L25:
            q8.u8 r0 = r6.f73423Y
            r0.m()
            q8.Vf r6 = r6.f73543a0
            r6.m()
            return
        L30:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L30
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73544b0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.u8 r0 = r4.f73423Y
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Vf r4 = r4.f73543a0
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2
            r2.f73544b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.u8 r0 = r2.f73423Y
            r0.x()
            q8.Vf r0 = r2.f73543a0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
