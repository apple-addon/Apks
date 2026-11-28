package p482xh;

/* JADX INFO: renamed from: xh.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6875u extends kotlin.jvm.internal.n implements p308oi.l<p482xh.Z<java.lang.Object>, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.W<java.lang.Object> f84096a;

    public C6875u(p482xh.W<java.lang.Object> r1) {
            r0 = this;
            r0.f84096a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(p482xh.Z<java.lang.Object> r4) {
            r3 = this;
            xh.Z r4 = (p482xh.Z) r4
            java.lang.String r0 = "$this$DraggableAnchors"
            kotlin.jvm.internal.l.g(r4, r0)
            xh.W<java.lang.Object> r3 = r3.f84096a
            java.util.LinkedHashMap r3 = r3.f83989d
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.util.LinkedHashMap r2 = r4.f83993a
            r2.put(r1, r0)
            goto L13
        L37:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
