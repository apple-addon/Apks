package p625ei;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ei.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lei/a;", "Lei/e$a;", "Lei/e$b;", "key", "<init>", "(Lei/e$b;)V", "Lei/e$b;", "getKey", "()Lei/e$b;", "kotlin-stdlib"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC18306a implements InterfaceC18310e.a {
    private final InterfaceC18310e.b<?> key;

    public AbstractC18306a(InterfaceC18310e.b<?> key) {
        C19981l.m26525g(key, "key");
        this.key = key;
    }

    @Override // p625ei.InterfaceC18310e
    public <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> operation) {
        C19981l.m26525g(operation, "operation");
        return operation.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e.a
    public InterfaceC18310e.b<?> getKey() {
        return this.key;
    }

    @Override // p625ei.InterfaceC18310e
    public InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
