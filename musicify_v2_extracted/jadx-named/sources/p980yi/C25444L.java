package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p168Hi.C1995T;
import p937wi.C24710a;
import vi.InterfaceC23819h;
import vi.InterfaceC23821j;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25444L<T, V> extends C25456Y<T, V> implements InterfaceC23821j<T, V> {

    /* JADX INFO: renamed from: M */
    public final Object f87567M;

    /* JADX INFO: renamed from: yi.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, V> extends AbstractC25459a0.c<V> implements InterfaceC23821j.a<T, V> {

        /* JADX INFO: renamed from: k */
        public final C25444L<T, V> f87568k;

        public a(C25444L<T, V> property) {
            C19981l.m26525g(property, "property");
            this.f87568k = property;
        }

        @Override // vi.InterfaceC23823l.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC23823l mo30178g() {
            return this.f87568k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Object obj, Object obj2) throws C24710a {
            ((a) this.f87568k.f87567M.getValue()).call(obj, obj2);
            return Unit.f64582a;
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: w */
        public final AbstractC25459a0 mo31593w() {
            return this.f87568k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25444L(AbstractC25437E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
        this.f87567M = C8535l.m11030a(EnumC8536m.PUBLICATION, new C25443K(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23819h.a mo26533e() {
        return (a) this.f87567M.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23821j, vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23821j.a mo26533e() {
        return (a) this.f87567M.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25444L(AbstractC25437E container, C1995T descriptor) {
        super(container, descriptor);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        this.f87567M = C8535l.m11030a(EnumC8536m.PUBLICATION, new C25443K(this));
    }
}
