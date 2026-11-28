package p168Hi;

import dj.C18167f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p106Ei.AbstractC1153l0;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.C23583j;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23843g;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2025q extends AbstractC2024p {

    /* JADX INFO: renamed from: g */
    public final EnumC1106B f6590g;

    /* JADX INFO: renamed from: h */
    public final EnumC1140f f6591h;

    /* JADX INFO: renamed from: j */
    public final C23583j f6592j;

    /* JADX INFO: renamed from: k */
    public InterfaceC20897l f6593k;

    /* JADX INFO: renamed from: l */
    public Set<InterfaceC1136d> f6594l;

    /* JADX INFO: renamed from: x */
    public C2023o f6595x;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2025q(InterfaceC1150k interfaceC1150k, C18167f c18167f, EnumC1106B enumC1106B, EnumC1140f enumC1140f, Collection collection, C23360c c23360c) {
        InterfaceC1133b0.a aVar = InterfaceC1133b0.f3439a;
        if (interfaceC1150k == null) {
            m3353u(0);
            throw null;
        }
        if (c18167f == null) {
            m3353u(1);
            throw null;
        }
        if (enumC1106B == null) {
            m3353u(2);
            throw null;
        }
        if (enumC1140f == null) {
            m3353u(3);
            throw null;
        }
        if (c23360c == null) {
            m3353u(6);
            throw null;
        }
        super(c23360c, interfaceC1150k, c18167f, aVar);
        this.f6590g = enumC1106B;
        this.f6591h = enumC1140f;
        this.f6592j = new C23583j(this, Collections.EMPTY_LIST, collection, c23360c);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3353u(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: A */
    public final boolean mo1216A() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: F */
    public final InterfaceC1136d mo1217F() {
        return this.f6595x;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: G0 */
    public final boolean mo1218G0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: T */
    public final AbstractC1153l0<AbstractC23547H> mo1219T() {
        return null;
    }

    /* JADX INFO: renamed from: U */
    public final void m3354U(InterfaceC20897l interfaceC20897l, Set set, C2023o c2023o) {
        if (interfaceC20897l == null) {
            m3353u(7);
            throw null;
        }
        this.f6593k = interfaceC20897l;
        this.f6594l = set;
        this.f6595x = c2023o;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: Z */
    public final boolean mo1221Z() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: c0 */
    public final boolean mo1222c0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1136d> mo1224f() {
        Set<InterfaceC1136d> set = this.f6594l;
        if (set != null) {
            return set;
        }
        m3353u(11);
        throw null;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return InterfaceC1441g.a.f4468a;
    }

    @Override // p106Ei.InterfaceC1138e
    public final EnumC1140f getKind() {
        EnumC1140f enumC1140f = this.f6591h;
        if (enumC1140f != null) {
            return enumC1140f;
        }
        m3353u(15);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        C1162q.h hVar = C1162q.f3464e;
        if (hVar != null) {
            return hVar;
        }
        m3353u(17);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: i */
    public final InterfaceC23563Y mo1227i() {
        C23583j c23583j = this.f6592j;
        if (c23583j != null) {
            return c23583j;
        }
        m3353u(10);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    public final boolean isInline() {
        return false;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: j0 */
    public final InterfaceC20897l mo1228j0() {
        InterfaceC20897l.b bVar = InterfaceC20897l.b.f67795b;
        if (bVar != null) {
            return bVar;
        }
        m3353u(14);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: k0 */
    public final InterfaceC1138e mo1229k0() {
        return null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: n */
    public final List<InterfaceC1143g0> mo1230n() {
        List<InterfaceC1143g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3353u(18);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106B = this.f6590g;
        if (enumC1106B != null) {
            return enumC1106B;
        }
        m3353u(16);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: q */
    public final boolean mo1232q() {
        return false;
    }

    @Override // p168Hi.AbstractC1986J
    /* JADX INFO: renamed from: t */
    public final InterfaceC20897l mo1233t(AbstractC23843g abstractC23843g) {
        if (abstractC23843g == null) {
            m3353u(12);
            throw null;
        }
        InterfaceC20897l interfaceC20897l = this.f6593k;
        if (interfaceC20897l != null) {
            return interfaceC20897l;
        }
        m3353u(13);
        throw null;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: z */
    public final Collection<InterfaceC1138e> mo1234z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3353u(19);
        throw null;
    }
}
