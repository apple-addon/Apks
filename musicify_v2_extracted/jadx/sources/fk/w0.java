package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends f0<p020ai.z, p020ai.A, v0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w0 f58370c = new w0(x0.f58373a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        long[] collectionSize = ((p020ai.A) obj).f29089a;
        kotlin.jvm.internal.l.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        v0 builder = (v0) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        long jI = aVar.R(this.f58313b, i10).I();
        builder.b(builder.d() + 1);
        long[] jArr = builder.f58365a;
        int i11 = builder.f58366b;
        builder.f58366b = i11 + 1;
        jArr[i11] = jI;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        long[] toBuilder = ((p020ai.A) obj).f29089a;
        kotlin.jvm.internal.l.g(toBuilder, "$this$toBuilder");
        v0 v0Var = new v0();
        v0Var.f58365a = toBuilder;
        v0Var.f58366b = toBuilder.length;
        v0Var.b(10);
        return v0Var;
    }

    @Override // fk.f0
    public final p020ai.A j() {
        return new p020ai.A(new long[0]);
    }

    @Override // fk.f0
    public final void k(ek.b encoder, p020ai.A a10, int i10) {
        long[] jArr = a10.f29089a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.o0(this.f58313b, i11).T(jArr[i11]);
        }
    }
}
