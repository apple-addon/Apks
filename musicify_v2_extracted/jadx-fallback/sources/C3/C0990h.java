package C3;

/* JADX INFO: renamed from: C3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0990h {
    public C0990h() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Uf.l0 a(Tf.e r3, java.util.List r4) {
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            r1 = 0
        L8:
            int r2 = r4.size()
            if (r1 >= r2) goto L21
            java.lang.Object r2 = r4.get(r1)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r2.getClass()
            java.lang.Object r2 = r3.apply(r2)
            r0.c(r2)
            int r1 = r1 + 1
            goto L8
        L21:
            Uf.l0 r3 = r0.g()
            return r3
    }

    public static <T> java.util.ArrayList<android.os.Bundle> b(java.util.Collection<T> r2, Tf.e<T, android.os.Bundle> r3) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r2.size()
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r2.next()
            java.lang.Object r1 = r3.apply(r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            r0.add(r1)
            goto Ld
        L21:
            return r0
    }
}
