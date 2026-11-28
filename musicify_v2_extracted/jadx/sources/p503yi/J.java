package p503yi;

import Hi.T;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.m;
import p445vi.h;
import p445vi.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J<V> extends X<V> implements i<V> {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Object f85662M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends a0.c<R> implements i.a<R> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final J<R> f85663k;

        public a(J<R> property) {
            l.g(property, "property");
            this.f85663k = property;
        }

        @Override // vi.l.a
        public final p445vi.l g() {
            return this.f85663k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p308oi.l
        public final Unit invoke(Object obj) throws p464wi.a {
            ((a) this.f85663k.f85662M.getValue()).call(obj);
            return Unit.f62964a;
        }

        @Override // yi.a0.a
        public final a0 w() {
            return this.f85663k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(E container, T descriptor) {
        super(container, descriptor);
        l.g(container, "container");
        l.g(descriptor, "descriptor");
        this.f85662M = p020ai.l.a(m.PUBLICATION, new I(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.h
    public final h.a e() {
        return (a) this.f85662M.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.i, p445vi.h
    public final i.a e() {
        return (a) this.f85662M.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        l.g(container, "container");
        l.g(name, "name");
        l.g(signature, "signature");
        this.f85662M = p020ai.l.a(m.PUBLICATION, new I(this));
    }
}
