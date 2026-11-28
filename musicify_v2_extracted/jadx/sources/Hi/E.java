package Hi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends AbstractC1207f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1072e f6382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p309oj.d f6383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(InterfaceC1072e interfaceC1072e) {
        super(Fi.g.a.f4448a, p087dj.h.f56912d);
        if (interfaceC1072e == null) {
            I0(0);
            throw null;
        }
        this.f6382c = interfaceC1072e;
        this.f6383d = new p309oj.d(interfaceC1072e);
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        InterfaceC1072e interfaceC1072e = this.f6382c;
        if (interfaceC1072e != null) {
            return interfaceC1072e;
        }
        I0(2);
        throw null;
    }

    @Override // Ei.X
    public final p309oj.f getValue() {
        p309oj.d dVar = this.f6383d;
        if (dVar != null) {
            return dVar;
        }
        I0(1);
        throw null;
    }

    @Override // Hi.AbstractC1219s
    public final String toString() {
        return "class " + this.f6382c.getName() + "::this";
    }
}
