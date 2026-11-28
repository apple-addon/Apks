package p013Ad;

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
import p035Bd.C0358g;
import p138G8.C1592m;
import p195J3.C2460I;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: Ad.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0127m implements Serializable {

    /* JADX INFO: renamed from: e */
    public static final String[] f407e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC21189g[] f408f;

    /* JADX INFO: renamed from: g */
    public static final C0127m f409g;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final String[] f410a;

    /* JADX INFO: renamed from: b */
    public final AbstractC21189g[] f411b;

    /* JADX INFO: renamed from: c */
    public final String[] f412c;

    /* JADX INFO: renamed from: d */
    public final int f413d;

    /* JADX INFO: renamed from: Ad.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Class<?> f414a;

        /* JADX INFO: renamed from: b */
        public final AbstractC21189g[] f415b;

        /* JADX INFO: renamed from: c */
        public final int f416c;

        public a(Class<?> cls, AbstractC21189g[] abstractC21189gArr, int i10) {
            this.f414a = cls;
            this.f415b = abstractC21189gArr;
            this.f416c = i10;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f416c == aVar.f416c && this.f414a == aVar.f414a) {
                AbstractC21189g[] abstractC21189gArr = this.f415b;
                int length = abstractC21189gArr.length;
                AbstractC21189g[] abstractC21189gArr2 = aVar.f415b;
                if (length == abstractC21189gArr2.length) {
                    for (int i10 = 0; i10 < length; i10++) {
                        if (!abstractC21189gArr[i10].equals(abstractC21189gArr2[i10])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f416c;
        }

        public final String toString() {
            return this.f414a.getName().concat("<>");
        }
    }

    /* JADX INFO: renamed from: Ad.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final TypeVariable<?>[] f417a = AbstractList.class.getTypeParameters();

        /* JADX INFO: renamed from: b */
        public static final TypeVariable<?>[] f418b = Collection.class.getTypeParameters();

        /* JADX INFO: renamed from: c */
        public static final TypeVariable<?>[] f419c = Iterable.class.getTypeParameters();

        /* JADX INFO: renamed from: d */
        public static final TypeVariable<?>[] f420d = List.class.getTypeParameters();

        /* JADX INFO: renamed from: e */
        public static final TypeVariable<?>[] f421e = ArrayList.class.getTypeParameters();

        /* JADX INFO: renamed from: f */
        public static final TypeVariable<?>[] f422f = Map.class.getTypeParameters();

        /* JADX INFO: renamed from: g */
        public static final TypeVariable<?>[] f423g = HashMap.class.getTypeParameters();

        /* JADX INFO: renamed from: h */
        public static final TypeVariable<?>[] f424h = LinkedHashMap.class.getTypeParameters();
    }

    static {
        String[] strArr = new String[0];
        f407e = strArr;
        AbstractC21189g[] abstractC21189gArr = new AbstractC21189g[0];
        f408f = abstractC21189gArr;
        f409g = new C0127m(strArr, abstractC21189gArr, null);
    }

    public C0127m(String[] strArr, AbstractC21189g[] abstractC21189gArr, String[] strArr2) {
        strArr = strArr == null ? f407e : strArr;
        this.f410a = strArr;
        abstractC21189gArr = abstractC21189gArr == null ? f408f : abstractC21189gArr;
        this.f411b = abstractC21189gArr;
        if (strArr.length != abstractC21189gArr.length) {
            StringBuilder sb2 = new StringBuilder("Mismatching names (");
            sb2.append(strArr.length);
            sb2.append("), types (");
            throw new IllegalArgumentException(C1592m.m2677b(abstractC21189gArr.length, ")", sb2));
        }
        int length = abstractC21189gArr.length;
        int i10 = 1;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.f411b[i11].f69048c;
        }
        this.f412c = strArr2;
        this.f413d = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C0127m m292a(Class<?> cls, AbstractC21189g abstractC21189g) {
        TypeVariable[] typeParameters;
        if (cls == Collection.class) {
            typeParameters = b.f418b;
        } else if (cls == List.class) {
            typeParameters = b.f420d;
        } else if (cls == ArrayList.class) {
            typeParameters = b.f421e;
        } else if (cls == AbstractList.class) {
            typeParameters = b.f417a;
        } else if (cls == Iterable.class) {
            typeParameters = b.f419c;
        } else {
            TypeVariable<?>[] typeVariableArr = b.f417a;
            typeParameters = cls.getTypeParameters();
        }
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 1) {
            return new C0127m(new String[]{typeParameters[0].getName()}, new AbstractC21189g[]{abstractC21189g}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    /* JADX INFO: renamed from: b */
    public static C0127m m293b(Class<?> cls, AbstractC21189g abstractC21189g, AbstractC21189g abstractC21189g2) {
        TypeVariable[] typeParameters;
        if (cls == Map.class) {
            typeParameters = b.f422f;
        } else if (cls == HashMap.class) {
            typeParameters = b.f423g;
        } else if (cls == LinkedHashMap.class) {
            typeParameters = b.f424h;
        } else {
            TypeVariable<?>[] typeVariableArr = b.f417a;
            typeParameters = cls.getTypeParameters();
        }
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 2) {
            return new C0127m(new String[]{typeParameters[0].getName(), typeParameters[1].getName()}, new AbstractC21189g[]{abstractC21189g, abstractC21189g2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    /* JADX INFO: renamed from: c */
    public static C0127m m294c(Class<?> cls, AbstractC21189g[] abstractC21189gArr) {
        String[] strArr;
        int length = abstractC21189gArr.length;
        if (length == 1) {
            return m292a(cls, abstractC21189gArr[0]);
        }
        if (length == 2) {
            return m293b(cls, abstractC21189gArr[0], abstractC21189gArr[1]);
        }
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f407e;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i10 = 0; i10 < length2; i10++) {
                strArr[i10] = typeParameters[i10].getName();
            }
        }
        if (strArr.length == abstractC21189gArr.length) {
            return new C0127m(strArr, abstractC21189gArr, null);
        }
        StringBuilder sb2 = new StringBuilder("Cannot create TypeBindings for class ");
        C2460I.m3874b(cls, sb2, " with ");
        sb2.append(abstractC21189gArr.length);
        sb2.append(" type parameter");
        sb2.append(abstractC21189gArr.length == 1 ? "" : "s");
        sb2.append(": class expects ");
        sb2.append(strArr.length);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public final List<AbstractC21189g> m295d() {
        AbstractC21189g[] abstractC21189gArr = this.f411b;
        return abstractC21189gArr.length == 0 ? Collections.EMPTY_LIST : Arrays.asList(abstractC21189gArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C0358g.m587k(C0127m.class, obj)) {
            return false;
        }
        AbstractC21189g[] abstractC21189gArr = this.f411b;
        int length = abstractC21189gArr.length;
        AbstractC21189g[] abstractC21189gArr2 = ((C0127m) obj).f411b;
        if (length != abstractC21189gArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (!abstractC21189gArr2[i10].equals(abstractC21189gArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f413d;
    }

    public Object readResolve() {
        String[] strArr = this.f410a;
        return (strArr == null || strArr.length == 0) ? f409g : this;
    }

    public final String toString() {
        AbstractC21189g[] abstractC21189gArr = this.f411b;
        if (abstractC21189gArr.length == 0) {
            return "<>";
        }
        StringBuilder sb2 = new StringBuilder("<");
        int length = abstractC21189gArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            AbstractC21189g abstractC21189g = abstractC21189gArr[i10];
            StringBuilder sb3 = new StringBuilder(40);
            abstractC21189g.mo252m1(sb3);
            sb2.append(sb3.toString());
        }
        sb2.append('>');
        return sb2.toString();
    }
}
