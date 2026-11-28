package p020Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Unit;
import p000A.C0004e;
import p174I3.C2212d;
import p195J3.C2495e;

/* JADX INFO: renamed from: Ak.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0182K {

    /* JADX INFO: renamed from: a */
    public static final Type[] f610a = new Type[0];

    /* JADX INFO: renamed from: b */
    public static boolean f611b = true;

    /* JADX INFO: renamed from: Ak.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements GenericArrayType {

        /* JADX INFO: renamed from: a */
        public final Type f612a;

        public a(Type type) {
            this.f612a = type;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C0182K.m358b(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.f612a;
        }

        public final int hashCode() {
            return this.f612a.hashCode();
        }

        public final String toString() {
            return C0182K.m371o(this.f612a) + "[]";
        }
    }

    /* JADX INFO: renamed from: Ak.K$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ParameterizedType {

        /* JADX INFO: renamed from: a */
        public final Type f613a;

        /* JADX INFO: renamed from: b */
        public final Type f614b;

        /* JADX INFO: renamed from: c */
        public final Type[] f615c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                C0182K.m357a(type3);
            }
            this.f613a = type;
            this.f614b = type2;
            this.f615c = (Type[]) typeArr.clone();
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C0182K.m358b(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.f615c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.f613a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.f614b;
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.f615c) ^ this.f614b.hashCode();
            Type type = this.f613a;
            return (type != null ? type.hashCode() : 0) ^ iHashCode;
        }

        public final String toString() {
            Type[] typeArr = this.f615c;
            int length = typeArr.length;
            Type type = this.f614b;
            if (length == 0) {
                return C0182K.m371o(type);
            }
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(C0182K.m371o(type));
            sb2.append("<");
            sb2.append(C0182K.m371o(typeArr[0]));
            for (int i10 = 1; i10 < typeArr.length; i10++) {
                sb2.append(", ");
                sb2.append(C0182K.m371o(typeArr[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Ak.K$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements WildcardType {

        /* JADX INFO: renamed from: a */
        public final Type f616a;

        /* JADX INFO: renamed from: b */
        public final Type f617b;

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                C0182K.m357a(typeArr[0]);
                this.f617b = null;
                this.f616a = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            C0182K.m357a(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.f617b = typeArr2[0];
            this.f616a = Object.class;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C0182K.m358b(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.f617b;
            return type != null ? new Type[]{type} : C0182K.f610a;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.f616a};
        }

        public final int hashCode() {
            Type type = this.f617b;
            return (this.f616a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
        }

        public final String toString() {
            Type type = this.f617b;
            if (type != null) {
                return "? super " + C0182K.m371o(type);
            }
            Type type2 = this.f616a;
            if (type2 == Object.class) {
                return "?";
            }
            return "? extends " + C0182K.m371o(type2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m357a(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m358b(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m358b(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: c */
    public static Type m359c(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                Class<?> cls3 = interfaces[i10];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i10];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m359c(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m359c(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: d */
    public static Type m360d(int i10, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i10 >= 0 && i10 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i10];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Index ", " not in range [0,");
        sbM3981c.append(actualTypeArguments.length);
        sbM3981c.append(") for ");
        sbM3981c.append(parameterizedType);
        throw new IllegalArgumentException(sbM3981c.toString());
    }

    /* JADX INFO: renamed from: e */
    public static Class<?> m361e(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m361e(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m361e(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* JADX INFO: renamed from: f */
    public static Type m362f(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return m369m(type, cls, m359c(type, cls, Map.class));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m363g(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m363g(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m363g(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m364h(Class cls, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m365i(Type type) {
        return f611b && type == Unit.class;
    }

    /* JADX INFO: renamed from: j */
    public static IllegalArgumentException m366j(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder sbM32e = C0004e.m32e(String.format(str, objArr), "\n    for method ");
        sbM32e.append(method.getDeclaringClass().getSimpleName());
        sbM32e.append(".");
        sbM32e.append(method.getName());
        return new IllegalArgumentException(sbM32e.toString(), exc);
    }

    /* JADX INFO: renamed from: k */
    public static IllegalArgumentException m367k(Method method, int i10, String str, Object... objArr) {
        return m366j(method, null, C2212d.m3577d(str, " (", C0172A.f546a.mo338a(method, i10), ")"), objArr);
    }

    /* JADX INFO: renamed from: l */
    public static IllegalArgumentException m368l(Method method, Exception exc, int i10, String str, Object... objArr) {
        return m366j(method, exc, C2212d.m3577d(str, " (", C0172A.f546a.mo338a(method, i10), ")"), objArr);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX INFO: renamed from: m */
    public static Type m369m(Type type, Class<?> cls, Type type2) {
        Type type3;
        Type type4 = type2;
        while (type4 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type4;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls2 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls2 == null) {
                type3 = typeVariable;
            } else {
                Type typeM359c = m359c(type, cls, cls2);
                if (typeM359c instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls2.getTypeParameters();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= typeParameters.length) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i10])) {
                            type3 = ((ParameterizedType) typeM359c).getActualTypeArguments()[i10];
                            break;
                        }
                        i10++;
                    }
                } else {
                    type3 = typeVariable;
                }
            }
            if (type3 == typeVariable) {
                return type3;
            }
            type4 = type3;
        }
        if (type4 instanceof Class) {
            Class cls3 = (Class) type4;
            if (cls3.isArray()) {
                Class<?> componentType = cls3.getComponentType();
                Type typeM369m = m369m(type, cls, componentType);
                return componentType == typeM369m ? cls3 : new a(typeM369m);
            }
        }
        if (type4 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type4;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM369m2 = m369m(type, cls, genericComponentType);
            return genericComponentType == typeM369m2 ? genericArrayType : new a(typeM369m2);
        }
        if (type4 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type4;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM369m3 = m369m(type, cls, ownerType);
            boolean z10 = typeM369m3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i11 = 0; i11 < length; i11++) {
                Type typeM369m4 = m369m(type, cls, actualTypeArguments[i11]);
                if (typeM369m4 != actualTypeArguments[i11]) {
                    if (!z10) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z10 = true;
                    }
                    actualTypeArguments[i11] = typeM369m4;
                }
            }
            return z10 ? new b(typeM369m3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z11 = type4 instanceof WildcardType;
        Type type5 = type4;
        if (z11) {
            WildcardType wildcardType = (WildcardType) type4;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM369m5 = m369m(type, cls, lowerBounds[0]);
                type5 = wildcardType;
                if (typeM369m5 != lowerBounds[0]) {
                    return new c(new Type[]{Object.class}, new Type[]{typeM369m5});
                }
            } else {
                type5 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM369m6 = m369m(type, cls, upperBounds[0]);
                    type5 = wildcardType;
                    if (typeM369m6 != upperBounds[0]) {
                        return new c(new Type[]{typeM369m6}, f610a);
                    }
                }
            }
        }
        return type5;
    }

    /* JADX INFO: renamed from: n */
    public static void m370n(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m371o(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
