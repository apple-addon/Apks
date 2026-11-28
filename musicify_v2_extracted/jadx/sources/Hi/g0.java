package Hi;

import Ei.InterfaceC1078k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g0 extends f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p408tj.j<p190ij.g<?>> f6499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p308oi.a<p408tj.j<p190ij.g<?>>> f6500h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(InterfaceC1078k interfaceC1078k, Fi.g gVar, p087dj.f fVar, boolean z10, Ei.b0 b0Var) {
        super(interfaceC1078k, gVar, fVar, null, b0Var);
        if (interfaceC1078k == null) {
            I0(0);
            throw null;
        }
        if (gVar == null) {
            I0(1);
            throw null;
        }
        if (fVar == null) {
            I0(2);
            throw null;
        }
        if (b0Var == null) {
            I0(3);
            throw null;
        }
        this.f6498f = z10;
    }

    public static /* synthetic */ void I0(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public final void M0(p408tj.j<p190ij.g<?>> jVar, p308oi.a<p408tj.j<p190ij.g<?>>> aVar) {
        if (aVar == null) {
            I0(5);
            throw null;
        }
        this.f6500h = aVar;
        if (jVar == null) {
            jVar = aVar.invoke();
        }
        this.f6499g = jVar;
    }

    @Override // Ei.o0
    public final boolean N() {
        return this.f6498f;
    }

    @Override // Ei.o0
    public final p190ij.g<?> l0() {
        p408tj.j<p190ij.g<?>> jVar = this.f6499g;
        if (jVar != null) {
            return jVar.invoke();
        }
        return null;
    }
}
