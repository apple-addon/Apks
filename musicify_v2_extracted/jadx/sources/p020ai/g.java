package p020ai;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> implements k<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f29104a;

    public g(T t9) {
        this.f29104a = t9;
    }

    @Override // p020ai.k
    public final T getValue() {
        return this.f29104a;
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.f29104a);
    }
}
