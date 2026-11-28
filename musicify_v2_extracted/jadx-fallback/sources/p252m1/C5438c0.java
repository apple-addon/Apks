package p252m1;

/* JADX INFO: renamed from: m1.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5438c0 implements p252m1.InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> f64957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.platform.a.C0347a.c f64958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f64959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p252m1.InterfaceC5440d0 f64960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<m1.y0.a, kotlin.Unit> f64961g;

    public C5438c0(int r1, int r2, java.util.Map r3, androidx.compose.ui.platform.a.C0347a.c r4, p252m1.InterfaceC5440d0 r5, p308oi.l r6) {
            r0 = this;
            r0.<init>()
            r0.f64959e = r1
            r0.f64960f = r5
            r0.f64961g = r6
            r0.f64955a = r1
            r0.f64956b = r2
            r0.f64957c = r3
            r0.f64958d = r4
            return
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
            r0 = this;
            int r0 = r0.f64956b
            return r0
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
            r0 = this;
            int r0 = r0.f64955a
            return r0
    }

    @Override // p252m1.InterfaceC5436b0
    public final java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> j() {
            r0 = this;
            java.util.Map<m1.a, java.lang.Integer> r0 = r0.f64957c
            return r0
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
            r5 = this;
            m1.d0 r0 = r5.f64960f
            boolean r1 = r0 instanceof p291o1.L
            oi.l<m1.y0$a, kotlin.Unit> r2 = r5.f64961g
            if (r1 == 0) goto L10
            o1.L r0 = (p291o1.L) r0
            m1.X r5 = r0.f66554x
            r2.invoke(r5)
            return
        L10:
            m1.J0 r1 = new m1.J0
            O1.n r3 = r0.getLayoutDirection()
            float r4 = r0.getDensity()
            float r0 = r0.y1()
            int r5 = r5.f64959e
            r1.<init>(r5, r3, r4, r0)
            r2.invoke(r1)
            return
    }

    @Override // p252m1.InterfaceC5436b0
    public final p308oi.l<p252m1.H0, kotlin.Unit> o() {
            r0 = this;
            androidx.compose.ui.platform.a$a$c r0 = r0.f64958d
            return r0
    }
}
