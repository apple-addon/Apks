package Ki;

import Ui.InterfaceC2500a;
import java.lang.reflect.Type;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G implements Ui.w {
    public abstract Type H();

    public final boolean equals(Object obj) {
        return (obj instanceof G) && kotlin.jvm.internal.l.c(H(), ((G) obj).H());
    }

    public final int hashCode() {
        return H().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + H();
    }

    @Override // Ui.d
    public InterfaceC2500a x(p087dj.c fqName) {
        Object next;
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.jvm.internal.l.c(((InterfaceC2500a) next).e().a(), fqName)) {
                return (InterfaceC2500a) next;
            }
        }
        next = null;
        return (InterfaceC2500a) next;
    }
}
