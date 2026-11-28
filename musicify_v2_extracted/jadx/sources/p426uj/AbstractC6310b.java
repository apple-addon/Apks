package p426uj;

import Bi.m;
import Bi.s;
import Dj.d;
import Ei.D;
import Ei.I;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.l;
import p087dj.f;
import p408tj.c;

/* JADX INFO: renamed from: uj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6310b extends AbstractC6314f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6310b(c cVar) {
        super(cVar);
        if (cVar != null) {
        } else {
            o(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public static /* synthetic */ void o(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p426uj.AbstractC6319k
    public final boolean f(InterfaceC1075h interfaceC1075h) {
        boolean z10;
        if (interfaceC1075h instanceof InterfaceC1072e) {
            InterfaceC1072e first = d();
            l.g(first, "first");
            if (!l.c(first.getName(), interfaceC1075h.getName())) {
                z10 = false;
                break;
            }
            InterfaceC1078k interfaceC1078kD = first.d();
            InterfaceC1078k interfaceC1078kD2 = interfaceC1075h.d();
            while (true) {
                if (interfaceC1078kD != null && interfaceC1078kD2 != null) {
                    if (!(interfaceC1078kD instanceof D)) {
                        if (!(interfaceC1078kD2 instanceof D)) {
                            if (interfaceC1078kD instanceof I) {
                                if (!(interfaceC1078kD2 instanceof I) || !l.c(((I) interfaceC1078kD).c(), ((I) interfaceC1078kD2).c())) {
                                    break;
                                }
                            } else if (!(interfaceC1078kD2 instanceof I) && l.c(interfaceC1078kD.getName(), interfaceC1078kD2.getName())) {
                                interfaceC1078kD = interfaceC1078kD.d();
                                interfaceC1078kD2 = interfaceC1078kD2.d();
                            }
                        }
                        z10 = false;
                        break;
                    }
                    z10 = interfaceC1078kD2 instanceof D;
                    break;
                }
                z10 = true;
                break;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // p426uj.AbstractC6314f
    public final AbstractC6333z h() {
        InterfaceC1072e interfaceC1072eD = d();
        if (interfaceC1072eD == null) {
            m.a(107);
            throw null;
        }
        f fVar = m.f1460e;
        if (m.b(interfaceC1072eD, s.a.f1519a) || m.b(interfaceC1072eD, s.a.f1521b)) {
            return null;
        }
        return j().e();
    }

    @Override // p426uj.AbstractC6314f
    public final Collection<AbstractC6333z> i(boolean z10) {
        InterfaceC1078k interfaceC1078kD = d().d();
        if (!(interfaceC1078kD instanceof InterfaceC1072e)) {
            List list = Collections.EMPTY_LIST;
            if (list != null) {
                return list;
            }
            o(3);
            throw null;
        }
        d dVar = new d();
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1078kD;
        dVar.add(interfaceC1072e.m());
        InterfaceC1072e interfaceC1072eK0 = interfaceC1072e.k0();
        if (z10 && interfaceC1072eK0 != null) {
            dVar.add(interfaceC1072eK0.m());
        }
        return dVar;
    }

    @Override // p426uj.Y
    public final m j() {
        m mVarE = p232kj.d.e(d());
        if (mVarE != null) {
            return mVarE;
        }
        o(1);
        throw null;
    }

    @Override // p426uj.Y
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC1072e d();
}
