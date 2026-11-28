package vi;

import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: vi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC23825n<T, V> extends InterfaceC23823l<V>, InterfaceC21233l<T, V> {

    /* JADX INFO: renamed from: vi.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T, V> extends InterfaceC23823l.b<V>, InterfaceC21233l<T, V> {
    }

    V get(T t9);

    Object getDelegate(T t9);

    @Override // vi.InterfaceC23823l
    a<T, V> getGetter();
}
