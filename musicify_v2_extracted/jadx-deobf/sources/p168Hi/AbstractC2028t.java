package p168Hi;

import dj.C18167f;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p106Ei.InterfaceC1156n;
import p127Fi.InterfaceC1441g;

/* JADX INFO: renamed from: Hi.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2028t extends AbstractC2027s implements InterfaceC1152l {

    /* JADX INFO: renamed from: c */
    public final InterfaceC1150k f6599c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1133b0 f6600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2028t(InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, C18167f c18167f, InterfaceC1133b0 interfaceC1133b0) {
        super(interfaceC1441g, c18167f);
        if (interfaceC1150k == null) {
            m3357I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3357I0(1);
            throw null;
        }
        if (c18167f == null) {
            m3357I0(2);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3357I0(3);
            throw null;
        }
        this.f6599c = interfaceC1150k;
        this.f6600d = interfaceC1133b0;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3357I0(int i10) {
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

    /* JADX INFO: renamed from: d */
    public InterfaceC1150k mo1223d() {
        InterfaceC1150k interfaceC1150k = this.f6599c;
        if (interfaceC1150k != null) {
            return interfaceC1150k;
        }
        m3357I0(5);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1133b0 mo1225h() {
        InterfaceC1133b0 interfaceC1133b0 = this.f6600d;
        if (interfaceC1133b0 != null) {
            return interfaceC1133b0;
        }
        m3357I0(6);
        throw null;
    }

    @Override // p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: L0 */
    public InterfaceC1156n mo1846a() {
        return this;
    }
}
