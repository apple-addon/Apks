package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements p252m1.InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f64896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> f64897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a.C0347a.c f64898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1.P.c f64899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p252m1.P f64900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<m1.y0.a, kotlin.Unit> f64901g;

    public Q(int r1, int r2, java.util.Map r3, androidx.compose.ui.platform.a.C0347a.c r4, m1.P.c r5, p252m1.P r6, p308oi.l r7) {
            r0 = this;
            r0.<init>()
            r0.f64895a = r1
            r0.f64896b = r2
            r0.f64897c = r3
            r0.f64898d = r4
            r0.f64899e = r5
            r0.f64900f = r6
            r0.f64901g = r7
            return
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
            r0 = this;
            int r0 = r0.f64896b
            return r0
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
            r0 = this;
            int r0 = r0.f64895a
            return r0
    }

    @Override // p252m1.InterfaceC5436b0
    public final java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> j() {
            r0 = this;
            java.util.Map<m1.a, java.lang.Integer> r0 = r0.f64897c
            return r0
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
            r2 = this;
            m1.P$c r0 = r2.f64899e
            boolean r0 = r0.k0()
            oi.l<m1.y0$a, kotlin.Unit> r1 = r2.f64901g
            m1.P r2 = r2.f64900f
            if (r0 == 0) goto L1c
            o1.E r0 = r2.f64866a
            o1.b0 r0 = r0.f66494i0
            o1.v r0 = r0.f66677c
            o1.v$a r0 = r0.f66810A0
            if (r0 == 0) goto L1c
            m1.X r2 = r0.f66554x
            r1.invoke(r2)
            return
        L1c:
            o1.E r2 = r2.f64866a
            o1.b0 r2 = r2.f66494i0
            o1.v r2 = r2.f66677c
            m1.X r2 = r2.f66554x
            r1.invoke(r2)
            return
    }

    @Override // p252m1.InterfaceC5436b0
    public final p308oi.l<p252m1.H0, kotlin.Unit> o() {
            r0 = this;
            androidx.compose.ui.platform.a$a$c r0 = r0.f64898d
            return r0
    }
}
