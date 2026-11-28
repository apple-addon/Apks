package fk;

import kotlin.jvm.internal.C19981l;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;

/* JADX INFO: renamed from: fk.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18563n extends AbstractC18548f0<Character, char[], C18561m> {

    /* JADX INFO: renamed from: c */
    public static final C18563n f59886c = new C18563n(C18565o.f59889a);

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        char[] cArr = (char[]) obj;
        C19981l.m26525g(cArr, "<this>");
        return cArr.length;
    }

    @Override // fk.AbstractC18567p, fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        C18561m builder = (C18561m) obj;
        C19981l.m26525g(builder, "builder");
        char cMo1953p = interfaceC18338a.mo1953p(this.f59864b, i10);
        builder.mo24714b(builder.mo24715d() + 1);
        char[] cArr = builder.f59883a;
        int i11 = builder.f59884b;
        builder.f59884b = i11 + 1;
        cArr[i11] = cMo1953p;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        char[] cArr = (char[]) obj;
        C19981l.m26525g(cArr, "<this>");
        C18561m c18561m = new C18561m();
        c18561m.f59883a = cArr;
        c18561m.f59884b = cArr.length;
        c18561m.mo24714b(10);
        return c18561m;
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: j */
    public final char[] mo24707j() {
        return new char[0];
    }

    @Override // fk.AbstractC18548f0
    /* JADX INFO: renamed from: k */
    public final void mo24708k(InterfaceC18339b encoder, char[] cArr, int i10) {
        char[] content = cArr;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.mo3444j0(this.f59864b, i11, content[i11]);
        }
    }
}
