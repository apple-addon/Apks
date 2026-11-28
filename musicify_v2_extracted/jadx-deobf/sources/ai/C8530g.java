package ai;

import java.io.Serializable;

/* JADX INFO: renamed from: ai.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8530g<T> implements InterfaceC8534k<T>, Serializable {

    /* JADX INFO: renamed from: a */
    public final T f29518a;

    public C8530g(T t9) {
        this.f29518a = t9;
    }

    @Override // ai.InterfaceC8534k
    public final T getValue() {
        return this.f29518a;
    }

    @Override // ai.InterfaceC8534k
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.f29518a);
    }
}
