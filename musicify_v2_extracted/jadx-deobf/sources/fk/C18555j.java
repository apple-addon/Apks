package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18555j extends AbstractC18548f0<Byte, byte[], C18553i> {

    /* JADX INFO: renamed from: c */
    public static final C18555j f59875c = new C18555j(C18557k.f59879a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        byte[] bArr = (byte[]) obj;
        C19981l.m26525g(bArr, "<this>");
        return bArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18553i builder = (C18553i) obj;
        C19981l.m26525g(builder, "builder");
        byte bMo1926B0 = interfaceC18338a.mo1926B0(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        byte[] bArr = builder.f59871a;
        int i11 = builder.f59872b;
        builder.f59872b = i11 + 1;
        bArr[i11] = bMo1926B0;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        byte[] bArr = (byte[]) obj;
        C19981l.m26525g(bArr, "<this>");
        C18553i c18553i = new C18553i();
        c18553i.f59871a = bArr;
        c18553i.f59872b = bArr.length;
        c18553i.mo24714b(10);
        return c18553i;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final byte[] mo24707j() {
        return new byte[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, byte[] bArr, int i10) {
        byte[] content = bArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3463y0(this.f59864b, i11, content[i11]);
        }
    }
}
