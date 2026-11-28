package p020ai;

import java.io.Serializable;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F<T> implements k<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a<? extends T> f29097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29098b;

    private final Object writeReplace() {
        return new g(getValue());
    }

    @Override // p020ai.k
    public final T getValue() {
        if (this.f29098b == B.f29092a) {
            a<? extends T> aVar = this.f29097a;
            l.d(aVar);
            this.f29098b = aVar.invoke();
            this.f29097a = null;
        }
        return (T) this.f29098b;
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
        return this.f29098b != B.f29092a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
