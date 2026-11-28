package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f50706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f50707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.Z f50709d;

    public /* synthetic */ K(int r2, java.util.ArrayList r3) {
            r1 = this;
            r2 = 0
            r0 = 0
            r1.<init>(r3, r2, r2, r0)
            return
    }

    public K(java.util.ArrayList r1, boolean r2, int r3, com.apple.android.music.ui.modal.Z r4) {
            r0 = this;
            r0.<init>()
            r0.f50706a = r1
            r0.f50707b = r2
            r0.f50708c = r3
            r0.f50709d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2f
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.ui.modal.K
            if (r0 != 0) goto L8
            goto L2d
        L8:
            com.apple.android.music.ui.modal.K r3 = (com.apple.android.music.ui.modal.K) r3
            java.util.ArrayList r0 = r3.f50706a
            java.util.ArrayList r1 = r2.f50706a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L2d
        L15:
            boolean r0 = r2.f50707b
            boolean r1 = r3.f50707b
            if (r0 == r1) goto L1c
            goto L2d
        L1c:
            int r0 = r2.f50708c
            int r1 = r3.f50708c
            if (r0 == r1) goto L23
            goto L2d
        L23:
            com.apple.android.music.ui.modal.Z r2 = r2.f50709d
            com.apple.android.music.ui.modal.Z r3 = r3.f50709d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2f
        L2d:
            r2 = 0
            return r2
        L2f:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.util.ArrayList r0 = r3.f50706a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f50707b
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f50708c
            int r0 = I.W.a(r2, r0, r1)
            com.apple.android.music.ui.modal.Z r3 = r3.f50709d
            if (r3 != 0) goto L1b
            r3 = 0
            goto L1f
        L1b:
            int r3 = r3.hashCode()
        L1f:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BottomSheetMenuGroup(menuItems="
            r0.<init>(r1)
            java.util.ArrayList r1 = r2.f50706a
            r0.append(r1)
            java.lang.String r1 = ", isRadioButtonGroup="
            r0.append(r1)
            boolean r1 = r2.f50707b
            r0.append(r1)
            java.lang.String r1 = ", selectedAction="
            r0.append(r1)
            int r1 = r2.f50708c
            r0.append(r1)
            java.lang.String r1 = ", titleGroup="
            r0.append(r1)
            com.apple.android.music.ui.modal.Z r2 = r2.f50709d
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
