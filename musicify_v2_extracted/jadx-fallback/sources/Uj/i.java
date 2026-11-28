package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class i<E> {
    public static final java.lang.Object a(java.lang.Object r2, E r3) {
            if (r2 != 0) goto L3
            return r3
        L3:
            boolean r0 = r2 instanceof java.util.ArrayList
            if (r0 == 0) goto Le
            r0 = r2
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            return r2
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            r0.add(r2)
            r0.add(r3)
            return r0
    }
}
