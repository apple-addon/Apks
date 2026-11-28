package Ni;

import Ei.InterfaceC1069b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f13492a = new I();

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        InterfaceC1069b interfaceC1069bB;
        String strB;
        InterfaceC1069b it = (InterfaceC1069b) obj;
        kotlin.jvm.internal.l.g(it, "it");
        if (Bi.m.A(it)) {
            int i10 = C1681g.l;
            K.b bVar = null;
            if (K.f13497e.contains(it.getName()) && (interfaceC1069bB = p232kj.d.b(it, C1680f.f13513a)) != null && (strB = Wi.y.b(interfaceC1069bB)) != null) {
                if (K.f13494b.contains(strB)) {
                    bVar = K.b.ONE_COLLECTION_PARAMETER;
                } else {
                    bVar = ((K.c) p042bi.H.q(strB, K.f13496d)) == K.c.NULL ? K.b.OBJECT_PARAMETER_GENERIC : K.b.OBJECT_PARAMETER_NON_GENERIC;
                }
            }
            if (bVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
