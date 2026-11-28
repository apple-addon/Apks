package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18520I extends AbstractC18548f0<Integer, int[], C18519H> {

    /* JADX INFO: renamed from: c */
    public static final C18520I f59821c = new C18520I(C18521J.f59822a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        int[] iArr = (int[]) obj;
        C19981l.m26525g(iArr, "<this>");
        return iArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18519H builder = (C18519H) obj;
        C19981l.m26525g(builder, "builder");
        int iMo1927C = interfaceC18338a.mo1927C(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        int[] iArr = builder.f59819a;
        int i11 = builder.f59820b;
        builder.f59820b = i11 + 1;
        iArr[i11] = iMo1927C;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        int[] iArr = (int[]) obj;
        C19981l.m26525g(iArr, "<this>");
        C18519H c18519h = new C18519H();
        c18519h.f59819a = iArr;
        c18519h.f59820b = iArr.length;
        c18519h.mo24714b(10);
        return c18519h;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final int[] mo24707j() {
        return new int[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, int[] iArr, int i10) {
        int[] content = iArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3433Y(i11, content[i11], this.f59864b);
        }
    }
}
