package p088dk;

import java.lang.annotation.Annotation;
import java.util.List;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface e {
    default boolean b() {
        return false;
    }

    int c(String str);

    int d();

    String e(int i10);

    List<Annotation> f(int i10);

    e g(int i10);

    default List<Annotation> getAnnotations() {
        return x.f36258a;
    }

    i getKind();

    String h();

    boolean i(int i10);

    default boolean isInline() {
        return false;
    }
}
