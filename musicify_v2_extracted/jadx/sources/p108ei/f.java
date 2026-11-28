package p108ei;

import java.io.Serializable;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements e, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f57341a = new f();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return f57341a;
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> key) {
        l.g(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> key) {
        l.g(key, "key");
        return this;
    }

    @Override // p108ei.e
    public final e plus(e context) {
        l.g(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return r10;
    }
}
