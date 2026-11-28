package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f44341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f44342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f44344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f44345e;

    public H() {
            r2 = this;
            r0 = 31
            r1 = 0
            r2.<init>(r1, r1, r0)
            return
    }

    public /* synthetic */ H(java.lang.String r9, java.lang.String r10, int r11) {
            r8 = this;
            r0 = r11 & 1
            r1 = 0
            if (r0 == 0) goto L7
            r3 = r1
            goto L8
        L7:
            r3 = r9
        L8:
            r9 = r11 & 2
            if (r9 == 0) goto Le
            r4 = r1
            goto Lf
        Le:
            r4 = r10
        Lf:
            r9 = r11 & 4
            if (r9 == 0) goto L16
            r9 = 0
        L14:
            r5 = r9
            goto L18
        L16:
            r9 = 1
            goto L14
        L18:
            r6 = 0
            r7 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public H(java.lang.String r1, java.lang.String r2, boolean r3, java.lang.String r4, p308oi.a<kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.f44341a = r1
            r0.f44342b = r2
            r0.f44343c = r3
            r0.f44344d = r4
            r0.f44345e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.library3.H
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.library3.H r5 = (com.apple.android.music.library3.H) r5
            java.lang.String r1 = r5.f44341a
            java.lang.String r3 = r4.f44341a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f44342b
            java.lang.String r3 = r5.f44342b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f44343c
            boolean r3 = r5.f44343c
            if (r1 == r3) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.f44344d
            java.lang.String r3 = r5.f44344d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            oi.a<kotlin.Unit> r4 = r4.f44345e
            oi.a<kotlin.Unit> r5 = r5.f44345e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3f
            return r2
        L3f:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f44341a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r4.f44342b
            if (r3 != 0) goto L14
            r3 = r0
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            boolean r3 = r4.f44343c
            int r1 = F9.j.b(r1, r2, r3)
            java.lang.String r3 = r4.f44344d
            if (r3 != 0) goto L26
            r3 = r0
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            int r1 = r1 + r3
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r4 = r4.f44345e
            if (r4 != 0) goto L31
            goto L35
        L31:
            int r0 = r4.hashCode()
        L35:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LibraryLoadingError(title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f44341a
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f44342b
            r0.append(r1)
            java.lang.String r1 = ", isShowNetworkError="
            r0.append(r1)
            boolean r1 = r2.f44343c
            r0.append(r1)
            java.lang.String r1 = ", buttonText="
            r0.append(r1)
            java.lang.String r1 = r2.f44344d
            r0.append(r1)
            java.lang.String r1 = ", onActionClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r2 = r2.f44345e
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
