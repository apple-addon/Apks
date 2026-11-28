package ai;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: ai.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8543t<T> implements InterfaceC8534k<T>, Serializable {

    /* JADX INFO: renamed from: a */
    public InterfaceC21222a<? extends T> f29530a;

    /* JADX INFO: renamed from: b */
    public volatile Object f29531b;

    /* JADX INFO: renamed from: c */
    public final Object f29532c;

    public C8543t(InterfaceC21222a initializer) {
        C19981l.m26525g(initializer, "initializer");
        this.f29530a = initializer;
        this.f29531b = C8519B.f29506a;
        this.f29532c = this;
    }

    private final Object writeReplace() {
        return new C8530g(getValue());
    }

    @Override // ai.InterfaceC8534k
    public final T getValue() {
        T tInvoke;
        T t9 = (T) this.f29531b;
        C8519B c8519b = C8519B.f29506a;
        if (t9 != c8519b) {
            return t9;
        }
        synchronized (this.f29532c) {
            tInvoke = (T) this.f29531b;
            if (tInvoke == c8519b) {
                InterfaceC21222a<? extends T> interfaceC21222a = this.f29530a;
                C19981l.m26522d(interfaceC21222a);
                tInvoke = interfaceC21222a.invoke();
                this.f29531b = tInvoke;
                this.f29530a = null;
            }
        }
        return tInvoke;
    }

    @Override // ai.InterfaceC8534k
    public final boolean isInitialized() {
        return this.f29531b != C8519B.f29506a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
