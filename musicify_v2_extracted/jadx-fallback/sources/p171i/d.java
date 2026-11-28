package p171i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p171i.a<java.lang.String[], java.util.Map<java.lang.String, java.lang.Boolean>> {
    @Override // p171i.a
    public final android.content.Intent a(android.content.Context r1, java.lang.String[] r2) {
            r0 = this;
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"
            r0.<init>(r1)
            java.lang.String r1 = "androidx.activity.result.contract.extra.PERMISSIONS"
            android.content.Intent r0 = r0.putExtra(r1, r2)
            java.lang.String r1 = "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    @Override // p171i.a
    public final p171i.a.C0701a<java.util.Map<java.lang.String, java.lang.Boolean>> b(android.content.Context r5, java.lang.String[] r6) {
            r4 = this;
            java.lang.String[] r6 = (java.lang.String[]) r6
            java.lang.String r4 = "input"
            kotlin.jvm.internal.l.g(r6, r4)
            int r4 = r6.length
            if (r4 != 0) goto L12
            i.a$a r4 = new i.a$a
            bi.y r5 = p042bi.y.f36259a
            r4.<init>(r5)
            return r4
        L12:
            int r4 = r6.length
            r0 = 0
            r1 = r0
        L15:
            if (r1 >= r4) goto L24
            r2 = r6[r1]
            int r2 = p235l2.a.a(r5, r2)
            if (r2 != 0) goto L22
            int r1 = r1 + 1
            goto L15
        L22:
            r4 = 0
            return r4
        L24:
            int r4 = r6.length
            int r4 = p042bi.G.n(r4)
            r5 = 16
            if (r4 >= r5) goto L2e
            r4 = r5
        L2e:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>(r4)
            int r4 = r6.length
        L34:
            if (r0 >= r4) goto L4d
            r1 = r6[r0]
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r2)
            java.lang.Object r1 = r3.getFirst()
            java.lang.Object r2 = r3.getSecond()
            r5.put(r1, r2)
            int r0 = r0 + 1
            goto L34
        L4d:
            i.a$a r4 = new i.a$a
            r4.<init>(r5)
            return r4
    }

    @Override // p171i.a
    public final java.util.Map<java.lang.String, java.lang.Boolean> c(int r5, android.content.Intent r6) {
            r4 = this;
            bi.y r4 = p042bi.y.f36259a
            r0 = -1
            if (r5 == r0) goto L6
            goto L42
        L6:
            if (r6 != 0) goto L9
            goto L42
        L9:
            java.lang.String r5 = "androidx.activity.result.contract.extra.PERMISSIONS"
            java.lang.String[] r5 = r6.getStringArrayExtra(r5)
            java.lang.String r0 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS"
            int[] r6 = r6.getIntArrayExtra(r0)
            if (r6 == 0) goto L42
            if (r5 != 0) goto L1a
            goto L42
        L1a:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r6.length
            r4.<init>(r0)
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L23:
            if (r2 >= r0) goto L36
            r3 = r6[r2]
            if (r3 != 0) goto L2b
            r3 = 1
            goto L2c
        L2b:
            r3 = r1
        L2c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4.add(r3)
            int r2 = r2 + 1
            goto L23
        L36:
            java.util.List r5 = p042bi.n.P(r5)
            java.util.ArrayList r4 = p042bi.v.U0(r5, r4)
            java.util.Map r4 = p042bi.H.y(r4)
        L42:
            return r4
    }
}
