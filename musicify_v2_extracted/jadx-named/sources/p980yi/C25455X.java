package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import kotlin.jvm.internal.C19981l;
import p168Hi.C1995T;
import p782nj.C20894i;
import vi.InterfaceC23823l;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: yi.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C25455X<V> extends AbstractC25459a0<V> implements InterfaceC23824m<V> {

    /* JADX INFO: renamed from: H */
    public final Object f87596H;

    /* JADX INFO: renamed from: L */
    public final Object f87597L;

    /* JADX INFO: renamed from: yi.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends AbstractC25459a0.b<R> implements InterfaceC23824m.a<R> {

        /* JADX INFO: renamed from: k */
        public final C25455X<R> f87598k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C25455X<? extends R> property) {
            C19981l.m26525g(property, "property");
            this.f87598k = property;
        }

        @Override // vi.InterfaceC23823l.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC23823l mo30178g() {
            return this.f87598k;
        }

        @Override // p803oi.InterfaceC21222a
        public final R invoke() {
            return this.f87598k.get();
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: w */
        public final AbstractC25459a0 mo31593w() {
            return this.f87598k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25455X(AbstractC25437E container, C1995T descriptor) {
        super(container, descriptor);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87596H = C8535l.m11030a(enumC8536m, new C20894i(1, this));
        this.f87597L = C8535l.m11030a(enumC8536m, new C25454W(this, 0));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23824m
    public final V get() {
        return (V) ((a) this.f87596H.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23823l
    public final InterfaceC23823l.b getGetter() {
        return (a) this.f87596H.getValue();
    }

    @Override // p803oi.InterfaceC21222a
    public final V invoke() {
        return get();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25459a0
    /* JADX INFO: renamed from: y */
    public final AbstractC25459a0.b mo31595y() {
        return (a) this.f87596H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23823l
    public final InterfaceC23824m.a getGetter() {
        return (a) this.f87596H.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25455X(AbstractC25437E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87596H = C8535l.m11030a(enumC8536m, new C20894i(1, this));
        this.f87597L = C8535l.m11030a(enumC8536m, new C25454W(this, 0));
    }
}
