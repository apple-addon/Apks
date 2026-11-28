package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18509A extends AbstractC18548f0<Float, float[], C18587z> {

    /* JADX INFO: renamed from: c */
    public static final C18509A f59807c = new C18509A(C18511B.f59810a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        float[] fArr = (float[]) obj;
        C19981l.m26525g(fArr, "<this>");
        return fArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18587z builder = (C18587z) obj;
        C19981l.m26525g(builder, "builder");
        float fMo1957r0 = interfaceC18338a.mo1957r0(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        float[] fArr = builder.f59931a;
        int i11 = builder.f59932b;
        builder.f59932b = i11 + 1;
        fArr[i11] = fMo1957r0;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        float[] fArr = (float[]) obj;
        C19981l.m26525g(fArr, "<this>");
        C18587z c18587z = new C18587z();
        c18587z.f59931a = fArr;
        c18587z.f59932b = fArr.length;
        c18587z.mo24714b(10);
        return c18587z;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final float[] mo24707j() {
        return new float[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, float[] fArr, int i10) {
        float[] content = fArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3425D(this.f59864b, i11, content[i11]);
        }
    }
}
