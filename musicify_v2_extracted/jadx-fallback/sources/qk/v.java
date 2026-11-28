package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f74647b;

    public v() {
            r1 = this;
            r1.<init>()
            r0 = 10
            int[] r0 = new int[r0]
            r1.f74647b = r0
            return
    }

    public final int a() {
            r1 = this;
            int r0 = r1.f74646a
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto Lc
            int[] r1 = r1.f74647b
            r0 = 7
            r1 = r1[r0]
            return r1
        Lc:
            r1 = 65535(0xffff, float:9.1834E-41)
            return r1
    }

    public final void b(qk.v r6) {
            r5 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            r1 = r0
        L7:
            r2 = 10
            if (r1 >= r2) goto L21
            r2 = 1
            int r3 = r2 << r1
            int r4 = r6.f74646a
            r3 = r3 & r4
            if (r3 == 0) goto L14
            goto L15
        L14:
            r2 = r0
        L15:
            if (r2 == 0) goto L1e
            int[] r2 = r6.f74647b
            r2 = r2[r1]
            r5.c(r1, r2)
        L1e:
            int r1 = r1 + 1
            goto L7
        L21:
            return
    }

    public final void c(int r4, int r5) {
            r3 = this;
            if (r4 < 0) goto L11
            int[] r0 = r3.f74647b
            int r1 = r0.length
            if (r4 < r1) goto L8
            goto L11
        L8:
            r1 = 1
            int r1 = r1 << r4
            int r2 = r3.f74646a
            r1 = r1 | r2
            r3.f74646a = r1
            r0[r4] = r5
        L11:
            return
    }
}
