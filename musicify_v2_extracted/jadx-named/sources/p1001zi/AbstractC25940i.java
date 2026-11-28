package p1001zi;

import bi.C10075n;
import bi.C10076o;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p688i6.C19112q;

/* JADX INFO: renamed from: zi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25940i<M extends Member> implements InterfaceC25939h<M> {

    /* JADX INFO: renamed from: a */
    public final M f89499a;

    /* JADX INFO: renamed from: b */
    public final Type f89500b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f89501c;

    /* JADX INFO: renamed from: d */
    public final List<Type> f89502d;

    /* JADX INFO: renamed from: zi.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25940i<Constructor<?>> implements InterfaceC25938g {

        /* JADX INFO: renamed from: e */
        public final Object f89503e;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor<?> constructor, Object obj) {
            C19981l.m26525g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            C19981l.m26524f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            C19981l.m26524f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : C20236f0.m26732n(genericParameterTypes, 1, genericParameterTypes.length - 1)));
            this.f89503e = obj;
        }

        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            Constructor constructor = (Constructor) this.f89499a;
            C19112q c19112q = new C19112q(3);
            c19112q.m25320a(this.f89503e);
            c19112q.m25321b(args);
            c19112q.m25320a(null);
            ArrayList arrayList = (ArrayList) c19112q.f61234a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: renamed from: zi.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25940i<Constructor<?>> {
        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            Constructor constructor = (Constructor) this.f89499a;
            C19112q c19112q = new C19112q(2);
            c19112q.m25321b(args);
            c19112q.m25320a(null);
            ArrayList arrayList = (ArrayList) c19112q.f61234a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: renamed from: zi.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25940i<Constructor<?>> implements InterfaceC25938g {

        /* JADX INFO: renamed from: e */
        public final Object f89504e;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor<?> constructor, Object obj) {
            C19981l.m26525g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            C19981l.m26524f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            C19981l.m26524f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes);
            this.f89504e = obj;
        }

        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            Constructor constructor = (Constructor) this.f89499a;
            C19112q c19112q = new C19112q(2);
            c19112q.m25320a(this.f89504e);
            c19112q.m25321b(args);
            ArrayList arrayList = (ArrayList) c19112q.f61234a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: renamed from: zi.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC25940i<Constructor<?>> {
        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            return ((Constructor) this.f89499a).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: renamed from: zi.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC25940i<Field> {

        /* JADX INFO: renamed from: zi.i$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends e implements InterfaceC25938g {

            /* JADX INFO: renamed from: e */
            public final Object f89505e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false);
                C19981l.m26525g(field, "field");
                this.f89505e = obj;
            }

            @Override // p1001zi.AbstractC25940i.e, p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                return ((Field) this.f89499a).get(this.f89505e);
            }
        }

        /* JADX INFO: renamed from: zi.i$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends e implements InterfaceC25938g {
        }

        /* JADX INFO: renamed from: zi.i$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends e {
        }

        /* JADX INFO: renamed from: zi.i$e$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends e {
            @Override // p1001zi.AbstractC25940i
            /* JADX INFO: renamed from: d */
            public final void mo32302d(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                m32303e(C10075n.m14359S(args));
            }
        }

        /* JADX INFO: renamed from: zi.i$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26311e extends e {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public e(Field field, boolean z10) {
            Type genericType = field.getGenericType();
            C19981l.m26524f(genericType, "getGenericType(...)");
            super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0]);
        }

        @Override // p1001zi.InterfaceC25939h
        public Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            mo32302d(args);
            return ((Field) this.f89499a).get(this.f89501c != null ? C10075n.m14357Q(args) : null);
        }
    }

    /* JADX INFO: renamed from: zi.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f extends AbstractC25940i<Field> {

        /* JADX INFO: renamed from: e */
        public final boolean f89506e;

        /* JADX INFO: renamed from: zi.i$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends f implements InterfaceC25938g {

            /* JADX INFO: renamed from: f */
            public final Object f89507f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z10, Object obj) {
                super(field, z10, false);
                C19981l.m26525g(field, "field");
                this.f89507f = obj;
            }

            @Override // p1001zi.AbstractC25940i.f, p1001zi.InterfaceC25939h
            public final Object call(Object[] args) throws IllegalAccessException {
                C19981l.m26525g(args, "args");
                mo32302d(args);
                ((Field) this.f89499a).set(this.f89507f, C10075n.m14357Q(args));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: zi.i$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends f implements InterfaceC25938g {
            @Override // p1001zi.AbstractC25940i.f, p1001zi.InterfaceC25939h
            public final Object call(Object[] args) throws IllegalAccessException {
                C19981l.m26525g(args, "args");
                mo32302d(args);
                ((Field) this.f89499a).set(null, C10075n.m14369c0(args));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: zi.i$f$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends f {
        }

        /* JADX INFO: renamed from: zi.i$f$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends f {
            @Override // p1001zi.AbstractC25940i.f, p1001zi.AbstractC25940i
            /* JADX INFO: renamed from: d */
            public final void mo32302d(Object[] args) {
                C19981l.m26525g(args, "args");
                super.mo32302d(args);
                m32303e(C10075n.m14359S(args));
            }
        }

        /* JADX INFO: renamed from: zi.i$f$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends f {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z10, boolean z11) {
            Class TYPE = Void.TYPE;
            C19981l.m26524f(TYPE, "TYPE");
            super(field, TYPE, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()});
            this.f89506e = z10;
        }

        @Override // p1001zi.InterfaceC25939h
        public Object call(Object[] args) throws IllegalAccessException {
            C19981l.m26525g(args, "args");
            mo32302d(args);
            ((Field) this.f89499a).set(this.f89501c != null ? C10075n.m14357Q(args) : null, C10075n.m14369c0(args));
            return Unit.f64582a;
        }

        @Override // p1001zi.AbstractC25940i
        /* JADX INFO: renamed from: d */
        public void mo32302d(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            if (this.f89506e && C10075n.m14369c0(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC25940i(Member member, Type type, Class cls, Type[] typeArr) {
        List<Type> listM14379m0;
        this.f89499a = member;
        this.f89500b = type;
        this.f89501c = cls;
        if (cls != null) {
            C19112q c19112q = new C19112q(2);
            c19112q.m25320a(cls);
            c19112q.m25321b(typeArr);
            ArrayList arrayList = (ArrayList) c19112q.f61234a;
            listM14379m0 = C10076o.m14390t(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            listM14379m0 = C10075n.m14379m0(typeArr);
        }
        this.f89502d = listM14379m0;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: a */
    public final M mo32297a() {
        return this.f89499a;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: b */
    public final List<Type> mo32298b() {
        return this.f89502d;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: c */
    public final boolean mo32299c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void mo32302d(Object[] objArr) {
        InterfaceC25939h.a.m32301a(this, objArr);
    }

    /* JADX INFO: renamed from: e */
    public final void m32303e(Object obj) {
        if (obj == null || !this.f89499a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // p1001zi.InterfaceC25939h
    public final Type getReturnType() {
        return this.f89500b;
    }

    /* JADX INFO: renamed from: zi.i$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g extends AbstractC25940i<Method> {

        /* JADX INFO: renamed from: e */
        public final boolean f89508e;

        /* JADX INFO: renamed from: zi.i$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends g implements InterfaceC25938g {

            /* JADX INFO: renamed from: f */
            public final Object f89509f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(4, method, false);
                C19981l.m26525g(method, "method");
                this.f89509f = obj;
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                return m32304f(args, this.f89509f);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends g implements InterfaceC25938g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(4, method, false);
                C19981l.m26525g(method, "method");
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                return m32304f(args, null);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends g implements InterfaceC25938g {

            /* JADX INFO: renamed from: f */
            public final boolean f89510f;

            /* JADX INFO: renamed from: g */
            public final Object f89511g;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, boolean z10, Object obj) {
                C19981l.m26525g(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                C19981l.m26524f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : C20236f0.m26732n(genericParameterTypes, 1, genericParameterTypes.length)));
                this.f89510f = z10;
                this.f89511g = obj;
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                C19112q c19112q = new C19112q(2);
                c19112q.m25320a(this.f89511g);
                c19112q.m25321b(args);
                ArrayList arrayList = (ArrayList) c19112q.f61234a;
                return m32304f(arrayList.toArray(new Object[arrayList.size()]), null);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends g implements InterfaceC25938g {

            /* JADX INFO: renamed from: f */
            public final Object[] f89512f;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] boundReceiverComponents) {
                C19981l.m26525g(method, "method");
                C19981l.m26525g(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                C19981l.m26524f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) C10075n.m14355O(boundReceiverComponents.length, genericParameterTypes).toArray(new Type[0]));
                this.f89512f = boundReceiverComponents;
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                C19112q c19112q = new C19112q(2);
                c19112q.m25321b(this.f89512f);
                c19112q.m25321b(args);
                ArrayList arrayList = (ArrayList) c19112q.f61234a;
                return m32304f(arrayList.toArray(new Object[arrayList.size()]), null);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(6, method, false);
                C19981l.m26525g(method, "method");
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                return m32304f(args.length <= 1 ? new Object[0] : C20236f0.m26732n(args, 1, args.length), args[0]);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(4, method, true);
                C19981l.m26525g(method, "method");
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                m32303e(C10075n.m14359S(args));
                return m32304f(args.length <= 1 ? new Object[0] : C20236f0.m26732n(args, 1, args.length), null);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26312g extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26312g(Method method) {
                super(6, method, false);
                C19981l.m26525g(method, "method");
            }

            @Override // p1001zi.InterfaceC25939h
            public final Object call(Object[] args) {
                C19981l.m26525g(args, "args");
                InterfaceC25939h.a.m32301a(this, args);
                return m32304f(args, null);
            }
        }

        public /* synthetic */ g(int i10, Method method, boolean z10) {
            this(method, (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, method.getGenericParameterTypes());
        }

        /* JADX INFO: renamed from: f */
        public final Object m32304f(Object[] args, Object obj) {
            C19981l.m26525g(args, "args");
            return this.f89508e ? Unit.f64582a : ((Method) this.f89499a).invoke(obj, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g(Method method, boolean z10, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            C19981l.m26524f(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr);
            this.f89508e = genericReturnType.equals(Void.TYPE);
        }
    }
}
