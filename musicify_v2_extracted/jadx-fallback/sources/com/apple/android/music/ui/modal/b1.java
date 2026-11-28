package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.X f50852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.C4091c0 f50853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.X f50854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.C4091c0 f50855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f50856e;

    public b1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public b1(com.apple.android.music.ui.modal.X r3, com.apple.android.music.ui.modal.C4091c0 r4, com.apple.android.music.ui.modal.X r5, com.apple.android.music.ui.modal.C4091c0 r6, p308oi.a r7, int r8) {
            r2 = this;
            r0 = r8 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r5 = r1
        L6:
            r0 = r8 & 8
            if (r0 == 0) goto Lb
            r6 = r1
        Lb:
            r8 = r8 & 16
            if (r8 == 0) goto L10
            r7 = r1
        L10:
            r2.<init>()
            r2.f50852a = r3
            r2.f50853b = r4
            r2.f50854c = r5
            r2.f50855d = r6
            r2.f50856e = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.ui.modal.b1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.ui.modal.b1 r5 = (com.apple.android.music.ui.modal.b1) r5
            com.apple.android.music.ui.modal.X r1 = r5.f50852a
            com.apple.android.music.ui.modal.X r3 = r4.f50852a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.ui.modal.c0 r1 = r4.f50853b
            com.apple.android.music.ui.modal.c0 r3 = r5.f50853b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.apple.android.music.ui.modal.X r1 = r4.f50854c
            com.apple.android.music.ui.modal.X r3 = r5.f50854c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            com.apple.android.music.ui.modal.c0 r1 = r4.f50855d
            com.apple.android.music.ui.modal.c0 r3 = r5.f50855d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            oi.a<kotlin.Unit> r4 = r4.f50856e
            oi.a<kotlin.Unit> r5 = r5.f50856e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.ui.modal.X r1 = r3.f50852a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            com.apple.android.music.ui.modal.c0 r2 = r3.f50853b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            com.apple.android.music.ui.modal.X r2 = r3.f50854c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            com.apple.android.music.ui.modal.c0 r2 = r3.f50855d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            oi.a<kotlin.Unit> r3 = r3.f50856e
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r0 = r3.hashCode()
        L3d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PreviewHeaderData(previewImage="
            r0.<init>(r1)
            com.apple.android.music.ui.modal.X r1 = r2.f50852a
            r0.append(r1)
            java.lang.String r1 = ", previewTitle="
            r0.append(r1)
            com.apple.android.music.ui.modal.c0 r1 = r2.f50853b
            r0.append(r1)
            java.lang.String r1 = ", shareAssetPreviewImage="
            r0.append(r1)
            com.apple.android.music.ui.modal.X r1 = r2.f50854c
            r0.append(r1)
            java.lang.String r1 = ", previewSubtitle="
            r0.append(r1)
            com.apple.android.music.ui.modal.c0 r1 = r2.f50855d
            r0.append(r1)
            java.lang.String r1 = ", onClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r2 = r2.f50856e
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
