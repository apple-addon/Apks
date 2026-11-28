package Ki;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends AbstractC1635h implements Ui.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f11261b;

    public u(p087dj.f fVar, Class<?> cls) {
        super(fVar);
        this.f11261b = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ui.h
    public final G a() {
        Class<?> cls = this.f11261b;
        if (cls.isPrimitive()) {
            return new E(cls);
        }
        if ((cls instanceof GenericArrayType) || cls.isArray()) {
            return new k(cls);
        }
        return cls instanceof WildcardType ? new J((WildcardType) cls) : new v(cls);
    }
}
