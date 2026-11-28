package Sb;

/* JADX INFO: renamed from: Sb.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2241m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.h f20316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f20317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20319d;

    public C2241m4() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C2241m4(H0.h r1, p308oi.a r2, long r3, float r5) {
            r0 = this;
            r0.<init>()
            r0.f20316a = r1
            r0.f20317b = r2
            r0.f20318c = r3
            r0.f20319d = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L37
        L3:
            boolean r0 = r5 instanceof Sb.C2241m4
            if (r0 != 0) goto L8
            goto L35
        L8:
            Sb.m4 r5 = (Sb.C2241m4) r5
            H0.h r0 = r5.f20316a
            H0.h r1 = r4.f20316a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L35
        L15:
            oi.a<kotlin.Unit> r0 = r4.f20317b
            oi.a<kotlin.Unit> r1 = r5.f20317b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L35
        L20:
            long r0 = r4.f20318c
            long r2 = r5.f20318c
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L2b
            goto L35
        L2b:
            float r4 = r4.f20319d
            float r5 = r5.f20319d
            boolean r4 = O1.f.e(r4, r5)
            if (r4 != 0) goto L37
        L35:
            r4 = 0
            return r4
        L37:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r5 = this;
            r0 = 0
            H0.h r1 = r5.f20316a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r3 = r5.f20317b
            if (r3 != 0) goto L13
            goto L17
        L13:
            int r0 = r3.hashCode()
        L17:
            int r1 = r1 + r0
            int r1 = r1 * r2
            int r0 = V0.C2558y.f23312j
            long r3 = r5.f20318c
            int r0 = F9.h.b(r1, r2, r3)
            float r5 = r5.f20319d
            int r5 = java.lang.Float.hashCode(r5)
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f20318c
            java.lang.String r0 = V0.C2558y.i(r0)
            float r1 = r4.f20319d
            java.lang.String r1 = O1.f.g(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SwipeAction(actionIcon="
            r2.<init>(r3)
            H0.h r3 = r4.f20316a
            r2.append(r3)
            java.lang.String r3 = ", clickAction="
            r2.append(r3)
            oi.a<kotlin.Unit> r4 = r4.f20317b
            r2.append(r4)
            java.lang.String r4 = ", actionBackgroundColor="
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = ", actionWidth="
            r2.append(r4)
            java.lang.String r4 = ")"
            java.lang.String r4 = J3.B.a(r2, r1, r4)
            return r4
    }
}
