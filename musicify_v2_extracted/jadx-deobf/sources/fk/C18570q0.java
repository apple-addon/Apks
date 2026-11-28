package fk;

import ai.C8545v;
import ai.C8546w;
import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18570q0 extends AbstractC18548f0<C8545v, C8546w, C18568p0> {

    /* JADX INFO: renamed from: c */
    public static final C18570q0 f59896c = new C18570q0(C18572r0.f59899a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        byte[] collectionSize = ((C8546w) obj).f29537a;
        C19981l.m26525g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18568p0 builder = (C18568p0) obj;
        C19981l.m26525g(builder, "builder");
        byte bMo1924A0 = interfaceC18338a.mo1934R(this.f59864b, i10).mo1924A0();
        builder.mo24714b(builder.mo24715d() + 1);
        byte[] bArr = builder.f59894a;
        int i11 = builder.f59895b;
        builder.f59895b = i11 + 1;
        bArr[i11] = bMo1924A0;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        byte[] toBuilder = ((C8546w) obj).f29537a;
        C19981l.m26525g(toBuilder, "$this$toBuilder");
        C18568p0 c18568p0 = new C18568p0();
        c18568p0.f59894a = toBuilder;
        c18568p0.f59895b = toBuilder.length;
        c18568p0.mo24714b(10);
        return c18568p0;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final C8546w mo24707j() {
        return new C8546w(new byte[0]);
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, C8546w c8546w, int i10) {
        byte[] bArr = c8546w.f29537a;
        C19981l.m26525g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3452o0(this.f59864b, i11).mo3459w(bArr[i11]);
        }
    }
}
