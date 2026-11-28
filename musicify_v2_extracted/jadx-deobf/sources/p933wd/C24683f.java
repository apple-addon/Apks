package p933wd;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import p013Ad.C0119e;
import p013Ad.C0121g;
import p013Ad.C0127m;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: wd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C24683f extends AbstractC24687j {
    @Override // p915vd.InterfaceC23740b
    /* JADX INFO: renamed from: a */
    public String mo30087a(Object obj) {
        return m30691c(obj, obj.getClass(), this.f84161a);
    }

    @Override // p915vd.InterfaceC23740b
    /* JADX INFO: renamed from: b */
    public final String mo30088b(Class cls, Object obj) {
        return m30691c(obj, cls, this.f84161a);
    }

    /* JADX INFO: renamed from: c */
    public final String m30691c(Object obj, Class<?> cls, C0128n c0128n) {
        Class<?> superclass;
        C0127m c0127m;
        Class<?> superclass2;
        C0127m c0127m2;
        if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (name.startsWith("java.util.")) {
            if (obj instanceof EnumSet) {
                EnumSet enumSet = (EnumSet) obj;
                Annotation[] annotationArr = C0358g.f1227a;
                if (enumSet.isEmpty()) {
                    Field field = C0358g.b.f1233c.f1234a;
                    if (field == null) {
                        throw new IllegalStateException("Cannot figure out type for EnumSet (odd JDK platform?)");
                    }
                    try {
                        superclass2 = (Class) field.get(enumSet);
                    } catch (Exception e10) {
                        throw new IllegalArgumentException(e10);
                    }
                } else {
                    superclass2 = ((Enum) enumSet.iterator().next()).getClass();
                    if (superclass2.getSuperclass() != Enum.class) {
                        superclass2 = superclass2.getSuperclass();
                    }
                }
                AbstractC21189g abstractC21189gM303c = c0128n.m303c(null, superclass2, C0128n.f434d);
                String[] strArr = C0127m.f407e;
                TypeVariable[] typeParameters = EnumSet.class.getTypeParameters();
                int length = typeParameters == null ? 0 : typeParameters.length;
                if (length == 0) {
                    c0127m2 = C0127m.f409g;
                } else {
                    if (length != 1) {
                        throw new IllegalArgumentException("Cannot create TypeBindings for class " + EnumSet.class.getName() + " with 1 type parameter: class expects " + length);
                    }
                    c0127m2 = new C0127m(new String[]{typeParameters[0].getName()}, new AbstractC21189g[]{abstractC21189gM303c}, null);
                }
                C0119e c0119e = (C0119e) c0128n.m303c(null, EnumSet.class, c0127m2);
                if (c0127m2.f411b.length == 0) {
                    AbstractC21189g abstractC21189gMo251l1 = c0119e.mo289j1(Collection.class).mo251l1();
                    if (!abstractC21189gMo251l1.equals(abstractC21189gM303c)) {
                        throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", C0358g.m591o(EnumSet.class), abstractC21189gM303c, abstractC21189gMo251l1));
                    }
                }
                return c0119e.mo258I1();
            }
            if (obj instanceof EnumMap) {
                EnumMap enumMap = (EnumMap) obj;
                Annotation[] annotationArr2 = C0358g.f1227a;
                if (enumMap.isEmpty()) {
                    Field field2 = C0358g.b.f1233c.f1235b;
                    if (field2 == null) {
                        throw new IllegalStateException("Cannot figure out type for EnumMap (odd JDK platform?)");
                    }
                    try {
                        superclass = (Class) field2.get(enumMap);
                    } catch (Exception e11) {
                        throw new IllegalArgumentException(e11);
                    }
                } else {
                    superclass = ((Enum) enumMap.keySet().iterator().next()).getClass();
                    if (superclass.getSuperclass() != Enum.class) {
                        superclass = superclass.getSuperclass();
                    }
                }
                C0127m c0127m3 = C0128n.f434d;
                AbstractC21189g abstractC21189gM303c2 = c0128n.m303c(null, superclass, c0127m3);
                AbstractC21189g abstractC21189gM303c3 = c0128n.m303c(null, Object.class, c0127m3);
                AbstractC21189g[] abstractC21189gArr = {abstractC21189gM303c2, abstractC21189gM303c3};
                String[] strArr2 = C0127m.f407e;
                TypeVariable[] typeParameters2 = EnumMap.class.getTypeParameters();
                if (typeParameters2 == null || typeParameters2.length == 0) {
                    c0127m = C0127m.f409g;
                } else {
                    int length2 = typeParameters2.length;
                    String[] strArr3 = new String[length2];
                    for (int i10 = 0; i10 < length2; i10++) {
                        strArr3[i10] = typeParameters2[i10].getName();
                    }
                    if (length2 != 2) {
                        throw new IllegalArgumentException("Cannot create TypeBindings for class " + EnumMap.class.getName() + " with 2 type parameters: class expects " + length2);
                    }
                    c0127m = new C0127m(strArr3, abstractC21189gArr, null);
                }
                C0121g c0121g = (C0121g) c0128n.m303c(null, EnumMap.class, c0127m);
                if (c0127m.f411b.length == 0) {
                    AbstractC21189g abstractC21189gMo289j1 = c0121g.mo289j1(Map.class);
                    AbstractC21189g abstractC21189gMo270o1 = abstractC21189gMo289j1.mo270o1();
                    if (!abstractC21189gMo270o1.equals(abstractC21189gM303c2)) {
                        throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", C0358g.m591o(EnumMap.class), abstractC21189gM303c2, abstractC21189gMo270o1));
                    }
                    AbstractC21189g abstractC21189gMo251l2 = abstractC21189gMo289j1.mo251l1();
                    if (!abstractC21189gMo251l2.equals(abstractC21189gM303c3)) {
                        throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", C0358g.m591o(EnumMap.class), abstractC21189gM303c3, abstractC21189gMo251l2));
                    }
                }
                return c0121g.mo258I1();
            }
        } else if (name.indexOf(36) >= 0 && C0358g.m586j(cls) != null) {
            AbstractC21189g abstractC21189g = this.f84162b;
            if (C0358g.m586j(abstractC21189g.f69047b) == null) {
                return abstractC21189g.f69047b.getName();
            }
        }
        return name;
    }
}
