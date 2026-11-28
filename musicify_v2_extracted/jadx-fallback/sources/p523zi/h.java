package p523zi;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface h<M extends java.lang.reflect.Member> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static <M extends java.lang.reflect.Member> void a(p523zi.h<? extends M> r3, java.lang.Object[] r4) {
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r4, r0)
                int r0 = Gj.r.f(r3)
                int r1 = r4.length
                if (r0 != r1) goto Ld
                return
            Ld:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Callable expects "
                r1.<init>(r2)
                int r3 = Gj.r.f(r3)
                r1.append(r3)
                java.lang.String r3 = " arguments, but "
                r1.append(r3)
                int r3 = r4.length
                java.lang.String r4 = " were provided."
                java.lang.String r3 = G8.m.b(r3, r4, r1)
                r0.<init>(r3)
                throw r0
        }
    }

    M a();

    java.util.List<java.lang.reflect.Type> b();

    boolean c();

    java.lang.Object call(java.lang.Object[] r1);

    java.lang.reflect.Type getReturnType();
}
