package p445vi;

import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface n<T, V> extends l<V>, l<T, V> {

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T, V> extends l.b<V>, l<T, V> {
    }

    V get(T t9);

    Object getDelegate(T t9);

    @Override // p445vi.l
    a<T, V> getGetter();
}
