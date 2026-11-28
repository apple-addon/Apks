package Hi;

import Ei.InterfaceC1078k;
import p426uj.p0;

/* JADX INFO: renamed from: Hi.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1206e extends AbstractC1215n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1206e(p408tj.c cVar, InterfaceC1078k interfaceC1078k, Fi.g gVar, p087dj.f fVar, p0 p0Var, boolean z10, int i10, Ei.e0.a aVar) {
        super(cVar, interfaceC1078k, gVar, fVar, p0Var, z10, i10, aVar);
        if (cVar == null) {
            I0(0);
            throw null;
        }
        if (interfaceC1078k == null) {
            I0(1);
            throw null;
        }
        if (fVar == null) {
            I0(3);
            throw null;
        }
        if (p0Var == null) {
            I0(4);
            throw null;
        }
        if (aVar != null) {
        } else {
            I0(6);
            throw null;
        }
    }

    public static /* synthetic */ void I0(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Hi.AbstractC1219s
    public final String toString() {
        String str = "";
        String str2 = this.f6517f ? "reified " : "";
        if (B() != p0.INVARIANT) {
            str = B() + " ";
        }
        return str2 + str + getName();
    }
}
