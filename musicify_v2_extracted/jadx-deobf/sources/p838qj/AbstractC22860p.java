package p838qj;

import dj.C18164c;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1108D;
import p375Ri.C5470m;
import p456Vi.C7268s;
import p515Yi.C8006k;
import p515Yi.C8007l;
import p515Yi.C8009n;
import p515Yi.C8010o;
import p536Zi.C8344a;
import p552aj.C8553d;
import p782nj.InterfaceC20897l;
import sj.C23229t;
import tj.C23360c;

/* JADX INFO: renamed from: qj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22860p extends AbstractC22859o {

    /* JADX INFO: renamed from: g */
    public final C8344a f76185g;

    /* JADX INFO: renamed from: h */
    public final C8553d f76186h;

    /* JADX INFO: renamed from: j */
    public final C22836G f76187j;

    /* JADX INFO: renamed from: k */
    public C8007l f76188k;

    /* JADX INFO: renamed from: l */
    public C23229t f76189l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22860p(C18164c fqName, C23360c c23360c, InterfaceC1108D module, C8007l c8007l, C8344a metadataVersion) {
        super(module, fqName);
        C19981l.m26525g(fqName, "fqName");
        C19981l.m26525g(module, "module");
        C19981l.m26525g(metadataVersion, "metadataVersion");
        C19981l.m26525g(fqName, "fqName");
        C19981l.m26525g(module, "module");
        this.f76185g = metadataVersion;
        C8010o c8010o = c8007l.f27589d;
        C19981l.m26524f(c8010o, "getStrings(...)");
        C8009n c8009n = c8007l.f27590e;
        C19981l.m26524f(c8009n, "getQualifiedNames(...)");
        C8553d c8553d = new C8553d(c8010o, c8009n);
        this.f76186h = c8553d;
        this.f76187j = new C22836G(c8007l, c8553d, metadataVersion, new C7268s(this, 1));
        this.f76188k = c8007l;
    }

    @Override // p838qj.AbstractC22859o
    /* JADX INFO: renamed from: M0 */
    public final C22836G mo29166M0() {
        return this.f76187j;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m29167N0(C22856l components) {
        C19981l.m26525g(components, "components");
        C8007l c8007l = this.f76188k;
        if (c8007l == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f76188k = null;
        C8006k c8006k = c8007l.f27591f;
        C19981l.m26524f(c8006k, "getPackage(...)");
        this.f76189l = new C23229t(this, c8006k, this.f76186h, this.f76185g, null, components, "scope of " + this, new C5470m(this, 1));
    }

    @Override // p106Ei.InterfaceC1113I
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo1554l() {
        C23229t c23229t = this.f76189l;
        if (c23229t != null) {
            return c23229t;
        }
        C19981l.m26531m("_memberScope");
        throw null;
    }
}
