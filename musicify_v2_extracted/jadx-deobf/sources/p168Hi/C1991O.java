package p168Hi;

import dj.C18167f;
import java.util.ArrayList;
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
import p127Fi.InterfaceC1441g;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.C23583j;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23843g;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1991O extends AbstractC2024p {

    /* JADX INFO: renamed from: g */
    public final EnumC1140f f6470g;

    /* JADX INFO: renamed from: h */
    public EnumC1106B f6471h;

    /* JADX INFO: renamed from: j */
    public C1162q.h f6472j;

    /* JADX INFO: renamed from: k */
    public C23583j f6473k;

    /* JADX INFO: renamed from: l */
    public ArrayList f6474l;

    /* JADX INFO: renamed from: x */
    public final ArrayList f6475x;

    /* JADX INFO: renamed from: y */
    public final C23360c.a f6476y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1991O(C2029u c2029u, EnumC1140f enumC1140f, C18167f c18167f, C23360c.a aVar) {
        InterfaceC1133b0.a aVar2 = InterfaceC1133b0.f3439a;
        if (enumC1140f == null) {
            m3291u(1);
            throw null;
        }
        if (aVar == null) {
            m3291u(4);
            throw null;
        }
        super(aVar, c2029u, c18167f, aVar2);
        this.f6475x = new ArrayList();
        this.f6476y = aVar;
        this.f6470g = enumC1140f;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3291u(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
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
        return null;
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
    public final Collection mo1224f() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m3291u(13);
        throw null;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return InterfaceC1441g.a.f4468a;
    }

    @Override // p106Ei.InterfaceC1138e
    public final EnumC1140f getKind() {
        EnumC1140f enumC1140f = this.f6470g;
        if (enumC1140f != null) {
            return enumC1140f;
        }
        m3291u(8);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        C1162q.h hVar = this.f6472j;
        if (hVar != null) {
            return hVar;
        }
        m3291u(10);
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
        C23583j c23583j = this.f6473k;
        if (c23583j != null) {
            return c23583j;
        }
        m3291u(11);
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
        m3291u(18);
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
        ArrayList arrayList = this.f6474l;
        if (arrayList != null) {
            return arrayList;
        }
        m3291u(15);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106B = this.f6471h;
        if (enumC1106B != null) {
            return enumC1106B;
        }
        m3291u(7);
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
            m3291u(16);
            throw null;
        }
        InterfaceC20897l.b bVar = InterfaceC20897l.b.f67795b;
        if (bVar != null) {
            return bVar;
        }
        m3291u(17);
        throw null;
    }

    public final String toString() {
        return AbstractC2027s.m3356K0(this);
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: z */
    public final Collection<InterfaceC1138e> mo1234z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3291u(19);
        throw null;
    }
}
