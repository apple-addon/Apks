package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements ei.e.b<D<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<?> f22912a;

    public E(ThreadLocal<?> threadLocal) {
        this.f22912a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E) && kotlin.jvm.internal.l.c(this.f22912a, ((E) obj).f22912a);
    }

    public final int hashCode() {
        return this.f22912a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f22912a + ')';
    }
}
