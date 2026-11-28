package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends f0<Short, short[], l0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m0 f58334c = new m0(n0.f58336a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        kotlin.jvm.internal.l.g(sArr, "<this>");
        return sArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        l0 builder = (l0) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        short sG0 = aVar.g0(this.f58313b, i10);
        builder.b(builder.d() + 1);
        short[] sArr = builder.f58330a;
        int i11 = builder.f58331b;
        builder.f58331b = i11 + 1;
        sArr[i11] = sG0;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        kotlin.jvm.internal.l.g(sArr, "<this>");
        l0 l0Var = new l0();
        l0Var.f58330a = sArr;
        l0Var.f58331b = sArr.length;
        l0Var.b(10);
        return l0Var;
    }

    @Override // fk.f0
    public final short[] j() {
        return new short[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, short[] sArr, int i10) {
        short[] content = sArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.L(this.f58313b, i11, content[i11]);
        }
    }
}
