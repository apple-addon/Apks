package p042bi;

import java.util.Collection;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class p extends o {
    public static <T> int A(Iterable<? extends T> iterable, int i10) {
        l.g(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i10;
    }
}
