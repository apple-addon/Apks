package hk;

import bi.C10085x;
import dk.AbstractC18175c;
import dk.AbstractC18176d;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p258M5.C3624c;
import p295O1.C4303q;
import p569bk.InterfaceC10091c;
import p660gk.AbstractC18808c;
import p700ik.C19249c;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: hk.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18996b0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC18177e m25228a(InterfaceC18177e interfaceC18177e, C19249c module) {
        InterfaceC18177e interfaceC18177eM25228a;
        InterfaceC10091c interfaceC10091cMo24111Q0;
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(module, "module");
        if (!C19981l.m26521c(interfaceC18177e.getKind(), AbstractC18181i.a.f58486a)) {
            return interfaceC18177e.isInline() ? m25228a(interfaceC18177e.mo24200g(0), module) : interfaceC18177e;
        }
        InterfaceC23815d interfaceC23815dM5634e = C3624c.m5634e(interfaceC18177e);
        InterfaceC18177e descriptor = null;
        if (interfaceC23815dM5634e != null && (interfaceC10091cMo24111Q0 = module.mo24111Q0(interfaceC23815dM5634e, C10085x.f36819a)) != null) {
            descriptor = interfaceC10091cMo24111Q0.getDescriptor();
        }
        return (descriptor == null || (interfaceC18177eM25228a = m25228a(descriptor, module)) == null) ? interfaceC18177e : interfaceC18177eM25228a;
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC18994a0 m25229b(InterfaceC18177e desc, AbstractC18808c abstractC18808c) {
        C19981l.m26525g(abstractC18808c, "<this>");
        C19981l.m26525g(desc, "desc");
        AbstractC18181i kind = desc.getKind();
        if (kind instanceof AbstractC18175c) {
            return EnumC18994a0.POLY_OBJ;
        }
        if (C19981l.m26521c(kind, AbstractC18182j.b.f58489a)) {
            return EnumC18994a0.LIST;
        }
        if (!C19981l.m26521c(kind, AbstractC18182j.c.f58490a)) {
            return EnumC18994a0.OBJ;
        }
        InterfaceC18177e interfaceC18177eM25228a = m25228a(desc.mo24200g(0), abstractC18808c.f60461b);
        AbstractC18181i kind2 = interfaceC18177eM25228a.getKind();
        if ((kind2 instanceof AbstractC18176d) || C19981l.m26521c(kind2, AbstractC18181i.b.f58487a)) {
            return EnumC18994a0.MAP;
        }
        throw C4303q.m6504c(interfaceC18177eM25228a);
    }
}
