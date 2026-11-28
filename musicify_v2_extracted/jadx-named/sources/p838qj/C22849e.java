package p838qj;

import kotlin.jvm.internal.C19981l;
import p106Ei.C1112H;
import p106Ei.InterfaceC1108D;
import p127Fi.C1437c;
import p127Fi.InterfaceC1436b;
import p515Yi.C7996a;
import p515Yi.C8008m;
import p552aj.C8554e;
import p552aj.InterfaceC8552c;
import p699ij.AbstractC19227g;
import p859rj.C22998a;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: qj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22849e extends AbstractC22845a<InterfaceC1436b> implements InterfaceC22848d<InterfaceC1436b, AbstractC19227g<?>> {

    /* JADX INFO: renamed from: b */
    public final C22850f f76141b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22849e(InterfaceC1108D module, C1112H c1112h, C22998a protocol) {
        super(protocol);
        C19981l.m26525g(module, "module");
        C19981l.m26525g(protocol, "protocol");
        this.f76141b = new C22850f(module, c1112h);
    }

    @Override // p838qj.InterfaceC22848d
    /* JADX INFO: renamed from: e */
    public final AbstractC19227g<?> mo9912e(AbstractC22837H abstractC22837H, C8008m proto, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(proto, "proto");
        return null;
    }

    @Override // p838qj.InterfaceC22848d
    /* JADX INFO: renamed from: g */
    public final AbstractC19227g<?> mo9913g(AbstractC22837H abstractC22837H, C8008m proto, AbstractC23607z abstractC23607z) {
        C19981l.m26525g(proto, "proto");
        C7996a.b.c cVar = (C7996a.b.c) C8554e.m11045a(proto, this.f76134a.f70314i);
        if (cVar == null) {
            return null;
        }
        return this.f76141b.m29160c(abstractC23607z, cVar, abstractC22837H.f76106a);
    }

    /* JADX INFO: renamed from: l */
    public final C1437c m29157l(C7996a proto, InterfaceC8552c nameResolver) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        return this.f76141b.m29158a(proto, nameResolver);
    }
}
