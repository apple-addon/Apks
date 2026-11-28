package p679hi;

import bi.AbstractC10064c;
import bi.C10075n;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.C19981l;
import p195J3.C2521r;

/* JADX INFO: renamed from: hi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18962b<T extends Enum<T>> extends AbstractC10064c<T> implements InterfaceC18961a<T>, Serializable {

    /* JADX INFO: renamed from: a */
    public final T[] f60813a;

    public C18962b(T[] entries) {
        C19981l.m26525g(entries, "entries");
        this.f60813a = entries;
    }

    private final Object writeReplace() {
        return new C18963c(this.f60813a);
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        C19981l.m26525g(element, "element");
        return ((Enum) C10075n.m14363W(element.ordinal(), this.f60813a)) == element;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f60813a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        T[] tArr = this.f60813a;
        int length = tArr.length;
        if (i10 < 0 || i10 >= length) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, length, "index: ", ", size: "));
        }
        return tArr[i10];
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        C19981l.m26525g(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) C10075n.m14363W(iOrdinal, this.f60813a)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        C19981l.m26525g(element, "element");
        return indexOf(element);
    }
}
