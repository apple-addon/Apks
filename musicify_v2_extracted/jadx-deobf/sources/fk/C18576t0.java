package fk;

import ai.C8547x;
import ai.C8548y;
import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18576t0 extends AbstractC18548f0<C8547x, C8548y, C18574s0> {

    /* JADX INFO: renamed from: c */
    public static final C18576t0 f59906c = new C18576t0(C18578u0.f59909a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        int[] collectionSize = ((C8548y) obj).f29541a;
        C19981l.m26525g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18574s0 builder = (C18574s0) obj;
        C19981l.m26525g(builder, "builder");
        int iMo1925B = interfaceC18338a.mo1934R(this.f59864b, i10).mo1925B();
        builder.mo24714b(builder.mo24715d() + 1);
        int[] iArr = builder.f59902a;
        int i11 = builder.f59903b;
        builder.f59903b = i11 + 1;
        iArr[i11] = iMo1925B;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        int[] toBuilder = ((C8548y) obj).f29541a;
        C19981l.m26525g(toBuilder, "$this$toBuilder");
        C18574s0 c18574s0 = new C18574s0();
        c18574s0.f59902a = toBuilder;
        c18574s0.f59903b = toBuilder.length;
        c18574s0.mo24714b(10);
        return c18574s0;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final C8548y mo24707j() {
        return new C8548y(new int[0]);
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, C8548y c8548y, int i10) {
        int[] iArr = c8548y.f29541a;
        C19981l.m26525g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3452o0(this.f59864b, i11).mo3461x0(iArr[i11]);
        }
    }
}
