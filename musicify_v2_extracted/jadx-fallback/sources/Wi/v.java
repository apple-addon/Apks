package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Ei.b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f25150c;

    public v(int r1) {
            r0 = this;
            r0.f25149b = r1
            switch(r1) {
                case 2: goto L10;
                default: goto L5;
            }
        L5:
            r0.<init>()
            j1.b r1 = new j1.b
            r1.<init>()
            r0.f25150c = r1
            return
        L10:
            r0.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f25150c = r1
            return
    }

    public v(Ri.z r2) {
            r1 = this;
            r0 = 0
            r1.f25149b = r0
            java.lang.String r0 = "packageFragment"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f25150c = r2
            return
    }

    public void b(p446w0.EnumC6468o4 r1, float r2) {
            r0 = this;
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r0 = r0.f25150c
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.put(r1, r2)
            return
    }

    public long c(long r3) {
            r2 = this;
            java.lang.Object r2 = r2.f25150c
            j1.b r2 = (p193j1.b) r2
            r2.getClass()
            float r0 = O1.s.b(r3)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L19
            float r0 = O1.s.c(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L19
            goto L2e
        L19:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "maximumVelocity should be a positive value. You specified="
            r0.<init>(r1)
            java.lang.String r1 = O1.s.g(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L2e:
            j1.d r0 = r2.f59982a
            float r1 = O1.s.b(r3)
            float r0 = r0.b(r1)
            j1.d r2 = r2.f59983b
            float r3 = O1.s.c(r3)
            float r2 = r2.b(r3)
            long r2 = Ji.e.b(r0, r2)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            int r0 = r3.f25149b
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = super.toString()
            return r3
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r3 = r3.f25150c
            Ri.z r3 = (Ri.z) r3
            r0.append(r3)
            java.lang.String r1 = ": "
            r0.append(r1)
            r3.getClass()
            vi.l<java.lang.Object>[] r1 = Ri.z.f18447H
            r2 = 0
            r1 = r1[r2]
            tj.i r3 = r3.f18451k
            java.lang.Object r3 = D1.v.f(r3, r1)
            java.util.Map r3 = (java.util.Map) r3
            java.util.Set r3 = r3.keySet()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
