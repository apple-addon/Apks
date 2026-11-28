package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> f50829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.InterfaceC7000t0<java.lang.Boolean> f50830b;

    public Y0(p482xh.Q<com.apple.android.music.ui.modal.EnumC4126u0> r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r0 = "sheetState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "isCollapsingSheet"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f50829a = r2
            r1.f50830b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.ui.modal.Y0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.ui.modal.Y0 r5 = (com.apple.android.music.ui.modal.Y0) r5
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r5.f50829a
            xh.Q<com.apple.android.music.ui.modal.u0> r3 = r4.f50829a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.t0<java.lang.Boolean> r4 = r4.f50830b
            z0.t0<java.lang.Boolean> r5 = r5.f50830b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            xh.Q<com.apple.android.music.ui.modal.u0> r0 = r1.f50829a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            z0.t0<java.lang.Boolean> r1 = r1.f50830b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaylistEditBottomSheetState(sheetState="
            r0.<init>(r1)
            xh.Q<com.apple.android.music.ui.modal.u0> r1 = r2.f50829a
            r0.append(r1)
            java.lang.String r1 = ", isCollapsingSheet="
            r0.append(r1)
            z0.t0<java.lang.Boolean> r2 = r2.f50830b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
