package Hi;

import Ei.AbstractC1083p;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import p426uj.AbstractC6333z;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends D implements Z {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p408tj.l f6476g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Ei.f0 f6477h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p408tj.j f6478i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public InterfaceC1071d f6479j0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f6475l0 = {kotlin.jvm.internal.G.f62970a.g(new kotlin.jvm.internal.x(b0.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final a f6474k0 = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public b0(p408tj.l lVar, Ei.f0 f0Var, InterfaceC1071d interfaceC1071d, Z z10, Fi.g gVar, InterfaceC1069b.a aVar, Ei.b0 b0Var) {
        super(aVar, f0Var, z10, b0Var, gVar, p087dj.h.f56913e);
        this.f6476g0 = lVar;
        this.f6477h0 = f0Var;
        this.f6340U = f0Var.X();
        this.f6478i0 = lVar.b(new a0(this, 0, interfaceC1071d));
        this.f6479j0 = interfaceC1071d;
    }

    @Override // Hi.D
    public final D N0(InterfaceC1069b.a kind, InterfaceC1078k newOwner, InterfaceC1088v interfaceC1088v, Ei.b0 b0Var, Fi.g annotations, p087dj.f fVar) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        InterfaceC1069b.a aVar = InterfaceC1069b.a.DECLARATION;
        if (kind != aVar) {
            InterfaceC1069b.a aVar2 = InterfaceC1069b.a.SYNTHESIZED;
        }
        return new b0(this.f6476g0, this.f6477h0, this.f6479j0, this, annotations, aVar, b0Var);
    }

    @Override // Hi.Z
    public final InterfaceC1071d R() {
        return this.f6479j0;
    }

    @Override // Hi.D
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final Z E(InterfaceC1072e newOwner, Ei.B b10, AbstractC1083p visibility, InterfaceC1069b.a kind) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(visibility, "visibility");
        kotlin.jvm.internal.l.g(kind, "kind");
        D.a aVarR0 = R0(k0.f77061b);
        aVarR0.f6361b = newOwner;
        aVarR0.f6362c = b10;
        aVarR0.f6363d = visibility;
        aVarR0.f6365f = kind;
        aVarR0.f6371m = false;
        InterfaceC1078k interfaceC1078kO0 = aVarR0.f6381x.O0(aVarR0);
        kotlin.jvm.internal.l.e(interfaceC1078kO0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Z) interfaceC1078kO0;
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public final Z a() {
        InterfaceC1088v interfaceC1088vA = super.a();
        kotlin.jvm.internal.l.e(interfaceC1088vA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Z) interfaceC1088vA;
    }

    @Override // Hi.D, Ei.InterfaceC1088v, Ei.d0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final b0 b(k0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        InterfaceC1088v interfaceC1088vB = super.b(substitutor);
        kotlin.jvm.internal.l.e(interfaceC1088vB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        b0 b0Var = (b0) interfaceC1088vB;
        AbstractC6333z abstractC6333z = b0Var.f6354g;
        kotlin.jvm.internal.l.d(abstractC6333z);
        InterfaceC1071d interfaceC1071dB = this.f6479j0.a().b(k0.d(abstractC6333z));
        if (interfaceC1071dB == null) {
            return null;
        }
        b0Var.f6479j0 = interfaceC1071dB;
        return b0Var;
    }

    @Override // Ei.InterfaceC1077j
    public final boolean a0() {
        return this.f6479j0.a0();
    }

    @Override // Hi.D, Ei.d0
    public final /* bridge */ /* synthetic */ InterfaceC1077j b(k0 k0Var) {
        throw null;
    }

    @Override // Ei.InterfaceC1077j
    public final InterfaceC1072e b0() {
        InterfaceC1072e interfaceC1072eB0 = this.f6479j0.b0();
        kotlin.jvm.internal.l.f(interfaceC1072eB0, "getConstructedClass(...)");
        return interfaceC1072eB0;
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final InterfaceC1076i d() {
        return this.f6477h0;
    }

    @Override // Hi.D, Ei.InterfaceC1068a
    public final AbstractC6333z getReturnType() {
        AbstractC6333z abstractC6333z = this.f6354g;
        kotlin.jvm.internal.l.d(abstractC6333z);
        return abstractC6333z;
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        return this.f6477h0;
    }
}
