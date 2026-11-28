package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static final void a(android.content.Context r10) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "androidx.work.workdb"
            java.io.File r1 = r10.getDatabasePath(r0)
            java.lang.String r2 = "getDatabasePath(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r1 = r1.exists()
            if (r1 == 0) goto Le7
            M5.r r1 = M5.r.a()
            java.lang.String[] r3 = N5.F.f12986a
            r1.getClass()
            java.io.File r0 = r10.getDatabasePath(r0)
            kotlin.jvm.internal.l.f(r0, r2)
            java.io.File r10 = r10.getNoBackupFilesDir()
            java.lang.String r1 = "getNoBackupFilesDir(...)"
            kotlin.jvm.internal.l.f(r10, r1)
            java.lang.String[] r1 = N5.F.f12986a
            int r2 = r1.length
            int r2 = p042bi.G.n(r2)
            r3 = 16
            if (r2 >= r3) goto L3b
            r2 = r3
        L3b:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>(r2)
            int r2 = r1.length
            r4 = 0
        L42:
            if (r4 >= r2) goto L89
            r5 = r1[r4]
            java.io.File r6 = new java.io.File
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = r0.getPath()
            r7.append(r8)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            java.io.File r7 = new java.io.File
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r10.getPath()
            r8.append(r9)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r7.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r6, r7)
            java.lang.Object r6 = r5.getFirst()
            java.lang.Object r5 = r5.getSecond()
            r3.put(r6, r5)
            int r4 = r4 + 1
            goto L42
        L89:
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r10)
            java.util.Map r10 = p042bi.H.w(r3, r1)
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L9a:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le7
            java.lang.Object r0 = r10.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.io.File r1 = (java.io.File) r1
            java.lang.Object r0 = r0.getValue()
            java.io.File r0 = (java.io.File) r0
            boolean r2 = r1.exists()
            if (r2 == 0) goto L9a
            boolean r2 = r0.exists()
            if (r2 == 0) goto Lca
            M5.r r2 = M5.r.a()
            java.lang.String[] r3 = N5.F.f12986a
            r0.toString()
            r2.getClass()
        Lca:
            boolean r2 = r1.renameTo(r0)
            if (r2 == 0) goto Ld7
            r1.toString()
            r0.toString()
            goto Ldd
        Ld7:
            r1.toString()
            r0.toString()
        Ldd:
            M5.r r0 = M5.r.a()
            java.lang.String[] r1 = N5.F.f12986a
            r0.getClass()
            goto L9a
        Le7:
            return
    }
}
