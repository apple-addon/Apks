package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f44336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f44338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44339d;

    public G() {
            r2 = this;
            r0 = 15
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public G(int r1, java.lang.String r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f44336a = r3
            r0.f44337b = r4
            r0.f44338c = r2
            r0.f44339d = r1
            return
    }

    public /* synthetic */ G(boolean r3, int r4) {
            r2 = this;
            r0 = 1
            r4 = r4 & r0
            r1 = 0
            if (r4 == 0) goto L6
            r3 = r1
        L6:
            r4 = 0
            r2.<init>(r1, r4, r3, r0)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2b
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.library3.G
            if (r0 != 0) goto L8
            goto L29
        L8:
            com.apple.android.music.library3.G r3 = (com.apple.android.music.library3.G) r3
            boolean r0 = r3.f44336a
            boolean r1 = r2.f44336a
            if (r1 == r0) goto L11
            goto L29
        L11:
            boolean r0 = r2.f44337b
            boolean r1 = r3.f44337b
            if (r0 == r1) goto L18
            goto L29
        L18:
            java.lang.String r0 = r2.f44338c
            java.lang.String r1 = r3.f44338c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L23
            goto L29
        L23:
            int r2 = r2.f44339d
            int r3 = r3.f44339d
            if (r2 == r3) goto L2b
        L29:
            r2 = 0
            return r2
        L2b:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f44336a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f44337b
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r3.f44338c
            if (r2 != 0) goto L15
            r2 = 0
            goto L19
        L15:
            int r2 = r2.hashCode()
        L19:
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r3 = r3.f44339d
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LibraryLoaderData(showLoader="
            r0.<init>(r1)
            boolean r1 = r2.f44336a
            r0.append(r1)
            java.lang.String r1 = ", isIndeterminate="
            r0.append(r1)
            boolean r1 = r2.f44337b
            r0.append(r1)
            java.lang.String r1 = ", loaderText="
            r0.append(r1)
            java.lang.String r1 = r2.f44338c
            r0.append(r1)
            java.lang.String r1 = ", loaderProgress="
            r0.append(r1)
            int r2 = r2.f44339d
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
