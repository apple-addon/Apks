package com.apple.android.music.ui.modal;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f50832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4091c0 f50833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<Unit> f50834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50835e;

    public Z(String str, X x10, C4091c0 c4091c0, p308oi.a<Unit> aVar, int i10) {
        this.f50831a = str;
        this.f50832b = x10;
        this.f50833c = c4091c0;
        this.f50834d = aVar;
        this.f50835e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z10 = (Z) obj;
        return kotlin.jvm.internal.l.c(this.f50831a, z10.f50831a) && kotlin.jvm.internal.l.c(this.f50832b, z10.f50832b) && kotlin.jvm.internal.l.c(this.f50833c, z10.f50833c) && kotlin.jvm.internal.l.c(this.f50834d, z10.f50834d) && this.f50835e == z10.f50835e;
    }

    public final int hashCode() {
        int iHashCode = this.f50831a.hashCode() * 31;
        X x10 = this.f50832b;
        int iHashCode2 = (iHashCode + (x10 == null ? 0 : x10.hashCode())) * 31;
        C4091c0 c4091c0 = this.f50833c;
        int iHashCode3 = (iHashCode2 + (c4091c0 == null ? 0 : c4091c0.hashCode())) * 31;
        p308oi.a<Unit> aVar = this.f50834d;
        return Integer.hashCode(this.f50835e) + ((iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuItem(id=");
        sb2.append(this.f50831a);
        sb2.append(", icon=");
        sb2.append(this.f50832b);
        sb2.append(", text=");
        sb2.append(this.f50833c);
        sb2.append(", onClick=");
        sb2.append(this.f50834d);
        sb2.append(", pinAction=");
        return G8.m.b(this.f50835e, ")", sb2);
    }
}
