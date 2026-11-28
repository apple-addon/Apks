package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Z {
    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public static final <T> t0<T> a(InterfaceC1832g<? extends T> interfaceC1832g, int i10) {
        Rj.g gVar;
        InterfaceC1832g<T> interfaceC1832gI;
        Pj.h.f15541p.getClass();
        int i11 = Pj.h.a.f15543b;
        if (i10 >= i11) {
            i11 = i10;
        }
        int i12 = i11 - i10;
        if (!(interfaceC1832g instanceof Rj.g) || (interfaceC1832gI = (gVar = (Rj.g) interfaceC1832g).i()) == null) {
            return new t0<>(i12, Pj.a.SUSPEND, interfaceC1832g, p108ei.f.f57341a);
        }
        Pj.a aVar = gVar.f18476c;
        int i13 = gVar.f18475b;
        if (i13 != -3 && i13 != -2 && i13 != 0) {
            i12 = i13;
        } else if (aVar == Pj.a.SUSPEND) {
            if (i13 == 0) {
                i12 = 0;
            }
        } else if (i10 == 0) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        return new t0<>(i12, aVar, interfaceC1832gI, gVar.f18474a);
    }
}
