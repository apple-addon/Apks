package p291o1;

import java.util.Comparator;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: o1.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5578n0 implements Comparator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5578n0 f66787a = new C5578n0();

    @Override // java.util.Comparator
    public final int compare(E e10, E e11) {
        E e12 = e10;
        E e13 = e11;
        int iH = l.h(e13.f66470Q, e12.f66470Q);
        return iH != 0 ? iH : l.h(e12.hashCode(), e13.hashCode());
    }
}
