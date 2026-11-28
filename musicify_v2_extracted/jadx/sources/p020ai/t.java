package p020ai;

import java.io.Serializable;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> implements k<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a<? extends T> f29116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f29117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29118c;

    public t(a initializer) {
        l.g(initializer, "initializer");
        this.f29116a = initializer;
        this.f29117b = B.f29092a;
        this.f29118c = this;
    }

    private final Object writeReplace() {
        return new g(getValue());
    }

    @Override // p020ai.k
    public final T getValue() {
        T tInvoke;
        T t9 = (T) this.f29117b;
        B b10 = B.f29092a;
        if (t9 != b10) {
            return t9;
        }
        synchronized (this.f29118c) {
            tInvoke = (T) this.f29117b;
            if (tInvoke == b10) {
                a<? extends T> aVar = this.f29116a;
                l.d(aVar);
                tInvoke = aVar.invoke();
                this.f29117b = tInvoke;
                this.f29116a = null;
            }
        }
        return tInvoke;
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
        return this.f29117b != B.f29092a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
