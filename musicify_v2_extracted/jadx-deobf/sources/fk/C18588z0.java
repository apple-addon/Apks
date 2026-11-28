package fk;

import ai.C8520C;
import ai.C8521D;
import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18588z0 extends AbstractC18548f0<C8520C, C8521D, C18586y0> {

    /* JADX INFO: renamed from: c */
    public static final C18588z0 f59933c = new C18588z0(C18510A0.f59808a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        short[] collectionSize = ((C8521D) obj).f29508a;
        C19981l.m26525g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18586y0 builder = (C18586y0) obj;
        C19981l.m26525g(builder, "builder");
        short sMo1935U = interfaceC18338a.mo1934R(this.f59864b, i10).mo1935U();
        builder.mo24714b(builder.mo24715d() + 1);
        short[] sArr = builder.f59929a;
        int i11 = builder.f59930b;
        builder.f59930b = i11 + 1;
        sArr[i11] = sMo1935U;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        short[] toBuilder = ((C8521D) obj).f29508a;
        C19981l.m26525g(toBuilder, "$this$toBuilder");
        C18586y0 c18586y0 = new C18586y0();
        c18586y0.f59929a = toBuilder;
        c18586y0.f59930b = toBuilder.length;
        c18586y0.mo24714b(10);
        return c18586y0;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final C8521D mo24707j() {
        return new C8521D(new short[0]);
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, C8521D c8521d, int i10) {
        short[] sArr = c8521d.f29508a;
        C19981l.m26525g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3452o0(this.f59864b, i11).mo3439f0(sArr[i11]);
        }
    }
}
