package Hi;

import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.InterfaceC1081n;

/* JADX INFO: renamed from: Hi.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1220t extends AbstractC1219s implements InterfaceC1079l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1078k f6535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ei.b0 f6536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1220t(InterfaceC1078k interfaceC1078k, Fi.g gVar, p087dj.f fVar, Ei.b0 b0Var) {
        super(gVar, fVar);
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
        this.f6535c = interfaceC1078k;
        this.f6536d = b0Var;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public InterfaceC1078k d() {
        InterfaceC1078k interfaceC1078k = this.f6535c;
        if (interfaceC1078k != null) {
            return interfaceC1078k;
        }
        I0(5);
        throw null;
    }

    public Ei.b0 h() {
        Ei.b0 b0Var = this.f6536d;
        if (b0Var != null) {
            return b0Var;
        }
        I0(6);
        throw null;
    }

    @Override // Hi.AbstractC1219s, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: L0 */
    public InterfaceC1081n a() {
        return this;
    }
}
