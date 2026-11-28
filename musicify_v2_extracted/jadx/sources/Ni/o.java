package Ni;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1072e;
import Ei.U;
import N5.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p151gj.i {
    @Override // p151gj.i
    public final gj.i.a a() {
        return gj.i.a.BOTH;
    }

    @Override // p151gj.i
    public final gj.i.b b(InterfaceC1068a superDescriptor, InterfaceC1068a subDescriptor, InterfaceC1072e interfaceC1072e) {
        kotlin.jvm.internal.l.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.l.g(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof U) || !(superDescriptor instanceof U)) {
            return gj.i.b.UNKNOWN;
        }
        U u9 = (U) subDescriptor;
        U u10 = (U) superDescriptor;
        if (!kotlin.jvm.internal.l.c(u9.getName(), u10.getName())) {
            return gj.i.b.UNKNOWN;
        }
        if (b0.g(u9) && b0.g(u10)) {
            return gj.i.b.OVERRIDABLE;
        }
        return (b0.g(u9) || b0.g(u10)) ? gj.i.b.INCOMPATIBLE : gj.i.b.UNKNOWN;
    }
}
