package p608di;

import java.util.Comparator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: di.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18161c implements Comparator<Comparable<? super Object>> {

    /* JADX INFO: renamed from: a */
    public static final C18161c f58399a = new C18161c();

    @Override // java.util.Comparator
    public final int compare(Comparable<? super Object> comparable, Comparable<? super Object> comparable2) {
        Comparable<? super Object> a10 = comparable;
        Comparable<? super Object> b10 = comparable2;
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        return b10.compareTo(a10);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C18160b.f58398a;
    }
}
