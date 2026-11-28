package p108ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends p108ei.e {

        /* JADX INFO: renamed from: ei.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0675a {
            public static <E extends ei.e.a> E a(ei.e.a r1, ei.e.b<E> r2) {
                    java.lang.String r0 = "key"
                    kotlin.jvm.internal.l.g(r2, r0)
                    ei.e$b r0 = r1.getKey()
                    boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                    if (r2 == 0) goto L10
                    return r1
                L10:
                    r1 = 0
                    return r1
            }

            public static p108ei.e b(ei.e.a r1, ei.e.b<?> r2) {
                    java.lang.String r0 = "key"
                    kotlin.jvm.internal.l.g(r2, r0)
                    ei.e$b r0 = r1.getKey()
                    boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                    if (r2 == 0) goto L11
                    ei.f r1 = p108ei.f.f57341a
                L11:
                    return r1
            }

            public static p108ei.e c(ei.e.a r2, p108ei.e r3) {
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.l.g(r3, r0)
                    ei.f r0 = p108ei.f.f57341a
                    if (r3 != r0) goto La
                    return r2
                La:
                    X2.y r0 = new X2.y
                    r1 = 2
                    r0.<init>(r1)
                    java.lang.Object r2 = r3.fold(r2, r0)
                    ei.e r2 = (p108ei.e) r2
                    return r2
            }
        }

        ei.e.b<?> getKey();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<E extends ei.e.a> {
    }

    <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2);

    <E extends ei.e.a> E get(ei.e.b<E> r1);

    p108ei.e minusKey(ei.e.b<?> r1);

    p108ei.e plus(p108ei.e r1);
}
