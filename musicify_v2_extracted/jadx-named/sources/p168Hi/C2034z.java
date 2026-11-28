package p168Hi;

import dj.C18167f;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p106Ei.AbstractC1153l0;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p659gj.C18793l;
import p782nj.AbstractC20898m;
import p782nj.C20889d;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23575f;
import p903uj.C23583j;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23843g;
import tj.C23360c;
import tj.InterfaceC23364g;
import tj.InterfaceC23366i;

/* JADX INFO: renamed from: Hi.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2034z extends AbstractC2024p {

    /* JADX INFO: renamed from: g */
    public final C23583j f6605g;

    /* JADX INFO: renamed from: h */
    public final a f6606h;

    /* JADX INFO: renamed from: j */
    public final InterfaceC23366i<Set<C18167f>> f6607j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC1441g f6608k;

    /* JADX INFO: renamed from: Hi.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC20898m {

        /* JADX INFO: renamed from: b */
        public final InterfaceC23364g<C18167f, Collection<? extends InterfaceC1131a0>> f6609b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC23364g<C18167f, Collection<? extends InterfaceC1124U>> f6610c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC23366i<Collection<InterfaceC1150k>> f6611d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2034z f6612e;

        public a(C2034z c2034z, C23360c c23360c) {
            if (c23360c == null) {
                m3363h(0);
                throw null;
            }
            this.f6612e = c2034z;
            this.f6609b = c23360c.m29658e(new C2030v(this));
            this.f6610c = c23360c.m29658e(new C2031w(this));
            this.f6611d = new C23360c.h(c23360c, new C2032x(this));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m3363h(int i10) {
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

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: a */
        public final Set<C18167f> mo3364a() {
            Set<C18167f> setInvoke = this.f6612e.f6607j.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            m3363h(17);
            throw null;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: b */
        public final Collection mo3365b(C18167f c18167f, EnumC3767c enumC3767c) {
            if (c18167f == null) {
                m3363h(1);
                throw null;
            }
            if (enumC3767c != null) {
                return (Collection) ((C23360c.k) this.f6610c).invoke(c18167f);
            }
            m3363h(2);
            throw null;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: c */
        public final Set<C18167f> mo3366c() {
            Set<C18167f> setInvoke = this.f6612e.f6607j.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            m3363h(19);
            throw null;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
        /* JADX INFO: renamed from: d */
        public final Collection<InterfaceC1150k> mo3318d(C20889d c20889d, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
            if (c20889d == null) {
                m3363h(13);
                throw null;
            }
            Collection<InterfaceC1150k> collectionInvoke = this.f6611d.invoke();
            if (collectionInvoke != null) {
                return collectionInvoke;
            }
            m3363h(15);
            throw null;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: e */
        public final Set<C18167f> mo3319e() {
            Set<C18167f> set = Collections.EMPTY_SET;
            if (set != null) {
                return set;
            }
            m3363h(18);
            throw null;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: f */
        public final Collection<? extends InterfaceC1131a0> mo3367f(C18167f c18167f, InterfaceC3765a interfaceC3765a) {
            if (c18167f == null) {
                m3363h(5);
                throw null;
            }
            if (interfaceC3765a != null) {
                return (Collection) ((C23360c.k) this.f6609b).invoke(c18167f);
            }
            m3363h(6);
            throw null;
        }

        /* JADX INFO: renamed from: i */
        public final InterfaceC20897l m3368i() {
            InterfaceC20897l interfaceC20897lMo8499l = ((AbstractC23575f) this.f6612e.mo1227i()).mo3337b().iterator().next().mo8499l();
            if (interfaceC20897lMo8499l != null) {
                return interfaceC20897lMo8499l;
            }
            m3363h(9);
            throw null;
        }

        /* JADX INFO: renamed from: j */
        public final LinkedHashSet m3369j(C18167f c18167f, Collection collection) {
            if (c18167f == null) {
                m3363h(10);
                throw null;
            }
            if (collection == null) {
                m3363h(11);
                throw null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C18793l.f60437e.m24970h(c18167f, collection, Collections.EMPTY_SET, this.f6612e, new C2033y(linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2034z(C23360c c23360c, InterfaceC1138e interfaceC1138e, AbstractC23547H abstractC23547H, C18167f c18167f, InterfaceC23366i interfaceC23366i, InterfaceC1441g interfaceC1441g, InterfaceC1133b0 interfaceC1133b0) {
        super(c23360c, interfaceC1138e, c18167f, interfaceC1133b0);
        if (c23360c == null) {
            m3362u(6);
            throw null;
        }
        if (interfaceC1138e == null) {
            m3362u(7);
            throw null;
        }
        if (abstractC23547H == null) {
            m3362u(8);
            throw null;
        }
        if (c18167f == null) {
            m3362u(9);
            throw null;
        }
        if (interfaceC23366i == null) {
            m3362u(10);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3362u(12);
            throw null;
        }
        this.f6608k = interfaceC1441g;
        this.f6605g = new C23583j(this, Collections.EMPTY_LIST, Collections.singleton(abstractC23547H), c23360c);
        this.f6606h = new a(this, c23360c);
        this.f6607j = interfaceC23366i;
    }

    /* JADX INFO: renamed from: U */
    public static C2034z m3361U(C23360c c23360c, InterfaceC1138e interfaceC1138e, C18167f c18167f, InterfaceC23366i interfaceC23366i, InterfaceC1441g interfaceC1441g, InterfaceC1133b0 interfaceC1133b0) {
        if (c23360c == null) {
            m3362u(0);
            throw null;
        }
        if (interfaceC1138e == null) {
            m3362u(1);
            throw null;
        }
        if (c18167f == null) {
            m3362u(2);
            throw null;
        }
        if (interfaceC23366i == null) {
            m3362u(3);
            throw null;
        }
        if (interfaceC1133b0 != null) {
            return new C2034z(c23360c, interfaceC1138e, interfaceC1138e.mo1865m(), c18167f, interfaceC23366i, interfaceC1441g, interfaceC1133b0);
        }
        m3362u(5);
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3362u(int i10) {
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
    public final Collection<InterfaceC1136d> mo1224f() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3362u(16);
        throw null;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        InterfaceC1441g interfaceC1441g = this.f6608k;
        if (interfaceC1441g != null) {
            return interfaceC1441g;
        }
        m3362u(21);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    public final EnumC1140f getKind() {
        EnumC1140f enumC1140f = EnumC1140f.ENUM_ENTRY;
        if (enumC1140f != null) {
            return enumC1140f;
        }
        m3362u(18);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        C1162q.h hVar = C1162q.f3464e;
        if (hVar != null) {
            return hVar;
        }
        m3362u(20);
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
        C23583j c23583j = this.f6605g;
        if (c23583j != null) {
            return c23583j;
        }
        m3362u(17);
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
        m3362u(15);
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
        m3362u(22);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106B = EnumC1106B.FINAL;
        if (enumC1106B != null) {
            return enumC1106B;
        }
        m3362u(19);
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
            m3362u(13);
            throw null;
        }
        a aVar = this.f6606h;
        if (aVar != null) {
            return aVar;
        }
        m3362u(14);
        throw null;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: z */
    public final Collection<InterfaceC1138e> mo1234z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3362u(23);
        throw null;
    }
}
