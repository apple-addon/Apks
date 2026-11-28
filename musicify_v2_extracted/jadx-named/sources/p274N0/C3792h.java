package p274N0;

import java.util.List;
import p001A0.InterfaceC0010e;
import p129G.C1477b;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p984z0.C25613q;

/* JADX INFO: renamed from: N0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3792h implements InterfaceC3790f, InterfaceC0010e, InterfaceC18310e.a {

    /* JADX INFO: renamed from: b */
    public static final a f12804b = new a();

    /* JADX INFO: renamed from: a */
    public final C25613q f12805a;

    /* JADX INFO: renamed from: N0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18310e.b<C3792h> {
        public final String toString() {
            return "CompositionErrorContext";
        }
    }

    public C3792h(C25613q c25613q) {
        this.f12805a = c25613q;
    }

    @Override // p001A0.InterfaceC0010e
    /* JADX INFO: renamed from: d */
    public final List<C3788d> mo44d(Integer num) {
        return this.f12805a.m31930l0();
    }

    @Override // p274N0.InterfaceC3790f
    /* JADX INFO: renamed from: e */
    public final boolean mo5776e(Object obj, Throwable th2) {
        return C1477b.m2541o(th2, new C3791g(this, 0, obj));
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final /* bridge */ <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e.a
    public final InterfaceC18310e.b<?> getKey() {
        return f12804b;
    }

    @Override // p625ei.InterfaceC18310e
    public final /* bridge */ InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final /* bridge */ InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
