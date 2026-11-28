package p291Ni;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1138e;
import p279N5.C3874b0;
import p659gj.InterfaceC18790i;

/* JADX INFO: renamed from: Ni.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4028o implements InterfaceC18790i {
    @Override // p659gj.InterfaceC18790i
    /* JADX INFO: renamed from: a */
    public final InterfaceC18790i.a mo6109a() {
        return InterfaceC18790i.a.BOTH;
    }

    @Override // p659gj.InterfaceC18790i
    /* JADX INFO: renamed from: b */
    public final InterfaceC18790i.b mo6110b(InterfaceC1130a superDescriptor, InterfaceC1130a subDescriptor, InterfaceC1138e interfaceC1138e) {
        C19981l.m26525g(superDescriptor, "superDescriptor");
        C19981l.m26525g(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof InterfaceC1124U) || !(superDescriptor instanceof InterfaceC1124U)) {
            return InterfaceC18790i.b.UNKNOWN;
        }
        InterfaceC1124U interfaceC1124U = (InterfaceC1124U) subDescriptor;
        InterfaceC1124U interfaceC1124U2 = (InterfaceC1124U) superDescriptor;
        if (!C19981l.m26521c(interfaceC1124U.getName(), interfaceC1124U2.getName())) {
            return InterfaceC18790i.b.UNKNOWN;
        }
        if (C3874b0.m5962g(interfaceC1124U) && C3874b0.m5962g(interfaceC1124U2)) {
            return InterfaceC18790i.b.OVERRIDABLE;
        }
        return (C3874b0.m5962g(interfaceC1124U) || C3874b0.m5962g(interfaceC1124U2)) ? InterfaceC18790i.b.INCOMPATIBLE : InterfaceC18790i.b.UNKNOWN;
    }
}
