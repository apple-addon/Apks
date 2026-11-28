package p168Hi;

import dj.C18167f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Hi.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1999X extends AbstractC1980D implements InterfaceC1131a0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1999X(InterfaceC1150k interfaceC1150k, InterfaceC1131a0 interfaceC1131a0, InterfaceC1441g interfaceC1441g, C18167f c18167f, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        super(aVar, interfaceC1150k, interfaceC1131a0, interfaceC1133b0, interfaceC1441g, c18167f);
        if (interfaceC1150k == null) {
            m3312I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3312I0(1);
            throw null;
        }
        if (c18167f == null) {
            m3312I0(2);
            throw null;
        }
        if (aVar == null) {
            m3312I0(3);
            throw null;
        }
        if (interfaceC1133b0 != null) {
        } else {
            m3312I0(4);
            throw null;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3312I0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: X0 */
    public static C1999X m3313X0(InterfaceC1138e interfaceC1138e, C18167f c18167f, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        if (interfaceC1138e == null) {
            m3312I0(5);
            throw null;
        }
        if (c18167f == null) {
            m3312I0(7);
            throw null;
        }
        if (aVar == null) {
            m3312I0(8);
            throw null;
        }
        if (interfaceC1133b0 != null) {
            return new C1999X(interfaceC1138e, null, c25963a, c18167f, aVar, interfaceC1133b0);
        }
        m3312I0(9);
        throw null;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: F0 */
    public InterfaceC1168v.a<? extends InterfaceC1131a0> mo1969F0() {
        return m3279R0(C23586k0.f78817b);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public AbstractC1980D mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        if (interfaceC1150k == null) {
            m3312I0(25);
            throw null;
        }
        if (aVar == null) {
            m3312I0(26);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3312I0(27);
            throw null;
        }
        InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) interfaceC1168v;
        if (c18167f == null) {
            c18167f = getName();
        }
        return new C1999X(interfaceC1150k, interfaceC1131a0, interfaceC1441g, c18167f, aVar, interfaceC1133b0);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1131a0 mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        return (InterfaceC1131a0) super.mo1860E(interfaceC1138e, enumC1106B, abstractC1160p, aVar);
    }

    @Override // p168Hi.AbstractC1980D, p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1131a0 mo1846a() {
        InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) super.mo1846a();
        if (interfaceC1131a0 != null) {
            return interfaceC1131a0;
        }
        m3312I0(24);
        throw null;
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final C1999X mo3278Q0(C1998W c1998w, InterfaceC1127X interfaceC1127X, List list, List list2, List list3, AbstractC23607z abstractC23607z, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r) {
        if (list == null) {
            m3312I0(14);
            throw null;
        }
        if (list2 == null) {
            m3312I0(15);
            throw null;
        }
        if (list3 == null) {
            m3312I0(16);
            throw null;
        }
        if (abstractC1164r != null) {
            return mo3317a1(c1998w, interfaceC1127X, list, list2, list3, abstractC23607z, enumC1106B, abstractC1164r, null);
        }
        m3312I0(17);
        throw null;
    }

    /* JADX INFO: renamed from: a1 */
    public C1999X mo3317a1(C1998W c1998w, InterfaceC1127X interfaceC1127X, List list, List list2, List list3, AbstractC23607z abstractC23607z, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, Map map) {
        if (list == null) {
            m3312I0(19);
            throw null;
        }
        if (list2 == null) {
            m3312I0(20);
            throw null;
        }
        if (list3 == null) {
            m3312I0(21);
            throw null;
        }
        if (abstractC1164r == null) {
            m3312I0(22);
            throw null;
        }
        super.mo3278Q0(c1998w, interfaceC1127X, list, list2, list3, abstractC23607z, enumC1106B, abstractC1164r);
        if (map != null && !map.isEmpty()) {
            this.f6407f0 = new LinkedHashMap(map);
        }
        return this;
    }
}
