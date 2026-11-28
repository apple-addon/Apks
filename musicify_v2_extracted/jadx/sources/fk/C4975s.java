package fk;

/* JADX INFO: renamed from: fk.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4975s extends f0<Double, double[], r> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4975s f58350c = new C4975s(C4976t.f58353a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        kotlin.jvm.internal.l.g(dArr, "<this>");
        return dArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        r builder = (r) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        double dQ = aVar.Q(this.f58313b, i10);
        builder.b(builder.d() + 1);
        double[] dArr = builder.f58346a;
        int i11 = builder.f58347b;
        builder.f58347b = i11 + 1;
        dArr[i11] = dQ;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        kotlin.jvm.internal.l.g(dArr, "<this>");
        r rVar = new r();
        rVar.f58346a = dArr;
        rVar.f58347b = dArr.length;
        rVar.b(10);
        return rVar;
    }

    @Override // fk.f0
    public final double[] j() {
        return new double[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, double[] dArr, int i10) {
        double[] content = dArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.N(this.f58313b, i11, content[i11]);
        }
    }
}
