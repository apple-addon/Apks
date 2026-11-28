package p171i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p171i.a<java.lang.String, java.lang.Boolean> {
    @Override // p171i.a
    public final android.content.Intent a(android.content.Context r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String[] r0 = new java.lang.String[]{r2}
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"
            r1.<init>(r2)
            java.lang.String r2 = "androidx.activity.result.contract.extra.PERMISSIONS"
            android.content.Intent r0 = r1.putExtra(r2, r0)
            java.lang.String r1 = "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    @Override // p171i.a
    public final p171i.a.C0701a<java.lang.Boolean> b(android.content.Context r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = p235l2.a.a(r1, r2)
            if (r0 != 0) goto L15
            i.a$a r0 = new i.a$a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.<init>(r1)
            return r0
        L15:
            r0 = 0
            return r0
    }

    @Override // p171i.a
    public final java.lang.Boolean c(int r3, android.content.Intent r4) {
            r2 = this;
            if (r4 == 0) goto L21
            r2 = -1
            if (r3 == r2) goto L6
            goto L21
        L6:
            java.lang.String r2 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS"
            int[] r2 = r4.getIntArrayExtra(r2)
            r3 = 0
            if (r2 == 0) goto L1c
            int r4 = r2.length
            r0 = r3
        L11:
            if (r0 >= r4) goto L1c
            r1 = r2[r0]
            if (r1 != 0) goto L19
            r3 = 1
            goto L1c
        L19:
            int r0 = r0 + 1
            goto L11
        L1c:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            return r2
        L21:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
    }
}
