package com.apple.android.music.ui.modal;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f50706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f50707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z f50709d;

    public /* synthetic */ K(int i10, ArrayList arrayList) {
        this(arrayList, false, 0, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        return kotlin.jvm.internal.l.c(this.f50706a, k10.f50706a) && this.f50707b == k10.f50707b && this.f50708c == k10.f50708c && kotlin.jvm.internal.l.c(this.f50709d, k10.f50709d);
    }

    public final int hashCode() {
        int iA = I.W.a(this.f50708c, F9.j.b(this.f50706a.hashCode() * 31, 31, this.f50707b), 31);
        Z z10 = this.f50709d;
        return iA + (z10 == null ? 0 : z10.hashCode());
    }

    public final String toString() {
        return "BottomSheetMenuGroup(menuItems=" + this.f50706a + ", isRadioButtonGroup=" + this.f50707b + ", selectedAction=" + this.f50708c + ", titleGroup=" + this.f50709d + ")";
    }

    public K(ArrayList arrayList, boolean z10, int i10, Z z11) {
        this.f50706a = arrayList;
        this.f50707b = z10;
        this.f50708c = i10;
        this.f50709d = z11;
    }
}
