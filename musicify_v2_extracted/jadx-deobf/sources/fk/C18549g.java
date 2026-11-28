package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18549g extends AbstractC18548f0<Boolean, boolean[], C18547f> {

    /* JADX INFO: renamed from: c */
    public static final C18549g f59865c = new C18549g(C18551h.f59868a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C19981l.m26525g(zArr, "<this>");
        return zArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18547f builder = (C18547f) obj;
        C19981l.m26525g(builder, "builder");
        boolean zMo1930K = interfaceC18338a.mo1930K(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        boolean[] zArr = builder.f59862a;
        int i11 = builder.f59863b;
        builder.f59863b = i11 + 1;
        zArr[i11] = zMo1930K;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C19981l.m26525g(zArr, "<this>");
        C18547f c18547f = new C18547f();
        c18547f.f59862a = zArr;
        c18547f.f59863b = zArr.length;
        c18547f.mo24714b(10);
        return c18547f;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final boolean[] mo24707j() {
        return new boolean[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, boolean[] zArr, int i10) {
        boolean[] content = zArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3462y(this.f59864b, i11, content[i11]);
        }
    }
}
