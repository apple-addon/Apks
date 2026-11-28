package com.apple.android.music.collection.mediaapi.viewmodel;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2501h;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11148b {

    /* JADX INFO: renamed from: a */
    public final EnumC11147a f40789a;

    /* JADX INFO: renamed from: b */
    public final int f40790b;

    /* JADX INFO: renamed from: c */
    public final boolean f40791c;

    /* JADX INFO: renamed from: d */
    public final boolean f40792d;

    public C11148b(EnumC11147a iconState, int i10, boolean z10, boolean z11) {
        C19981l.m26525g(iconState, "iconState");
        this.f40789a = iconState;
        this.f40790b = i10;
        this.f40791c = z10;
        this.f40792d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11148b)) {
            return false;
        }
        C11148b c11148b = (C11148b) obj;
        return this.f40789a == c11148b.f40789a && this.f40790b == c11148b.f40790b && this.f40791c == c11148b.f40791c && this.f40792d == c11148b.f40792d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f40792d) + C1364j.m2296b(C2084W.m3470a(this.f40790b, this.f40789a.hashCode() * 31, 31), 31, this.f40791c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActionButtonState(iconState=");
        sb2.append(this.f40789a);
        sb2.append(", accessibilityDesc=");
        sb2.append(this.f40790b);
        sb2.append(", enabled=");
        sb2.append(this.f40791c);
        sb2.append(", visible=");
        return C2501h.m3991b(sb2, this.f40792d, ")");
    }
}
