package vi;

import ai.C8538o;
import bi.C10077p;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;

/* JADX INFO: renamed from: vi.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23833v implements TypeVariable<GenericDeclaration>, Type {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23828q f79660a;

    public C23833v(InterfaceC23828q typeParameter) {
        C19981l.m26525g(typeParameter, "typeParameter");
        this.f79660a = typeParameter;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !this.f79660a.getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        List<InterfaceC23827p> upperBounds = this.f79660a.getUpperBounds();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(C23834w.m30181b((InterfaceC23827p) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new C8538o(C0001b.m5e("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f79660a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return this.f79660a.getName();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return this.f79660a.getName();
    }

    public final int hashCode() {
        this.f79660a.getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return this.f79660a.getName();
    }
}
