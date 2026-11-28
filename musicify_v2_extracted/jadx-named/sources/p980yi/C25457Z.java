package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import kotlin.jvm.internal.AbstractC19972c;
import kotlin.jvm.internal.C19981l;
import p084Di.C0890m;
import p168Hi.C1995T;
import p782nj.C20901p;
import vi.InterfaceC23823l;
import vi.InterfaceC23826o;

/* JADX INFO: renamed from: yi.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C25457Z<D, E, V> extends AbstractC25459a0<V> implements InterfaceC23826o<D, E, V> {

    /* JADX INFO: renamed from: H */
    public final Object f87602H;

    /* JADX INFO: renamed from: L */
    public final Object f87603L;

    /* JADX INFO: renamed from: yi.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<D, E, V> extends AbstractC25459a0.b<V> implements InterfaceC23826o.a<D, E, V> {

        /* JADX INFO: renamed from: k */
        public final C25457Z<D, E, V> f87604k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C25457Z<D, E, ? extends V> property) {
            C19981l.m26525g(property, "property");
            this.f87604k = property;
        }

        @Override // vi.InterfaceC23823l.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC23823l mo30178g() {
            return this.f87604k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21237p
        public final V invoke(D d10, E e10) {
            return ((a) this.f87604k.f87602H.getValue()).call(d10, e10);
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: w */
        public final AbstractC25459a0 mo31593w() {
            return this.f87604k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25457Z(AbstractC25437E container, String name, String signature) {
        super(container, name, signature, AbstractC19972c.NO_RECEIVER);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87602H = C8535l.m11030a(enumC8536m, new C20901p(this, 1));
        this.f87603L = C8535l.m11030a(enumC8536m, new C0890m(this, 2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23823l
    public final InterfaceC23823l.b getGetter() {
        return (a) this.f87602H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21237p
    public final V invoke(D d10, E e10) {
        return ((a) this.f87602H.getValue()).call(d10, e10);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25459a0
    /* JADX INFO: renamed from: y */
    public final AbstractC25459a0.b mo31595y() {
        return (a) this.f87602H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23823l
    public final InterfaceC23826o.a getGetter() {
        return (a) this.f87602H.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25457Z(AbstractC25437E container, C1995T descriptor) {
        super(container, descriptor);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87602H = C8535l.m11030a(enumC8536m, new C20901p(this, 1));
        this.f87603L = C8535l.m11030a(enumC8536m, new C0890m(this, 2));
    }
}
