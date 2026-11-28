package com.apple.android.music.ui.modal;

import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p482xh.Q<EnumC4126u0> f50829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC7000t0<Boolean> f50830b;

    public Y0(p482xh.Q<EnumC4126u0> sheetState, InterfaceC7000t0<Boolean> isCollapsingSheet) {
        kotlin.jvm.internal.l.g(sheetState, "sheetState");
        kotlin.jvm.internal.l.g(isCollapsingSheet, "isCollapsingSheet");
        this.f50829a = sheetState;
        this.f50830b = isCollapsingSheet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0)) {
            return false;
        }
        Y0 y10 = (Y0) obj;
        return kotlin.jvm.internal.l.c(this.f50829a, y10.f50829a) && kotlin.jvm.internal.l.c(this.f50830b, y10.f50830b);
    }

    public final int hashCode() {
        return this.f50830b.hashCode() + (this.f50829a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistEditBottomSheetState(sheetState=" + this.f50829a + ", isCollapsingSheet=" + this.f50830b + ")";
    }
}
