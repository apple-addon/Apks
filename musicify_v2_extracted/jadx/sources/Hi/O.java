package Hi;

import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.l0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p426uj.C6318j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends AbstractC1217p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC1073f f6412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ei.B f6413h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1084q.h f6414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C6318j f6415k;
    public ArrayList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f6416x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final tj.c.a f6417y;

    /* JADX WARN: Illegal instructions before constructor call */
    public O(C1221u c1221u, EnumC1073f enumC1073f, p087dj.f fVar, tj.c.a aVar) {
        Ei.b0.a aVar2 = Ei.b0.f3431a;
        if (enumC1073f == null) {
            u(1);
            throw null;
        }
        if (aVar == null) {
            u(4);
            throw null;
        }
        super(aVar, c1221u, fVar, aVar2);
        this.f6416x = new ArrayList();
        this.f6417y = aVar;
        this.f6412g = enumC1073f;
    }

    public static /* synthetic */ void u(int i10) {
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

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1071d F() {
        return null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final l0<p426uj.H> T() {
        return null;
    }

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final Collection f() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        u(13);
        throw null;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return Fi.g.a.f4448a;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        EnumC1073f enumC1073f = this.f6412g;
        if (enumC1073f != null) {
            return enumC1073f;
        }
        u(8);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        C1084q.h hVar = this.f6414j;
        if (hVar != null) {
            return hVar;
        }
        u(10);
        throw null;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
        C6318j c6318j = this.f6415k;
        if (c6318j != null) {
            return c6318j;
        }
        u(11);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
        nj.l.b bVar = nj.l.b.f66134b;
        if (bVar != null) {
            return bVar;
        }
        u(18);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1072e k0() {
        return null;
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final List<Ei.g0> n() {
        ArrayList arrayList = this.l;
        if (arrayList != null) {
            return arrayList;
        }
        u(15);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
        Ei.B b10 = this.f6413h;
        if (b10 != null) {
            return b10;
        }
        u(7);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return false;
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g gVar) {
        if (gVar == null) {
            u(16);
            throw null;
        }
        nj.l.b bVar = nj.l.b.f66134b;
        if (bVar != null) {
            return bVar;
        }
        u(17);
        throw null;
    }

    public final String toString() {
        return AbstractC1219s.K0(this);
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1072e> z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u(19);
        throw null;
    }
}
