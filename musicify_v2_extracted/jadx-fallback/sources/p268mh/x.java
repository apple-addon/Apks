package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p268mh.x f65612f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p268mh.z> f65614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f65615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f65616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p268mh.z f65617e;

    static {
            mh.x r0 = new mh.x
            bi.x r5 = p042bi.x.f36258a
            r3 = 0
            r1 = 0
            r2 = 29
            r0.<init>(r1, r2, r3, r5)
            p268mh.x.f65612f = r0
            return
    }

    public x() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public x(float r8, int r9, long r10, java.util.List r12) {
            r7 = this;
            r0 = r9 & 1
            if (r0 == 0) goto L6
            long r10 = V0.C2558y.f23311i
        L6:
            r1 = r10
            r10 = r9 & 4
            if (r10 == 0) goto Ld
            r8 = 2143289344(0x7fc00000, float:NaN)
        Ld:
            r4 = r8
            r8 = r9 & 8
            if (r8 == 0) goto L16
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
        L14:
            r5 = r8
            goto L18
        L16:
            r8 = 0
            goto L14
        L18:
            mh.z r6 = p268mh.z.f65619d
            r0 = r7
            r3 = r12
            r0.<init>(r1, r3, r4, r5, r6)
            return
    }

    public x(long r2, java.util.List r4, float r5, float r6, p268mh.z r7) {
            r1 = this;
            java.lang.String r0 = "fallbackTint"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f65613a = r2
            r1.f65614b = r4
            r1.f65615c = r5
            r1.f65616d = r6
            r1.f65617e = r7
            return
    }

    public x(long r8, p268mh.z r10, float r11, float r12, int r13) {
            r7 = this;
            r13 = r13 & 8
            if (r13 == 0) goto L6
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
        L6:
            r5 = r12
            mh.z r6 = p268mh.z.f65619d
            java.lang.String r12 = "fallbackTint"
            kotlin.jvm.internal.l.g(r6, r12)
            java.util.List r3 = p042bi.o.u(r10)
            r0 = r7
            r1 = r8
            r4 = r11
            r0.<init>(r1, r3, r4, r5, r6)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L42
        L3:
            boolean r0 = r5 instanceof p268mh.x
            if (r0 != 0) goto L8
            goto L40
        L8:
            mh.x r5 = (p268mh.x) r5
            long r0 = r5.f65613a
            long r2 = r4.f65613a
            boolean r0 = V0.C2558y.c(r2, r0)
            if (r0 != 0) goto L15
            goto L40
        L15:
            java.util.List<mh.z> r0 = r4.f65614b
            java.util.List<mh.z> r1 = r5.f65614b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L40
        L20:
            float r0 = r4.f65615c
            float r1 = r5.f65615c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2b
            goto L40
        L2b:
            float r0 = r4.f65616d
            float r1 = r5.f65616d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L36
            goto L40
        L36:
            mh.z r4 = r4.f65617e
            mh.z r5 = r5.f65617e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L42
        L40:
            r4 = 0
            return r4
        L42:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r3 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r3.f65613a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.util.List<mh.z> r2 = r3.f65614b
            int r0 = F9.i.d(r0, r1, r2)
            float r2 = r3.f65615c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f65616d
            int r0 = F9.g.b(r2, r0, r1)
            mh.z r3 = r3.f65617e
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f65613a
            java.lang.String r0 = V0.C2558y.i(r0)
            float r1 = r4.f65615c
            java.lang.String r1 = O1.f.g(r1)
            java.lang.String r2 = "HazeStyle(backgroundColor="
            java.lang.String r3 = ", tints="
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            java.util.List<mh.z> r2 = r4.f65614b
            r0.append(r2)
            java.lang.String r2 = ", blurRadius="
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = ", noiseFactor="
            r0.append(r1)
            float r1 = r4.f65616d
            r0.append(r1)
            java.lang.String r1 = ", fallbackTint="
            r0.append(r1)
            mh.z r4 = r4.f65617e
            r0.append(r4)
            java.lang.String r4 = ")"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
