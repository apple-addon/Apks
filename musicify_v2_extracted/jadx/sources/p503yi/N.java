package p503yi;

import Hi.T;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.m;
import p308oi.q;
import p445vi.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N<D, E, V> extends Z<D, E, V> implements h {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Object f85668M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<D, E, V> extends a0.c<V> implements q {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final N<D, E, V> f85669k;

        public a(N<D, E, V> property) {
            l.g(property, "property");
            this.f85669k = property;
        }

        @Override // vi.l.a
        public final p445vi.l g() {
            return this.f85669k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p308oi.q
        public final Object invoke(Object obj, Object obj2, Object obj3) throws p464wi.a {
            ((a) this.f85669k.f85668M.getValue()).call(obj, obj2, obj3);
            return Unit.f62964a;
        }

        @Override // yi.a0.a
        public final a0 w() {
            return this.f85669k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(E container, T descriptor) {
        super(container, descriptor);
        l.g(container, "container");
        l.g(descriptor, "descriptor");
        this.f85668M = p020ai.l.a(m.PUBLICATION, new M(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.h
    public final h.a e() {
        return (a) this.f85668M.getValue();
    }
}
