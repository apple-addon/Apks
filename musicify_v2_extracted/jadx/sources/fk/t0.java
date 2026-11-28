package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends f0<p020ai.x, p020ai.y, s0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0 f58355c = new t0(u0.f58358a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        int[] collectionSize = ((p020ai.y) obj).f29127a;
        kotlin.jvm.internal.l.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        s0 builder = (s0) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        int iB = aVar.R(this.f58313b, i10).B();
        builder.b(builder.d() + 1);
        int[] iArr = builder.f58351a;
        int i11 = builder.f58352b;
        builder.f58352b = i11 + 1;
        iArr[i11] = iB;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        int[] toBuilder = ((p020ai.y) obj).f29127a;
        kotlin.jvm.internal.l.g(toBuilder, "$this$toBuilder");
        s0 s0Var = new s0();
        s0Var.f58351a = toBuilder;
        s0Var.f58352b = toBuilder.length;
        s0Var.b(10);
        return s0Var;
    }

    @Override // fk.f0
    public final p020ai.y j() {
        return new p020ai.y(new int[0]);
    }

    @Override // fk.f0
    public final void k(ek.b encoder, p020ai.y yVar, int i10) {
        int[] iArr = yVar.f29127a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.o0(this.f58313b, i11).x0(iArr[i11]);
        }
    }
}
