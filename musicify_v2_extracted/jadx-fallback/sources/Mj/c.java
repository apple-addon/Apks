package Mj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static boolean a(p042bi.AbstractC3144h r1, java.util.Map.Entry r2) {
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L18
            java.lang.Object r1 = r2.getValue()
            boolean r1 = r0.equals(r1)
            return r1
        L18:
            java.lang.Object r0 = r2.getValue()
            if (r0 != 0) goto L2a
            java.lang.Object r2 = r2.getKey()
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L2a
            r1 = 1
            return r1
        L2a:
            r1 = 0
            return r1
    }
}
