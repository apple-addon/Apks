package Hi;

import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1081n;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p426uj.AbstractC6314f;
import p426uj.AbstractC6333z;
import p426uj.p0;

/* JADX INFO: renamed from: Hi.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1215n extends AbstractC1220t implements Ei.g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f6516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p408tj.i<p426uj.Y> f6519h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p408tj.i<p426uj.H> f6520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.l f6521k;

    /* JADX INFO: renamed from: Hi.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6314f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ei.e0.a f6522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AbstractC1215n f6523d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC1215n abstractC1215n, p408tj.l lVar, Ei.e0.a aVar) {
            super(lVar);
            if (lVar == null) {
                o(0);
                throw null;
            }
            this.f6523d = abstractC1215n;
            this.f6522c = aVar;
        }

        public static /* synthetic */ void o(int i10) {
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

        @Override // p426uj.Y
        public final InterfaceC1075h d() {
            AbstractC1215n abstractC1215n = this.f6523d;
            if (abstractC1215n != null) {
                return abstractC1215n;
            }
            o(3);
            throw null;
        }

        @Override // p426uj.Y
        public final boolean e() {
            return true;
        }

        @Override // p426uj.AbstractC6319k
        public final boolean f(InterfaceC1075h interfaceC1075h) {
            if (!(interfaceC1075h instanceof Ei.g0)) {
                return false;
            }
            AbstractC1215n a10 = this.f6523d;
            kotlin.jvm.internal.l.g(a10, "a");
            return p151gj.f.f58873a.b(a10, (Ei.g0) interfaceC1075h, true, p151gj.d.f58869a);
        }

        @Override // p426uj.AbstractC6314f
        public final Collection<AbstractC6333z> g() {
            List<AbstractC6333z> listO0 = this.f6523d.O0();
            if (listO0 != null) {
                return listO0;
            }
            o(1);
            throw null;
        }

        @Override // p426uj.Y
        public final List<Ei.g0> getParameters() {
            List<Ei.g0> list = Collections.EMPTY_LIST;
            if (list != null) {
                return list;
            }
            o(2);
            throw null;
        }

        @Override // p426uj.AbstractC6314f
        public final AbstractC6333z h() {
            return wj.l.c(wj.k.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // p426uj.Y
        public final Bi.m j() {
            Bi.m mVarE = p232kj.d.e(this.f6523d);
            if (mVarE != null) {
                return mVarE;
            }
            o(4);
            throw null;
        }

        @Override // p426uj.AbstractC6314f
        public final Ei.e0 k() {
            Ei.e0.a aVar = this.f6522c;
            if (aVar != null) {
                return aVar;
            }
            o(5);
            throw null;
        }

        @Override // p426uj.AbstractC6314f
        public final List<AbstractC6333z> m(List<AbstractC6333z> list) {
            List<AbstractC6333z> listM0 = this.f6523d.M0(list);
            if (listM0 != null) {
                return listM0;
            }
            o(8);
            throw null;
        }

        @Override // p426uj.AbstractC6314f
        public final void n(AbstractC6333z abstractC6333z) {
            if (abstractC6333z != null) {
                this.f6523d.N0(abstractC6333z);
            } else {
                o(6);
                throw null;
            }
        }

        public final String toString() {
            return this.f6523d.getName().f56905a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC1215n(p408tj.l lVar, InterfaceC1078k interfaceC1078k, Fi.g gVar, p087dj.f fVar, p0 p0Var, boolean z10, int i10, Ei.e0.a aVar) {
        Ei.b0.a aVar2 = Ei.b0.f3431a;
        if (lVar == null) {
            I0(0);
            throw null;
        }
        if (interfaceC1078k == null) {
            I0(1);
            throw null;
        }
        if (gVar == null) {
            I0(2);
            throw null;
        }
        if (fVar == null) {
            I0(3);
            throw null;
        }
        if (p0Var == null) {
            I0(4);
            throw null;
        }
        if (aVar == null) {
            I0(6);
            throw null;
        }
        super(interfaceC1078k, gVar, fVar, aVar2);
        this.f6516e = p0Var;
        this.f6517f = z10;
        this.f6518g = i10;
        this.f6519h = lVar.c(new C1212k(this, lVar, aVar));
        this.f6520j = lVar.c(new C1214m(this, fVar));
        this.f6521k = lVar;
    }

    public static /* synthetic */ void I0(int i10) {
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

    @Override // Ei.g0
    public final p0 B() {
        p0 p0Var = this.f6516e;
        if (p0Var != null) {
            return p0Var;
        }
        I0(7);
        throw null;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.g(this, d10);
    }

    @Override // Ei.g0
    public final p408tj.l M() {
        p408tj.l lVar = this.f6521k;
        if (lVar != null) {
            return lVar;
        }
        I0(14);
        throw null;
    }

    public abstract void N0(AbstractC6333z abstractC6333z);

    public abstract List<AbstractC6333z> O0();

    @Override // Ei.g0
    public final boolean Q() {
        return false;
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1075h a() {
        return this;
    }

    @Override // Ei.g0
    public final int getIndex() {
        return this.f6518g;
    }

    @Override // Ei.g0
    public final List<AbstractC6333z> getUpperBounds() {
        List<AbstractC6333z> listL = ((a) i()).b();
        if (listL != null) {
            return listL;
        }
        I0(8);
        throw null;
    }

    @Override // Ei.g0, Ei.InterfaceC1075h
    public final p426uj.Y i() {
        p426uj.Y yInvoke = this.f6519h.invoke();
        if (yInvoke != null) {
            return yInvoke;
        }
        I0(9);
        throw null;
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.H m() {
        p426uj.H hInvoke = this.f6520j.invoke();
        if (hInvoke != null) {
            return hInvoke;
        }
        I0(10);
        throw null;
    }

    @Override // Ei.g0
    public final boolean x() {
        return this.f6517f;
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1078k a() {
        return this;
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.g0 a() {
        return this;
    }

    @Override // Hi.AbstractC1220t
    /* JADX INFO: renamed from: L0 */
    public final InterfaceC1081n a() {
        return this;
    }

    public List<AbstractC6333z> M0(List<AbstractC6333z> list) {
        return list;
    }
}
