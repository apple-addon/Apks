package p503yi;

import Hi.T;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.m;
import p445vi.h;
import p445vi.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L<T, V> extends Y<T, V> implements j<T, V> {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Object f85665M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, V> extends a0.c<V> implements j.a<T, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final L<T, V> f85666k;

        public a(L<T, V> property) {
            l.g(property, "property");
            this.f85666k = property;
        }

        @Override // vi.l.a
        public final p445vi.l g() {
            return this.f85666k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p308oi.p
        public final Unit invoke(Object obj, Object obj2) throws p464wi.a {
            ((a) this.f85666k.f85665M.getValue()).call(obj, obj2);
            return Unit.f62964a;
        }

        @Override // yi.a0.a
        public final a0 w() {
            return this.f85666k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        l.g(container, "container");
        l.g(name, "name");
        l.g(signature, "signature");
        this.f85665M = p020ai.l.a(m.PUBLICATION, new K(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.h
    public final h.a e() {
        return (a) this.f85665M.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.j, p445vi.h
    public final j.a e() {
        return (a) this.f85665M.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(E container, T descriptor) {
        super(container, descriptor);
        l.g(container, "container");
        l.g(descriptor, "descriptor");
        this.f85665M = p020ai.l.a(m.PUBLICATION, new K(this));
    }
}
