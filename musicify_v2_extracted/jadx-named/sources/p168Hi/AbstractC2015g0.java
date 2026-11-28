package p168Hi;

import dj.C18167f;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p699ij.AbstractC19227g;
import p803oi.InterfaceC21222a;
import tj.InterfaceC23367j;

/* JADX INFO: renamed from: Hi.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2015g0 extends AbstractC2013f0 {

    /* JADX INFO: renamed from: f */
    public final boolean f6561f;

    /* JADX INFO: renamed from: g */
    public InterfaceC23367j<AbstractC19227g<?>> f6562g;

    /* JADX INFO: renamed from: h */
    public InterfaceC21222a<InterfaceC23367j<AbstractC19227g<?>>> f6563h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2015g0(InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, C18167f c18167f, boolean z10, InterfaceC1133b0 interfaceC1133b0) {
        super(interfaceC1150k, interfaceC1441g, c18167f, null, interfaceC1133b0);
        if (interfaceC1150k == null) {
            m3335I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3335I0(1);
            throw null;
        }
        if (c18167f == null) {
            m3335I0(2);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3335I0(3);
            throw null;
        }
        this.f6561f = z10;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3335I0(int i10) {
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

    /* JADX INFO: renamed from: M0 */
    public final void m3336M0(InterfaceC23367j<AbstractC19227g<?>> interfaceC23367j, InterfaceC21222a<InterfaceC23367j<AbstractC19227g<?>>> interfaceC21222a) {
        if (interfaceC21222a == null) {
            m3335I0(5);
            throw null;
        }
        this.f6563h = interfaceC21222a;
        if (interfaceC23367j == null) {
            interfaceC23367j = interfaceC21222a.invoke();
        }
        this.f6562g = interfaceC23367j;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: N */
    public final boolean mo1909N() {
        return this.f6561f;
    }

    @Override // p106Ei.InterfaceC1159o0
    /* JADX INFO: renamed from: l0 */
    public final AbstractC19227g<?> mo1910l0() {
        InterfaceC23367j<AbstractC19227g<?>> interfaceC23367j = this.f6562g;
        if (interfaceC23367j != null) {
            return interfaceC23367j.invoke();
        }
        return null;
    }
}
