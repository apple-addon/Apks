package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public final class g extends androidx.recyclerview.widget.D {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView f24770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.recyclerview.widget.D.a f24771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final W4.g.a f24772h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ W4.g f24773d;

        public a(W4.g r1) {
                r0 = this;
                r0.f24773d = r1
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r2, p488y2.j r3) {
                r1 = this;
                W4.g r1 = r1.f24773d
                androidx.recyclerview.widget.D$a r0 = r1.f24771g
                r0.d(r2, r3)
                androidx.recyclerview.widget.RecyclerView r1 = r1.f24770f
                r1.getClass()
                int r2 = androidx.recyclerview.widget.RecyclerView.M(r2)
                androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
                boolean r3 = r1 instanceof androidx.preference.c
                if (r3 != 0) goto L19
                return
            L19:
                androidx.preference.c r1 = (androidx.preference.c) r1
                r1.y(r2)
                return
        }

        @Override // p468x2.C6757a
        public final boolean g(android.view.View r1, int r2, android.os.Bundle r3) {
                r0 = this;
                W4.g r0 = r0.f24773d
                androidx.recyclerview.widget.D$a r0 = r0.f24771g
                boolean r0 = r0.g(r1, r2, r3)
                return r0
        }
    }

    public g(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            r1.<init>(r2)
            androidx.recyclerview.widget.D$a r0 = r1.f33048e
            r1.f24771g = r0
            W4.g$a r0 = new W4.g$a
            r0.<init>(r1)
            r1.f24772h = r0
            r1.f24770f = r2
            return
    }

    @Override // androidx.recyclerview.widget.D
    public final p468x2.C6757a j() {
            r0 = this;
            W4.g$a r0 = r0.f24772h
            return r0
    }
}
