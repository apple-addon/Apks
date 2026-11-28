package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends f0<Integer, int[], H> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I f58271c = new I(J.f58272a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        kotlin.jvm.internal.l.g(iArr, "<this>");
        return iArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        H builder = (H) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        int iC = aVar.C(this.f58313b, i10);
        builder.b(builder.d() + 1);
        int[] iArr = builder.f58269a;
        int i11 = builder.f58270b;
        builder.f58270b = i11 + 1;
        iArr[i11] = iC;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        kotlin.jvm.internal.l.g(iArr, "<this>");
        H h3 = new H();
        h3.f58269a = iArr;
        h3.f58270b = iArr.length;
        h3.b(10);
        return h3;
    }

    @Override // fk.f0
    public final int[] j() {
        return new int[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, int[] iArr, int i10) {
        int[] content = iArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.Y(i11, content[i11], this.f58313b);
        }
    }
}
