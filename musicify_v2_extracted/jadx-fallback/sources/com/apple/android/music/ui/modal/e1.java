package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f50885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f50886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f50887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f50888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f50889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<java.lang.String, kotlin.Unit> f50890f;

    public e1(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, android.graphics.drawable.Drawable r5, p308oi.l<? super java.lang.String, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.f50885a = r1
            r0.f50886b = r2
            r0.f50887c = r3
            r0.f50888d = r4
            r0.f50889e = r5
            r0.f50890f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.ui.modal.e1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.ui.modal.e1 r5 = (com.apple.android.music.ui.modal.e1) r5
            java.lang.String r1 = r5.f50885a
            java.lang.String r3 = r4.f50885a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f50886b
            java.lang.String r3 = r5.f50886b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f50887c
            java.lang.String r3 = r5.f50887c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f50888d
            java.lang.String r3 = r5.f50888d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            android.graphics.drawable.Drawable r1 = r4.f50889e
            android.graphics.drawable.Drawable r3 = r5.f50889e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            oi.l<java.lang.String, kotlin.Unit> r4 = r4.f50890f
            oi.l<java.lang.String, kotlin.Unit> r5 = r5.f50890f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f50885a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f50886b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f50887c
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f50888d
            int r0 = J3.C.a(r0, r1, r2)
            android.graphics.drawable.Drawable r2 = r3.f50889e
            if (r2 != 0) goto L21
            r2 = 0
            goto L25
        L21:
            int r2 = r2.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            oi.l<java.lang.String, kotlin.Unit> r3 = r3.f50890f
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SharePlatformData(platformId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f50885a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f50886b
            r0.append(r1)
            java.lang.String r1 = ", packageName="
            r0.append(r1)
            java.lang.String r1 = r2.f50887c
            r0.append(r1)
            java.lang.String r1 = ", refAppDetails="
            r0.append(r1)
            java.lang.String r1 = r2.f50888d
            r0.append(r1)
            java.lang.String r1 = ", iconDrawable="
            r0.append(r1)
            android.graphics.drawable.Drawable r1 = r2.f50889e
            r0.append(r1)
            java.lang.String r1 = ", onClick="
            r0.append(r1)
            oi.l<java.lang.String, kotlin.Unit> r2 = r2.f50890f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
