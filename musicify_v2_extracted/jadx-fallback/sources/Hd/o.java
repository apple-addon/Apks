package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ed.c f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6287b;

    public o(Ed.c r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L14
            if (r2 == 0) goto Lc
            r0.f6286a = r1
            r0.f6287b = r2
            return
        Lc:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "bytes is null"
            r0.<init>(r1)
            throw r0
        L14:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "encoding is null"
            r0.<init>(r1)
            throw r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            boolean r0 = r4 instanceof Hd.o
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            Hd.o r4 = (Hd.o) r4
            Ed.c r0 = r4.f6286a
            Ed.c r2 = r3.f6286a
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L17
            return r1
        L17:
            byte[] r3 = r3.f6287b
            byte[] r4 = r4.f6287b
            boolean r3 = java.util.Arrays.equals(r3, r4)
            return r3
    }

    public final int hashCode() {
            r2 = this;
            Ed.c r0 = r2.f6286a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            byte[] r2 = r2.f6287b
            int r2 = java.util.Arrays.hashCode(r2)
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EncodedPayload{encoding="
            r0.<init>(r1)
            Ed.c r2 = r2.f6286a
            r0.append(r2)
            java.lang.String r2 = ", bytes=[...]}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
