package p169hi;

import J3.r;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3139c;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T extends Enum<T>> extends AbstractC3139c<T> implements a<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f59252a;

    public b(T[] entries) {
        l.g(entries, "entries");
        this.f59252a = entries;
    }

    private final Object writeReplace() {
        return new c(this.f59252a);
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        l.g(element, "element");
        return ((Enum) n.W(element.ordinal(), this.f59252a)) == element;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f59252a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        T[] tArr = this.f59252a;
        int length = tArr.length;
        if (i10 < 0 || i10 >= length) {
            throw new IndexOutOfBoundsException(r.d(i10, length, "index: ", ", size: "));
        }
        return tArr[i10];
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        l.g(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) n.W(iOrdinal, this.f59252a)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        l.g(element, "element");
        return indexOf(element);
    }
}
