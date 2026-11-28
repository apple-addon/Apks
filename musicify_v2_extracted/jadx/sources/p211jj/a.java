package p211jj;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Comparable<a> {
    public abstract b a();

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        a other = aVar;
        l.g(other, "other");
        return a().compareTo(other.a());
    }
}
