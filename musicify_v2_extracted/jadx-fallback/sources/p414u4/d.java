package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p414u4.e f76438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f76439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f76442e;

    public d() {
            r3 = this;
            r3.<init>()
            u4.e r0 = new u4.e
            r0.<init>()
            r3.f76438a = r0
            C3.K r0 = new C3.K
            r1 = 65025(0xfe01, float:9.112E-41)
            byte[] r1 = new byte[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.f76439b = r0
            r0 = -1
            r3.f76440c = r0
            return
    }

    public final int a(int r6) {
            r5 = this;
            r0 = 0
            r5.f76441d = r0
        L3:
            int r1 = r5.f76441d
            int r2 = r6 + r1
            u4.e r3 = r5.f76438a
            int r4 = r3.f76445c
            if (r2 >= r4) goto L1b
            int[] r2 = r3.f76448f
            int r3 = r1 + 1
            r5.f76441d = r3
            int r1 = r1 + r6
            r1 = r2[r1]
            int r0 = r0 + r1
            r2 = 255(0xff, float:3.57E-43)
            if (r1 == r2) goto L3
        L1b:
            return r0
    }

    public final boolean b(Z3.C2802j r9) throws java.io.IOException {
            r8 = this;
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = r1
        L7:
            F3.m.y(r2)
            boolean r2 = r8.f76442e
            C3.K r3 = r8.f76439b
            if (r2 == 0) goto L15
            r8.f76442e = r1
            r3.K(r1)
        L15:
            boolean r2 = r8.f76442e
            if (r2 != 0) goto L80
            int r2 = r8.f76440c
            u4.e r4 = r8.f76438a
            if (r2 >= 0) goto L47
            r5 = -1
            boolean r2 = r4.b(r9, r5)
            if (r2 == 0) goto L77
            boolean r2 = r4.a(r9, r0)
            if (r2 != 0) goto L2e
            goto L77
        L2e:
            int r2 = r4.f76446d
            int r5 = r4.f76443a
            r5 = r5 & r0
            if (r5 != r0) goto L41
            int r5 = r3.f1640c
            if (r5 != 0) goto L41
            int r5 = r8.a(r1)
            int r2 = r2 + r5
            int r5 = r8.f76441d
            goto L42
        L41:
            r5 = r1
        L42:
            r9.h(r2, r1)     // Catch: java.io.EOFException -> L77
            r8.f76440c = r5
        L47:
            int r2 = r8.f76440c
            int r2 = r8.a(r2)
            int r5 = r8.f76440c
            int r6 = r8.f76441d
            int r5 = r5 + r6
            if (r2 <= 0) goto L78
            int r6 = r3.f1640c
            int r6 = r6 + r2
            r3.c(r6)
            byte[] r6 = r3.f1638a
            int r7 = r3.f1640c
            r9.readFully(r6, r7, r2, r1)     // Catch: java.io.EOFException -> L77
            int r6 = r3.f1640c
            int r6 = r6 + r2
            r3.M(r6)
            int[] r2 = r4.f76448f
            int r6 = r5 + (-1)
            r2 = r2[r6]
            r6 = 255(0xff, float:3.57E-43)
            if (r2 == r6) goto L73
            r2 = r0
            goto L74
        L73:
            r2 = r1
        L74:
            r8.f76442e = r2
            goto L78
        L77:
            return r1
        L78:
            int r2 = r4.f76445c
            if (r5 != r2) goto L7d
            r5 = -1
        L7d:
            r8.f76440c = r5
            goto L15
        L80:
            return r0
    }
}
