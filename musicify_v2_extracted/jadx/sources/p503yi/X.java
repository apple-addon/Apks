package p503yi;

import Hi.T;
import kotlin.jvm.internal.l;
import p288nj.i;
import p445vi.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X<V> extends a0<V> implements m<V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Object f85694H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Object f85695L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends a0.b<R> implements m.a<R> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final X<R> f85696k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(X<? extends R> property) {
            l.g(property, "property");
            this.f85696k = property;
        }

        @Override // vi.l.a
        public final p445vi.l g() {
            return this.f85696k;
        }

        @Override // p308oi.a
        public final R invoke() {
            return this.f85696k.get();
        }

        @Override // yi.a0.a
        public final a0 w() {
            return this.f85696k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(E container, T descriptor) {
        super(container, descriptor);
        l.g(container, "container");
        l.g(descriptor, "descriptor");
        p020ai.m mVar = p020ai.m.PUBLICATION;
        this.f85694H = p020ai.l.a(mVar, new i(1, this));
        this.f85695L = p020ai.l.a(mVar, new W(this, 0));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.m
    public final V get() {
        return (V) ((a) this.f85694H.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.l
    public final vi.l.b getGetter() {
        return (a) this.f85694H.getValue();
    }

    @Override // p308oi.a
    public final V invoke() {
        return get();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.a0
    public final a0.b y() {
        return (a) this.f85694H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p445vi.l
    public final m.a getGetter() {
        return (a) this.f85694H.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        l.g(container, "container");
        l.g(name, "name");
        l.g(signature, "signature");
        p020ai.m mVar = p020ai.m.PUBLICATION;
        this.f85694H = p020ai.l.a(mVar, new i(1, this));
        this.f85695L = p020ai.l.a(mVar, new W(this, 0));
    }
}
