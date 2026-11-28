package p608di;

import java.util.Comparator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: di.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18160b implements Comparator<Comparable<? super Object>> {

    /* JADX INFO: renamed from: a */
    public static final C18160b f58398a = new C18160b();

    @Override // java.util.Comparator
    public final int compare(Comparable<? super Object> comparable, Comparable<? super Object> comparable2) {
        Comparable<? super Object> a10 = comparable;
        Comparable<? super Object> b10 = comparable2;
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        return a10.compareTo(b10);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C18161c.f58399a;
    }
}
