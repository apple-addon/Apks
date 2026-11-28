package Hi;

import Ei.C1084q;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1088v;
import Ei.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p426uj.AbstractC6333z;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e0 extends f0 implements n0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6491h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC6333z f6493k;
    public final n0 l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends e0 {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final p020ai.t f6494x;

        public a(InterfaceC1088v interfaceC1088v, n0 n0Var, int i10, Fi.g gVar, p087dj.f fVar, AbstractC6333z abstractC6333z, boolean z10, boolean z11, boolean z12, AbstractC6333z abstractC6333z2, Ei.b0 b0Var, p308oi.a aVar) {
            super(interfaceC1088v, n0Var, i10, gVar, fVar, abstractC6333z, z10, z11, z12, abstractC6333z2, b0Var);
            this.f6494x = p020ai.l.b(aVar);
        }

        @Override // Hi.e0, Ei.n0
        public final n0 r0(Ci.e eVar, p087dj.f fVar, int i10) {
            Fi.g annotations = getAnnotations();
            kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
            AbstractC6333z type = getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            boolean zZ0 = z0();
            Ei.b0.a aVar = Ei.b0.f3431a;
            d0 d0Var = new d0(this, 0);
            return new a(eVar, null, i10, annotations, fVar, type, zZ0, this.f6491h, this.f6492j, this.f6493k, aVar, d0Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(InterfaceC1068a containingDeclaration, n0 n0Var, int i10, Fi.g annotations, p087dj.f name, AbstractC6333z outType, boolean z10, boolean z11, boolean z12, AbstractC6333z abstractC6333z, Ei.b0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(outType, "outType");
        kotlin.jvm.internal.l.g(source, "source");
        this.f6489f = i10;
        this.f6490g = z10;
        this.f6491h = z11;
        this.f6492j = z12;
        this.f6493k = abstractC6333z;
        this.l = n0Var == null ? this : n0Var;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.m(this, d10);
    }

    @Override // Ei.o0
    public final boolean N() {
        return false;
    }

    @Override // Ei.d0
    public final InterfaceC1079l b(k0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        if (substitutor.f77062a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // Ei.n0
    public final int getIndex() {
        return this.f6489f;
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        C1084q.i LOCAL = C1084q.f3457f;
        kotlin.jvm.internal.l.f(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // Ei.InterfaceC1068a
    public final Collection<n0> k() {
        Collection<? extends InterfaceC1068a> collectionK = d().k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1068a> collection = collectionK;
        ArrayList arrayList = new ArrayList(p042bi.p.A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1068a) it.next()).g().get(this.f6489f));
        }
        return arrayList;
    }

    @Override // Ei.o0
    public final /* bridge */ /* synthetic */ p190ij.g l0() {
        return null;
    }

    @Override // Ei.n0
    public final boolean m0() {
        return this.f6492j;
    }

    @Override // Ei.n0
    public final boolean p0() {
        return this.f6491h;
    }

    @Override // Ei.n0
    public n0 r0(Ci.e eVar, p087dj.f fVar, int i10) {
        Fi.g annotations = getAnnotations();
        kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
        AbstractC6333z type = getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        boolean zZ0 = z0();
        Ei.b0.a aVar = Ei.b0.f3431a;
        return new e0(eVar, null, i10, annotations, fVar, type, zZ0, this.f6491h, this.f6492j, this.f6493k, aVar);
    }

    @Override // Ei.n0
    public final AbstractC6333z t0() {
        return this.f6493k;
    }

    @Override // Ei.n0
    public final boolean z0() {
        if (!this.f6490g) {
            return false;
        }
        InterfaceC1069b.a kind = ((InterfaceC1069b) d()).getKind();
        kind.getClass();
        return kind != InterfaceC1069b.a.FAKE_OVERRIDE;
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final InterfaceC1068a d() {
        InterfaceC1078k interfaceC1078kD = super.d();
        kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC1068a) interfaceC1078kD;
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final n0 a() {
        n0 n0Var = this.l;
        return n0Var == this ? this : n0Var.a();
    }
}
