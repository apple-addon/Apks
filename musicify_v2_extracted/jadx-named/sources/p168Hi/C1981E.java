package p168Hi;

import dj.C18169h;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p804oj.C21248d;
import p804oj.InterfaceC21250f;

/* JADX INFO: renamed from: Hi.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1981E extends AbstractC2012f {

    /* JADX INFO: renamed from: c */
    public final InterfaceC1138e f6439c;

    /* JADX INFO: renamed from: d */
    public final C21248d f6440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1981E(InterfaceC1138e interfaceC1138e) {
        super(InterfaceC1441g.a.f4468a, C18169h.f58421d);
        if (interfaceC1138e == null) {
            m3285I0(0);
            throw null;
        }
        this.f6439c = interfaceC1138e;
        this.f6440d = new C21248d(interfaceC1138e);
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3285I0(int i10) {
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

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        InterfaceC1138e interfaceC1138e = this.f6439c;
        if (interfaceC1138e != null) {
            return interfaceC1138e;
        }
        m3285I0(2);
        throw null;
    }

    @Override // p106Ei.InterfaceC1127X
    public final InterfaceC21250f getValue() {
        C21248d c21248d = this.f6440d;
        if (c21248d != null) {
            return c21248d;
        }
        m3285I0(1);
        throw null;
    }

    @Override // p168Hi.AbstractC2027s
    public final String toString() {
        return "class " + this.f6439c.getName() + "::this";
    }
}
