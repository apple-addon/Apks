package com.apple.android.music.p586ui.modal;

import kotlin.jvm.internal.C19981l;
import p958xh.C25151Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15409Y0 {

    /* JADX INFO: renamed from: a */
    public final C25151Q<EnumC15469u0> f52205a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25623t0<Boolean> f52206b;

    public C15409Y0(C25151Q<EnumC15469u0> sheetState, InterfaceC25623t0<Boolean> isCollapsingSheet) {
        C19981l.m26525g(sheetState, "sheetState");
        C19981l.m26525g(isCollapsingSheet, "isCollapsingSheet");
        this.f52205a = sheetState;
        this.f52206b = isCollapsingSheet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15409Y0)) {
            return false;
        }
        C15409Y0 c15409y0 = (C15409Y0) obj;
        return C19981l.m26521c(this.f52205a, c15409y0.f52205a) && C19981l.m26521c(this.f52206b, c15409y0.f52206b);
    }

    public final int hashCode() {
        return this.f52206b.hashCode() + (this.f52205a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistEditBottomSheetState(sheetState=" + this.f52205a + ", isCollapsingSheet=" + this.f52206b + ")";
    }
}
