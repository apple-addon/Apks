package p634f5;

import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: f5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18392a implements InterfaceC18310e.a {

    /* JADX INFO: renamed from: b */
    public static final a f59444b = new a();

    /* JADX INFO: renamed from: a */
    public final C18400i f59445a;

    /* JADX INFO: renamed from: f5.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18310e.b<C18392a> {
    }

    public C18392a(C18400i connectionWrapper) {
        C19981l.m26525g(connectionWrapper, "connectionWrapper");
        this.f59445a = connectionWrapper;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e.a
    public final InterfaceC18310e.b<C18392a> getKey() {
        return f59444b;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
