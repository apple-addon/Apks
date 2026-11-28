package Hi;

import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.l0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p426uj.C6318j;

/* JADX INFO: renamed from: Hi.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1218q extends AbstractC1217p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.B f6527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EnumC1073f f6528h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C6318j f6529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p288nj.l f6530k;
    public Set<InterfaceC1071d> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C1216o f6531x;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1218q(InterfaceC1078k interfaceC1078k, p087dj.f fVar, Ei.B b10, EnumC1073f enumC1073f, Collection collection, p408tj.c cVar) {
        Ei.b0.a aVar = Ei.b0.f3431a;
        if (interfaceC1078k == null) {
            u(0);
            throw null;
        }
        if (fVar == null) {
            u(1);
            throw null;
        }
        if (b10 == null) {
            u(2);
            throw null;
        }
        if (enumC1073f == null) {
            u(3);
            throw null;
        }
        if (cVar == null) {
            u(6);
            throw null;
        }
        super(cVar, interfaceC1078k, fVar, aVar);
        this.f6527g = b10;
        this.f6528h = enumC1073f;
        this.f6529j = new C6318j(this, Collections.EMPTY_LIST, collection, cVar);
    }

    public static /* synthetic */ void u(int i10) {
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

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1071d F() {
        return this.f6531x;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final l0<p426uj.H> T() {
        return null;
    }

    public final void U(p288nj.l lVar, Set set, C1216o c1216o) {
        if (lVar == null) {
            u(7);
            throw null;
        }
        this.f6530k = lVar;
        this.l = set;
        this.f6531x = c1216o;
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
    public final Collection<InterfaceC1071d> f() {
        Set<InterfaceC1071d> set = this.l;
        if (set != null) {
            return set;
        }
        u(11);
        throw null;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return Fi.g.a.f4448a;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        EnumC1073f enumC1073f = this.f6528h;
        if (enumC1073f != null) {
            return enumC1073f;
        }
        u(15);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        C1084q.h hVar = C1084q.f3456e;
        if (hVar != null) {
            return hVar;
        }
        u(17);
        throw null;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
        C6318j c6318j = this.f6529j;
        if (c6318j != null) {
            return c6318j;
        }
        u(10);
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
        u(14);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1072e k0() {
        return null;
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final List<Ei.g0> n() {
        List<Ei.g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u(18);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
        Ei.B b10 = this.f6527g;
        if (b10 != null) {
            return b10;
        }
        u(16);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return false;
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g gVar) {
        if (gVar == null) {
            u(12);
            throw null;
        }
        p288nj.l lVar = this.f6530k;
        if (lVar != null) {
            return lVar;
        }
        u(13);
        throw null;
    }

    public String toString() {
        return "class " + getName();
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
