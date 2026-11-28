package p503yi;

import Hi.T;
import kotlin.jvm.internal.AbstractC5259c;
import kotlin.jvm.internal.l;
import p020ai.m;
import p288nj.p;
import p445vi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Z<D, E, V> extends a0<V> implements o<D, E, V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Object f85700H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Object f85701L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<D, E, V> extends a0.b<V> implements o.a<D, E, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Z<D, E, V> f85702k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Z<D, E, ? extends V> property) {
            l.g(property, "property");
            this.f85702k = property;
        }

        @Override // vi.l.a
        public final p445vi.l g() {
            return this.f85702k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p308oi.p
        public final V invoke(D d10, E e10) {
            return ((a) this.f85702k.f85700H.getValue()).call(d10, e10);
        }

        @Override // yi.a0.a
        public final a0 w() {
            return this.f85702k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(E container, String name, String signature) {
        super(container, name, signature, AbstractC5259c.NO_RECEIVER);
        l.g(container, "container");
        l.g(name, "name");
        l.g(signature, "signature");
        m mVar = m.PUBLICATION;
        this.f85700H = p020ai.l.a(mVar, new p(this, 1));
        this.f85701L = p020ai.l.a(mVar, new Di.m(this, 2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.l
    public final vi.l.b getGetter() {
        return (a) this.f85700H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.p
    public final V invoke(D d10, E e10) {
        return ((a) this.f85700H.getValue()).call(d10, e10);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.a0
    public final a0.b y() {
        return (a) this.f85700H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.l
    public final o.a getGetter() {
        return (a) this.f85700H.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(E container, T descriptor) {
        super(container, descriptor);
        l.g(container, "container");
        l.g(descriptor, "descriptor");
        m mVar = m.PUBLICATION;
        this.f85700H = p020ai.l.a(mVar, new p(this, 1));
        this.f85701L = p020ai.l.a(mVar, new Di.m(this, 2));
    }
}
