package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18562m0 extends AbstractC18548f0<Short, short[], C18560l0> {

    /* JADX INFO: renamed from: c */
    public static final C18562m0 f59885c = new C18562m0(C18564n0.f59887a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        short[] sArr = (short[]) obj;
        C19981l.m26525g(sArr, "<this>");
        return sArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18560l0 builder = (C18560l0) obj;
        C19981l.m26525g(builder, "builder");
        short sMo1943g0 = interfaceC18338a.mo1943g0(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        short[] sArr = builder.f59881a;
        int i11 = builder.f59882b;
        builder.f59882b = i11 + 1;
        sArr[i11] = sMo1943g0;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        short[] sArr = (short[]) obj;
        C19981l.m26525g(sArr, "<this>");
        C18560l0 c18560l0 = new C18560l0();
        c18560l0.f59881a = sArr;
        c18560l0.f59882b = sArr.length;
        c18560l0.mo24714b(10);
        return c18560l0;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final short[] mo24707j() {
        return new short[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, short[] sArr, int i10) {
        short[] content = sArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3429L(this.f59864b, i11, content[i11]);
        }
    }
}
