package p168Hi;

import dj.C18167f;
import java.util.Collections;
import java.util.List;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1159o0;
import p127Fi.InterfaceC1441g;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Hi.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2013f0 extends AbstractC2028t implements InterfaceC1159o0 {

    /* JADX INFO: renamed from: e */
    public AbstractC23607z f6558e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2013f0(InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, C18167f c18167f, AbstractC23607z abstractC23607z, InterfaceC1133b0 interfaceC1133b0) {
        super(interfaceC1150k, interfaceC1441g, c18167f, interfaceC1133b0);
        if (interfaceC1150k == null) {
            m3334I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3334I0(1);
            throw null;
        }
        if (c18167f == null) {
            m3334I0(2);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3334I0(3);
            throw null;
        }
        this.f6558e = abstractC23607z;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3334I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: L */
    public InterfaceC1127X mo1852L() {
        return null;
    }

    /* JADX INFO: renamed from: O */
    public InterfaceC1127X mo1853O() {
        return null;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public boolean mo1854e0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1157n0> mo1855g() {
        List<InterfaceC1157n0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3334I0(6);
        throw null;
    }

    public AbstractC23607z getReturnType() {
        AbstractC23607z type = getType();
        if (type != null) {
            return type;
        }
        m3334I0(10);
        throw null;
    }

    @Override // p106Ei.InterfaceC1155m0
    public final AbstractC23607z getType() {
        AbstractC23607z abstractC23607z = this.f6558e;
        if (abstractC23607z != null) {
            return abstractC23607z;
        }
        m3334I0(4);
        throw null;
    }

    public List<InterfaceC1143g0> getTypeParameters() {
        List<InterfaceC1143g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3334I0(8);
        throw null;
    }
}
