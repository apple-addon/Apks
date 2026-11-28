package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends f0<p020ai.v, p020ai.w, p0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q0 f58345c = new q0(r0.f58348a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        byte[] collectionSize = ((p020ai.w) obj).f29123a;
        kotlin.jvm.internal.l.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        p0 builder = (p0) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        byte bA0 = aVar.R(this.f58313b, i10).A0();
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f58343a;
        int i11 = builder.f58344b;
        builder.f58344b = i11 + 1;
        bArr[i11] = bA0;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        byte[] toBuilder = ((p020ai.w) obj).f29123a;
        kotlin.jvm.internal.l.g(toBuilder, "$this$toBuilder");
        p0 p0Var = new p0();
        p0Var.f58343a = toBuilder;
        p0Var.f58344b = toBuilder.length;
        p0Var.b(10);
        return p0Var;
    }

    @Override // fk.f0
    public final p020ai.w j() {
        return new p020ai.w(new byte[0]);
    }

    @Override // fk.f0
    public final void k(ek.b encoder, p020ai.w wVar, int i10) {
        byte[] bArr = wVar.f29123a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.o0(this.f58313b, i11).w(bArr[i11]);
        }
    }
}
