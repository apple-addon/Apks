package Hi;

import Ei.InterfaceC1078k;

/* JADX INFO: renamed from: Hi.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1217p extends AbstractC1205d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1078k f6525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ei.b0 f6526f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1217p(p408tj.c cVar, InterfaceC1078k interfaceC1078k, p087dj.f fVar, Ei.b0 b0Var) {
        super(cVar, fVar);
        if (cVar == null) {
            u(0);
            throw null;
        }
        if (interfaceC1078k == null) {
            u(1);
            throw null;
        }
        if (fVar == null) {
            u(2);
            throw null;
        }
        if (b0Var == null) {
            u(3);
            throw null;
        }
        this.f6525e = interfaceC1078k;
        this.f6526f = b0Var;
    }

    public static /* synthetic */ void u(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        InterfaceC1078k interfaceC1078k = this.f6525e;
        if (interfaceC1078k != null) {
            return interfaceC1078k;
        }
        u(4);
        throw null;
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
        Ei.b0 b0Var = this.f6526f;
        if (b0Var != null) {
            return b0Var;
        }
        u(5);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }
}
