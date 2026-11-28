package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import java.lang.reflect.Member;
import kotlin.jvm.internal.C19981l;
import p084Di.C0886i;
import p084Di.C0887j;
import p168Hi.C1995T;
import vi.InterfaceC23823l;
import vi.InterfaceC23825n;

/* JADX INFO: renamed from: yi.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C25456Y<T, V> extends AbstractC25459a0<V> implements InterfaceC23825n<T, V> {

    /* JADX INFO: renamed from: H */
    public final Object f87599H;

    /* JADX INFO: renamed from: L */
    public final Object f87600L;

    /* JADX INFO: renamed from: yi.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, V> extends AbstractC25459a0.b<V> implements InterfaceC23825n.a<T, V> {

        /* JADX INFO: renamed from: k */
        public final C25456Y<T, V> f87601k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C25456Y<T, ? extends V> property) {
            C19981l.m26525g(property, "property");
            this.f87601k = property;
        }

        @Override // vi.InterfaceC23823l.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC23823l mo30178g() {
            return this.f87601k;
        }

        @Override // p803oi.InterfaceC21233l
        public final V invoke(T t9) {
            return this.f87601k.get(t9);
        }

        @Override // p980yi.AbstractC25459a0.a
        /* JADX INFO: renamed from: w */
        public final AbstractC25459a0 mo31593w() {
            return this.f87601k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25456Y(AbstractC25437E container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(signature, "signature");
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87599H = C8535l.m11030a(enumC8536m, new C0886i(this, 1));
        this.f87600L = C8535l.m11030a(enumC8536m, new C0887j(this, 2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23825n
    public final V get(T t9) {
        return ((a) this.f87599H.getValue()).call(t9);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23825n
    public final Object getDelegate(T t9) {
        return m31597w((Member) this.f87600L.getValue(), t9);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23823l
    public final InterfaceC23823l.b getGetter() {
        return (a) this.f87599H.getValue();
    }

    @Override // p803oi.InterfaceC21233l
    public final V invoke(T t9) {
        return get(t9);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p980yi.AbstractC25459a0
    /* JADX INFO: renamed from: y */
    public final AbstractC25459a0.b mo31595y() {
        return (a) this.f87599H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23823l
    public final InterfaceC23825n.a getGetter() {
        return (a) this.f87599H.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25456Y(AbstractC25437E container, C1995T descriptor) {
        super(container, descriptor);
        C19981l.m26525g(container, "container");
        C19981l.m26525g(descriptor, "descriptor");
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f87599H = C8535l.m11030a(enumC8536m, new C0886i(this, 1));
        this.f87600L = C8535l.m11030a(enumC8536m, new C0887j(this, 2));
    }
}
