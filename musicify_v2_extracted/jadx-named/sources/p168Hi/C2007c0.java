package p168Hi;

import dj.C18167f;
import java.util.ArrayList;
import java.util.List;
import p106Ei.InterfaceC1139e0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p649g1.C18623c;
import p659gj.C18789h;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import tj.C23360c;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: Hi.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2007c0 extends AbstractC2022n {

    /* JADX INFO: renamed from: l */
    public final ArrayList f6543l;

    /* JADX INFO: renamed from: x */
    public boolean f6544x;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2007c0(InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, boolean z10, EnumC23596p0 enumC23596p0, C18167f c18167f, int i10, InterfaceC23369l interfaceC23369l) {
        InterfaceC1139e0.a aVar = InterfaceC1139e0.a.f3444a;
        if (interfaceC1150k == null) {
            m3324I0(19);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3324I0(20);
            throw null;
        }
        if (enumC23596p0 == null) {
            m3324I0(21);
            throw null;
        }
        if (c18167f == null) {
            m3324I0(22);
            throw null;
        }
        if (interfaceC23369l == null) {
            m3324I0(25);
            throw null;
        }
        super(interfaceC23369l, interfaceC1150k, interfaceC1441g, c18167f, enumC23596p0, z10, i10, aVar);
        this.f6543l = new ArrayList(1);
        this.f6544x = false;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3324I0(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: P0 */
    public static C2007c0 m3325P0(InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, boolean z10, EnumC23596p0 enumC23596p0, C18167f c18167f, int i10, InterfaceC23369l interfaceC23369l) {
        if (interfaceC1150k == null) {
            m3324I0(6);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3324I0(7);
            throw null;
        }
        if (enumC23596p0 == null) {
            m3324I0(8);
            throw null;
        }
        if (c18167f == null) {
            m3324I0(9);
            throw null;
        }
        if (interfaceC23369l != null) {
            return new C2007c0(interfaceC1150k, interfaceC1441g, z10, enumC23596p0, c18167f, i10, interfaceC23369l);
        }
        m3324I0(11);
        throw null;
    }

    /* JADX INFO: renamed from: Q0 */
    public static C2007c0 m3326Q0(AbstractC2008d abstractC2008d, EnumC23596p0 enumC23596p0, C18167f c18167f, int i10, C23360c c23360c) {
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        if (abstractC2008d == null) {
            m3324I0(0);
            throw null;
        }
        if (enumC23596p0 == null) {
            m3324I0(2);
            throw null;
        }
        if (c23360c == null) {
            m3324I0(4);
            throw null;
        }
        C2007c0 c2007c0M3325P0 = m3325P0(abstractC2008d, c25963a, false, enumC23596p0, c18167f, i10, c23360c);
        AbstractC23547H abstractC23547HM782n = C19955d.m26451e(abstractC2008d).m782n();
        if (c2007c0M3325P0.f6544x) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + c2007c0M3325P0.m3329R0());
        }
        if (!C18623c.m24757l(abstractC23547HM782n)) {
            c2007c0M3325P0.f6543l.add(abstractC23547HM782n);
        }
        if (!c2007c0M3325P0.f6544x) {
            c2007c0M3325P0.f6544x = true;
            return c2007c0M3325P0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + c2007c0M3325P0.m3329R0());
    }

    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: N0 */
    public final void mo3327N0(AbstractC23607z abstractC23607z) {
        if (abstractC23607z != null) {
            return;
        }
        m3324I0(27);
        throw null;
    }

    @Override // p168Hi.AbstractC2022n
    /* JADX INFO: renamed from: O0 */
    public final List<AbstractC23607z> mo3328O0() {
        if (!this.f6544x) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + m3329R0());
        }
        ArrayList arrayList = this.f6543l;
        if (arrayList != null) {
            return arrayList;
        }
        m3324I0(28);
        throw null;
    }

    /* JADX INFO: renamed from: R0 */
    public final String m3329R0() {
        return getName() + " declared in " + C18789h.m24931g(mo1223d());
    }
}
