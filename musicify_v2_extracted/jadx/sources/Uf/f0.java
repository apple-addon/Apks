package Uf;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface f0<E> extends Collection<E> {

    /* JADX INFO: compiled from: MusicApp */
    public interface a<E> {
        E a();

        int getCount();
    }

    Set<E> e0();

    Set<a<E>> entrySet();

    int v0(Object obj);
}
