package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends f0<Float, float[], C4982z> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f58257c = new A(B.f58260a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        kotlin.jvm.internal.l.g(fArr, "<this>");
        return fArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        C4982z builder = (C4982z) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        float fR0 = aVar.r0(this.f58313b, i10);
        builder.b(builder.d() + 1);
        float[] fArr = builder.f58380a;
        int i11 = builder.f58381b;
        builder.f58381b = i11 + 1;
        fArr[i11] = fR0;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        kotlin.jvm.internal.l.g(fArr, "<this>");
        C4982z c4982z = new C4982z();
        c4982z.f58380a = fArr;
        c4982z.f58381b = fArr.length;
        c4982z.b(10);
        return c4982z;
    }

    @Override // fk.f0
    public final float[] j() {
        return new float[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, float[] fArr, int i10) {
        float[] content = fArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.D(this.f58313b, i11, content[i11]);
        }
    }
}
