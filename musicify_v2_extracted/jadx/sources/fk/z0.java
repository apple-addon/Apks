package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends f0<p020ai.C, p020ai.D, y0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f58382c = new z0(A0.f58258a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        short[] collectionSize = ((p020ai.D) obj).f29094a;
        kotlin.jvm.internal.l.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        y0 builder = (y0) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        short sU = aVar.R(this.f58313b, i10).U();
        builder.b(builder.d() + 1);
        short[] sArr = builder.f58378a;
        int i11 = builder.f58379b;
        builder.f58379b = i11 + 1;
        sArr[i11] = sU;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        short[] toBuilder = ((p020ai.D) obj).f29094a;
        kotlin.jvm.internal.l.g(toBuilder, "$this$toBuilder");
        y0 y0Var = new y0();
        y0Var.f58378a = toBuilder;
        y0Var.f58379b = toBuilder.length;
        y0Var.b(10);
        return y0Var;
    }

    @Override // fk.f0
    public final p020ai.D j() {
        return new p020ai.D(new short[0]);
    }

    @Override // fk.f0
    public final void k(ek.b encoder, p020ai.D d10, int i10) {
        short[] sArr = d10.f29094a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.o0(this.f58313b, i11).f0(sArr[i11]);
        }
    }
}
