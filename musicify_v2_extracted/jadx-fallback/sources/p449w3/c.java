package p449w3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f80202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f80204c;

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p449w3.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w3.c r6 = (p449w3.c) r6
            int r1 = r5.f80204c
            java.lang.String r3 = r5.f80202a
            int r5 = r5.f80203b
            if (r5 < 0) goto L2b
            int r4 = r6.f80203b
            if (r4 >= 0) goto L19
            goto L2b
        L19:
            java.lang.String r4 = r6.f80202a
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 == 0) goto L2a
            int r3 = r6.f80203b
            if (r5 != r3) goto L2a
            int r5 = r6.f80204c
            if (r1 != r5) goto L2a
            return r0
        L2a:
            return r2
        L2b:
            java.lang.String r5 = r6.f80202a
            boolean r5 = android.text.TextUtils.equals(r3, r5)
            if (r5 == 0) goto L38
            int r5 = r6.f80204c
            if (r1 != r5) goto L38
            return r0
        L38:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f80204c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r1.f80202a
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
