package p976yd;

import java.util.Collections;
import java.util.HashMap;
import p035Bd.C0368q;
import p035Bd.InterfaceC0352a;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21189g;
import p798od.AbstractC21205w;
import p832qd.AbstractC22800e;
import p954xd.AbstractC25111n;
import p954xd.C25100c;

/* JADX INFO: renamed from: yd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25375a extends AbstractC25111n {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V */
    public final String f87099V;

    /* JADX WARN: Illegal instructions before constructor call */
    public C25375a(String str, C0368q c0368q, InterfaceC0352a interfaceC0352a, AbstractC21189g abstractC21189g) {
        Object obj;
        InterfaceC18946p.b bVar = c0368q.f1252e;
        boolean z10 = false;
        if (bVar != null) {
            InterfaceC18946p.a aVar = InterfaceC18946p.a.ALWAYS;
            InterfaceC18946p.a aVar2 = bVar.f60777a;
            if (aVar2 != aVar && aVar2 != InterfaceC18946p.a.USE_DEFAULTS) {
                z10 = true;
            }
        }
        boolean z11 = z10;
        if (bVar == null) {
            obj = Boolean.FALSE;
        } else {
            InterfaceC18946p.a aVar3 = InterfaceC18946p.a.ALWAYS;
            InterfaceC18946p.a aVar4 = bVar.f60777a;
            obj = (aVar4 == aVar3 || aVar4 == InterfaceC18946p.a.NON_NULL || aVar4 == InterfaceC18946p.a.USE_DEFAULTS) ? null : C25100c.f85641U;
        }
        super(c0368q, c0368q.f1249b, interfaceC0352a, abstractC21189g, null, null, null, z11, obj, null);
        this.f87099V = str;
    }

    @Override // p954xd.AbstractC25111n
    /* JADX INFO: renamed from: l */
    public final Object mo31227l(AbstractC21205w abstractC21205w) throws Exception {
        Object obj;
        HashMap map = abstractC21205w.f69088d.f75992b;
        String str = this.f87099V;
        if (map == null || (obj = map.get(str)) == null) {
            return Collections.EMPTY_MAP.get(str);
        }
        if (obj == AbstractC22800e.a.f75990d) {
            return null;
        }
        return obj;
    }

    @Override // p954xd.AbstractC25111n
    /* JADX INFO: renamed from: m */
    public final AbstractC25111n mo31228m() {
        throw new IllegalStateException("Should not be called on this type");
    }
}
