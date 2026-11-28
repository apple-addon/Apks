package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f17213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f17214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Re.F f17217f;

    public D(Re.R0 r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, long r7, long r9, Re.F r11) {
            r2 = this;
            r2.<init>()
            p283ne.C5538m.e(r5)
            p283ne.C5538m.e(r6)
            p283ne.C5538m.h(r11)
            r2.f17212a = r5
            r2.f17213b = r6
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L17
            r4 = 0
        L17:
            r2.f17214c = r4
            r2.f17215d = r7
            r2.f17216e = r9
            r0 = 0
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 == 0) goto L3b
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 <= 0) goto L3b
            Re.m0 r3 = r3.f17600j
            Re.R0.h(r3)
            Re.n0 r4 = Re.C1947m0.m(r5)
            Re.n0 r5 = Re.C1947m0.m(r6)
            Re.o0 r3 = r3.f17994j
            java.lang.String r6 = "Event created with reverse previous/current timestamps. appId, name"
            r3.c(r6, r4, r5)
        L3b:
            r2.f17217f = r11
            return
    }

    public D(Re.R0 r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, long r7, long r9, android.os.Bundle r11) {
            r2 = this;
            r2.<init>()
            p283ne.C5538m.e(r5)
            p283ne.C5538m.e(r6)
            r2.f17212a = r5
            r2.f17213b = r6
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 == 0) goto L14
            r4 = 0
        L14:
            r2.f17214c = r4
            r2.f17215d = r7
            r2.f17216e = r9
            r0 = 0
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 == 0) goto L34
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 <= 0) goto L34
            Re.m0 r4 = r3.f17600j
            Re.R0.h(r4)
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r4 = r4.f17994j
            java.lang.String r6 = "Event created with reverse previous/current timestamps. appId"
            r4.a(r5, r6)
        L34:
            if (r11 == 0) goto L9b
            boolean r4 = r11.isEmpty()
            if (r4 != 0) goto L9b
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>(r11)
            java.util.Set r5 = r4.keySet()
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L95
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L67
            Re.m0 r6 = r3.f17600j
            Re.R0.h(r6)
            java.lang.String r7 = "Param name can't be null"
            Re.o0 r6 = r6.f17991f
            r6.b(r7)
            r5.remove()
            goto L49
        L67:
            Re.o4 r7 = r3.f17602x
            Re.R0.g(r7)
            java.lang.Object r8 = r4.get(r6)
            java.lang.Object r7 = r7.b0(r8, r6)
            if (r7 != 0) goto L8c
            Re.m0 r7 = r3.f17600j
            Re.R0.h(r7)
            Re.f0 r8 = r3.f17603y
            java.lang.String r6 = r8.f(r6)
            Re.o0 r7 = r7.f17994j
            java.lang.String r8 = "Param value can't be null"
            r7.a(r6, r8)
            r5.remove()
            goto L49
        L8c:
            Re.o4 r8 = r3.f17602x
            Re.R0.g(r8)
            r8.E(r4, r6, r7)
            goto L49
        L95:
            Re.F r3 = new Re.F
            r3.<init>(r4)
            goto La5
        L9b:
            Re.F r3 = new Re.F
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r3.<init>(r4)
        La5:
            r2.f17217f = r3
            return
    }

    public final Re.D a(Re.R0 r11, long r12) {
            r10 = this;
            Re.D r0 = new Re.D
            java.lang.String r3 = r10.f17212a
            java.lang.String r4 = r10.f17213b
            java.lang.String r2 = r10.f17214c
            long r5 = r10.f17215d
            Re.F r9 = r10.f17217f
            r1 = r11
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r7, r9)
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            Re.F r0 = r4.f17217f
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Event{appId='"
            r1.<init>(r2)
            java.lang.String r2 = r4.f17212a
            r1.append(r2)
            java.lang.String r2 = "', name='"
            r1.append(r2)
            java.lang.String r4 = r4.f17213b
            java.lang.String r2 = "', params="
            java.lang.String r3 = "}"
            java.lang.String r4 = I3.C1283d.e(r1, r4, r2, r0, r3)
            return r4
    }
}
