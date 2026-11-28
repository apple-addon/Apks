package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f86478a = null;

    static {
            int r0 = C3.d0.f1720a
            r0 = 36
            r1 = 0
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            p509z3.G.f86478a = r0
            return
    }

    public G() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p509z3.G a(android.os.Bundle r7) {
            java.lang.String r0 = p509z3.G.f86478a
            r1 = -1
            int r2 = r7.getInt(r0, r1)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L93
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 == r4) goto L71
            r6 = 2
            if (r2 == r6) goto L48
            r5 = 3
            if (r2 != r5) goto L3c
            java.lang.String r2 = p509z3.J.f86489d
            int r0 = r7.getInt(r0, r1)
            if (r0 != r5) goto L1e
            goto L1f
        L1e:
            r4 = r3
        L1f:
            F3.m.n(r4)
            java.lang.String r0 = p509z3.J.f86489d
            boolean r0 = r7.getBoolean(r0, r3)
            if (r0 == 0) goto L36
            z3.J r0 = new z3.J
            java.lang.String r1 = p509z3.J.f86490e
            boolean r7 = r7.getBoolean(r1, r3)
            r0.<init>(r7)
            return r0
        L36:
            z3.J r7 = new z3.J
            r7.<init>()
            return r7
        L3c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown RatingType: "
            java.lang.String r0 = F9.c.a(r2, r0)
            r7.<init>(r0)
            throw r7
        L48:
            java.lang.String r2 = p509z3.H.f86479d
            int r0 = r7.getInt(r0, r1)
            if (r0 != r6) goto L51
            r3 = r4
        L51:
            F3.m.n(r3)
            java.lang.String r0 = p509z3.H.f86479d
            r1 = 5
            int r0 = r7.getInt(r0, r1)
            java.lang.String r1 = p509z3.H.f86480e
            float r7 = r7.getFloat(r1, r5)
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L6b
            z3.H r7 = new z3.H
            r7.<init>(r0)
            return r7
        L6b:
            z3.H r1 = new z3.H
            r1.<init>(r0, r7)
            return r1
        L71:
            java.lang.String r2 = p509z3.C.f86440c
            int r0 = r7.getInt(r0, r1)
            if (r0 != r4) goto L7a
            r3 = r4
        L7a:
            F3.m.n(r3)
            java.lang.String r0 = p509z3.C.f86440c
            float r7 = r7.getFloat(r0, r5)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto L8d
            z3.C r7 = new z3.C
            r7.<init>()
            return r7
        L8d:
            z3.C r0 = new z3.C
            r0.<init>(r7)
            return r0
        L93:
            java.lang.String r2 = p509z3.C7056t.f86975d
            int r0 = r7.getInt(r0, r1)
            if (r0 != 0) goto L9c
            goto L9d
        L9c:
            r4 = r3
        L9d:
            F3.m.n(r4)
            java.lang.String r0 = p509z3.C7056t.f86975d
            boolean r0 = r7.getBoolean(r0, r3)
            if (r0 == 0) goto Lb4
            z3.t r0 = new z3.t
            java.lang.String r1 = p509z3.C7056t.f86976e
            boolean r7 = r7.getBoolean(r1, r3)
            r0.<init>(r7)
            return r0
        Lb4:
            z3.t r7 = new z3.t
            r7.<init>()
            return r7
    }

    public abstract boolean b();

    public abstract android.os.Bundle c();
}
