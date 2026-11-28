package p348qj;

import Ei.D;
import Ri.C2034m;
import Vi.C2621s;
import Yi.k;
import Yi.l;
import Yi.n;
import Yi.o;
import Zi.a;
import p021aj.d;
import p087dj.c;
import p388sj.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends AbstractC6252o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f74470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f74471h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G f74472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l f74473k;
    public t l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(c fqName, p408tj.c cVar, D module, l lVar, a metadataVersion) {
        super(module, fqName);
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(module, "module");
        this.f74470g = metadataVersion;
        o oVar = lVar.f27213d;
        kotlin.jvm.internal.l.f(oVar, "getStrings(...)");
        n nVar = lVar.f27214e;
        kotlin.jvm.internal.l.f(nVar, "getQualifiedNames(...)");
        d dVar = new d(oVar, nVar);
        this.f74471h = dVar;
        this.f74472j = new G(lVar, dVar, metadataVersion, new C2621s(this, 1));
        this.f74473k = lVar;
    }

    @Override // p348qj.AbstractC6252o
    public final G M0() {
        return this.f74472j;
    }

    public final void N0(C6249l components) {
        kotlin.jvm.internal.l.g(components, "components");
        l lVar = this.f74473k;
        if (lVar == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f74473k = null;
        k kVar = lVar.f27215f;
        kotlin.jvm.internal.l.f(kVar, "getPackage(...)");
        this.l = new t(this, kVar, this.f74471h, this.f74470g, null, components, "scope of " + this, new C2034m(this, 1));
    }

    @Override // Ei.I
    public final p288nj.l l() {
        t tVar = this.l;
        if (tVar != null) {
            return tVar;
        }
        kotlin.jvm.internal.l.m("_memberScope");
        throw null;
    }
}
