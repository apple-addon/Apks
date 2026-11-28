package Uf;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j0<T> implements Comparator<T> {
    public <S extends T> j0<S> a() {
        return new q0(this);
    }
}
