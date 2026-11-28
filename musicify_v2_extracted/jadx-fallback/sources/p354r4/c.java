package p354r4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f74815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74816b;

    public c() {
            r2 = this;
            r2.<init>()
            C3.K r0 = new C3.K
            r1 = 8
            r0.<init>(r1)
            r2.f74815a = r0
            return
    }

    public final long a(Z3.C2802j r8) throws java.io.IOException {
            r7 = this;
            C3.K r0 = r7.f74815a
            byte[] r1 = r0.f1638a
            r2 = 0
            r3 = 1
            r8.peekFully(r1, r2, r3, r2)
            byte[] r1 = r0.f1638a
            r1 = r1[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            if (r1 != 0) goto L14
            r7 = -9223372036854775808
            return r7
        L14:
            r4 = 128(0x80, float:1.8E-43)
            r5 = r2
        L17:
            r6 = r1 & r4
            if (r6 != 0) goto L20
            int r4 = r4 >> 1
            int r5 = r5 + 1
            goto L17
        L20:
            int r4 = ~r4
            r1 = r1 & r4
            byte[] r4 = r0.f1638a
            r8.peekFully(r4, r3, r5, r2)
        L27:
            if (r2 >= r5) goto L35
            int r8 = r1 << 8
            byte[] r1 = r0.f1638a
            int r2 = r2 + 1
            r1 = r1[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r8
            goto L27
        L35:
            int r8 = r7.f74816b
            int r5 = r5 + r3
            int r5 = r5 + r8
            r7.f74816b = r5
            long r7 = (long) r1
            return r7
    }
}
