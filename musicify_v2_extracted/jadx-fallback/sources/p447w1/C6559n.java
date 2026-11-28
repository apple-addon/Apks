package p447w1;

/* JADX INFO: renamed from: w1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6559n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<java.lang.Float> f80147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.lang.Float> f80148b;

    public C6559n(p308oi.a r1, p308oi.a r2) {
            r0 = this;
            r0.<init>()
            r0.f80147a = r1
            r0.f80148b = r2
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollAxisRange(value="
            r0.<init>(r1)
            oi.a<java.lang.Float> r1 = r2.f80147a
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.append(r1)
            java.lang.String r1 = ", maxValue="
            r0.append(r1)
            oi.a<java.lang.Float> r2 = r2.f80148b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r0.append(r2)
            java.lang.String r2 = ", reverseScrolling=false)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
