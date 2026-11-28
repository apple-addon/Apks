package p503yi;

import Di.i;
import Di.j;
import Hi.T;
import java.lang.reflect.Member;
import kotlin.jvm.internal.l;
import p020ai.m;
import p445vi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Y<T, V> extends a0<V> implements n<T, V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Object f85697H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Object f85698L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, V> extends a0.b<V> implements n.a<T, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Y<T, V> f85699k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Y<T, ? extends V> property) {
            l.g(property, "property");
            this.f85699k = property;
        }

        @Override // vi.l.a
        public final p445vi.l g() {
            return this.f85699k;
        }

        @Override // p308oi.l
        public final V invoke(T t9) {
            return this.f85699k.get(t9);
        }

        @Override // yi.a0.a
        public final a0 w() {
            return this.f85699k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        l.g(container, "container");
        l.g(name, "name");
        l.g(signature, "signature");
        m mVar = m.PUBLICATION;
        this.f85697H = p020ai.l.a(mVar, new i(this, 1));
        this.f85698L = p020ai.l.a(mVar, new j(this, 2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.n
    public final V get(T t9) {
        return ((a) this.f85697H.getValue()).call(t9);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    @Override // p445vi.n
    public final Object getDelegate(T t9) {
        return w((Member) this.f85698L.getValue(), t9);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.l
    public final vi.l.b getGetter() {
        return (a) this.f85697H.getValue();
    }

    @Override // p308oi.l
    public final V invoke(T t9) {
        return get(t9);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.a0
    public final a0.b y() {
        return (a) this.f85697H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.l
    public final n.a getGetter() {
        return (a) this.f85697H.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(E container, T descriptor) {
        super(container, descriptor);
        l.g(container, "container");
        l.g(descriptor, "descriptor");
        m mVar = m.PUBLICATION;
        this.f85697H = p020ai.l.a(mVar, new i(this, 1));
        this.f85698L = p020ai.l.a(mVar, new j(this, 2));
    }
}
