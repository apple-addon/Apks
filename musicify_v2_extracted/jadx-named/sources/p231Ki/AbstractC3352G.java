package p231Ki;

import dj.C18164c;
import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6862w;

/* JADX INFO: renamed from: Ki.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3352G implements InterfaceC6862w {
    /* JADX INFO: renamed from: H */
    public abstract Type mo5230H();

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC3352G) && C19981l.m26521c(mo5230H(), ((AbstractC3352G) obj).mo5230H());
    }

    public final int hashCode() {
        return mo5230H().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + mo5230H();
    }

    @Override // p435Ui.InterfaceC6843d
    /* JADX INFO: renamed from: x */
    public InterfaceC6840a mo5224x(C18164c fqName) {
        Object next;
        C19981l.m26525g(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C19981l.m26521c(((InterfaceC6840a) next).mo5239e().m24160a(), fqName)) {
                return (InterfaceC6840a) next;
            }
        }
        next = null;
        return (InterfaceC6840a) next;
    }
}
