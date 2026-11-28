package p1001zi;

import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p231Ki.C3361f;
import p679hi.InterfaceC18961a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: zi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25932a implements InterfaceC25939h {

    /* JADX INFO: renamed from: a */
    public final Class<?> f89483a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f89484b;

    /* JADX INFO: renamed from: c */
    public final a f89485c;

    /* JADX INFO: renamed from: d */
    public final List<Method> f89486d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f89487e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f89488f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f89489g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: zi.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CALL_BY_NAME;
        public static final a POSITIONAL_CALL;

        static {
            a aVar = new a("CALL_BY_NAME", 0);
            CALL_BY_NAME = aVar;
            a aVar2 = new a("POSITIONAL_CALL", 1);
            POSITIONAL_CALL = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: zi.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

    public C25932a(Class jClass, ArrayList arrayList, a callMode, b origin, List methods) {
        C19981l.m26525g(jClass, "jClass");
        C19981l.m26525g(callMode, "callMode");
        C19981l.m26525g(origin, "origin");
        C19981l.m26525g(methods, "methods");
        this.f89483a = jClass;
        this.f89484b = arrayList;
        this.f89485c = callMode;
        this.f89486d = methods;
        List list = methods;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.f89487e = arrayList2;
        List<Method> list2 = this.f89486d;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            C19981l.m26522d(returnType);
            List<InterfaceC23815d<? extends Object>> list3 = C3361f.f11366a;
            Class<? extends Object> cls = C3361f.f11368c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList3.add(returnType);
        }
        this.f89488f = arrayList3;
        List<Method> list4 = this.f89486d;
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.f89489g = arrayList4;
        if (this.f89485c == a.POSITIONAL_CALL && origin == b.JAVA && !C10083v.m14461q0(this.f89484b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Member mo32297a() {
        return null;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: b */
    public final List<Type> mo32298b() {
        return this.f89487e;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: c */
    public final boolean mo32299c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    @Override // p1001zi.InterfaceC25939h
    public final Object call(Object[] args) {
        String strMo26514h;
        C19981l.m26525g(args, "args");
        InterfaceC25939h.a.m32301a(this, args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.f89484b;
            if (i10 >= length) {
                return C25937f.m32300a(this.f89483a, C10056H.m14330y(C10083v.m14439U0(arrayList2, arrayList)), this.f89486d);
            }
            Object array = args[i10];
            int i12 = i11 + 1;
            ArrayList arrayList3 = this.f89488f;
            if (array == null && this.f89485c == a.CALL_BY_NAME) {
                array = this.f89489g.get(i11);
            } else {
                Class cls = (Class) arrayList3.get(i11);
                if (array instanceof Class) {
                    array = null;
                } else {
                    if (array instanceof InterfaceC23815d) {
                        array = C20883a.m27451h((InterfaceC23815d) array);
                    } else if (array instanceof Object[]) {
                        Object[] objArr = (Object[]) array;
                        if (objArr instanceof Class[]) {
                            array = null;
                        } else if (objArr instanceof InterfaceC23815d[]) {
                            C19981l.m26523e(array, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                            InterfaceC23815d[] interfaceC23815dArr = (InterfaceC23815d[]) array;
                            ArrayList arrayList4 = new ArrayList(interfaceC23815dArr.length);
                            for (InterfaceC23815d interfaceC23815d : interfaceC23815dArr) {
                                arrayList4.add(C20883a.m27451h(interfaceC23815d));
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
                InterfaceC23815d interfaceC23815dMo26494b = C19981l.m26521c(cls2, Class.class) ? C19965G.f64588a.mo26494b(InterfaceC23815d.class) : (cls2.isArray() && C19981l.m26521c(cls2.getComponentType(), Class.class)) ? C19965G.f64588a.mo26494b(InterfaceC23815d[].class) : C20883a.m27454k(cls2);
                if (C19981l.m26521c(interfaceC23815dMo26494b.mo26514h(), C19965G.f64588a.mo26494b(Object[].class).mo26514h())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(interfaceC23815dMo26494b.mo26514h());
                    sb2.append('<');
                    Class<?> componentType = C20883a.m27451h(interfaceC23815dMo26494b).getComponentType();
                    C19981l.m26524f(componentType, "getComponentType(...)");
                    sb2.append(C20883a.m27454k(componentType).mo26514h());
                    sb2.append('>');
                    strMo26514h = sb2.toString();
                } else {
                    strMo26514h = interfaceC23815dMo26494b.mo26514h();
                }
                throw new IllegalArgumentException("Argument #" + i11 + ' ' + str + " is not of the required type " + strMo26514h);
            }
            arrayList.add(array);
            i10++;
            i11 = i12;
        }
    }

    @Override // p1001zi.InterfaceC25939h
    public final Type getReturnType() {
        return this.f89483a;
    }

    public /* synthetic */ C25932a(Class cls, ArrayList arrayList, a aVar, b bVar) {
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), new Class[0]));
        }
        this(cls, arrayList, aVar, bVar, arrayList2);
    }
}
