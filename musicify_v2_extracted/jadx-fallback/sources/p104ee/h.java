package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements p104ee.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f57256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f57257b;

    public h() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f57256a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f57257b = r0
            return
    }

    public h(p104ee.k r1, p104ee.j r2) {
            r0 = this;
            r0.<init>()
            r0.f57256a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f57257b = r1
            return
    }

    @Override // p104ee.a
    public void b(android.graphics.Bitmap r2) {
            r1 = this;
            java.lang.Object r0 = r1.f57256a
            ee.j r0 = (p104ee.j) r0
            r0.f57266b = r2
            java.lang.Object r1 = r1.f57257b
            ee.k r1 = (p104ee.k) r1
            r1.f57279n = r0
            r1.a()
            return
    }
}
