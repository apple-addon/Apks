package fk;

/* JADX INFO: renamed from: fk.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4967j extends f0<Byte, byte[], C4966i> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4967j f58324c = new C4967j(C4968k.f58328a);

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        kotlin.jvm.internal.l.g(bArr, "<this>");
        return bArr.length;
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        C4966i builder = (C4966i) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        byte bB0 = aVar.B0(this.f58313b, i10);
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f58320a;
        int i11 = builder.f58321b;
        builder.f58321b = i11 + 1;
        bArr[i11] = bB0;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        kotlin.jvm.internal.l.g(bArr, "<this>");
        C4966i c4966i = new C4966i();
        c4966i.f58320a = bArr;
        c4966i.f58321b = bArr.length;
        c4966i.b(10);
        return c4966i;
    }

    @Override // fk.f0
    public final byte[] j() {
        return new byte[0];
    }

    @Override // fk.f0
    public final void k(ek.b encoder, byte[] bArr, int i10) {
        byte[] content = bArr;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.y0(this.f58313b, i11, content[i11]);
        }
    }
}
