package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static void a(int r2, int r3) {
            if (r2 < 0) goto L6
            if (r2 < r3) goto L5
            goto L6
        L5:
            return
        L6:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index"
            if (r2 < 0) goto L2d
            if (r3 >= 0) goto L1a
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "negative size: "
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
        L1a:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "%s (%s) must be less than size (%s)"
            java.lang.String r2 = com.google.android.gms.internal.play_billing.C4819u.a(r3, r2)
            goto L3b
        L2d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r3 = "%s (%s) must not be negative"
            java.lang.String r2 = com.google.android.gms.internal.play_billing.C4819u.a(r3, r2)
        L3b:
            r0.<init>(r2)
            throw r0
    }

    public static void b(int r2, int r3) {
            if (r2 < 0) goto L5
            if (r2 > r3) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index"
            java.lang.String r2 = d(r2, r3, r1)
            r0.<init>(r2)
            throw r0
    }

    public static void c(int r1, int r2, int r3) {
            if (r1 < 0) goto L8
            if (r2 < r1) goto L8
            if (r2 <= r3) goto L7
            goto L8
        L7:
            return
        L8:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            if (r1 < 0) goto L2d
            if (r1 > r3) goto L2d
            if (r2 < 0) goto L26
            if (r2 <= r3) goto L13
            goto L26
        L13:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.String r2 = "end index (%s) must not be less than start index (%s)"
            java.lang.String r1 = com.google.android.gms.internal.play_billing.C4819u.a(r2, r1)
            goto L33
        L26:
            java.lang.String r1 = "end index"
            java.lang.String r1 = d(r2, r3, r1)
            goto L33
        L2d:
            java.lang.String r2 = "start index"
            java.lang.String r1 = d(r1, r3, r2)
        L33:
            r0.<init>(r1)
            throw r0
    }

    public static java.lang.String d(int r0, int r1, java.lang.String r2) {
            if (r0 >= 0) goto L11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r1 = "%s (%s) must not be negative"
            java.lang.String r0 = com.google.android.gms.internal.play_billing.C4819u.a(r1, r0)
            return r0
        L11:
            if (r1 < 0) goto L26
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0, r1}
            java.lang.String r1 = "%s (%s) must not be greater than size (%s)"
            java.lang.String r0 = com.google.android.gms.internal.play_billing.C4819u.a(r1, r0)
            return r0
        L26:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "negative size: "
            java.lang.String r1 = F9.c.a(r1, r2)
            r0.<init>(r1)
            throw r0
    }
}
