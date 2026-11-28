package p147gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends androidx.recyclerview.widget.t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.carousel.CarouselLayoutManager f58839p;

    public c(com.google.android.material.carousel.CarouselLayoutManager r1, android.content.Context r2) {
            r0 = this;
            r0.f58839p = r1
            r0.<init>(r2)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    public final android.graphics.PointF a(int r1) {
            r0 = this;
            com.google.android.material.carousel.CarouselLayoutManager r0 = r0.f58839p
            android.graphics.PointF r0 = r0.a(r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.t
    public final int h(android.view.View r1, int r2) {
            r0 = this;
            com.google.android.material.carousel.CarouselLayoutManager r0 = r0.f58839p
            com.google.android.material.carousel.c r2 = r0.f54498W
            if (r2 == 0) goto L20
            boolean r2 = r0.h1()
            if (r2 != 0) goto Ld
            goto L20
        Ld:
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            com.google.android.material.carousel.b r2 = r0.d1(r1)
            int r1 = r0.e1(r1, r2)
            float r1 = (float) r1
            int r0 = r0.f54493M
            float r0 = (float) r0
            float r0 = r0 - r1
            int r0 = (int) r0
            return r0
        L20:
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.t
    public final int i(android.view.View r1, int r2) {
            r0 = this;
            com.google.android.material.carousel.CarouselLayoutManager r0 = r0.f58839p
            com.google.android.material.carousel.c r2 = r0.f54498W
            if (r2 == 0) goto L20
            boolean r2 = r0.h1()
            if (r2 == 0) goto Ld
            goto L20
        Ld:
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            com.google.android.material.carousel.b r2 = r0.d1(r1)
            int r1 = r0.e1(r1, r2)
            float r1 = (float) r1
            int r0 = r0.f54493M
            float r0 = (float) r0
            float r0 = r0 - r1
            int r0 = (int) r0
            return r0
        L20:
            r0 = 0
            return r0
    }
}
