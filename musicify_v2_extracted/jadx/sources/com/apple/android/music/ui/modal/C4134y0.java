package com.apple.android.music.ui.modal;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4134y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f51052a;

    public C4134y0(ArrayList arrayList) {
        this.f51052a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4134y0) && this.f51052a.equals(((C4134y0) obj).f51052a);
    }

    public final int hashCode() {
        return this.f51052a.hashCode();
    }

    public final String toString() {
        return "LibraryPinActionsData(pinItemGroupedActions=" + this.f51052a + ")";
    }
}
