package p168Hi;

import dj.C18167f;
import p106Ei.InterfaceC1139e0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p903uj.EnumC23596p0;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2010e extends AbstractC2022n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2010e(C23360c c23360c, InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, C18167f c18167f, EnumC23596p0 enumC23596p0, boolean z10, int i10, InterfaceC1139e0.a aVar) {
        super(c23360c, interfaceC1150k, interfaceC1441g, c18167f, enumC23596p0, z10, i10, aVar);
        if (c23360c == null) {
            m3332I0(0);
            throw null;
        }
        if (interfaceC1150k == null) {
            m3332I0(1);
            throw null;
        }
        if (c18167f == null) {
            m3332I0(3);
            throw null;
        }
        if (enumC23596p0 == null) {
            m3332I0(4);
            throw null;
        }
        if (aVar != null) {
        } else {
            m3332I0(6);
            throw null;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3332I0(int i10) {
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

    @Override // p168Hi.AbstractC2027s
    public final String toString() {
        String str = "";
        String str2 = this.f6580f ? "reified " : "";
        if (mo1861B() != EnumC23596p0.INVARIANT) {
            str = mo1861B() + " ";
        }
        return str2 + str + getName();
    }
}
