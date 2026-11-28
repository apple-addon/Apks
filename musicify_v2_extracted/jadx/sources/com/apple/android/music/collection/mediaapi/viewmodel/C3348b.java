package com.apple.android.music.collection.mediaapi.viewmodel;

import I.W;
import J3.C1340h;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3348b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC3347a f39611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39614d;

    public C3348b(EnumC3347a iconState, int i10, boolean z10, boolean z11) {
        kotlin.jvm.internal.l.g(iconState, "iconState");
        this.f39611a = iconState;
        this.f39612b = i10;
        this.f39613c = z10;
        this.f39614d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3348b)) {
            return false;
        }
        C3348b c3348b = (C3348b) obj;
        return this.f39611a == c3348b.f39611a && this.f39612b == c3348b.f39612b && this.f39613c == c3348b.f39613c && this.f39614d == c3348b.f39614d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f39614d) + F9.j.b(W.a(this.f39612b, this.f39611a.hashCode() * 31, 31), 31, this.f39613c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActionButtonState(iconState=");
        sb2.append(this.f39611a);
        sb2.append(", accessibilityDesc=");
        sb2.append(this.f39612b);
        sb2.append(", enabled=");
        sb2.append(this.f39613c);
        sb2.append(", visible=");
        return C1340h.b(sb2, this.f39614d, ")");
    }
}
