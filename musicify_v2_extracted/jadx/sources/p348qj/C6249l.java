package p348qj;

import Ei.D;
import Ei.H;
import Ei.I;
import Ei.InterfaceC1072e;
import Ei.O;
import Fi.b;
import Gi.a;
import W.K;
import Wi.p;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.cast.B0;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p021aj.h;
import p042bi.x;
import p109ej.f;
import p190ij.g;
import p408tj.c;
import p426uj.C6321m;
import p426uj.V;
import vj.n;
import vj.o;

/* JADX INFO: renamed from: qj.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6249l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f74441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f74442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6250m f74443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC6246i f74444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC6241d<b, g<?>> f74445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O f74446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f74447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f74448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Mi.b f74449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f74450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Iterable<Gi.b> f74451k;
    public final H l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C6248k.a f74452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f74453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Gi.c f74454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f f74455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n f74456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<V> f74457r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final q f74458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C6247j f74459t;

    public C6249l(c cVar, D moduleDescriptor, InterfaceC6246i interfaceC6246i, InterfaceC6241d interfaceC6241d, O o10, r rVar, s sVar, Iterable fictitiousClassDescriptorFactories, H h3, a additionalClassPartsProvider, Gi.c platformDependentDeclarationFilter, f extensionRegistryLite, n kotlinTypeChecker, K k10, List list, q enumEntriesDeserializationSupport) {
        C6250m c6250m = C6250m.f74460a;
        v vVar = v.f74484a;
        Mi.b bVar = Mi.b.f12590a;
        C6248k.a aVar = C6248k.f74440a;
        l.g(moduleDescriptor, "moduleDescriptor");
        l.g(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        l.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        l.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        l.g(extensionRegistryLite, "extensionRegistryLite");
        l.g(kotlinTypeChecker, "kotlinTypeChecker");
        l.g(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f74441a = cVar;
        this.f74442b = moduleDescriptor;
        this.f74443c = c6250m;
        this.f74444d = interfaceC6246i;
        this.f74445e = interfaceC6241d;
        this.f74446f = o10;
        this.f74447g = vVar;
        this.f74448h = rVar;
        this.f74449i = bVar;
        this.f74450j = sVar;
        this.f74451k = fictitiousClassDescriptorFactories;
        this.l = h3;
        this.f74452m = aVar;
        this.f74453n = additionalClassPartsProvider;
        this.f74454o = platformDependentDeclarationFilter;
        this.f74455p = extensionRegistryLite;
        this.f74456q = kotlinTypeChecker;
        this.f74457r = list;
        this.f74458s = enumEntriesDeserializationSupport;
        this.f74459t = new C6247j(this);
    }

    public final C6251n a(I descriptor, p021aj.c nameResolver, p021aj.g gVar, h hVar, p021aj.a metadataVersion, p pVar) {
        l.g(descriptor, "descriptor");
        l.g(nameResolver, "nameResolver");
        l.g(metadataVersion, "metadataVersion");
        return new C6251n(this, nameResolver, descriptor, gVar, hVar, metadataVersion, pVar, null, x.f36258a);
    }

    public final InterfaceC1072e b(p087dj.b classId) {
        l.g(classId, "classId");
        Set<p087dj.b> set = C6247j.f74435c;
        return this.f74459t.a(classId, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6249l(c cVar, D d10, B0 b10, C6242e c6242e, O o10, Iterable iterable, H h3, a aVar, Gi.c cVar2, f fVar, o oVar, K k10, int i10) {
        o oVar2;
        r.a aVar2 = r.f74475a;
        s.a aVar3 = s.a.f74476a;
        q qVar = u.f74483a;
        if ((i10 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            n.f77922b.getClass();
            oVar2 = n.a.f77924b;
        } else {
            oVar2 = oVar;
        }
        this(cVar, d10, b10, c6242e, o10, aVar2, aVar3, iterable, h3, aVar, cVar2, fVar, oVar2, k10, Bd.c.l(C6321m.f77064a), (i10 & 524288) != 0 ? q.a.f74474a : qVar);
    }
}
