package p699ij;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1108D;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: ij.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19227g<T> {

    /* JADX INFO: renamed from: a */
    public final T f61473a;

    public AbstractC19227g(T t9) {
        this.f61473a = t9;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC23607z mo25599a(InterfaceC1108D interfaceC1108D);

    /* JADX INFO: renamed from: b */
    public T mo25600b() {
        return this.f61473a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        T tMo25600b = mo25600b();
        AbstractC19227g abstractC19227g = obj instanceof AbstractC19227g ? (AbstractC19227g) obj : null;
        return C19981l.m26521c(tMo25600b, abstractC19227g != null ? abstractC19227g.mo25600b() : null);
    }

    public final int hashCode() {
        T tMo25600b = mo25600b();
        if (tMo25600b != null) {
            return tMo25600b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo25600b());
    }
}
