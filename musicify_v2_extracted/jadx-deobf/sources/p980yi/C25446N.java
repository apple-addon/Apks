package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p168Hi.C1995T;
import p803oi.InterfaceC21238q;
import p937wi.C24710a;
import vi.InterfaceC23819h;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25446N<D, E, V> extends C25457Z<D, E, V> implements InterfaceC23819h {

    /* JADX INFO: renamed from: M */
    public final Object f87570M;

    /* JADX INFO: renamed from: yi.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<D, E, V> extends AbstractC25459a0.c<V> implements InterfaceC21238q {

        /* JADX INFO: renamed from: k */
        public final C25446N<D, E, V> f87571k;

        public a(C25446N<D, E, V> property) {
            C19981l.m26525g(property, "property");
            this.f87571k = property;
        }

        @Override // vi.InterfaceC23823l.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC23823l mo30178g() {
            return this.f87571k;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Object obj, Object obj2, Object obj3) throws C24710a {
            ((a) this.f87571k.f87570M.getValue()).call(obj, obj2, obj3);
            return Unit.f64582a;
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: w */
        public final AbstractC25459a0 mo31593w() {
            return this.f87571k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25446N(AbstractC25437E container, C1995T descriptor) {
        super(container, descriptor);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        this.f87570M = C8535l.m11030a(EnumC8536m.PUBLICATION, new C25445M(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23819h.a mo26533e() {
        return (a) this.f87570M.getValue();
    }
}
