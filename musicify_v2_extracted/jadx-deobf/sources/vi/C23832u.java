package vi;

import bi.C10075n;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: vi.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23832u implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a */
    public final Class<?> f79656a;

    /* JADX INFO: renamed from: b */
    public final Type f79657b;

    /* JADX INFO: renamed from: c */
    public final Type[] f79658c;

    /* JADX INFO: renamed from: vi.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21233l<Type, String> {

        /* JADX INFO: renamed from: a */
        public static final a f79659a = new a(1, C23834w.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

        @Override // p803oi.InterfaceC21233l
        public final String invoke(Type type) {
            Type p8 = type;
            C19981l.m26525g(p8, "p0");
            return C23834w.m30180a(p8);
        }
    }

    public C23832u(Class cls, Type type, ArrayList arrayList) {
        this.f79656a = cls;
        this.f79657b = type;
        this.f79658c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        if (C19981l.m26521c(this.f79656a, parameterizedType.getRawType()) && C19981l.m26521c(this.f79657b, parameterizedType.getOwnerType())) {
            return Arrays.equals(this.f79658c, parameterizedType.getActualTypeArguments());
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f79658c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f79657b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f79656a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Class<?> cls = this.f79656a;
        Type type = this.f79657b;
        if (type != null) {
            sb2.append(C23834w.m30180a(type));
            sb2.append("$");
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(C23834w.m30180a(cls));
        }
        Type[] typeArr = this.f79658c;
        if (typeArr.length != 0) {
            C10075n.m14366Z(typeArr, sb2, ", ", "<", ">", "...", a.f79659a);
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int iHashCode = this.f79656a.hashCode();
        Type type = this.f79657b;
        return Arrays.hashCode(this.f79658c) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
