package U5;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface U {
    List<String> a(String str);

    void b(T t9);

    void c(String str);

    default void d(String id2, Set<String> tags) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(tags, "tags");
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            b(new T((String) it.next(), id2));
        }
    }
}
