package p119f8;

import Z6.d;
import Z6.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.model.CollectionItemView;
import p120f9.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f58008e;

    public e(d dVar, SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager, R0 r10) {
        super(dVar, spaceItemDecorationGridLayoutManager, r10);
        this.f58008e = null;
    }

    @Override // p119f8.a, p073d5.b
    public final void a(int i10, int i11) {
        this.f57999c.f33237a.e(i10, i11);
    }

    @Override // p119f8.a, p073d5.b
    public final void b(int i10, int i11) {
        this.f57999c.i(i10, i11);
    }

    @Override // p119f8.a, p119f8.g
    public final void g(f fVar, boolean z10) {
        super.g(fVar, z10);
        this.f58008e = (g) fVar;
    }

    @Override // p119f8.a, com.apple.android.music.common.R0.a
    public final void k(int i10, CollectionItemView collectionItemView) {
        if (i10 != -1) {
            this.f58008e.removeItemAt(i10);
            g(this.f58008e, true);
        }
    }

    @Override // p119f8.a, com.apple.android.music.common.R0.a
    public final void o(int i10, CollectionItemView collectionItemView) {
        this.f58008e.k(i10, collectionItemView);
        this.f57999c.h(i10);
    }
}
