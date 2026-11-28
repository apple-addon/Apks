package com.apple.android.music.p586ui.modal;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15381K {

    /* JADX INFO: renamed from: a */
    public final ArrayList f52080a;

    /* JADX INFO: renamed from: b */
    public final boolean f52081b;

    /* JADX INFO: renamed from: c */
    public final int f52082c;

    /* JADX INFO: renamed from: d */
    public final C15410Z f52083d;

    public /* synthetic */ C15381K(int i10, ArrayList arrayList) {
        this(arrayList, false, 0, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15381K)) {
            return false;
        }
        C15381K c15381k = (C15381K) obj;
        return C19981l.m26521c(this.f52080a, c15381k.f52080a) && this.f52081b == c15381k.f52081b && this.f52082c == c15381k.f52082c && C19981l.m26521c(this.f52083d, c15381k.f52083d);
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f52082c, C1364j.m2296b(this.f52080a.hashCode() * 31, 31, this.f52081b), 31);
        C15410Z c15410z = this.f52083d;
        return iM3470a + (c15410z == null ? 0 : c15410z.hashCode());
    }

    public final String toString() {
        return "BottomSheetMenuGroup(menuItems=" + this.f52080a + ", isRadioButtonGroup=" + this.f52081b + ", selectedAction=" + this.f52082c + ", titleGroup=" + this.f52083d + ")";
    }

    public C15381K(ArrayList arrayList, boolean z10, int i10, C15410Z c15410z) {
        this.f52080a = arrayList;
        this.f52081b = z10;
        this.f52082c = i10;
        this.f52083d = c15410z;
    }
}
