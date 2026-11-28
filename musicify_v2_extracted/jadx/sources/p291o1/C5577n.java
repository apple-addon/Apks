package p291o1;

import java.util.Comparator;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: o1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5577n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f66786a = new a();

    /* JADX INFO: renamed from: o1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Comparator<E> {
        @Override // java.util.Comparator
        public final int compare(E e10, E e11) {
            E e12 = e10;
            E e13 = e11;
            int iH = l.h(e12.f66470Q, e13.f66470Q);
            return iH != 0 ? iH : l.h(e12.hashCode(), e13.hashCode());
        }
    }
}
