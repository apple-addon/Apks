package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    @android.annotation.SuppressLint({"BanUncheckedReflection"})
    public static java.util.Set<int[]> a() {
            java.lang.String r0 = "android.text.EmojiConsistency"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "getEmojiConsistencySet"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L32
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L32
            r2 = 0
            java.lang.Object r0 = r0.invoke(r2, r1)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L1b
            java.util.Set r0 = java.util.Collections.EMPTY_SET     // Catch: java.lang.Throwable -> L32
            return r0
        L1b:
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L32
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L32
        L21:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L32
            boolean r2 = r2 instanceof int[]     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L21
            java.util.Set r0 = java.util.Collections.EMPTY_SET     // Catch: java.lang.Throwable -> L32
        L31:
            return r0
        L32:
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            return r0
    }
}
