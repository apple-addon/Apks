package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f44061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44064d;

    public I(boolean r2, boolean r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f44061a = r0
            r1.f44062b = r2
            r1.f44063c = r3
            r1.f44064d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.library2.I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.library2.I r5 = (com.apple.android.music.library2.I) r5
            java.lang.String r1 = r4.f44061a
            java.lang.String r3 = r5.f44061a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f44062b
            boolean r3 = r5.f44062b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.f44063c
            boolean r3 = r5.f44063c
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r4 = r4.f44064d
            boolean r5 = r5.f44064d
            if (r4 == r5) goto L2c
            return r2
        L2c:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f44061a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f44062b
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f44063c
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f44064d
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.f44061a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LibraryTitles(pageTitle="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", isLibraryCategoryEditMode="
            r1.append(r0)
            boolean r0 = r3.f44062b
            r1.append(r0)
            java.lang.String r0 = ", isAddMusicMode="
            r1.append(r0)
            boolean r0 = r3.f44063c
            r1.append(r0)
            java.lang.String r0 = ", isLibraryPinsEditMode="
            r1.append(r0)
            boolean r3 = r3.f44064d
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
