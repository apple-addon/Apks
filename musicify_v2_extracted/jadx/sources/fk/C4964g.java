package fk;

/* JADX INFO: renamed from: fk.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4964g extends f0<Boolean, boolean[], C4963f> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4964g f58314c = new C4964g(C4965h.f58317a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.l.g(zArr, "<this>");
        return zArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        C4963f builder = (C4963f) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        boolean zK = aVar.K(this.f58313b, i10);
        builder.b(builder.d() + 1);
        boolean[] zArr = builder.f58311a;
        int i11 = builder.f58312b;
        builder.f58312b = i11 + 1;
        zArr[i11] = zK;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.l.g(zArr, "<this>");
        C4963f c4963f = new C4963f();
        c4963f.f58311a = zArr;
        c4963f.f58312b = zArr.length;
        c4963f.b(10);
        return c4963f;
    }

    @Override // fk.f0
    public final boolean[] j() {
        return new boolean[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, boolean[] zArr, int i10) {
        boolean[] content = zArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.y(this.f58313b, i11, content[i11]);
        }
    }
}
