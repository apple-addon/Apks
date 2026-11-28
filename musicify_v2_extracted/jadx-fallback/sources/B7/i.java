package B7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B7.g f959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B7.h f960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B7.h f961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D7.d f962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f964f;

    public i() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public /* synthetic */ i(int r8) {
            r7 = this;
            B7.g$e r1 = B7.g.e.f953a
            B7.h$e r2 = B7.h.e.f958a
            r6 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public i(B7.g r2, B7.h r3, B7.h r4, D7.d r5, boolean r6, boolean r7) {
            r1 = this;
            java.lang.String r0 = "downloadState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "libraryState"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f959a = r2
            r1.f960b = r3
            r1.f961c = r4
            r1.f962d = r5
            r1.f963e = r6
            r1.f964f = r7
            return
    }

    public static B7.i a(B7.i r7, B7.g r8, B7.h r9, B7.h r10, D7.d r11, boolean r12, boolean r13, int r14) {
            r0 = r14 & 1
            if (r0 == 0) goto L6
            B7.g r8 = r7.f959a
        L6:
            r1 = r8
            r8 = r14 & 2
            if (r8 == 0) goto Ld
            B7.h r9 = r7.f960b
        Ld:
            r2 = r9
            r8 = r14 & 4
            if (r8 == 0) goto L14
            B7.h r10 = r7.f961c
        L14:
            r3 = r10
            r8 = r14 & 8
            if (r8 == 0) goto L1b
            D7.d r11 = r7.f962d
        L1b:
            r4 = r11
            r8 = r14 & 16
            if (r8 == 0) goto L22
            boolean r12 = r7.f963e
        L22:
            r5 = r12
            r8 = r14 & 32
            if (r8 == 0) goto L29
            boolean r13 = r7.f964f
        L29:
            r6 = r13
            r7.getClass()
            java.lang.String r7 = "downloadState"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "libraryState"
            kotlin.jvm.internal.l.g(r2, r7)
            B7.i r0 = new B7.i
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof B7.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            B7.i r5 = (B7.i) r5
            B7.g r1 = r5.f959a
            B7.g r3 = r4.f959a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            B7.h r1 = r4.f960b
            B7.h r3 = r5.f960b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            B7.h r1 = r4.f961c
            B7.h r3 = r5.f961c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            D7.d r1 = r4.f962d
            D7.d r3 = r5.f962d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f963e
            boolean r3 = r5.f963e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            boolean r4 = r4.f964f
            boolean r5 = r5.f964f
            if (r4 == r5) goto L46
            return r2
        L46:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            B7.g r0 = r4.f959a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            B7.h r2 = r4.f960b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            B7.h r3 = r4.f961c
            if (r3 != 0) goto L18
            r3 = r0
            goto L1c
        L18:
            int r3 = r3.hashCode()
        L1c:
            int r2 = r2 + r3
            int r2 = r2 * r1
            D7.d r3 = r4.f962d
            if (r3 != 0) goto L23
            goto L27
        L23:
            int r0 = r3.hashCode()
        L27:
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f963e
            int r0 = F9.j.b(r2, r1, r0)
            boolean r4 = r4.f964f
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContainerState(downloadState="
            r0.<init>(r1)
            B7.g r1 = r2.f959a
            r0.append(r1)
            java.lang.String r1 = ", libraryState="
            r0.append(r1)
            B7.h r1 = r2.f960b
            r0.append(r1)
            java.lang.String r1 = ", optimisticLibraryState="
            r0.append(r1)
            B7.h r1 = r2.f961c
            r0.append(r1)
            java.lang.String r1 = ", pendingAction="
            r0.append(r1)
            D7.d r1 = r2.f962d
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f963e
            r0.append(r1)
            java.lang.String r1 = ", pendingLibraryAddFloor="
            r0.append(r1)
            boolean r2 = r2.f964f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
