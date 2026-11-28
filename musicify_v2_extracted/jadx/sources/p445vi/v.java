package p445vi;

import A.b;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.o;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements TypeVariable<GenericDeclaration>, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f77895a;

    public v(q typeParameter) {
        l.g(typeParameter, "typeParameter");
        this.f77895a = typeParameter;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !this.f77895a.getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        List<p> upperBounds = this.f77895a.getUpperBounds();
        ArrayList arrayList = new ArrayList(p.A(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(w.b((p) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new o(b.e("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f77895a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return this.f77895a.getName();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return this.f77895a.getName();
    }

    public final int hashCode() {
        this.f77895a.getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return this.f77895a.getName();
    }
}
