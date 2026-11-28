package p446w0;

/* JADX INFO: renamed from: w0.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6488r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f79689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f79690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f79691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f79692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f79693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f79694j;

    public C6488r4(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19) {
            r0 = this;
            r0.<init>()
            r0.f79685a = r1
            r0.f79686b = r3
            r0.f79687c = r5
            r0.f79688d = r7
            r0.f79689e = r9
            r0.f79690f = r11
            r0.f79691g = r13
            r1 = r15
            r0.f79692h = r1
            r1 = r17
            r0.f79693i = r1
            r1 = r19
            r0.f79694j = r1
            return
    }

    public final long a(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r0 = r0.f79686b
            return r0
        L7:
            long r0 = r0.f79688d
            return r0
        La:
            if (r2 == 0) goto Lf
            long r0 = r0.f79691g
            return r0
        Lf:
            long r0 = r0.f79693i
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L7d
            boolean r2 = r7 instanceof p446w0.C6488r4
            if (r2 != 0) goto Lc
            goto L7d
        Lc:
            w0.r4 r7 = (p446w0.C6488r4) r7
            long r2 = r7.f79685a
            long r4 = r6.f79685a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f79686b
            long r4 = r7.f79686b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f79687c
            long r4 = r7.f79687c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f79688d
            long r4 = r7.f79688d
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.f79689e
            long r4 = r7.f79689e
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.f79690f
            long r4 = r7.f79690f
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L50
            return r1
        L50:
            long r2 = r6.f79691g
            long r4 = r7.f79691g
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L5b
            return r1
        L5b:
            long r2 = r6.f79692h
            long r4 = r7.f79692h
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L66
            return r1
        L66:
            long r2 = r6.f79693i
            long r4 = r7.f79693i
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L71
            return r1
        L71:
            long r2 = r6.f79694j
            long r6 = r7.f79694j
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L7c
            return r1
        L7c:
            return r0
        L7d:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f79685a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f79686b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79687c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79688d
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79689e
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79690f
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79691g
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79692h
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79693i
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f79694j
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
