package Hi;

import Ei.InterfaceC1078k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends AbstractC1207f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1078k f6463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Aj.C f6464d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(InterfaceC1078k interfaceC1078k, Aj.C c10, Fi.g gVar) {
        this(interfaceC1078k, c10, gVar, p087dj.h.f56912d);
        if (interfaceC1078k == null) {
            I0(0);
            throw null;
        }
        if (gVar != null) {
        } else {
            I0(2);
            throw null;
        }
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        InterfaceC1078k interfaceC1078k = this.f6463c;
        if (interfaceC1078k != null) {
            return interfaceC1078k;
        }
        I0(8);
        throw null;
    }

    @Override // Ei.X
    public final p309oj.f getValue() {
        Aj.C c10 = this.f6464d;
        if (c10 != null) {
            return c10;
        }
        I0(7);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(InterfaceC1078k interfaceC1078k, Aj.C c10, Fi.g gVar, p087dj.f fVar) {
        super(gVar, fVar);
        if (interfaceC1078k == null) {
            I0(3);
            throw null;
        }
        if (gVar == null) {
            I0(5);
            throw null;
        }
        if (fVar != null) {
            this.f6463c = interfaceC1078k;
            this.f6464d = c10;
            return;
        }
        I0(6);
        throw null;
    }
}
