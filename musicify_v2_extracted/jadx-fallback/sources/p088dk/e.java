package p088dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface e {
    default boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    int c(java.lang.String r1);

    int d();

    java.lang.String e(int r1);

    java.util.List<java.lang.annotation.Annotation> f(int r1);

    p088dk.e g(int r1);

    default java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    p088dk.i getKind();

    java.lang.String h();

    boolean i(int r1);

    default boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }
}
