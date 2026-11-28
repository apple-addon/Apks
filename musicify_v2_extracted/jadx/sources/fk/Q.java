package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends f0<Long, long[], P> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Q f58279c = new Q(S.f58280a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        kotlin.jvm.internal.l.g(jArr, "<this>");
        return jArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        P builder = (P) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        long jC0 = aVar.C0(this.f58313b, i10);
        builder.b(builder.d() + 1);
        long[] jArr = builder.f58277a;
        int i11 = builder.f58278b;
        builder.f58278b = i11 + 1;
        jArr[i11] = jC0;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        kotlin.jvm.internal.l.g(jArr, "<this>");
        P p8 = new P();
        p8.f58277a = jArr;
        p8.f58278b = jArr.length;
        p8.b(10);
        return p8;
    }

    @Override // fk.f0
    public final long[] j() {
        return new long[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, long[] jArr, int i10) {
        long[] content = jArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.S(this.f58313b, i11, content[i11]);
        }
    }
}
