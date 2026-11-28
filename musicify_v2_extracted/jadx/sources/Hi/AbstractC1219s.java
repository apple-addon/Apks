package Hi;

import Ei.InterfaceC1078k;

/* JADX INFO: renamed from: Hi.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1219s extends Ck.b0 implements InterfaceC1078k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.f f6534b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1219s(Fi.g gVar, p087dj.f fVar) {
        super(gVar);
        if (gVar == null) {
            I0(0);
            throw null;
        }
        if (fVar == null) {
            I0(1);
            throw null;
        }
        this.f6534b = fVar;
    }

    public static /* synthetic */ void I0(int i10) {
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

    public static String K0(InterfaceC1078k interfaceC1078k) {
        try {
            String str = p130fj.n.f58191c.w(interfaceC1078k) + "[" + interfaceC1078k.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC1078k)) + "]";
            if (str != null) {
                return str;
            }
            I0(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC1078k.getClass().getSimpleName() + " " + interfaceC1078k.getName();
            if (str2 != null) {
                return str2;
            }
            I0(6);
            throw null;
        }
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
        p087dj.f fVar = this.f6534b;
        if (fVar != null) {
            return fVar;
        }
        I0(2);
        throw null;
    }

    public String toString() {
        return K0(this);
    }

    public InterfaceC1078k a() {
        return this;
    }
}
