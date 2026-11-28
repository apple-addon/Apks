package p168Hi;

import dj.C18167f;
import dj.C18169h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Hi.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2023o extends AbstractC1980D implements InterfaceC1136d {

    /* JADX INFO: renamed from: g0 */
    public final boolean f6587g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2023o(InterfaceC1138e interfaceC1138e, InterfaceC1148j interfaceC1148j, InterfaceC1441g interfaceC1441g, boolean z10, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        super(aVar, interfaceC1138e, interfaceC1148j, interfaceC1133b0, interfaceC1441g, C18169h.f58422e);
        if (interfaceC1138e == null) {
            m3347I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3347I0(1);
            throw null;
        }
        if (aVar == null) {
            m3347I0(2);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3347I0(3);
            throw null;
        }
        this.f6587g0 = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3347I0(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: C0 */
    public final void mo1859C0(Collection<? extends InterfaceC1132b> collection) {
        if (collection != null) {
            return;
        }
        m3347I0(22);
        throw null;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1902n(this, d10);
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: E */
    public final InterfaceC1132b mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        return (InterfaceC1136d) super.mo1860E(interfaceC1138e, enumC1106B, abstractC1160p, aVar);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: M0 */
    public final InterfaceC1168v mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        return (InterfaceC1136d) super.mo1860E(interfaceC1138e, enumC1106B, abstractC1160p, aVar);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C2023o mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        if (interfaceC1150k == null) {
            m3347I0(23);
            throw null;
        }
        if (aVar == null) {
            m3347I0(24);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3347I0(25);
            throw null;
        }
        InterfaceC1132b.a aVar2 = InterfaceC1132b.a.DECLARATION;
        if (aVar == aVar2 || aVar == InterfaceC1132b.a.SYNTHESIZED) {
            return new C2023o((InterfaceC1138e) interfaceC1150k, this, interfaceC1441g, this.f6587g0, aVar2, interfaceC1133b0);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1150k + "\nkind: " + aVar);
    }

    @Override // p168Hi.AbstractC2028t, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1138e mo1223d() {
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) super.mo1223d();
        if (interfaceC1138e != null) {
            return interfaceC1138e;
        }
        m3347I0(17);
        throw null;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m3350Y0(List list, AbstractC1164r abstractC1164r) {
        if (list == null) {
            m3347I0(13);
            throw null;
        }
        if (abstractC1164r != null) {
            m3351Z0(list, abstractC1164r, mo1223d().mo1230n());
        } else {
            m3347I0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX INFO: renamed from: Z0 */
    public final void m3351Z0(List list, AbstractC1164r abstractC1164r, List list2) {
        InterfaceC1127X interfaceC1127XMo1867H0;
        List<InterfaceC1127X> listMo1871Y;
        if (list == null) {
            m3347I0(10);
            throw null;
        }
        if (abstractC1164r == null) {
            m3347I0(11);
            throw null;
        }
        if (list2 == null) {
            m3347I0(12);
            throw null;
        }
        InterfaceC1138e interfaceC1138eMo1223d = mo1223d();
        if (interfaceC1138eMo1223d.mo1216A()) {
            InterfaceC1150k interfaceC1150kMo1223d = interfaceC1138eMo1223d.mo1223d();
            if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
                interfaceC1127XMo1867H0 = ((InterfaceC1138e) interfaceC1150kMo1223d).mo1867H0();
            } else {
                interfaceC1127XMo1867H0 = null;
            }
        } else {
            interfaceC1127XMo1867H0 = null;
        }
        InterfaceC1138e interfaceC1138eMo1223d2 = mo1223d();
        if (interfaceC1138eMo1223d2.mo1871Y().isEmpty()) {
            listMo1871Y = Collections.EMPTY_LIST;
            if (listMo1871Y == null) {
                m3347I0(16);
                throw null;
            }
        } else {
            listMo1871Y = interfaceC1138eMo1223d2.mo1871Y();
            if (listMo1871Y == null) {
                m3347I0(15);
                throw null;
            }
        }
        mo3278Q0(null, interfaceC1127XMo1867H0, listMo1871Y, list2, list, null, EnumC1106B.FINAL, abstractC1164r);
    }

    @Override // p106Ei.InterfaceC1148j
    /* JADX INFO: renamed from: a0 */
    public final boolean mo1877a0() {
        return this.f6587g0;
    }

    @Override // p106Ei.InterfaceC1148j
    /* JADX INFO: renamed from: b0 */
    public final InterfaceC1138e mo1878b0() {
        InterfaceC1138e interfaceC1138eMo1223d = mo1223d();
        if (interfaceC1138eMo1223d != null) {
            return interfaceC1138eMo1223d;
        }
        m3347I0(18);
        throw null;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1132b, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<? extends InterfaceC1168v> mo1857k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m3347I0(21);
        throw null;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v, p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1136d mo1847b(C23586k0 c23586k0) {
        if (c23586k0 != null) {
            return (InterfaceC1136d) super.mo1847b(c23586k0);
        }
        m3347I0(20);
        throw null;
    }

    @Override // p168Hi.AbstractC1980D, p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1136d mo1846a() {
        InterfaceC1136d interfaceC1136d = (InterfaceC1136d) super.mo1846a();
        if (interfaceC1136d != null) {
            return interfaceC1136d;
        }
        m3347I0(19);
        throw null;
    }
}
