package p168Hi;

import dj.C18167f;
import fj.AbstractC18496n;
import p064Ck.C0681b0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;

/* JADX INFO: renamed from: Hi.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2027s extends C0681b0 implements InterfaceC1150k {

    /* JADX INFO: renamed from: b */
    public final C18167f f6598b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2027s(InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        super(interfaceC1441g);
        if (interfaceC1441g == null) {
            m3355I0(0);
            throw null;
        }
        if (c18167f == null) {
            m3355I0(1);
            throw null;
        }
        this.f6598b = c18167f;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3355I0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: K0 */
    public static String m3356K0(InterfaceC1150k interfaceC1150k) {
        try {
            String str = AbstractC18496n.f59739c.m24697w(interfaceC1150k) + "[" + interfaceC1150k.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC1150k)) + "]";
            if (str != null) {
                return str;
            }
            m3355I0(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC1150k.getClass().getSimpleName() + " " + interfaceC1150k.getName();
            if (str2 != null) {
                return str2;
            }
            m3355I0(6);
            throw null;
        }
    }

    @Override // p106Ei.InterfaceC1150k
    public final C18167f getName() {
        C18167f c18167f = this.f6598b;
        if (c18167f != null) {
            return c18167f;
        }
        m3355I0(2);
        throw null;
    }

    public String toString() {
        return m3356K0(this);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC1150k mo1846a() {
        return this;
    }
}
