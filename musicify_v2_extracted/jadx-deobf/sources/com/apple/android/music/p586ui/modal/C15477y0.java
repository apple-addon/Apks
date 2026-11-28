package com.apple.android.music.p586ui.modal;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15477y0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f52430a;

    public C15477y0(ArrayList arrayList) {
        this.f52430a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C15477y0) && this.f52430a.equals(((C15477y0) obj).f52430a);
    }

    public final int hashCode() {
        return this.f52430a.hashCode();
    }

    public final String toString() {
        return "LibraryPinActionsData(pinItemGroupedActions=" + this.f52430a + ")";
    }
}
