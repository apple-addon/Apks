package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    default <T> T a(java.lang.Class<T> r1) {
            r0 = this;
            pg.u r1 = p326pg.u.a(r1)
            java.lang.Object r0 = r0.e(r1)
            return r0
    }

    <T> Pg.b<java.util.Set<T>> b(p326pg.u<T> r1);

    default <T> java.util.Set<T> c(p326pg.u<T> r1) {
            r0 = this;
            Pg.b r0 = r0.b(r1)
            java.lang.Object r0 = r0.get()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    <T> Pg.b<T> d(p326pg.u<T> r1);

    default <T> T e(p326pg.u<T> r1) {
            r0 = this;
            Pg.b r0 = r0.d(r1)
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            java.lang.Object r0 = r0.get()
            return r0
    }

    default <T> Pg.b<T> f(java.lang.Class<T> r1) {
            r0 = this;
            pg.u r1 = p326pg.u.a(r1)
            Pg.b r0 = r0.d(r1)
            return r0
    }

    <T> Pg.a<T> g(p326pg.u<T> r1);
}
