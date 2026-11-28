package p903uj;

import dj.C18167f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p085Dj.C0907d;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p738kj.C19955d;
import tj.C23360c;

/* JADX INFO: renamed from: uj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23567b extends AbstractC23575f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC23567b(C23360c c23360c) {
        super(c23360c);
        if (c23360c != null) {
        } else {
            m29906o(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m29906o(int i10) {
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

    @Override // p903uj.AbstractC23585k
    /* JADX INFO: renamed from: f */
    public final boolean mo3343f(InterfaceC1144h interfaceC1144h) {
        boolean z10;
        if (interfaceC1144h instanceof InterfaceC1138e) {
            InterfaceC1138e first = mo1235d();
            C19981l.m26525g(first, "first");
            if (!C19981l.m26521c(first.getName(), interfaceC1144h.getName())) {
                z10 = false;
                break;
            }
            InterfaceC1150k interfaceC1150kMo1223d = first.mo1223d();
            InterfaceC1150k interfaceC1150kMo1223d2 = interfaceC1144h.mo1223d();
            while (true) {
                if (interfaceC1150kMo1223d != null && interfaceC1150kMo1223d2 != null) {
                    if (!(interfaceC1150kMo1223d instanceof InterfaceC1108D)) {
                        if (!(interfaceC1150kMo1223d2 instanceof InterfaceC1108D)) {
                            if (interfaceC1150kMo1223d instanceof InterfaceC1113I) {
                                if (!(interfaceC1150kMo1223d2 instanceof InterfaceC1113I) || !C19981l.m26521c(((InterfaceC1113I) interfaceC1150kMo1223d).mo1823c(), ((InterfaceC1113I) interfaceC1150kMo1223d2).mo1823c())) {
                                    break;
                                }
                            } else if (!(interfaceC1150kMo1223d2 instanceof InterfaceC1113I) && C19981l.m26521c(interfaceC1150kMo1223d.getName(), interfaceC1150kMo1223d2.getName())) {
                                interfaceC1150kMo1223d = interfaceC1150kMo1223d.mo1223d();
                                interfaceC1150kMo1223d2 = interfaceC1150kMo1223d2.mo1223d();
                            }
                        }
                        z10 = false;
                        break;
                    }
                    z10 = interfaceC1150kMo1223d2 instanceof InterfaceC1108D;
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

    @Override // p903uj.AbstractC23575f
    /* JADX INFO: renamed from: h */
    public final AbstractC23607z mo3344h() {
        InterfaceC1138e interfaceC1138eMo1235d = mo1235d();
        if (interfaceC1138eMo1235d == null) {
            AbstractC0422m.m765a(107);
            throw null;
        }
        C18167f c18167f = AbstractC0422m.f1448e;
        if (AbstractC0422m.m766b(interfaceC1138eMo1235d, C0428s.a.f1508a) || AbstractC0422m.m766b(interfaceC1138eMo1235d, C0428s.a.f1510b)) {
            return null;
        }
        return mo3338j().m773e();
    }

    @Override // p903uj.AbstractC23575f
    /* JADX INFO: renamed from: i */
    public final Collection<AbstractC23607z> mo29907i(boolean z10) {
        InterfaceC1150k interfaceC1150kMo1223d = mo1235d().mo1223d();
        if (!(interfaceC1150kMo1223d instanceof InterfaceC1138e)) {
            List list = Collections.EMPTY_LIST;
            if (list != null) {
                return list;
            }
            m29906o(3);
            throw null;
        }
        C0907d c0907d = new C0907d();
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d;
        c0907d.add(interfaceC1138e.mo1865m());
        InterfaceC1138e interfaceC1138eMo1229k0 = interfaceC1138e.mo1229k0();
        if (z10 && interfaceC1138eMo1229k0 != null) {
            c0907d.add(interfaceC1138eMo1229k0.mo1865m());
        }
        return c0907d;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        AbstractC0422m abstractC0422mM26451e = C19955d.m26451e(mo1235d());
        if (abstractC0422mM26451e != null) {
            return abstractC0422mM26451e;
        }
        m29906o(1);
        throw null;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC1138e mo1235d();
}
