package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18528Q extends AbstractC18548f0<Long, long[], C18527P> {

    /* JADX INFO: renamed from: c */
    public static final C18528Q f59829c = new C18528Q(C18529S.f59830a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        long[] jArr = (long[]) obj;
        C19981l.m26525g(jArr, "<this>");
        return jArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18527P builder = (C18527P) obj;
        C19981l.m26525g(builder, "builder");
        long jMo1928C0 = interfaceC18338a.mo1928C0(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        long[] jArr = builder.f59827a;
        int i11 = builder.f59828b;
        builder.f59828b = i11 + 1;
        jArr[i11] = jMo1928C0;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        long[] jArr = (long[]) obj;
        C19981l.m26525g(jArr, "<this>");
        C18527P c18527p = new C18527P();
        c18527p.f59827a = jArr;
        c18527p.f59828b = jArr.length;
        c18527p.mo24714b(10);
        return c18527p;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final long[] mo24707j() {
        return new long[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, long[] jArr, int i10) {
        long[] content = jArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3431S(this.f59864b, i11, content[i11]);
        }
    }
}
