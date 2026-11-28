package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f65544b;

    public W(int r1) {
            r0 = this;
            r0.<init>()
            r0.f65543a = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f65544b = r1
            return
    }

    public final void a(K r8, V r9) {
            r7 = this;
            java.util.LinkedHashMap r0 = r7.f65544b
            mh.e r1 = new mh.e
            r1.<init>(r9)
            r0.put(r8, r1)
        La:
            int r8 = r0.size()
            int r9 = r7.f65543a
            if (r8 <= r9) goto L63
            java.util.Set r8 = r0.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            boolean r9 = r8.hasNext()
            if (r9 != 0) goto L24
            r8 = 0
            goto L57
        L24:
            java.lang.Object r9 = r8.next()
            boolean r1 = r8.hasNext()
            if (r1 != 0) goto L30
        L2e:
            r8 = r9
            goto L57
        L30:
            r1 = r9
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            mh.e r1 = (p268mh.C5508e) r1
            long r1 = r1.f65553b
        L3b:
            java.lang.Object r3 = r8.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            mh.e r4 = (p268mh.C5508e) r4
            long r4 = r4.f65553b
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 <= 0) goto L50
            r9 = r3
            r1 = r4
        L50:
            boolean r3 = r8.hasNext()
            if (r3 != 0) goto L3b
            goto L2e
        L57:
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            if (r8 == 0) goto La
            java.lang.Object r8 = r8.getKey()
            r0.remove(r8)
            goto La
        L63:
            return
    }
}
