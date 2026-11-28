package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<K, T> extends Aj.AbstractC0943a<K, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Aj.AbstractC0945c<T> f511a;

    public static java.lang.String e(Aj.AbstractC0945c r10, int r11, java.lang.String r12) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Race condition happened, the size of ArrayMap is "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = " but it isn't an `"
            r1.append(r11)
            r1.append(r12)
            r11 = 96
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r0.append(r11)
            r11 = 10
            r0.append(r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "Type: "
            r12.<init>(r1)
            java.lang.Class r1 = r10.getClass()
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            r0.append(r12)
            r0.append(r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            uj.W$a r1 = p426uj.W.f77019b
            java.lang.Object r1 = r1.f499a
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.String r2 = "[\n"
            r12.append(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = p042bi.p.A(r10, r11)
            r2.<init>(r3)
            java.util.Iterator r10 = r10.iterator()
            r3 = 0
        L5e:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto Lc0
            java.lang.Object r4 = r10.next()
            int r5 = r3 + 1
            r6 = 0
            if (r3 < 0) goto Lbc
            java.util.Set r7 = r1.entrySet()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L77:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L91
            java.lang.Object r8 = r7.next()
            r9 = r8
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r9 = r9.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 != r3) goto L77
            r6 = r8
        L91:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "  "
            r7.<init>(r8)
            r7.append(r6)
            r6 = 91
            r7.append(r6)
            r7.append(r3)
            java.lang.String r3 = "]: "
            r7.append(r3)
            r7.append(r4)
            java.lang.String r3 = r7.toString()
            r12.append(r3)
            r12.append(r11)
            r2.add(r12)
            r3 = r5
            goto L5e
        Lbc:
            p042bi.o.z()
            throw r6
        Lc0:
            java.lang.String r10 = "]"
            java.lang.String r10 = H.C1151a.f(r12, r10, r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "Content: "
            r12.<init>(r1)
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r0.append(r10)
            r0.append(r11)
            java.lang.String r10 = r0.toString()
            return r10
    }

    @Override // Aj.AbstractC0943a
    public final Aj.AbstractC0945c<T> d() {
            r0 = this;
            Aj.c<T> r0 = r0.f511a
            return r0
    }
}
