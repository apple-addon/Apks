package p151H0;

import p039Bh.C0404b;
import p088E0.C0918d;
import p088E0.C0920f;
import p088E0.C0934t;
import p984z0.AbstractC25511C;
import p984z0.AbstractC25543O0;
import p984z0.C25526H;
import p984z0.InterfaceC25531I1;
import p984z0.InterfaceC25533J0;

/* JADX INFO: renamed from: H0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1856l extends C0918d<AbstractC25511C<Object>, InterfaceC25531I1<Object>> implements InterfaceC25533J0 {

    /* JADX INFO: renamed from: d */
    public static final C1856l f5995d = new C1856l(C0934t.f3039e, 0);

    /* JADX INFO: renamed from: H0.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C0920f<AbstractC25511C<Object>, InterfaceC25531I1<Object>> {

        /* JADX INFO: renamed from: g */
        public C1856l f5996g;

        public a(C1856l c1856l) {
            this.f3022a = c1856l;
            this.f3023b = new C0404b(1);
            this.f3024c = c1856l.f3016a;
            this.f3027f = c1856l.mo1593d();
            this.f5996g = c1856l;
        }

        @Override // p088E0.C0920f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof AbstractC25511C) {
                return super.containsKey((AbstractC25511C) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof InterfaceC25531I1) {
                return super.containsValue((InterfaceC25531I1) obj);
            }
            return false;
        }

        @Override // p088E0.C0920f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof AbstractC25511C) {
                return (InterfaceC25531I1) super.get((AbstractC25511C) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof AbstractC25511C) ? obj2 : (InterfaceC25531I1) super.getOrDefault((AbstractC25511C) obj, (InterfaceC25531I1) obj2);
        }

        @Override // p088E0.C0920f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final C1856l mo1604f() {
            Object obj = this.f3024c;
            C1856l c1856l = this.f5996g;
            if (obj != c1856l.f3016a) {
                this.f3023b = new C0404b(1);
                c1856l = new C1856l(this.f3024c, mo1602c());
            }
            this.f5996g = c1856l;
            return c1856l;
        }

        @Override // p088E0.C0920f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof AbstractC25511C) {
                return (InterfaceC25531I1) super.remove((AbstractC25511C) obj);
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
    @Override // p984z0.InterfaceC25533J0
    /* JADX INFO: renamed from: L0 */
    public final C1856l mo3075L0(AbstractC25543O0 abstractC25543O0, InterfaceC25531I1 interfaceC25531I1) {
        C0934t.a aVarM1628u = this.f3016a.m1628u(abstractC25543O0.hashCode(), 0, abstractC25543O0, interfaceC25531I1);
        if (aVarM1628u == null) {
            return this;
        }
        return new C1856l(aVarM1628u.f3044a, this.f3017b + aVarM1628u.f3045b);
    }

    @Override // p984z0.InterfaceC25523G
    /* JADX INFO: renamed from: a */
    public final <T> T mo3076a(AbstractC25511C<T> abstractC25511C) {
        return (T) C25526H.m31688a(this, abstractC25511C);
    }

    @Override // p088E0.C0918d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC25511C) {
            return super.containsKey((AbstractC25511C) obj);
        }
        return false;
    }

    @Override // bi.AbstractC10066e, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC25531I1) {
            return super.containsValue((InterfaceC25531I1) obj);
        }
        return false;
    }

    @Override // p088E0.C0918d, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC25511C) {
            return (InterfaceC25531I1) super.get((AbstractC25511C) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC25511C) ? obj2 : (InterfaceC25531I1) super.getOrDefault((AbstractC25511C) obj, (InterfaceC25531I1) obj2);
    }

    @Override // p984z0.InterfaceC25533J0
    /* JADX INFO: renamed from: r */
    public final a mo3077r() {
        return new a(this);
    }
}
