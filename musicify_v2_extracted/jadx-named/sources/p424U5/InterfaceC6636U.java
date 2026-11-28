package p424U5;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: U5.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6636U {
    /* JADX INFO: renamed from: a */
    List<String> mo8992a(String str);

    /* JADX INFO: renamed from: b */
    void mo8993b(C6635T c6635t);

    /* JADX INFO: renamed from: c */
    void mo8994c(String str);

    /* JADX INFO: renamed from: d */
    default void m8995d(String id2, Set<String> tags) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(tags, "tags");
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            mo8993b(new C6635T((String) it.next(), id2));
        }
    }
}
