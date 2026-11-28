package p353r3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements k5.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p353r3.b f74672a;

    public /* synthetic */ a(p353r3.b r1) {
            r0 = this;
            r0.<init>()
            r0.f74672a = r1
            return
    }

    @Override // k5.c.b
    public final android.os.Bundle a() {
            r5 = this;
            r3.b r5 = r5.f74672a
            java.util.LinkedHashMap r0 = r5.f74676d
            java.util.Map r0 = p042bi.H.z(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            Qj.j0 r1 = (Qj.j0) r1
            java.lang.Object r1 = r1.getValue()
            r5.a(r2, r1)
            goto L10
        L30:
            java.util.LinkedHashMap r0 = r5.f74674b
            java.util.Map r0 = p042bi.H.z(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L3e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            k5.c$b r1 = (k5.c.b) r1
            android.os.Bundle r1 = r1.a()
            r5.a(r2, r1)
            goto L3e
        L5e:
            java.util.LinkedHashMap r5 = r5.f74673a
            boolean r0 = r5.isEmpty()
            r1 = 0
            if (r0 == 0) goto L6a
            kotlin.Pair[] r5 = new kotlin.Pair[r1]
            goto La2
        L6a:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r5.size()
            r0.<init>(r2)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L7b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            r0.add(r4)
            goto L7b
        L9a:
            kotlin.Pair[] r5 = new kotlin.Pair[r1]
            java.lang.Object[] r5 = r0.toArray(r5)
            kotlin.Pair[] r5 = (kotlin.Pair[]) r5
        La2:
            int r0 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            kotlin.Pair[] r5 = (kotlin.Pair[]) r5
            android.os.Bundle r5 = p352r2.c.a(r5)
            return r5
    }
}
