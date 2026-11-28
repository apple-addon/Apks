package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f24301a;

    public c0(java.util.LinkedHashMap r1) {
            r0 = this;
            r0.<init>()
            r0.f24301a = r1
            return
    }

    public final Vi.c0 a() {
            r7 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            java.util.LinkedHashMap r7 = r7.f24301a
            int r1 = r7.size()
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            java.util.Set r7 = r7.entrySet()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L19:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            Vi.h r1 = (Vi.C2611h) r1
            Vi.k r3 = r1.f24316a
            Vi.h r4 = new Vi.h
            r5 = 1
            Vi.i r6 = r1.f24317b
            boolean r1 = r1.f24318c
            r4.<init>(r3, r6, r1, r5)
            r0.put(r2, r4)
            goto L19
        L3f:
            Vi.c0 r7 = new Vi.c0
            r7.<init>(r0)
            return r7
    }
}
