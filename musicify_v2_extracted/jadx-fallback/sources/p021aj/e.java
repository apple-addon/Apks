package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final <M extends ej.h.d<M>, T> T a(ej.h.d<M> r1, ej.h.f<M, T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "extension"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.g(r2)
            if (r0 == 0) goto L15
            java.lang.Object r1 = r1.f(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public static final <M extends ej.h.d<M>, T> T b(ej.h.d<M> r4, ej.h.f<M, java.util.List<T>> r5, int r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "extension"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.j(r5)
            ej.g<ej.h$e> r0 = r4.f57384a
            r0.getClass()
            ej.h$e r1 = r5.f57393d
            boolean r2 = r1.f57389c
            java.lang.String r3 = "getRepeatedField() can only be called on repeated fields."
            if (r2 == 0) goto L50
            java.lang.Object r2 = r0.e(r1)
            if (r2 != 0) goto L22
            r2 = 0
            goto L28
        L22:
            java.util.List r2 = (java.util.List) r2
            int r2 = r2.size()
        L28:
            if (r6 >= r2) goto L4e
            r4.j(r5)
            boolean r4 = r1.f57389c
            if (r4 == 0) goto L48
            java.lang.Object r4 = r0.e(r1)
            if (r4 == 0) goto L42
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r4 = r4.get(r6)
            java.lang.Object r4 = r5.a(r4)
            return r4
        L42:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            r4.<init>()
            throw r4
        L48:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>(r3)
            throw r4
        L4e:
            r4 = 0
            return r4
        L50:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>(r3)
            throw r4
    }
}
