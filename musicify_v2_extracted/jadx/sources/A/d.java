package A;

import F9.j;
import J3.C1344j;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p215k2.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayMap f42a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayMap f43b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C0001d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f44a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f45b;

        public b(Object obj, String str) {
            this.f44a = obj;
            this.f45b = str;
        }

        public final String a() {
            return "[" + this.f45b + ", " + d.i(this.f44a.getClass()) + "]";
        }

        public final String toString() {
            return a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f46a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayDeque<b> f47b;

        public c(Object obj, String str, ArrayDeque<b> arrayDeque) {
            this.f47b = arrayDeque;
            if (obj != null) {
                arrayDeque.addFirst(new b(obj, str));
                if (Log.isLoggable("CarApp.Bun", 2)) {
                    int iMin = Math.min(arrayDeque.size(), 11);
                    if (this.f46a == null) {
                        this.f46a = new String[12];
                    }
                    if (this.f46a[iMin] == null) {
                        char[] cArr = new char[iMin];
                        Arrays.fill(cArr, ' ');
                        String str2 = new String(cArr);
                        this.f46a[iMin] = iMin == 11 ? str2.concat("...") : str2;
                    }
                    d.i(obj.getClass());
                }
            }
        }

        public final String a() {
            StringBuilder sb2 = new StringBuilder();
            ArrayDeque<b> arrayDeque = this.f47b;
            int iMin = Math.min(arrayDeque.size(), 8);
            Iterator<b> itDescendingIterator = arrayDeque.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                int i10 = iMin - 1;
                if (iMin <= 0) {
                    break;
                }
                sb2.append(itDescendingIterator.next().a());
                iMin = i10;
            }
            if (itDescendingIterator.hasNext()) {
                sb2.append("[...]");
            }
            return sb2.toString();
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.f47b.removeFirst();
        }
    }

    static {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Boolean.class, "bool");
        arrayMap.put(Byte.class, "byte");
        arrayMap.put(Short.class, "short");
        arrayMap.put(Integer.class, "int");
        arrayMap.put(Long.class, "long");
        arrayMap.put(Double.class, "double");
        arrayMap.put(Float.class, "float");
        arrayMap.put(String.class, "string");
        arrayMap.put(Parcelable.class, "parcelable");
        arrayMap.put(Map.class, "map");
        arrayMap.put(List.class, "list");
        arrayMap.put(IconCompat.class, TtmlNode.TAG_IMAGE);
        f42a = arrayMap;
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put(0, "primitive");
        arrayMap2.put(1, "iInterface");
        arrayMap2.put(9, "iBinder");
        arrayMap2.put(2, "map");
        arrayMap2.put(3, "set");
        arrayMap2.put(4, "list");
        arrayMap2.put(5, "object");
        arrayMap2.put(6, TtmlNode.TAG_IMAGE);
        f43b = arrayMap2;
    }

    public static void a(Bundle bundle, AbstractCollection abstractCollection, c cVar) throws f {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new C0001d("Bundle is missing the collection", cVar);
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            abstractCollection.add(f((Bundle) ((Parcelable) it.next()), cVar));
        }
    }

    public static Object b(Bundle bundle, c cVar) throws f {
        String string = bundle.getString("tag_value");
        if (string == null) {
            throw new C0001d(j.c("Missing enum name [", string, "]"), cVar);
        }
        String string2 = bundle.getString("tag_class_name");
        if (string2 == null) {
            throw new C0001d(j.c("Missing enum className [", string2, "]"), cVar);
        }
        try {
            return g(Class.forName(string2), "valueOf", cVar).invoke(null, string);
        } catch (ClassNotFoundException e10) {
            throw new C0001d(j.c("Enum class [", string2, "] not found"), cVar, e10);
        } catch (IllegalArgumentException e11) {
            throw new C0001d(C1344j.e("Enum value [", string, "] does not exist in enum class [", string2, "]"), cVar, e11);
        } catch (ReflectiveOperationException e12) {
            throw new C0001d(j.c("Enum of class [", string2, "] missing valueOf method"), cVar, e12);
        }
    }

    public static Object c(Bundle bundle, c cVar) throws f {
        IBinder binder = bundle.getBinder("tag_value");
        if (binder == null) {
            throw new C0001d("Bundle is missing the binder", cVar);
        }
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new C0001d("Bundle is missing IInterface class name", cVar);
        }
        try {
            Object objInvoke = g(Class.forName(string), "asInterface", cVar).invoke(null, binder);
            if (objInvoke != null) {
                return objInvoke;
            }
            throw new C0001d("Failed to get interface from binder", cVar);
        } catch (ClassNotFoundException e10) {
            throw new C0001d("Binder for unknown IInterface: ".concat(string), cVar, e10);
        } catch (ReflectiveOperationException e11) {
            throw new C0001d("Method to create IInterface from a Binder is not accessible for interface: ".concat(string), cVar, e11);
        }
    }

    public static HashMap d(Bundle bundle, c cVar) throws f {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new C0001d("Bundle is missing the map", cVar);
        }
        HashMap map = new HashMap();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = (Bundle) ((Parcelable) it.next());
            Bundle bundle3 = bundle2.getBundle("tag_1");
            Bundle bundle4 = bundle2.getBundle("tag_2");
            if (bundle3 == null) {
                throw new C0001d("Bundle is missing key", cVar);
            }
            map.put(f(bundle3, cVar), bundle4 == null ? null : f(bundle4, cVar));
        }
        return map;
    }

    public static Object e(Bundle bundle, c cVar) throws f {
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new C0001d("Bundle is missing the class name", cVar);
        }
        try {
            Class<?> cls = Class.forName(string);
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            for (Field field : h(cls)) {
                field.setAccessible(true);
                String str = field.getDeclaringClass().getName() + field.getName();
                Object obj = bundle.get(str);
                if (obj == null) {
                    obj = bundle.get(str.replaceAll("androidx.core.graphics.drawable.IconCompat", "android.support.v4.graphics.drawable.IconCompat"));
                }
                if (obj instanceof Bundle) {
                    field.set(objNewInstance, f((Bundle) obj, cVar));
                } else if (obj == null && Log.isLoggable("CarApp.Bun", 3)) {
                    field.toString();
                }
            }
            return objNewInstance;
        } catch (ClassNotFoundException e10) {
            throw new C0001d("Object for unknown class: ".concat(string), cVar, e10);
        } catch (IllegalArgumentException e11) {
            throw new C0001d("Failed to deserialize class: ".concat(string), cVar, e11);
        } catch (NoSuchMethodException e12) {
            throw new C0001d("Object missing no args constructor: ".concat(string), cVar, e12);
        } catch (ReflectiveOperationException e13) {
            throw new C0001d("Constructor or field is not accessible: ".concat(string), cVar, e13);
        }
    }

    public static Object f(Bundle bundle, c cVar) throws f {
        ClassLoader classLoader = d.class.getClassLoader();
        Objects.requireNonNull(classLoader);
        bundle.setClassLoader(classLoader);
        int i10 = bundle.getInt("tag_class_type");
        String str = (String) f43b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
        if (str == null) {
            str = PlaybackSource.UNKNOWN;
        }
        c cVar2 = new c(bundle, str, cVar.f47b);
        try {
            try {
                switch (i10) {
                    case 0:
                        Object obj = bundle.get("tag_value");
                        if (obj == null) {
                            throw new C0001d("Bundle is missing the primitive value", cVar2);
                        }
                        cVar2.close();
                        return obj;
                    case 1:
                        Object objC = c(bundle, cVar2);
                        cVar2.close();
                        return objC;
                    case 2:
                        HashMap mapD = d(bundle, cVar2);
                        cVar2.close();
                        return mapD;
                    case 3:
                        HashSet hashSet = new HashSet();
                        a(bundle, hashSet, cVar2);
                        cVar2.close();
                        return hashSet;
                    case 4:
                        ArrayList arrayList = new ArrayList();
                        a(bundle, arrayList, cVar2);
                        cVar2.close();
                        return arrayList;
                    case 5:
                        Object objE = e(bundle, cVar2);
                        cVar2.close();
                        return objE;
                    case 6:
                        Bundle bundle2 = bundle.getBundle("tag_value");
                        if (bundle2 == null) {
                            throw new C0001d("IconCompat bundle is null", cVar2);
                        }
                        IconCompat iconCompatA = IconCompat.a(bundle2);
                        if (iconCompatA == null) {
                            throw new C0001d("Failed to create IconCompat from bundle", cVar2);
                        }
                        cVar2.close();
                        return iconCompatA;
                    case 7:
                        Object objB = b(bundle, cVar2);
                        cVar2.close();
                        return objB;
                    case 8:
                        String string = bundle.getString("tag_value");
                        if (string == null) {
                            throw new C0001d("Class is missing the class name", cVar2);
                        }
                        try {
                            Class<?> cls = Class.forName(string);
                            cVar2.close();
                            return cls;
                        } catch (ClassNotFoundException e10) {
                            throw new C0001d("Class name is unknown: ".concat(string), cVar2, e10);
                        }
                    case 9:
                        IBinder binder = bundle.getBinder("tag_value");
                        if (binder == null) {
                            throw new C0001d("Bundle is missing the binder", cVar2);
                        }
                        cVar2.close();
                        return binder;
                    case 10:
                        t tVarA = t.a(bundle);
                        cVar2.close();
                        return tVarA;
                    default:
                        throw new C0001d("Unsupported class type in bundle: " + i10, cVar2);
                }
            } catch (Throwable th2) {
                cVar2.close();
                throw th2;
            }
            cVar2.close();
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        throw th2;
    }

    public static Method g(Class<?> cls, String str, c cVar) throws C0001d {
        if (cls == null || cls == Object.class) {
            throw new C0001d("No method " + str + " in class " + cls, cVar);
        }
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return g(cls.getSuperclass(), str, cVar);
    }

    public static ArrayList h(Class cls) {
        ArrayList arrayList = new ArrayList();
        if (cls != null && cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            arrayList.addAll(h(cls.getSuperclass()));
        }
        return arrayList;
    }

    public static String i(Class<?> cls) {
        String str = (String) f42a.get(cls);
        if (str == null) {
            if (List.class.isAssignableFrom(cls)) {
                return "<List>";
            }
            if (Map.class.isAssignableFrom(cls)) {
                return "<Map>";
            }
            if (Set.class.isAssignableFrom(cls)) {
                return "<Set>";
            }
        }
        return str == null ? cls.getSimpleName() : str;
    }

    public static Bundle j(Collection<Object> collection, c cVar) throws f {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<Object> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(o(it.next(), "<item " + i10 + ">", cVar));
            i10++;
        }
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle k(Object obj, c cVar) throws f {
        Bundle bundle = new Bundle(3);
        bundle.putInt("tag_class_type", 7);
        try {
            bundle.putString("tag_value", (String) g(obj.getClass(), "name", cVar).invoke(obj, new Object[0]));
            bundle.putString("tag_class_name", obj.getClass().getName());
            return bundle;
        } catch (ReflectiveOperationException e10) {
            throw new C0001d("Enum missing name method", cVar, e10);
        }
    }

    public static Bundle l(Map<Object, Object> map, c cVar) throws f {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int i10 = 0;
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            Bundle bundle2 = new Bundle(2);
            bundle2.putBundle("tag_1", o(entry.getKey(), "<key " + i10 + ">", cVar));
            if (entry.getValue() != null) {
                bundle2.putBundle("tag_2", o(entry.getValue(), "<value " + i10 + ">", cVar));
            }
            i10++;
            arrayList.add(bundle2);
        }
        bundle.putInt("tag_class_type", 2);
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle m(Object obj, c cVar) throws f {
        String name = obj.getClass().getName();
        try {
            obj.getClass().getDeclaredConstructor(new Class[0]);
            ArrayList<Field> arrayListH = h(obj.getClass());
            Bundle bundle = new Bundle(arrayListH.size() + 2);
            bundle.putInt("tag_class_type", 5);
            bundle.putString("tag_class_name", name);
            for (Field field : arrayListH) {
                field.setAccessible(true);
                String strD = A.c.d(field.getDeclaringClass().getName(), field.getName());
                try {
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        bundle.putParcelable(strD, o(obj2, field.getName(), cVar));
                    }
                } catch (IllegalAccessException e10) {
                    throw new C0001d(A.b.e("Field is not accessible: ", strD), cVar, e10);
                }
            }
            return bundle;
        } catch (NoSuchMethodException e11) {
            throw new C0001d("Class to deserialize is missing a no args constructor: ".concat(name), cVar, e11);
        }
    }

    public static Bundle n(Object obj, c cVar) throws f {
        Bundle bundle = new Bundle(2);
        bundle.putInt("tag_class_type", 0);
        if (obj instanceof Boolean) {
            bundle.putBoolean("tag_value", ((Boolean) obj).booleanValue());
            return bundle;
        }
        if (obj instanceof Byte) {
            bundle.putByte("tag_value", ((Byte) obj).byteValue());
            return bundle;
        }
        if (obj instanceof Character) {
            bundle.putChar("tag_value", ((Character) obj).charValue());
            return bundle;
        }
        if (obj instanceof Short) {
            bundle.putShort("tag_value", ((Short) obj).shortValue());
            return bundle;
        }
        if (obj instanceof Integer) {
            bundle.putInt("tag_value", ((Integer) obj).intValue());
            return bundle;
        }
        if (obj instanceof Long) {
            bundle.putLong("tag_value", ((Long) obj).longValue());
            return bundle;
        }
        if (obj instanceof Double) {
            bundle.putDouble("tag_value", ((Double) obj).doubleValue());
            return bundle;
        }
        if (obj instanceof Float) {
            bundle.putFloat("tag_value", ((Float) obj).floatValue());
            return bundle;
        }
        if (obj instanceof String) {
            bundle.putString("tag_value", (String) obj);
            return bundle;
        }
        if (!(obj instanceof Parcelable)) {
            throw new C0001d("Unsupported primitive type: ".concat(obj.getClass().getName()), cVar);
        }
        bundle.putParcelable("tag_value", (Parcelable) obj);
        return bundle;
    }

    public static Bundle o(Object obj, String str, c cVar) throws f {
        ArrayDeque<b> arrayDeque = cVar.f47b;
        if (obj != null) {
            Iterator<b> it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (it.next().f44a == obj) {
                    throw new a("Found cycle while bundling type ".concat(obj.getClass().getSimpleName()), cVar);
                }
            }
        }
        c cVar2 = new c(obj, str, arrayDeque);
        try {
            if (obj == null) {
                throw new C0001d("Bundling of null object is not supported", cVar2);
            }
            if (obj instanceof IconCompat) {
                Bundle bundle = new Bundle(2);
                bundle.putInt("tag_class_type", 6);
                bundle.putBundle("tag_value", ((IconCompat) obj).h());
                cVar2.close();
                return bundle;
            }
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof String) && !(obj instanceof Parcelable)) {
                if (obj instanceof IInterface) {
                    IInterface iInterface = (IInterface) obj;
                    Bundle bundle2 = new Bundle(3);
                    String name = iInterface.getClass().getName();
                    bundle2.putInt("tag_class_type", 1);
                    bundle2.putBinder("tag_value", iInterface.asBinder());
                    bundle2.putString("tag_class_name", name);
                    cVar2.close();
                    return bundle2;
                }
                if (obj instanceof IBinder) {
                    Bundle bundle3 = new Bundle(2);
                    bundle3.putInt("tag_class_type", 9);
                    bundle3.putBinder("tag_value", (IBinder) obj);
                    cVar2.close();
                    return bundle3;
                }
                if (obj instanceof Map) {
                    Bundle bundleL = l((Map) obj, cVar2);
                    cVar2.close();
                    return bundleL;
                }
                if (obj instanceof List) {
                    Bundle bundleJ = j((List) obj, cVar2);
                    bundleJ.putInt("tag_class_type", 4);
                    cVar2.close();
                    return bundleJ;
                }
                if (obj instanceof Set) {
                    Bundle bundleJ2 = j((Set) obj, cVar2);
                    bundleJ2.putInt("tag_class_type", 3);
                    cVar2.close();
                    return bundleJ2;
                }
                if (obj.getClass().isEnum()) {
                    Bundle bundleK = k(obj, cVar2);
                    cVar2.close();
                    return bundleK;
                }
                if (obj instanceof Class) {
                    Bundle bundle4 = new Bundle(2);
                    bundle4.putInt("tag_class_type", 8);
                    bundle4.putString("tag_value", ((Class) obj).getName());
                    cVar2.close();
                    return bundle4;
                }
                if (obj.getClass().isArray()) {
                    throw new C0001d("Object serializing contains an array, use a list or a set instead", cVar2);
                }
                if (!(obj instanceof t)) {
                    Bundle bundleM = m(obj, cVar2);
                    cVar2.close();
                    return bundleM;
                }
                Bundle bundleB = ((t) obj).b();
                bundleB.putInt("tag_class_type", 10);
                cVar2.close();
                return bundleB;
            }
            Bundle bundleN = n(obj, cVar2);
            cVar2.close();
            return bundleN;
        } catch (Throwable th2) {
            try {
                cVar2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: A.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0001d extends f {
        /* JADX WARN: Illegal instructions before constructor call */
        public C0001d(String str, c cVar) {
            StringBuilder sbE = e.e(str, ", frames: ");
            sbE.append(cVar.a());
            super(sbE.toString());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public C0001d(String str, c cVar, Exception exc) {
            StringBuilder sbE = e.e(str, ", frames: ");
            sbE.append(cVar.a());
            super(sbE.toString(), exc);
        }
    }
}
