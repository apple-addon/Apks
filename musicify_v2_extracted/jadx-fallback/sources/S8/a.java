package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f19182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19183b;

    public a(byte[] r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            r0.f19182a = r1
            r0.f19183b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S8.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S8.a r5 = (S8.a) r5
            byte[] r1 = r5.f19182a
            byte[] r3 = r4.f19182a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            byte[] r4 = r4.f19183b
            byte[] r5 = r5.f19183b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            byte[] r0 = r1.f19182a
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            byte[] r1 = r1.f19183b
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            byte[] r1 = r3.f19182a
            int r1 = r1.length
            byte[] r3 = r3.f19183b
            int r3 = r3.length
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " mid.size="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = " otp.size="
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }
}
