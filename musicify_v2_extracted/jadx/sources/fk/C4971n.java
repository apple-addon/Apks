package fk;

/* JADX INFO: renamed from: fk.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4971n extends f0<Character, char[], C4970m> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4971n f58335c = new C4971n(C4972o.f58338a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        kotlin.jvm.internal.l.g(cArr, "<this>");
        return cArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        C4970m builder = (C4970m) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        char cP = aVar.p(this.f58313b, i10);
        builder.b(builder.d() + 1);
        char[] cArr = builder.f58332a;
        int i11 = builder.f58333b;
        builder.f58333b = i11 + 1;
        cArr[i11] = cP;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        kotlin.jvm.internal.l.g(cArr, "<this>");
        C4970m c4970m = new C4970m();
        c4970m.f58332a = cArr;
        c4970m.f58333b = cArr.length;
        c4970m.b(10);
        return c4970m;
    }

    @Override // fk.f0
    public final char[] j() {
        return new char[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, char[] cArr, int i10) {
        char[] content = cArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.j0(this.f58313b, i11, content[i11]);
        }
    }
}
