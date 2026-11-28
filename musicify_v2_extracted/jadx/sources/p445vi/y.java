package p445vi;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements WildcardType, Type {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f77898c = new y(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f77899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f77900b;

    public y(Type type, Type type2) {
        this.f77899a = type;
        this.f77900b = type2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f77900b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.f77900b;
        if (type != null) {
            return "? super " + w.a(type);
        }
        Type type2 = this.f77899a;
        if (type2 == null || l.c(type2, Object.class)) {
            return "?";
        }
        return "? extends " + w.a(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f77899a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public final int hashCode() {
        return Arrays.hashCode(getLowerBounds()) ^ Arrays.hashCode(getUpperBounds());
    }

    public final String toString() {
        return getTypeName();
    }
}
