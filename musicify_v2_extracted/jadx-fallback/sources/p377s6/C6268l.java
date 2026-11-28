package p377s6;

/* JADX INFO: renamed from: s6.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6268l {
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r2 = r3 instanceof p377s6.C6268l
            r1 = 0
            if (r2 != 0) goto La
            return r1
        La:
            s6.l r3 = (p377s6.C6268l) r3
            r3.getClass()
            r2 = 0
            boolean r3 = android.text.TextUtils.equals(r2, r2)
            if (r3 == 0) goto L1d
            boolean r2 = android.text.TextUtils.equals(r2, r2)
            if (r2 == 0) goto L1d
            return r0
        L1d:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r1 = "PurchaseHistoryRecord. Json: "
            java.lang.String r0 = "null"
            java.lang.String r1 = r1.concat(r0)
            return r1
    }
}
