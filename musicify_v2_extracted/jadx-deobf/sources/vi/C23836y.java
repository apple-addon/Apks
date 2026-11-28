package vi;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: vi.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23836y implements WildcardType, Type {

    /* JADX INFO: renamed from: c */
    public static final C23836y f79663c = new C23836y(null, null);

    /* JADX INFO: renamed from: a */
    public final Type f79664a;

    /* JADX INFO: renamed from: b */
    public final Type f79665b;

    public C23836y(Type type, Type type2) {
        this.f79664a = type;
        this.f79665b = type2;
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
        Type type = this.f79665b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.f79665b;
        if (type != null) {
            return "? super " + C23834w.m30180a(type);
        }
        Type type2 = this.f79664a;
        if (type2 == null || C19981l.m26521c(type2, Object.class)) {
            return "?";
        }
        return "? extends " + C23834w.m30180a(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f79664a;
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
