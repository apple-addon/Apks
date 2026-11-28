package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4091c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.i f50867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f50868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f50869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p507z1.X f50870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50872f;

    public C4091c0(O0.i r2, java.lang.String r3, long r4, p507z1.X r6, int r7, int r8) {
            r1 = this;
            r0 = r8 & 1
            if (r0 == 0) goto L6
            O0.i$a r2 = O0.i.a.f14365a
        L6:
            r0 = r8 & 4
            if (r0 == 0) goto Lc
            long r4 = V0.C2558y.f23311i
        Lc:
            r0 = r8 & 8
            if (r0 == 0) goto L11
            r6 = 0
        L11:
            r8 = r8 & 32
            if (r8 == 0) goto L18
            r7 = 2147483647(0x7fffffff, float:NaN)
        L18:
            java.lang.String r8 = "modifier"
            kotlin.jvm.internal.l.g(r2, r8)
            r1.<init>()
            r1.f50867a = r2
            r1.f50868b = r3
            r1.f50869c = r4
            r1.f50870d = r6
            r1.f50871e = r7
            r2 = 2
            r1.f50872f = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L43
        L3:
            boolean r0 = r5 instanceof com.apple.android.music.ui.modal.C4091c0
            if (r0 != 0) goto L8
            goto L45
        L8:
            com.apple.android.music.ui.modal.c0 r5 = (com.apple.android.music.ui.modal.C4091c0) r5
            O0.i r0 = r5.f50867a
            O0.i r1 = r4.f50867a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L45
        L15:
            java.lang.String r0 = r4.f50868b
            java.lang.String r1 = r5.f50868b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L45
        L20:
            long r0 = r4.f50869c
            long r2 = r5.f50869c
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L2b
            goto L45
        L2b:
            z1.X r0 = r4.f50870d
            z1.X r1 = r5.f50870d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L36
            goto L45
        L36:
            int r0 = r4.f50871e
            int r1 = r5.f50871e
            if (r0 == r1) goto L3d
            goto L45
        L3d:
            int r4 = r4.f50872f
            int r5 = r5.f50872f
            if (r4 != r5) goto L45
        L43:
            r4 = 1
            return r4
        L45:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r5 = this;
            O0.i r0 = r5.f50867a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r5.f50868b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = V0.C2558y.f23312j
            long r3 = r5.f50869c
            int r0 = F9.h.b(r0, r1, r3)
            z1.X r3 = r5.f50870d
            if (r3 != 0) goto L23
            goto L27
        L23:
            int r2 = r3.hashCode()
        L27:
            int r0 = r0 + r2
            int r0 = r0 * 961
            int r2 = r5.f50871e
            int r0 = I.W.a(r2, r0, r1)
            int r5 = r5.f50872f
            int r5 = java.lang.Integer.hashCode(r5)
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r6 = this;
            long r0 = r6.f50869c
            java.lang.String r0 = V0.C2558y.i(r0)
            int r1 = r6.f50872f
            java.lang.String r1 = K1.o.a(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ContextMenuTextState(modifier="
            r2.<init>(r3)
            O0.i r3 = r6.f50867a
            r2.append(r3)
            java.lang.String r3 = ", text="
            r2.append(r3)
            java.lang.String r3 = r6.f50868b
            java.lang.String r4 = ", color="
            java.lang.String r5 = ", textStyle="
            G4.A.c(r2, r3, r4, r0, r5)
            z1.X r0 = r6.f50870d
            r2.append(r0)
            java.lang.String r0 = ", textAlign=null, maxLines="
            r2.append(r0)
            int r6 = r6.f50871e
            r2.append(r6)
            java.lang.String r6 = ", overflow="
            r2.append(r6)
            r2.append(r1)
            java.lang.String r6 = ")"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            return r6
    }
}
