package p355Qj;

import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4682h;
import p376Rj.AbstractC5492g;
import p625ei.C18311f;

/* JADX INFO: renamed from: Qj.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4851Z {
    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    /* JADX INFO: renamed from: a */
    public static final <T> C4891t0<T> m7098a(InterfaceC4864g<? extends T> interfaceC4864g, int i10) {
        AbstractC5492g abstractC5492g;
        InterfaceC4864g<T> interfaceC4864gMo7102i;
        InterfaceC4682h.f15734p.getClass();
        int i11 = InterfaceC4682h.a.f15736b;
        if (i10 >= i11) {
            i11 = i10;
        }
        int i12 = i11 - i10;
        if (!(interfaceC4864g instanceof AbstractC5492g) || (interfaceC4864gMo7102i = (abstractC5492g = (AbstractC5492g) interfaceC4864g).mo7102i()) == null) {
            return new C4891t0<>(i12, EnumC4675a.SUSPEND, interfaceC4864g, C18311f.f58862a);
        }
        EnumC4675a enumC4675a = abstractC5492g.f18717c;
        int i13 = abstractC5492g.f18716b;
        if (i13 != -3 && i13 != -2 && i13 != 0) {
            i12 = i13;
        } else if (enumC4675a == EnumC4675a.SUSPEND) {
            if (i13 == 0) {
                i12 = 0;
            }
        } else if (i10 == 0) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        return new C4891t0<>(i12, enumC4675a, interfaceC4864gMo7102i, abstractC5492g.f18715a);
    }
}
