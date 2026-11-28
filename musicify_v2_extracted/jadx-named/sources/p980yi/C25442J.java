package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p168Hi.C1995T;
import p937wi.C24710a;
import vi.InterfaceC23819h;
import vi.InterfaceC23820i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25442J<V> extends C25455X<V> implements InterfaceC23820i<V> {

    /* JADX INFO: renamed from: M */
    public final Object f87564M;

    /* JADX INFO: renamed from: yi.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends AbstractC25459a0.c<R> implements InterfaceC23820i.a<R> {

        /* JADX INFO: renamed from: k */
        public final C25442J<R> f87565k;

        public a(C25442J<R> property) {
            C19981l.m26525g(property, "property");
            this.f87565k = property;
        }

        @Override // vi.InterfaceC23823l.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC23823l mo30178g() {
            return this.f87565k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Object obj) throws C24710a {
            ((a) this.f87565k.f87564M.getValue()).call(obj);
            return Unit.f64582a;
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: w */
        public final AbstractC25459a0 mo31593w() {
            return this.f87565k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25442J(AbstractC25437E container, C1995T descriptor) {
        super(container, descriptor);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        this.f87564M = C8535l.m11030a(EnumC8536m.PUBLICATION, new C25441I(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23819h.a mo26533e() {
        return (a) this.f87564M.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23820i, vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23820i.a mo26533e() {
        return (a) this.f87564M.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25442J(AbstractC25437E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
        this.f87564M = C8535l.m11030a(EnumC8536m.PUBLICATION, new C25441I(this));
    }
}
