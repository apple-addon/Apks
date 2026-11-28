package p119f8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends p119f8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p120f9.g f58008e;

    public e(Z6.d r1, com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r2, com.apple.android.music.common.R0 r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f58008e = r1
            return
    }

    @Override // p119f8.a, p073d5.b
    public final void a(int r1, int r2) {
            r0 = this;
            Z6.d r0 = r0.f57999c
            androidx.recyclerview.widget.RecyclerView$g r0 = r0.f33237a
            r0.e(r1, r2)
            return
    }

    @Override // p119f8.a, p073d5.b
    public final void b(int r1, int r2) {
            r0 = this;
            Z6.d r0 = r0.f57999c
            r0.i(r1, r2)
            return
    }

    @Override // p119f8.a, p119f8.g
    public final void g(Z6.f r1, boolean r2) {
            r0 = this;
            super.g(r1, r2)
            f9.g r1 = (p120f9.g) r1
            r0.f58008e = r1
            return
    }

    @Override // p119f8.a, com.apple.android.music.common.R0.a
    public final void k(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r2 = -1
            if (r1 == r2) goto Le
            f9.g r2 = r0.f58008e
            r2.removeItemAt(r1)
            f9.g r1 = r0.f58008e
            r2 = 1
            r0.g(r1, r2)
        Le:
            return
    }

    @Override // p119f8.a, com.apple.android.music.common.R0.a
    public final void o(int r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            f9.g r0 = r1.f58008e
            r0.k(r2, r3)
            Z6.d r1 = r1.f57999c
            r1.h(r2)
            return
    }
}
