package p625ei;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ei.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18311f implements InterfaceC18310e, Serializable {

    /* JADX INFO: renamed from: a */
    public static final C18311f f58862a = new C18311f();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return f58862a;
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> key) {
        C19981l.m26525g(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> key) {
        C19981l.m26525g(key, "key");
        return this;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e context) {
        C19981l.m26525g(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return r10;
    }
}
