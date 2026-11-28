package p680hj;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p127Fi.InterfaceC1441g;
import p190Ij.C2430b;
import p903uj.AbstractC23578g0;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: hj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18967d extends AbstractC23578g0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC23578g0 f60821b;

    public C18967d(AbstractC23578g0 abstractC23578g0) {
        this.f60821b = abstractC23578g0;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: a */
    public final boolean mo25160a() {
        return this.f60821b.mo25160a();
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: b */
    public final boolean mo25161b() {
        return true;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: c */
    public final InterfaceC1441g mo25162c(InterfaceC1441g annotations) {
        C19981l.m26525g(annotations, "annotations");
        return this.f60821b.mo25162c(annotations);
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 mo8487d(AbstractC23607z abstractC23607z) {
        InterfaceC23572d0 interfaceC23572d0Mo8487d = this.f60821b.mo8487d(abstractC23607z);
        if (interfaceC23572d0Mo8487d == null) {
            return null;
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        return C2430b.m3831e(interfaceC23572d0Mo8487d, interfaceC1144hMo1235d instanceof InterfaceC1143g0 ? (InterfaceC1143g0) interfaceC1144hMo1235d : null);
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: e */
    public final boolean mo25163e() {
        return this.f60821b.mo25163e();
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: f */
    public final AbstractC23607z mo25164f(AbstractC23607z topLevelType, EnumC23596p0 position) {
        C19981l.m26525g(topLevelType, "topLevelType");
        C19981l.m26525g(position, "position");
        return this.f60821b.mo25164f(topLevelType, position);
    }
}
