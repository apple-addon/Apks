package p000A;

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
import p118F9.C1364j;
import p195J3.C2505j;
import p725k2.C19660t;

/* JADX INFO: renamed from: A.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0003d {

    /* JADX INFO: renamed from: a */
    public static final ArrayMap f1a;

    /* JADX INFO: renamed from: b */
    public static final ArrayMap f2b;

    /* JADX INFO: renamed from: A.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {
    }

    /* JADX INFO: renamed from: A.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Object f3a;

        /* JADX INFO: renamed from: b */
        public final String f4b;

        public b(Object obj, String str) {
            this.f3a = obj;
            this.f4b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m29a() {
            return "[" + this.f4b + ", " + C0003d.m22i(this.f3a.getClass()) + "]";
        }

        public final String toString() {
            return m29a();
        }
    }

    /* JADX INFO: renamed from: A.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements AutoCloseable {

        /* JADX INFO: renamed from: a */
        public final String[] f5a;

        /* JADX INFO: renamed from: b */
        public final ArrayDeque<b> f6b;

        public c(Object obj, String str, ArrayDeque<b> arrayDeque) {
            this.f6b = arrayDeque;
            if (obj != null) {
                arrayDeque.addFirst(new b(obj, str));
                if (Log.isLoggable("CarApp.Bun", 2)) {
                    int iMin = Math.min(arrayDeque.size(), 11);
                    if (this.f5a == null) {
                        this.f5a = new String[12];
                    }
                    if (this.f5a[iMin] == null) {
                        char[] cArr = new char[iMin];
                        Arrays.fill(cArr, ' ');
                        String str2 = new String(cArr);
                        this.f5a[iMin] = iMin == 11 ? str2.concat("...") : str2;
                    }
                    C0003d.m22i(obj.getClass());
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m30a() {
            StringBuilder sb2 = new StringBuilder();
            ArrayDeque<b> arrayDeque = this.f6b;
            int iMin = Math.min(arrayDeque.size(), 8);
            Iterator<b> itDescendingIterator = arrayDeque.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                int i10 = iMin - 1;
                if (iMin <= 0) {
                    break;
                }
                sb2.append(itDescendingIterator.next().m29a());
                iMin = i10;
            }
            if (itDescendingIterator.hasNext()) {
                sb2.append("[...]");
            }
            return sb2.toString();
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.f6b.removeFirst();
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
        f1a = arrayMap;
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put(0, "primitive");
        arrayMap2.put(1, "iInterface");
        arrayMap2.put(9, "iBinder");
        arrayMap2.put(2, "map");
        arrayMap2.put(3, "set");
        arrayMap2.put(4, "list");
        arrayMap2.put(5, "object");
        arrayMap2.put(6, TtmlNode.TAG_IMAGE);
        f2b = arrayMap2;
    }

    /* JADX INFO: renamed from: a */
    public static void m14a(Bundle bundle, AbstractCollection abstractCollection, c cVar) throws C0005f {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new d("Bundle is missing the collection", cVar);
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            abstractCollection.add(m19f((Bundle) ((Parcelable) it.next()), cVar));
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m15b(Bundle bundle, c cVar) throws C0005f {
        String string = bundle.getString("tag_value");
        if (string == null) {
            throw new d(C1364j.m2297c("Missing enum name [", string, "]"), cVar);
        }
        String string2 = bundle.getString("tag_class_name");
        if (string2 == null) {
            throw new d(C1364j.m2297c("Missing enum className [", string2, "]"), cVar);
        }
        try {
            return m20g(Class.forName(string2), "valueOf", cVar).invoke(null, string);
        } catch (ClassNotFoundException e10) {
            throw new d(C1364j.m2297c("Enum class [", string2, "] not found"), cVar, e10);
        } catch (IllegalArgumentException e11) {
            throw new d(C2505j.m3999e("Enum value [", string, "] does not exist in enum class [", string2, "]"), cVar, e11);
        } catch (ReflectiveOperationException e12) {
            throw new d(C1364j.m2297c("Enum of class [", string2, "] missing valueOf method"), cVar, e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m16c(Bundle bundle, c cVar) throws C0005f {
        IBinder binder = bundle.getBinder("tag_value");
        if (binder == null) {
            throw new d("Bundle is missing the binder", cVar);
        }
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new d("Bundle is missing IInterface class name", cVar);
        }
        try {
            Object objInvoke = m20g(Class.forName(string), "asInterface", cVar).invoke(null, binder);
            if (objInvoke != null) {
                return objInvoke;
            }
            throw new d("Failed to get interface from binder", cVar);
        } catch (ClassNotFoundException e10) {
            throw new d("Binder for unknown IInterface: ".concat(string), cVar, e10);
        } catch (ReflectiveOperationException e11) {
            throw new d("Method to create IInterface from a Binder is not accessible for interface: ".concat(string), cVar, e11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static HashMap m17d(Bundle bundle, c cVar) throws C0005f {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new d("Bundle is missing the map", cVar);
        }
        HashMap map = new HashMap();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = (Bundle) ((Parcelable) it.next());
            Bundle bundle3 = bundle2.getBundle("tag_1");
            Bundle bundle4 = bundle2.getBundle("tag_2");
            if (bundle3 == null) {
                throw new d("Bundle is missing key", cVar);
            }
            map.put(m19f(bundle3, cVar), bundle4 == null ? null : m19f(bundle4, cVar));
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public static Object m18e(Bundle bundle, c cVar) throws C0005f {
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new d("Bundle is missing the class name", cVar);
        }
        try {
            Class<?> cls = Class.forName(string);
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            for (Field field : m21h(cls)) {
                field.setAccessible(true);
                String str = field.getDeclaringClass().getName() + field.getName();
                Object obj = bundle.get(str);
                if (obj == null) {
                    obj = bundle.get(str.replaceAll("androidx.core.graphics.drawable.IconCompat", "android.support.v4.graphics.drawable.IconCompat"));
                }
                if (obj instanceof Bundle) {
                    field.set(objNewInstance, m19f((Bundle) obj, cVar));
                } else if (obj == null && Log.isLoggable("CarApp.Bun", 3)) {
                    field.toString();
                }
            }
            return objNewInstance;
        } catch (ClassNotFoundException e10) {
            throw new d("Object for unknown class: ".concat(string), cVar, e10);
        } catch (IllegalArgumentException e11) {
            throw new d("Failed to deserialize class: ".concat(string), cVar, e11);
        } catch (NoSuchMethodException e12) {
            throw new d("Object missing no args constructor: ".concat(string), cVar, e12);
        } catch (ReflectiveOperationException e13) {
            throw new d("Constructor or field is not accessible: ".concat(string), cVar, e13);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Object m19f(Bundle bundle, c cVar) throws C0005f {
        ClassLoader classLoader = C0003d.class.getClassLoader();
        Objects.requireNonNull(classLoader);
        bundle.setClassLoader(classLoader);
        int i10 = bundle.getInt("tag_class_type");
        String str = (String) f2b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
        if (str == null) {
            str = PlaybackSource.UNKNOWN;
        }
        c cVar2 = new c(bundle, str, cVar.f6b);
        try {
            try {
                switch (i10) {
                    case 0:
                        Object obj = bundle.get("tag_value");
                        if (obj == null) {
                            throw new d("Bundle is missing the primitive value", cVar2);
                        }
                        cVar2.close();
                        return obj;
                    case 1:
                        Object objM16c = m16c(bundle, cVar2);
                        cVar2.close();
                        return objM16c;
                    case 2:
                        HashMap mapM17d = m17d(bundle, cVar2);
                        cVar2.close();
                        return mapM17d;
                    case 3:
                        HashSet hashSet = new HashSet();
                        m14a(bundle, hashSet, cVar2);
                        cVar2.close();
                        return hashSet;
                    case 4:
                        ArrayList arrayList = new ArrayList();
                        m14a(bundle, arrayList, cVar2);
                        cVar2.close();
                        return arrayList;
                    case 5:
                        Object objM18e = m18e(bundle, cVar2);
                        cVar2.close();
                        return objM18e;
                    case 6:
                        Bundle bundle2 = bundle.getBundle("tag_value");
                        if (bundle2 == null) {
                            throw new d("IconCompat bundle is null", cVar2);
                        }
                        IconCompat iconCompatM11638a = IconCompat.m11638a(bundle2);
                        if (iconCompatM11638a == null) {
                            throw new d("Failed to create IconCompat from bundle", cVar2);
                        }
                        cVar2.close();
                        return iconCompatM11638a;
                    case 7:
                        Object objM15b = m15b(bundle, cVar2);
                        cVar2.close();
                        return objM15b;
                    case 8:
                        String string = bundle.getString("tag_value");
                        if (string == null) {
                            throw new d("Class is missing the class name", cVar2);
                        }
                        try {
                            Class<?> cls = Class.forName(string);
                            cVar2.close();
                            return cls;
                        } catch (ClassNotFoundException e10) {
                            throw new d("Class name is unknown: ".concat(string), cVar2, e10);
                        }
                    case 9:
                        IBinder binder = bundle.getBinder("tag_value");
                        if (binder == null) {
                            throw new d("Bundle is missing the binder", cVar2);
                        }
                        cVar2.close();
                        return binder;
                    case 10:
                        C19660t c19660tM26243a = C19660t.m26243a(bundle);
                        cVar2.close();
                        return c19660tM26243a;
                    default:
                        throw new d("Unsupported class type in bundle: " + i10, cVar2);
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

    /* JADX INFO: renamed from: g */
    public static Method m20g(Class<?> cls, String str, c cVar) throws d {
        if (cls == null || cls == Object.class) {
            throw new d("No method " + str + " in class " + cls, cVar);
        }
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return m20g(cls.getSuperclass(), str, cVar);
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList m21h(Class cls) {
        ArrayList arrayList = new ArrayList();
        if (cls != null && cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            arrayList.addAll(m21h(cls.getSuperclass()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static String m22i(Class<?> cls) {
        String str = (String) f1a.get(cls);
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

    /* JADX INFO: renamed from: j */
    public static Bundle m23j(Collection<Object> collection, c cVar) throws C0005f {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<Object> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(m28o(it.next(), "<item " + i10 + ">", cVar));
            i10++;
        }
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public static Bundle m24k(Object obj, c cVar) throws C0005f {
        Bundle bundle = new Bundle(3);
        bundle.putInt("tag_class_type", 7);
        try {
            bundle.putString("tag_value", (String) m20g(obj.getClass(), "name", cVar).invoke(obj, new Object[0]));
            bundle.putString("tag_class_name", obj.getClass().getName());
            return bundle;
        } catch (ReflectiveOperationException e10) {
            throw new d("Enum missing name method", cVar, e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static Bundle m25l(Map<Object, Object> map, c cVar) throws C0005f {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int i10 = 0;
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            Bundle bundle2 = new Bundle(2);
            bundle2.putBundle("tag_1", m28o(entry.getKey(), "<key " + i10 + ">", cVar));
            if (entry.getValue() != null) {
                bundle2.putBundle("tag_2", m28o(entry.getValue(), "<value " + i10 + ">", cVar));
            }
            i10++;
            arrayList.add(bundle2);
        }
        bundle.putInt("tag_class_type", 2);
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    /* JADX INFO: renamed from: m */
    public static Bundle m26m(Object obj, c cVar) throws C0005f {
        String name = obj.getClass().getName();
        try {
            obj.getClass().getDeclaredConstructor(new Class[0]);
            ArrayList<Field> arrayListM21h = m21h(obj.getClass());
            Bundle bundle = new Bundle(arrayListM21h.size() + 2);
            bundle.putInt("tag_class_type", 5);
            bundle.putString("tag_class_name", name);
            for (Field field : arrayListM21h) {
                field.setAccessible(true);
                String strM10d = C0002c.m10d(field.getDeclaringClass().getName(), field.getName());
                try {
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        bundle.putParcelable(strM10d, m28o(obj2, field.getName(), cVar));
                    }
                } catch (IllegalAccessException e10) {
                    throw new d(C0001b.m5e("Field is not accessible: ", strM10d), cVar, e10);
                }
            }
            return bundle;
        } catch (NoSuchMethodException e11) {
            throw new d("Class to deserialize is missing a no args constructor: ".concat(name), cVar, e11);
        }
    }

    /* JADX INFO: renamed from: n */
    public static Bundle m27n(Object obj, c cVar) throws C0005f {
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
            throw new d("Unsupported primitive type: ".concat(obj.getClass().getName()), cVar);
        }
        bundle.putParcelable("tag_value", (Parcelable) obj);
        return bundle;
    }

    /* JADX INFO: renamed from: o */
    public static Bundle m28o(Object obj, String str, c cVar) throws C0005f {
        ArrayDeque<b> arrayDeque = cVar.f6b;
        if (obj != null) {
            Iterator<b> it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (it.next().f3a == obj) {
                    throw new a("Found cycle while bundling type ".concat(obj.getClass().getSimpleName()), cVar);
                }
            }
        }
        c cVar2 = new c(obj, str, arrayDeque);
        try {
            if (obj == null) {
                throw new d("Bundling of null object is not supported", cVar2);
            }
            if (obj instanceof IconCompat) {
                Bundle bundle = new Bundle(2);
                bundle.putInt("tag_class_type", 6);
                bundle.putBundle("tag_value", ((IconCompat) obj).m11645h());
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
                    Bundle bundleM25l = m25l((Map) obj, cVar2);
                    cVar2.close();
                    return bundleM25l;
                }
                if (obj instanceof List) {
                    Bundle bundleM23j = m23j((List) obj, cVar2);
                    bundleM23j.putInt("tag_class_type", 4);
                    cVar2.close();
                    return bundleM23j;
                }
                if (obj instanceof Set) {
                    Bundle bundleM23j2 = m23j((Set) obj, cVar2);
                    bundleM23j2.putInt("tag_class_type", 3);
                    cVar2.close();
                    return bundleM23j2;
                }
                if (obj.getClass().isEnum()) {
                    Bundle bundleM24k = m24k(obj, cVar2);
                    cVar2.close();
                    return bundleM24k;
                }
                if (obj instanceof Class) {
                    Bundle bundle4 = new Bundle(2);
                    bundle4.putInt("tag_class_type", 8);
                    bundle4.putString("tag_value", ((Class) obj).getName());
                    cVar2.close();
                    return bundle4;
                }
                if (obj.getClass().isArray()) {
                    throw new d("Object serializing contains an array, use a list or a set instead", cVar2);
                }
                if (!(obj instanceof C19660t)) {
                    Bundle bundleM26m = m26m(obj, cVar2);
                    cVar2.close();
                    return bundleM26m;
                }
                Bundle bundleM26244b = ((C19660t) obj).m26244b();
                bundleM26244b.putInt("tag_class_type", 10);
                cVar2.close();
                return bundleM26244b;
            }
            Bundle bundleM27n = m27n(obj, cVar2);
            cVar2.close();
            return bundleM27n;
        } catch (Throwable th2) {
            try {
                cVar2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: A.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends C0005f {
        /* JADX WARN: Illegal instructions before constructor call */
        public d(String str, c cVar) {
            StringBuilder sbM32e = C0004e.m32e(str, ", frames: ");
            sbM32e.append(cVar.m30a());
            super(sbM32e.toString());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public d(String str, c cVar, Exception exc) {
            StringBuilder sbM32e = C0004e.m32e(str, ", frames: ");
            sbM32e.append(cVar.m30a());
            super(sbM32e.toString(), exc);
        }
    }
}
