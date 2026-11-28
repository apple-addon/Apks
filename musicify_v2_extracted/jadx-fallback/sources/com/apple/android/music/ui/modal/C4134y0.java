package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4134y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f51052a;

    public C4134y0(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f51052a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L16
        L3:
            boolean r0 = r2 instanceof com.apple.android.music.ui.modal.C4134y0
            if (r0 != 0) goto L8
            goto L14
        L8:
            com.apple.android.music.ui.modal.y0 r2 = (com.apple.android.music.ui.modal.C4134y0) r2
            java.util.ArrayList r1 = r1.f51052a
            java.util.ArrayList r2 = r2.f51052a
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.ArrayList r0 = r0.f51052a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LibraryPinActionsData(pinItemGroupedActions="
            r0.<init>(r1)
            java.util.ArrayList r2 = r2.f51052a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
