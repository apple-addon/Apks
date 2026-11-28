package p066ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final fk.L a(p044bk.c r2) {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = "valueSerializer"
            kotlin.jvm.internal.l.g(r2, r1)
            fk.L r1 = new fk.L
            r1.<init>(r0, r2)
            return r1
    }

    public static final <T> p044bk.c<T> b(p044bk.c<T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            dk.e r0 = r1.getDescriptor()
            boolean r0 = r0.b()
            if (r0 == 0) goto L10
            return r1
        L10:
            fk.Y r0 = new fk.Y
            r0.<init>(r1)
            return r0
    }
}
