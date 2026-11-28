package p298o8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f67088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f67089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f67090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f67091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f67092f;

    public g(java.lang.String r2, java.lang.String r3, T r4, java.lang.String r5, boolean r6, long r7) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "positionUUID"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f67087a = r2
            r1.f67088b = r3
            r1.f67089c = r4
            r1.f67090d = r5
            r1.f67091e = r6
            r1.f67092f = r7
            return
    }

    public static p298o8.g a(p298o8.g r8, java.lang.String r9, java.lang.String r10, long r11, int r13) {
            r0 = r13 & 2
            if (r0 == 0) goto L6
            java.lang.String r9 = r8.f67088b
        L6:
            r2 = r9
            r9 = r13 & 8
            if (r9 == 0) goto Ld
            java.lang.String r10 = r8.f67090d
        Ld:
            r4 = r10
            r9 = r13 & 16
            if (r9 == 0) goto L16
            boolean r9 = r8.f67091e
        L14:
            r5 = r9
            goto L18
        L16:
            r9 = 1
            goto L14
        L18:
            r9 = r13 & 32
            if (r9 == 0) goto L1e
            long r11 = r8.f67092f
        L1e:
            r6 = r11
            java.lang.String r9 = "id"
            java.lang.String r1 = r8.f67087a
            kotlin.jvm.internal.l.g(r1, r9)
            java.lang.String r9 = "positionUUID"
            kotlin.jvm.internal.l.g(r2, r9)
            o8.g r0 = new o8.g
            T r3 = r8.f67089c
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p298o8.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            o8.g r6 = (p298o8.g) r6
            java.lang.String r1 = r6.f67087a
            java.lang.String r3 = r5.f67087a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r5.f67088b
            java.lang.String r3 = r6.f67088b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            T r1 = r5.f67089c
            T r3 = r6.f67089c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r5.f67090d
            java.lang.String r3 = r6.f67090d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r5.f67091e
            boolean r3 = r6.f67091e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            long r3 = r5.f67092f
            long r5 = r6.f67092f
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L48
            return r2
        L48:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f67087a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f67088b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            T r3 = r4.f67089c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f67090d
            if (r3 != 0) goto L21
            goto L25
        L21:
            int r2 = r3.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.f67091e
            int r0 = F9.j.b(r0, r1, r2)
            long r1 = r4.f67092f
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RGANode(id="
            r0.<init>(r1)
            java.lang.String r1 = r3.f67087a
            r0.append(r1)
            java.lang.String r1 = ", positionUUID="
            r0.append(r1)
            java.lang.String r1 = r3.f67088b
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            T r1 = r3.f67089c
            r0.append(r1)
            java.lang.String r1 = ", predecessorPositionUUID="
            r0.append(r1)
            java.lang.String r1 = r3.f67090d
            r0.append(r1)
            java.lang.String r1 = ", tombstone="
            r0.append(r1)
            boolean r1 = r3.f67091e
            r0.append(r1)
            java.lang.String r1 = ", timestamp="
            r0.append(r1)
            long r1 = r3.f67092f
            java.lang.String r3 = ")"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
