package Hi;

import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.l0;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p426uj.AbstractC6314f;
import p426uj.C6318j;

/* JADX INFO: renamed from: Hi.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1226z extends AbstractC1217p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C6318j f6541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f6542h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p408tj.i<Set<p087dj.f>> f6543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Fi.g f6544k;

    /* JADX INFO: renamed from: Hi.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends p288nj.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p408tj.g<p087dj.f, Collection<? extends Ei.a0>> f6545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p408tj.g<p087dj.f, Collection<? extends Ei.U>> f6546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p408tj.i<Collection<InterfaceC1078k>> f6547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C1226z f6548e;

        public a(C1226z c1226z, p408tj.c cVar) {
            if (cVar == null) {
                h(0);
                throw null;
            }
            this.f6548e = c1226z;
            this.f6545b = cVar.e(new C1222v(this));
            this.f6546c = cVar.e(new C1223w(this));
            this.f6547d = new tj.c.h(cVar, new C1224x(this));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        public static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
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
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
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
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = "name";
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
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

        @Override // p288nj.m, p288nj.l
        public final Set<p087dj.f> a() {
            Set<p087dj.f> setInvoke = this.f6548e.f6543j.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            h(17);
            throw null;
        }

        @Override // p288nj.m, p288nj.l
        public final Collection b(p087dj.f fVar, Mi.c cVar) {
            if (fVar == null) {
                h(1);
                throw null;
            }
            if (cVar != null) {
                return (Collection) ((tj.c.k) this.f6546c).invoke(fVar);
            }
            h(2);
            throw null;
        }

        @Override // p288nj.m, p288nj.l
        public final Set<p087dj.f> c() {
            Set<p087dj.f> setInvoke = this.f6548e.f6543j.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            h(19);
            throw null;
        }

        @Override // p288nj.m, p288nj.o
        public final Collection<InterfaceC1078k> d(p288nj.d dVar, p308oi.l<? super p087dj.f, Boolean> lVar) {
            if (dVar == null) {
                h(13);
                throw null;
            }
            Collection<InterfaceC1078k> collectionInvoke = this.f6547d.invoke();
            if (collectionInvoke != null) {
                return collectionInvoke;
            }
            h(15);
            throw null;
        }

        @Override // p288nj.m, p288nj.l
        public final Set<p087dj.f> e() {
            Set<p087dj.f> set = Collections.EMPTY_SET;
            if (set != null) {
                return set;
            }
            h(18);
            throw null;
        }

        @Override // p288nj.m, p288nj.l
        public final Collection<? extends Ei.a0> f(p087dj.f fVar, Mi.a aVar) {
            if (fVar == null) {
                h(5);
                throw null;
            }
            if (aVar != null) {
                return (Collection) ((tj.c.k) this.f6545b).invoke(fVar);
            }
            h(6);
            throw null;
        }

        public final p288nj.l i() {
            p288nj.l lVarL = ((AbstractC6314f) this.f6548e.i()).b().iterator().next().l();
            if (lVarL != null) {
                return lVarL;
            }
            h(9);
            throw null;
        }

        public final LinkedHashSet j(p087dj.f fVar, Collection collection) {
            if (fVar == null) {
                h(10);
                throw null;
            }
            if (collection == null) {
                h(11);
                throw null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            p151gj.l.f58877e.h(fVar, collection, Collections.EMPTY_SET, this.f6548e, new C1225y(linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1226z(p408tj.c cVar, InterfaceC1072e interfaceC1072e, p426uj.H h3, p087dj.f fVar, p408tj.i iVar, Fi.g gVar, Ei.b0 b0Var) {
        super(cVar, interfaceC1072e, fVar, b0Var);
        if (cVar == null) {
            u(6);
            throw null;
        }
        if (interfaceC1072e == null) {
            u(7);
            throw null;
        }
        if (h3 == null) {
            u(8);
            throw null;
        }
        if (fVar == null) {
            u(9);
            throw null;
        }
        if (iVar == null) {
            u(10);
            throw null;
        }
        if (b0Var == null) {
            u(12);
            throw null;
        }
        this.f6544k = gVar;
        this.f6541g = new C6318j(this, Collections.EMPTY_LIST, Collections.singleton(h3), cVar);
        this.f6542h = new a(this, cVar);
        this.f6543j = iVar;
    }

    public static C1226z U(p408tj.c cVar, InterfaceC1072e interfaceC1072e, p087dj.f fVar, p408tj.i iVar, Fi.g gVar, Ei.b0 b0Var) {
        if (cVar == null) {
            u(0);
            throw null;
        }
        if (interfaceC1072e == null) {
            u(1);
            throw null;
        }
        if (fVar == null) {
            u(2);
            throw null;
        }
        if (iVar == null) {
            u(3);
            throw null;
        }
        if (b0Var != null) {
            return new C1226z(cVar, interfaceC1072e, interfaceC1072e.m(), fVar, iVar, gVar, b0Var);
        }
        u(5);
        throw null;
    }

    public static /* synthetic */ void u(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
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
    public final Collection<InterfaceC1071d> f() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u(16);
        throw null;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        Fi.g gVar = this.f6544k;
        if (gVar != null) {
            return gVar;
        }
        u(21);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        EnumC1073f enumC1073f = EnumC1073f.ENUM_ENTRY;
        if (enumC1073f != null) {
            return enumC1073f;
        }
        u(18);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        C1084q.h hVar = C1084q.f3456e;
        if (hVar != null) {
            return hVar;
        }
        u(20);
        throw null;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
        C6318j c6318j = this.f6541g;
        if (c6318j != null) {
            return c6318j;
        }
        u(17);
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
        u(15);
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
        u(22);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
        Ei.B b10 = Ei.B.FINAL;
        if (b10 != null) {
            return b10;
        }
        u(19);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return false;
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g gVar) {
        if (gVar == null) {
            u(13);
            throw null;
        }
        a aVar = this.f6542h;
        if (aVar != null) {
            return aVar;
        }
        u(14);
        throw null;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1072e> z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u(23);
        throw null;
    }
}
