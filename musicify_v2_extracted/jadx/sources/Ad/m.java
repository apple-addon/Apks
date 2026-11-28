package Ad;

import J3.I;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p303od.g[] f438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f439g;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p303od.g[] f441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f443d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p303od.g[] f445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f446c;

        public a(Class<?> cls, p303od.g[] gVarArr, int i10) {
            this.f444a = cls;
            this.f445b = gVarArr;
            this.f446c = i10;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f446c == aVar.f446c && this.f444a == aVar.f444a) {
                p303od.g[] gVarArr = this.f445b;
                int length = gVarArr.length;
                p303od.g[] gVarArr2 = aVar.f445b;
                if (length == gVarArr2.length) {
                    for (int i10 = 0; i10 < length; i10++) {
                        if (!gVarArr[i10].equals(gVarArr2[i10])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f446c;
        }

        public final String toString() {
            return this.f444a.getName().concat("<>");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TypeVariable<?>[] f447a = AbstractList.class.getTypeParameters();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeVariable<?>[] f448b = Collection.class.getTypeParameters();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TypeVariable<?>[] f449c = Iterable.class.getTypeParameters();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TypeVariable<?>[] f450d = List.class.getTypeParameters();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final TypeVariable<?>[] f451e = ArrayList.class.getTypeParameters();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final TypeVariable<?>[] f452f = Map.class.getTypeParameters();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final TypeVariable<?>[] f453g = HashMap.class.getTypeParameters();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final TypeVariable<?>[] f454h = LinkedHashMap.class.getTypeParameters();
    }

    static {
        String[] strArr = new String[0];
        f437e = strArr;
        p303od.g[] gVarArr = new p303od.g[0];
        f438f = gVarArr;
        f439g = new m(strArr, gVarArr, null);
    }

    public m(String[] strArr, p303od.g[] gVarArr, String[] strArr2) {
        strArr = strArr == null ? f437e : strArr;
        this.f440a = strArr;
        gVarArr = gVarArr == null ? f438f : gVarArr;
        this.f441b = gVarArr;
        if (strArr.length != gVarArr.length) {
            StringBuilder sb2 = new StringBuilder("Mismatching names (");
            sb2.append(strArr.length);
            sb2.append("), types (");
            throw new IllegalArgumentException(G8.m.b(gVarArr.length, ")", sb2));
        }
        int length = gVarArr.length;
        int i10 = 1;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.f441b[i11].f67371c;
        }
        this.f442c = strArr2;
        this.f443d = i10;
    }

    public static m a(Class<?> cls, p303od.g gVar) {
        TypeVariable[] typeParameters;
        if (cls == Collection.class) {
            typeParameters = b.f448b;
        } else if (cls == List.class) {
            typeParameters = b.f450d;
        } else if (cls == ArrayList.class) {
            typeParameters = b.f451e;
        } else if (cls == AbstractList.class) {
            typeParameters = b.f447a;
        } else if (cls == Iterable.class) {
            typeParameters = b.f449c;
        } else {
            TypeVariable<?>[] typeVariableArr = b.f447a;
            typeParameters = cls.getTypeParameters();
        }
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 1) {
            return new m(new String[]{typeParameters[0].getName()}, new p303od.g[]{gVar}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    public static m b(Class<?> cls, p303od.g gVar, p303od.g gVar2) {
        TypeVariable[] typeParameters;
        if (cls == Map.class) {
            typeParameters = b.f452f;
        } else if (cls == HashMap.class) {
            typeParameters = b.f453g;
        } else if (cls == LinkedHashMap.class) {
            typeParameters = b.f454h;
        } else {
            TypeVariable<?>[] typeVariableArr = b.f447a;
            typeParameters = cls.getTypeParameters();
        }
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 2) {
            return new m(new String[]{typeParameters[0].getName(), typeParameters[1].getName()}, new p303od.g[]{gVar, gVar2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    public static m c(Class<?> cls, p303od.g[] gVarArr) {
        String[] strArr;
        int length = gVarArr.length;
        if (length == 1) {
            return a(cls, gVarArr[0]);
        }
        if (length == 2) {
            return b(cls, gVarArr[0], gVarArr[1]);
        }
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f437e;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i10 = 0; i10 < length2; i10++) {
                strArr[i10] = typeParameters[i10].getName();
            }
        }
        if (strArr.length == gVarArr.length) {
            return new m(strArr, gVarArr, null);
        }
        StringBuilder sb2 = new StringBuilder("Cannot create TypeBindings for class ");
        I.b(cls, sb2, " with ");
        sb2.append(gVarArr.length);
        sb2.append(" type parameter");
        sb2.append(gVarArr.length == 1 ? "" : "s");
        sb2.append(": class expects ");
        sb2.append(strArr.length);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final List<p303od.g> d() {
        p303od.g[] gVarArr = this.f441b;
        return gVarArr.length == 0 ? Collections.EMPTY_LIST : Arrays.asList(gVarArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!Bd.g.k(m.class, obj)) {
            return false;
        }
        p303od.g[] gVarArr = this.f441b;
        int length = gVarArr.length;
        p303od.g[] gVarArr2 = ((m) obj).f441b;
        if (length != gVarArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (!gVarArr2[i10].equals(gVarArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f443d;
    }

    public Object readResolve() {
        String[] strArr = this.f440a;
        return (strArr == null || strArr.length == 0) ? f439g : this;
    }

    public final String toString() {
        p303od.g[] gVarArr = this.f441b;
        if (gVarArr.length == 0) {
            return "<>";
        }
        StringBuilder sb2 = new StringBuilder("<");
        int length = gVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            p303od.g gVar = gVarArr[i10];
            StringBuilder sb3 = new StringBuilder(40);
            gVar.m1(sb3);
            sb2.append(sb3.toString());
        }
        sb2.append('>');
        return sb2.toString();
    }
}
