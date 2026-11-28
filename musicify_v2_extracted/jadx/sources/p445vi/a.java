package p445vi;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f77886a;

    public a(Type elementType) {
        l.g(elementType, "elementType");
        this.f77886a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return l.c(this.f77886a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f77886a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return w.a(this.f77886a) + "[]";
    }

    public final int hashCode() {
        return this.f77886a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
