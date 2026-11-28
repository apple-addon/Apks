package p445vi;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C5267k;
import p042bi.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f77891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f77892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type[] f77893c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements l<Type, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f77894a = new a(1, w.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

        @Override // p308oi.l
        public final String invoke(Type type) {
            Type p8 = type;
            kotlin.jvm.internal.l.g(p8, "p0");
            return w.a(p8);
        }
    }

    public u(Class cls, Type type, ArrayList arrayList) {
        this.f77891a = cls;
        this.f77892b = type;
        this.f77893c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        if (kotlin.jvm.internal.l.c(this.f77891a, parameterizedType.getRawType()) && kotlin.jvm.internal.l.c(this.f77892b, parameterizedType.getOwnerType())) {
            return Arrays.equals(this.f77893c, parameterizedType.getActualTypeArguments());
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f77893c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f77892b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f77891a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Class<?> cls = this.f77891a;
        Type type = this.f77892b;
        if (type != null) {
            sb2.append(w.a(type));
            sb2.append("$");
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(w.a(cls));
        }
        Type[] typeArr = this.f77893c;
        if (typeArr.length != 0) {
            n.Z(typeArr, sb2, ", ", "<", ">", "...", a.f77894a);
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int iHashCode = this.f77891a.hashCode();
        Type type = this.f77892b;
        return Arrays.hashCode(this.f77893c) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
