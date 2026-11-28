package p523zi;

import Ki.C1633f;
import com.google.android.gms.internal.measurement.C4609h0;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.H;
import p042bi.p;
import p042bi.v;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f87532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f87533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC0925a f87534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Method> f87535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f87536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f87537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f87538g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: zi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0925a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0925a[] $VALUES;
        public static final EnumC0925a CALL_BY_NAME;
        public static final EnumC0925a POSITIONAL_CALL;

        static {
            EnumC0925a enumC0925a = new EnumC0925a("CALL_BY_NAME", 0);
            CALL_BY_NAME = enumC0925a;
            EnumC0925a enumC0925a2 = new EnumC0925a("POSITIONAL_CALL", 1);
            POSITIONAL_CALL = enumC0925a2;
            EnumC0925a[] enumC0925aArr = {enumC0925a, enumC0925a2};
            $VALUES = enumC0925aArr;
            $ENTRIES = C4609h0.e(enumC0925aArr);
        }

        public EnumC0925a() {
            throw null;
        }

        public static EnumC0925a valueOf(String str) {
            return (EnumC0925a) Enum.valueOf(EnumC0925a.class, str);
        }

        public static EnumC0925a[] values() {
            return (EnumC0925a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b JAVA;
        public static final b KOTLIN;

        static {
            b bVar = new b("JAVA", 0);
            JAVA = bVar;
            b bVar2 = new b("KOTLIN", 1);
            KOTLIN = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public a(Class jClass, ArrayList arrayList, EnumC0925a callMode, b origin, List methods) {
        l.g(jClass, "jClass");
        l.g(callMode, "callMode");
        l.g(origin, "origin");
        l.g(methods, "methods");
        this.f87532a = jClass;
        this.f87533b = arrayList;
        this.f87534c = callMode;
        this.f87535d = methods;
        List list = methods;
        ArrayList arrayList2 = new ArrayList(p.A(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.f87536e = arrayList2;
        List<Method> list2 = this.f87535d;
        ArrayList arrayList3 = new ArrayList(p.A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            l.d(returnType);
            List<d<? extends Object>> list3 = C1633f.f11240a;
            Class<? extends Object> cls = C1633f.f11242c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList3.add(returnType);
        }
        this.f87537f = arrayList3;
        List<Method> list4 = this.f87535d;
        ArrayList arrayList4 = new ArrayList(p.A(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.f87538g = arrayList4;
        if (this.f87534c == EnumC0925a.POSITIONAL_CALL && origin == b.JAVA && !v.q0(this.f87533b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p523zi.h
    public final /* bridge */ /* synthetic */ Member a() {
        return null;
    }

    @Override // p523zi.h
    public final List<Type> b() {
        return this.f87536e;
    }

    @Override // p523zi.h
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    @Override // p523zi.h
    public final Object call(Object[] args) {
        String strH;
        l.g(args, "args");
        h.a.a(this, args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.f87533b;
            if (i10 >= length) {
                return f.a(this.f87532a, H.y(v.U0(arrayList2, arrayList)), this.f87535d);
            }
            Object array = args[i10];
            int i12 = i11 + 1;
            ArrayList arrayList3 = this.f87537f;
            if (array == null && this.f87534c == EnumC0925a.CALL_BY_NAME) {
                array = this.f87538g.get(i11);
            } else {
                Class cls = (Class) arrayList3.get(i11);
                if (array instanceof Class) {
                    array = null;
                } else {
                    if (array instanceof d) {
                        array = p287ni.a.h((d) array);
                    } else if (array instanceof Object[]) {
                        Object[] objArr = (Object[]) array;
                        if (objArr instanceof Class[]) {
                            array = null;
                        } else if (objArr instanceof d[]) {
                            l.e(array, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                            d[] dVarArr = (d[]) array;
                            ArrayList arrayList4 = new ArrayList(dVarArr.length);
                            for (d dVar : dVarArr) {
                                arrayList4.add(p287ni.a.h(dVar));
                            }
                            array = arrayList4.toArray(new Class[0]);
                        } else {
                            array = objArr;
                        }
                    }
                    if (!cls.isInstance(array)) {
                        array = null;
                    }
                }
            }
            if (array == null) {
                String str = (String) arrayList2.get(i11);
                Class cls2 = (Class) arrayList3.get(i11);
                d dVarB = l.c(cls2, Class.class) ? G.f62970a.b(d.class) : (cls2.isArray() && l.c(cls2.getComponentType(), Class.class)) ? G.f62970a.b(d[].class) : p287ni.a.k(cls2);
                if (l.c(dVarB.h(), G.f62970a.b(Object[].class).h())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(dVarB.h());
                    sb2.append('<');
                    Class<?> componentType = p287ni.a.h(dVarB).getComponentType();
                    l.f(componentType, "getComponentType(...)");
                    sb2.append(p287ni.a.k(componentType).h());
                    sb2.append('>');
                    strH = sb2.toString();
                } else {
                    strH = dVarB.h();
                }
                throw new IllegalArgumentException("Argument #" + i11 + ' ' + str + " is not of the required type " + strH);
            }
            arrayList.add(array);
            i10++;
            i11 = i12;
        }
    }

    @Override // p523zi.h
    public final Type getReturnType() {
        return this.f87532a;
    }

    public /* synthetic */ a(Class cls, ArrayList arrayList, EnumC0925a enumC0925a, b bVar) {
        ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), new Class[0]));
        }
        this(cls, arrayList, enumC0925a, bVar, arrayList2);
    }
}
