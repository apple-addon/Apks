package bi;

import java.util.Collection;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: bi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10077p extends C10076o {
    /* JADX INFO: renamed from: A */
    public static <T> int m14397A(Iterable<? extends T> iterable, int i10) {
        C19981l.m26525g(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i10;
    }
}
