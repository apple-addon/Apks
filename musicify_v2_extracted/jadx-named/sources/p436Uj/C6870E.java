package p436Uj;

import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6870E implements InterfaceC18310e.b<C6869D<?>> {

    /* JADX INFO: renamed from: a */
    public final ThreadLocal<?> f23204a;

    public C6870E(ThreadLocal<?> threadLocal) {
        this.f23204a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6870E) && C19981l.m26521c(this.f23204a, ((C6870E) obj).f23204a);
    }

    public final int hashCode() {
        return this.f23204a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f23204a + ')';
    }
}
