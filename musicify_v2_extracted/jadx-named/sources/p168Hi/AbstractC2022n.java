package p168Hi;

import dj.C18167f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1139e0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1156n;
import p127Fi.InterfaceC1441g;
import p659gj.C18785d;
import p659gj.C18787f;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23575f;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import tj.InterfaceC23366i;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: Hi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2022n extends AbstractC2028t implements InterfaceC1143g0 {

    /* JADX INFO: renamed from: e */
    public final EnumC23596p0 f6579e;

    /* JADX INFO: renamed from: f */
    public final boolean f6580f;

    /* JADX INFO: renamed from: g */
    public final int f6581g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC23366i<InterfaceC23563Y> f6582h;

    /* JADX INFO: renamed from: j */
    public final InterfaceC23366i<AbstractC23547H> f6583j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC23369l f6584k;

    /* JADX INFO: renamed from: Hi.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC23575f {

        /* JADX INFO: renamed from: c */
        public final InterfaceC1139e0.a f6585c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC2022n f6586d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2022n abstractC2022n, InterfaceC23369l interfaceC23369l, InterfaceC1139e0.a aVar) {
            super(interfaceC23369l);
            if (interfaceC23369l == null) {
                m3342o(0);
                throw null;
            }
            this.f6586d = abstractC2022n;
            this.f6585c = aVar;
        }

        /* JADX INFO: renamed from: o */
        public static /* synthetic */ void m3342o(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p903uj.InterfaceC23563Y
        /* JADX INFO: renamed from: d */
        public final InterfaceC1144h mo1235d() {
            AbstractC2022n abstractC2022n = this.f6586d;
            if (abstractC2022n != null) {
                return abstractC2022n;
            }
            m3342o(3);
            throw null;
        }

        @Override // p903uj.InterfaceC23563Y
        /* JADX INFO: renamed from: e */
        public final boolean mo1236e() {
            return true;
        }

        @Override // p903uj.AbstractC23585k
        /* JADX INFO: renamed from: f */
        public final boolean mo3343f(InterfaceC1144h interfaceC1144h) {
            if (!(interfaceC1144h instanceof InterfaceC1143g0)) {
                return false;
            }
            AbstractC2022n a10 = this.f6586d;
            C19981l.m26525g(a10, "a");
            return C18787f.f60433a.m24913b(a10, (InterfaceC1143g0) interfaceC1144h, true, C18785d.f60429a);
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: g */
        public final Collection<AbstractC23607z> mo1237g() {
            List<AbstractC23607z> listMo3328O0 = this.f6586d.mo3328O0();
            if (listMo3328O0 != null) {
                return listMo3328O0;
            }
            m3342o(1);
            throw null;
        }

        @Override // p903uj.InterfaceC23563Y
        public final List<InterfaceC1143g0> getParameters() {
            List<InterfaceC1143g0> list = Collections.EMPTY_LIST;
            if (list != null) {
                return list;
            }
            m3342o(2);
            throw null;
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: h */
        public final AbstractC23607z mo3344h() {
            return C24724l.m30716c(EnumC24723k.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // p903uj.InterfaceC23563Y
        /* JADX INFO: renamed from: j */
        public final AbstractC0422m mo3338j() {
            AbstractC0422m abstractC0422mM26451e = C19955d.m26451e(this.f6586d);
            if (abstractC0422mM26451e != null) {
                return abstractC0422mM26451e;
            }
            m3342o(4);
            throw null;
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: k */
        public final InterfaceC1139e0 mo1238k() {
            InterfaceC1139e0.a aVar = this.f6585c;
            if (aVar != null) {
                return aVar;
            }
            m3342o(5);
            throw null;
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: m */
        public final List<AbstractC23607z> mo3345m(List<AbstractC23607z> list) {
            List<AbstractC23607z> listMo3341M0 = this.f6586d.mo3341M0(list);
            if (listMo3341M0 != null) {
                return listMo3341M0;
            }
            m3342o(8);
            throw null;
        }

        @Override // p903uj.AbstractC23575f
        /* JADX INFO: renamed from: n */
        public final void mo3346n(AbstractC23607z abstractC23607z) {
            if (abstractC23607z != null) {
                this.f6586d.mo3327N0(abstractC23607z);
            } else {
                m3342o(6);
                throw null;
            }
        }

        public final String toString() {
            return this.f6586d.getName().f58414a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC2022n(InterfaceC23369l interfaceC23369l, InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, C18167f c18167f, EnumC23596p0 enumC23596p0, boolean z10, int i10, InterfaceC1139e0.a aVar) {
        InterfaceC1133b0.a aVar2 = InterfaceC1133b0.f3439a;
        if (interfaceC23369l == null) {
            m3340I0(0);
            throw null;
        }
        if (interfaceC1150k == null) {
            m3340I0(1);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3340I0(2);
            throw null;
        }
        if (c18167f == null) {
            m3340I0(3);
            throw null;
        }
        if (enumC23596p0 == null) {
            m3340I0(4);
            throw null;
        }
        if (aVar == null) {
            m3340I0(6);
            throw null;
        }
        super(interfaceC1150k, interfaceC1441g, c18167f, aVar2);
        this.f6579e = enumC23596p0;
        this.f6580f = z10;
        this.f6581g = i10;
        this.f6582h = interfaceC23369l.mo29656c(new C2019k(this, interfaceC23369l, aVar));
        this.f6583j = interfaceC23369l.mo29656c(new C2021m(this, c18167f));
        this.f6584k = interfaceC23369l;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3340I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: B */
    public final EnumC23596p0 mo1861B() {
        EnumC23596p0 enumC23596p0 = this.f6579e;
        if (enumC23596p0 != null) {
            return enumC23596p0;
        }
        m3340I0(7);
        throw null;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1895g(this, d10);
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: M */
    public final InterfaceC23369l mo1863M() {
        InterfaceC23369l interfaceC23369l = this.f6584k;
        if (interfaceC23369l != null) {
            return interfaceC23369l;
        }
        m3340I0(14);
        throw null;
    }

    /* JADX INFO: renamed from: N0 */
    public abstract void mo3327N0(AbstractC23607z abstractC23607z);

    /* JADX INFO: renamed from: O0 */
    public abstract List<AbstractC23607z> mo3328O0();

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: Q */
    public final boolean mo1864Q() {
        return false;
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1144h mo1846a() {
        return this;
    }

    @Override // p106Ei.InterfaceC1143g0
    public final int getIndex() {
        return this.f6581g;
    }

    @Override // p106Ei.InterfaceC1143g0
    public final List<AbstractC23607z> getUpperBounds() {
        List<AbstractC23607z> listM29923l = ((a) mo1227i()).mo3337b();
        if (listM29923l != null) {
            return listM29923l;
        }
        m3340I0(8);
        throw null;
    }

    @Override // p106Ei.InterfaceC1143g0, p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: i */
    public final InterfaceC23563Y mo1227i() {
        InterfaceC23563Y interfaceC23563YInvoke = this.f6582h.invoke();
        if (interfaceC23563YInvoke != null) {
            return interfaceC23563YInvoke;
        }
        m3340I0(9);
        throw null;
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: m */
    public final AbstractC23547H mo1865m() {
        AbstractC23547H abstractC23547HInvoke = this.f6583j.invoke();
        if (abstractC23547HInvoke != null) {
            return abstractC23547HInvoke;
        }
        m3340I0(10);
        throw null;
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: x */
    public final boolean mo1866x() {
        return this.f6580f;
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1150k mo1846a() {
        return this;
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1143g0 mo1846a() {
        return this;
    }

    @Override // p168Hi.AbstractC2028t
    /* JADX INFO: renamed from: L0 */
    public final InterfaceC1156n mo1846a() {
        return this;
    }

    /* JADX INFO: renamed from: M0 */
    public List<AbstractC23607z> mo3341M0(List<AbstractC23607z> list) {
        return list;
    }
}
