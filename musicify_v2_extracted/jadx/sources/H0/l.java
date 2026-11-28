package H0;

import p506z0.C;
import p506z0.H;
import p506z0.I1;
import p506z0.J0;
import p506z0.O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends E0.d<C<Object>, I1<Object>> implements J0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f5949d = new l(E0.t.f3036e, 0);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E0.f<C<Object>, I1<Object>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public l f5950g;

        public a(l lVar) {
            this.f3019a = lVar;
            this.f3020b = new Bh.b(1);
            this.f3021c = lVar.f3013a;
            this.f3024f = lVar.d();
            this.f5950g = lVar;
        }

        @Override // E0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof C) {
                return super.containsKey((C) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof I1) {
                return super.containsValue((I1) obj);
            }
            return false;
        }

        @Override // E0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof C) {
                return (I1) super.get((C) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof C) ? obj2 : (I1) super.getOrDefault((C) obj, (I1) obj2);
        }

        @Override // E0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final l f() {
            Object obj = this.f3021c;
            l lVar = this.f5950g;
            if (obj != lVar.f3013a) {
                this.f3020b = new Bh.b(1);
                lVar = new l(this.f3021c, c());
            }
            this.f5950g = lVar;
            return lVar;
        }

        @Override // E0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof C) {
                return (I1) super.remove((C) obj);
            }
            return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p506z0.J0
    public final l L0(O0 o10, I1 i10) {
        E0.t.a aVarU = this.f3013a.u(o10.hashCode(), 0, o10, i10);
        if (aVarU == null) {
            return this;
        }
        return new l(aVarU.f3041a, this.f3014b + aVarU.f3042b);
    }

    @Override // p506z0.G
    public final <T> T a(C<T> c10) {
        return (T) H.a(this, c10);
    }

    @Override // E0.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof C) {
            return super.containsKey((C) obj);
        }
        return false;
    }

    @Override // p042bi.AbstractC3141e, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof I1) {
            return super.containsValue((I1) obj);
        }
        return false;
    }

    @Override // E0.d, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof C) {
            return (I1) super.get((C) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof C) ? obj2 : (I1) super.getOrDefault((C) obj, (I1) obj2);
    }

    @Override // p506z0.J0
    public final a r() {
        return new a(this);
    }
}
