package ai;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: ai.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8523F<T> implements InterfaceC8534k<T>, Serializable {

    /* JADX INFO: renamed from: a */
    public InterfaceC21222a<? extends T> f29511a;

    /* JADX INFO: renamed from: b */
    public Object f29512b;

    private final Object writeReplace() {
        return new C8530g(getValue());
    }

    @Override // ai.InterfaceC8534k
    public final T getValue() {
        if (this.f29512b == C8519B.f29506a) {
            InterfaceC21222a<? extends T> interfaceC21222a = this.f29511a;
            C19981l.m26522d(interfaceC21222a);
            this.f29512b = interfaceC21222a.invoke();
            this.f29511a = null;
        }
        return (T) this.f29512b;
    }

    @Override // ai.InterfaceC8534k
    public final boolean isInitialized() {
        return this.f29512b != C8519B.f29506a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
