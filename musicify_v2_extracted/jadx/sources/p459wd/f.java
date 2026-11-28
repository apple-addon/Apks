package p459wd;

import Ad.e;
import Ad.m;
import Ad.n;
import Bd.g;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends j {
    @Override // p440vd.b
    public String a(Object obj) {
        return c(obj, obj.getClass(), this.f82317a);
    }

    @Override // p440vd.b
    public final String b(Class cls, Object obj) {
        return c(obj, cls, this.f82317a);
    }

    public final String c(Object obj, Class<?> cls, n nVar) {
        Class<?> superclass;
        m mVar;
        Class<?> superclass2;
        m mVar2;
        if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (name.startsWith("java.util.")) {
            if (obj instanceof EnumSet) {
                EnumSet enumSet = (EnumSet) obj;
                Annotation[] annotationArr = g.f1245a;
                if (enumSet.isEmpty()) {
                    Field field = g.b.f1251c.f1252a;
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
                p303od.g gVarC = nVar.c(null, superclass2, n.f464d);
                String[] strArr = m.f437e;
                TypeVariable[] typeParameters = EnumSet.class.getTypeParameters();
                int length = typeParameters == null ? 0 : typeParameters.length;
                if (length == 0) {
                    mVar2 = m.f439g;
                } else {
                    if (length != 1) {
                        throw new IllegalArgumentException("Cannot create TypeBindings for class " + EnumSet.class.getName() + " with 1 type parameter: class expects " + length);
                    }
                    mVar2 = new m(new String[]{typeParameters[0].getName()}, new p303od.g[]{gVarC}, null);
                }
                e eVar = (e) nVar.c(null, EnumSet.class, mVar2);
                if (mVar2.f441b.length == 0) {
                    p303od.g gVarL1 = eVar.j1(Collection.class).l1();
                    if (!gVarL1.equals(gVarC)) {
                        throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", g.o(EnumSet.class), gVarC, gVarL1));
                    }
                }
                return eVar.I1();
            }
            if (obj instanceof EnumMap) {
                EnumMap enumMap = (EnumMap) obj;
                Annotation[] annotationArr2 = g.f1245a;
                if (enumMap.isEmpty()) {
                    Field field2 = g.b.f1251c.f1253b;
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
                m mVar3 = n.f464d;
                p303od.g gVarC2 = nVar.c(null, superclass, mVar3);
                p303od.g gVarC3 = nVar.c(null, Object.class, mVar3);
                p303od.g[] gVarArr = {gVarC2, gVarC3};
                String[] strArr2 = m.f437e;
                TypeVariable[] typeParameters2 = EnumMap.class.getTypeParameters();
                if (typeParameters2 == null || typeParameters2.length == 0) {
                    mVar = m.f439g;
                } else {
                    int length2 = typeParameters2.length;
                    String[] strArr3 = new String[length2];
                    for (int i10 = 0; i10 < length2; i10++) {
                        strArr3[i10] = typeParameters2[i10].getName();
                    }
                    if (length2 != 2) {
                        throw new IllegalArgumentException("Cannot create TypeBindings for class " + EnumMap.class.getName() + " with 2 type parameters: class expects " + length2);
                    }
                    mVar = new m(strArr3, gVarArr, null);
                }
                Ad.g gVar = (Ad.g) nVar.c(null, EnumMap.class, mVar);
                if (mVar.f441b.length == 0) {
                    p303od.g gVarJ1 = gVar.j1(Map.class);
                    p303od.g gVarO1 = gVarJ1.o1();
                    if (!gVarO1.equals(gVarC2)) {
                        throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", g.o(EnumMap.class), gVarC2, gVarO1));
                    }
                    p303od.g gVarL2 = gVarJ1.l1();
                    if (!gVarL2.equals(gVarC3)) {
                        throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", g.o(EnumMap.class), gVarC3, gVarL2));
                    }
                }
                return gVar.I1();
            }
        } else if (name.indexOf(36) >= 0 && g.j(cls) != null) {
            p303od.g gVar2 = this.f82318b;
            if (g.j(gVar2.f67370b) == null) {
                return gVar2.f67370b.getName();
            }
        }
        return name;
    }
}
