package vi;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: vi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23812a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a */
    public final Type f79650a;

    public C23812a(Type elementType) {
        C19981l.m26525g(elementType, "elementType");
        this.f79650a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return C19981l.m26521c(this.f79650a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f79650a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return C23834w.m30180a(this.f79650a) + "[]";
    }

    public final int hashCode() {
        return this.f79650a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
