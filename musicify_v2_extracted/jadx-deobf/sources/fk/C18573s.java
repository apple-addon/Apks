package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18573s extends AbstractC18548f0<Double, double[], C18571r> {

    /* JADX INFO: renamed from: c */
    public static final C18573s f59901c = new C18573s(C18575t.f59904a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        double[] dArr = (double[]) obj;
        C19981l.m26525g(dArr, "<this>");
        return dArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18571r builder = (C18571r) obj;
        C19981l.m26525g(builder, "builder");
        double dMo1933Q = interfaceC18338a.mo1933Q(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        double[] dArr = builder.f59897a;
        int i11 = builder.f59898b;
        builder.f59898b = i11 + 1;
        dArr[i11] = dMo1933Q;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        double[] dArr = (double[]) obj;
        C19981l.m26525g(dArr, "<this>");
        C18571r c18571r = new C18571r();
        c18571r.f59897a = dArr;
        c18571r.f59898b = dArr.length;
        c18571r.mo24714b(10);
        return c18571r;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final double[] mo24707j() {
        return new double[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, double[] dArr, int i10) {
        double[] content = dArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3430N(this.f59864b, i11, content[i11]);
        }
    }
}
