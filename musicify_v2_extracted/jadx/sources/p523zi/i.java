package p523zi;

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
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.o;
import p178i6.q;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<M extends Member> implements h<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f87548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f87549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f87550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Type> f87551d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends i<Constructor<?>> implements p523zi.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f87552e;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor<?> constructor, Object obj) {
            l.g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            l.f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            l.f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : C5335f0.n(genericParameterTypes, 1, genericParameterTypes.length - 1)));
            this.f87552e = obj;
        }

        @Override // p523zi.h
        public final Object call(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            Constructor constructor = (Constructor) this.f87548a;
            q qVar = new q(3);
            qVar.a(this.f87552e);
            qVar.b(args);
            qVar.a(null);
            ArrayList arrayList = (ArrayList) qVar.f59666a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends i<Constructor<?>> {
        @Override // p523zi.h
        public final Object call(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            Constructor constructor = (Constructor) this.f87548a;
            q qVar = new q(2);
            qVar.b(args);
            qVar.a(null);
            ArrayList arrayList = (ArrayList) qVar.f59666a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends i<Constructor<?>> implements p523zi.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f87553e;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor<?> constructor, Object obj) {
            l.g(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            l.f(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            l.f(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes);
            this.f87553e = obj;
        }

        @Override // p523zi.h
        public final Object call(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            Constructor constructor = (Constructor) this.f87548a;
            q qVar = new q(2);
            qVar.a(this.f87553e);
            qVar.b(args);
            ArrayList arrayList = (ArrayList) qVar.f59666a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends i<Constructor<?>> {
        @Override // p523zi.h
        public final Object call(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            return ((Constructor) this.f87548a).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends i<Field> {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends e implements p523zi.g {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Object f87554e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false);
                l.g(field, "field");
                this.f87554e = obj;
            }

            @Override // zi.i.e, p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                return ((Field) this.f87548a).get(this.f87554e);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends e implements p523zi.g {
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends e {
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends e {
            @Override // p523zi.i
            public final void d(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                e(n.S(args));
            }
        }

        /* JADX INFO: renamed from: zi.i$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0926e extends e {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public e(Field field, boolean z10) {
            Type genericType = field.getGenericType();
            l.f(genericType, "getGenericType(...)");
            super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0]);
        }

        @Override // p523zi.h
        public Object call(Object[] args) {
            l.g(args, "args");
            d(args);
            return ((Field) this.f87548a).get(this.f87550c != null ? n.Q(args) : null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f extends i<Field> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f87555e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends f implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f87556f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z10, Object obj) {
                super(field, z10, false);
                l.g(field, "field");
                this.f87556f = obj;
            }

            @Override // zi.i.f, p523zi.h
            public final Object call(Object[] args) throws IllegalAccessException {
                l.g(args, "args");
                d(args);
                ((Field) this.f87548a).set(this.f87556f, n.Q(args));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends f implements p523zi.g {
            @Override // zi.i.f, p523zi.h
            public final Object call(Object[] args) throws IllegalAccessException {
                l.g(args, "args");
                d(args);
                ((Field) this.f87548a).set(null, n.c0(args));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends f {
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends f {
            @Override // zi.i.f, p523zi.i
            public final void d(Object[] args) {
                l.g(args, "args");
                super.d(args);
                e(n.S(args));
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends f {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z10, boolean z11) {
            Class TYPE = Void.TYPE;
            l.f(TYPE, "TYPE");
            super(field, TYPE, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()});
            this.f87555e = z10;
        }

        @Override // p523zi.h
        public Object call(Object[] args) throws IllegalAccessException {
            l.g(args, "args");
            d(args);
            ((Field) this.f87548a).set(this.f87550c != null ? n.Q(args) : null, n.c0(args));
            return Unit.f62964a;
        }

        @Override // p523zi.i
        public void d(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            if (this.f87555e && n.c0(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(Member member, Type type, Class cls, Type[] typeArr) {
        List<Type> listM0;
        this.f87548a = member;
        this.f87549b = type;
        this.f87550c = cls;
        if (cls != null) {
            q qVar = new q(2);
            qVar.a(cls);
            qVar.b(typeArr);
            ArrayList arrayList = (ArrayList) qVar.f59666a;
            listM0 = o.t(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            listM0 = n.m0(typeArr);
        }
        this.f87551d = listM0;
    }

    @Override // p523zi.h
    public final M a() {
        return this.f87548a;
    }

    @Override // p523zi.h
    public final List<Type> b() {
        return this.f87551d;
    }

    @Override // p523zi.h
    public final boolean c() {
        return false;
    }

    public void d(Object[] objArr) {
        h.a.a(this, objArr);
    }

    public final void e(Object obj) {
        if (obj == null || !this.f87548a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // p523zi.h
    public final Type getReturnType() {
        return this.f87549b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g extends i<Method> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f87557e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends g implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f87558f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(4, method, false);
                l.g(method, "method");
                this.f87558f = obj;
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                return f(args, this.f87558f);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends g implements p523zi.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(4, method, false);
                l.g(method, "method");
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                return f(args, null);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends g implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final boolean f87559f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Object f87560g;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, boolean z10, Object obj) {
                l.g(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                l.f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : C5335f0.n(genericParameterTypes, 1, genericParameterTypes.length)));
                this.f87559f = z10;
                this.f87560g = obj;
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                q qVar = new q(2);
                qVar.a(this.f87560g);
                qVar.b(args);
                ArrayList arrayList = (ArrayList) qVar.f59666a;
                return f(arrayList.toArray(new Object[arrayList.size()]), null);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends g implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object[] f87561f;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] boundReceiverComponents) {
                l.g(method, "method");
                l.g(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                l.f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) n.O(boundReceiverComponents.length, genericParameterTypes).toArray(new Type[0]));
                this.f87561f = boundReceiverComponents;
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                q qVar = new q(2);
                qVar.b(this.f87561f);
                qVar.b(args);
                ArrayList arrayList = (ArrayList) qVar.f59666a;
                return f(arrayList.toArray(new Object[arrayList.size()]), null);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(6, method, false);
                l.g(method, "method");
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                return f(args.length <= 1 ? new Object[0] : C5335f0.n(args, 1, args.length), args[0]);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(4, method, true);
                l.g(method, "method");
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                e(n.S(args));
                return f(args.length <= 1 ? new Object[0] : C5335f0.n(args, 1, args.length), null);
            }
        }

        /* JADX INFO: renamed from: zi.i$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0927g extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0927g(Method method) {
                super(6, method, false);
                l.g(method, "method");
            }

            @Override // p523zi.h
            public final Object call(Object[] args) {
                l.g(args, "args");
                h.a.a(this, args);
                return f(args, null);
            }
        }

        public /* synthetic */ g(int i10, Method method, boolean z10) {
            this(method, (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, method.getGenericParameterTypes());
        }

        public final Object f(Object[] args, Object obj) {
            l.g(args, "args");
            return this.f87557e ? Unit.f62964a : ((Method) this.f87548a).invoke(obj, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g(Method method, boolean z10, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            l.f(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr);
            this.f87557e = genericReturnType.equals(Void.TYPE);
        }
    }
}
