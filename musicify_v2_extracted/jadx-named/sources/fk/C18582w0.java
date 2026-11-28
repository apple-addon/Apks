package fk;

import ai.C8518A;
import ai.C8549z;
import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18582w0 extends AbstractC18548f0<C8549z, C8518A, C18580v0> {

    /* JADX INFO: renamed from: c */
    public static final C18582w0 f59921c = new C18582w0(C18584x0.f59924a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        long[] collectionSize = ((C8518A) obj).f29503a;
        C19981l.m26525g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18580v0 builder = (C18580v0) obj;
        C19981l.m26525g(builder, "builder");
        long jMo1929I = interfaceC18338a.mo1934R(this.f59864b, i10).mo1929I();
        builder.mo24714b(builder.mo24715d() + 1);
        long[] jArr = builder.f59916a;
        int i11 = builder.f59917b;
        builder.f59917b = i11 + 1;
        jArr[i11] = jMo1929I;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        long[] toBuilder = ((C8518A) obj).f29503a;
        C19981l.m26525g(toBuilder, "$this$toBuilder");
        C18580v0 c18580v0 = new C18580v0();
        c18580v0.f59916a = toBuilder;
        c18580v0.f59917b = toBuilder.length;
        c18580v0.mo24714b(10);
        return c18580v0;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final C8518A mo24707j() {
        return new C8518A(new long[0]);
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, C8518A c8518a, int i10) {
        long[] jArr = c8518a.f29503a;
        C19981l.m26525g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3452o0(this.f59864b, i11).mo3432T(jArr[i11]);
        }
    }
}
