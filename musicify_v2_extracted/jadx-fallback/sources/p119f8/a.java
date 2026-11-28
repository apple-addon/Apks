package p119f8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a implements p119f8.g, p073d5.b, com.apple.android.music.common.R0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView.n f57997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z6.f f57998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z6.d f57999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<p119f8.g> f58000d;

    public a(Z6.d r1, androidx.recyclerview.widget.RecyclerView.n r2, com.apple.android.music.common.R0 r3) {
            r0 = this;
            r0.<init>()
            r0.f57999c = r1
            r0.f57997a = r2
            r2 = 0
            r0.f57998b = r2
            if (r3 == 0) goto Lf
            r3.l(r0)
        Lf:
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 0
            r2.<init>(r3)
            r0.f58000d = r2
            r1.f28205f = r0
        L19:
            if (r3 >= 0) goto L25
            java.util.ArrayList<f8.g> r1 = r0.f58000d
            f8.f r2 = p119f8.f.DUMMY
            r1.add(r2)
            int r3 = r3 + 1
            goto L19
        L25:
            return
    }

    @Override // p073d5.b
    public void a(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // p073d5.b
    public void b(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public final com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p073d5.b
    public final void d(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            return
    }

    @Override // p073d5.b
    public final void e(int r1, int r2) {
            r0 = this;
            return
    }

    public final void f(p119f8.a r1) {
            r0 = this;
            return
    }

    @Override // p119f8.g
    public void g(Z6.f r10, boolean r11) {
            r9 = this;
            Z6.f r0 = r9.f57998b
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            f8.b r4 = new f8.b
            r4.<init>(r0, r10)
            Z6.f r0 = r9.f57998b
            if (r0 != 0) goto L14
            r0 = r1
            goto L18
        L14:
            int r0 = r0.getItemCount()
        L18:
            androidx.recyclerview.widget.RecyclerView$n r5 = r9.f57997a
            boolean r6 = r5 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r6 == 0) goto L39
            androidx.recyclerview.widget.GridLayoutManager r5 = (androidx.recyclerview.widget.GridLayoutManager) r5
            int r5 = r5.e1()
            int r5 = r5 + (-2)
            int r5 = java.lang.Math.max(r1, r5)
            androidx.recyclerview.widget.RecyclerView$n r6 = r9.f57997a
            androidx.recyclerview.widget.GridLayoutManager r6 = (androidx.recyclerview.widget.GridLayoutManager) r6
            int r6 = r6.f1()
            int r6 = r6 + 2
            int r0 = java.lang.Math.min(r0, r6)
            goto L82
        L39:
            boolean r6 = r5 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r6 == 0) goto L58
            androidx.recyclerview.widget.LinearLayoutManager r5 = (androidx.recyclerview.widget.LinearLayoutManager) r5
            int r5 = r5.e1()
            int r5 = r5 + (-2)
            int r5 = java.lang.Math.max(r1, r5)
            androidx.recyclerview.widget.RecyclerView$n r6 = r9.f57997a
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            int r6 = r6.f1()
            int r6 = r6 + 2
            int r0 = java.lang.Math.min(r0, r6)
            goto L82
        L58:
            boolean r6 = r5 instanceof com.apple.android.music.common.SnappyGridLayoutManager
            if (r6 == 0) goto L81
            com.apple.android.music.common.SnappyGridLayoutManager r5 = (com.apple.android.music.common.SnappyGridLayoutManager) r5
            int r5 = r5.f40655Q
            int r5 = r5 + (-2)
            int r5 = java.lang.Math.max(r1, r5)
            androidx.recyclerview.widget.RecyclerView$n r6 = r9.f57997a
            com.apple.android.music.common.SnappyGridLayoutManager r6 = (com.apple.android.music.common.SnappyGridLayoutManager) r6
            int r7 = r6.f40655Q
            if (r7 != 0) goto L70
            r6 = r1
            goto L7a
        L70:
            int r7 = r7 + r2
            int r6 = r6.T()
            int r6 = r6 - r2
            int r6 = java.lang.Math.min(r7, r6)
        L7a:
            int r6 = r6 + 2
            int r0 = java.lang.Math.min(r0, r6)
            goto L82
        L81:
            r5 = r1
        L82:
            r6 = 0
            if (r11 == 0) goto L8e
            r4.f58003c = r5
            r4.f58004d = r0
            androidx.recyclerview.widget.m$d r0 = androidx.recyclerview.widget.m.a(r4)
            goto L8f
        L8e:
            r0 = r6
        L8f:
            java.util.ArrayList<f8.g> r5 = r9.f58000d
            int r7 = r5.size()
            if (r1 >= r7) goto Lb5
            java.lang.Object r5 = r5.get(r1)
            f8.g r5 = (p119f8.g) r5
            f8.f r7 = p119f8.f.DUMMY
            if (r5 == r7) goto Lb2
            if (r10 != 0) goto La5
            r7 = r6
            goto La9
        La5:
            com.apple.android.music.model.CollectionItemView r7 = r10.getItemAtIndex(r1)
        La9:
            boolean r8 = r7 instanceof Z6.f
            if (r8 == 0) goto Lb2
            Z6.f r7 = (Z6.f) r7
            r5.g(r7, r11)
        Lb2:
            int r1 = r1 + 1
            goto L8f
        Lb5:
            boolean r1 = r10 instanceof com.apple.android.music.model.BaseCollectionItemView
            if (r1 == 0) goto Lc7
            com.apple.android.music.model.CollectionItemView r1 = r10.clone()
            com.apple.android.music.model.BaseCollectionItemView r1 = (com.apple.android.music.model.BaseCollectionItemView) r1
            boolean r5 = r1 instanceof Z6.f
            if (r5 == 0) goto Lc7
            Z6.f r1 = (Z6.f) r1
            r9.f57998b = r1
        Lc7:
            Z6.f r1 = r9.f57998b
            if (r1 != 0) goto Lcd
            r9.f57998b = r10
        Lcd:
            Z6.d r1 = r9.f57999c
            r1.A(r10)
            java.lang.String r10 = "UpdateData"
            if (r11 == 0) goto L118
            if (r3 == 0) goto Le3
            java.lang.String r11 = "notifyDatasetChanged PriorDSNull Animated"
            p080dc.c.d(r10, r11, r2)
            Z6.d r9 = r9.f57999c
            r9.g()
            return
        Le3:
            boolean r11 = r4.f58005e
            if (r11 == 0) goto L117
            androidx.recyclerview.widget.RecyclerView$n r11 = r9.f57997a
            boolean r1 = r11 instanceof com.apple.android.music.common.SnappyGridLayoutManager
            if (r1 == 0) goto L105
            com.apple.android.music.common.SnappyGridLayoutManager r11 = (com.apple.android.music.common.SnappyGridLayoutManager) r11
            r11.getClass()
            java.lang.String r11 = "hasDiff, dispatchUpdates for Snappy"
            p080dc.c.d(r10, r11, r2)
            Z6.d r9 = r9.f57999c
            r0.getClass()
            androidx.recyclerview.widget.b r10 = new androidx.recyclerview.widget.b
            r10.<init>(r9)
            r0.b(r10)
            return
        L105:
            java.lang.String r11 = "hasDiff, dispatchUpdates"
            p080dc.c.d(r10, r11, r2)
            Z6.d r9 = r9.f57999c
            r0.getClass()
            androidx.recyclerview.widget.b r10 = new androidx.recyclerview.widget.b
            r10.<init>(r9)
            r0.b(r10)
        L117:
            return
        L118:
            java.lang.String r11 = "notifyDatasetChanged, Not Animated"
            p080dc.c.d(r10, r11, r2)
            Z6.d r9 = r9.f57999c
            r9.g()
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public void k(int r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            Z6.f r3 = r2.f57998b
            if (r3 != 0) goto L5
            goto L2a
        L5:
            int r3 = r3.getItemPosition(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "removeItemAt : "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r0 = 1
            java.lang.String r1 = "BaseSC"
            p080dc.c.d(r1, r4, r0)
            r4 = -1
            if (r3 == r4) goto L2a
            Z6.f r4 = r2.f57998b
            r4.removeItemAt(r3)
            Z6.d r2 = r2.f57999c
            r2.j(r3)
        L2a:
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public void o(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean r() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean v() {
            r0 = this;
            r0 = 0
            return r0
    }
}
