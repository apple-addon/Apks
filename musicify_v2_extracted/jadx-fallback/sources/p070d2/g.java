package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class g extends p070d2.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f56545m;

    public g(p070d2.p r1) {
            r0 = this;
            r0.<init>(r1)
            boolean r1 = r1 instanceof p070d2.l
            if (r1 == 0) goto Lc
            d2.f$a r1 = d2.f.a.HORIZONTAL_DIMENSION
            r0.f56538e = r1
            return
        Lc:
            d2.f$a r1 = d2.f.a.VERTICAL_DIMENSION
            r0.f56538e = r1
            return
    }

    @Override // p070d2.f
    public final void d(int r2) {
            r1 = this;
            boolean r0 = r1.f56543j
            if (r0 == 0) goto L5
            goto L20
        L5:
            r0 = 1
            r1.f56543j = r0
            r1.f56540g = r2
            java.util.ArrayList r1 = r1.f56544k
            java.util.Iterator r1 = r1.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            d2.d r2 = (p070d2.d) r2
            r2.a(r2)
            goto L10
        L20:
            return
    }
}
