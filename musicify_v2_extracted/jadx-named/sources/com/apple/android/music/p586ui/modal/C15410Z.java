package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15410Z {

    /* JADX INFO: renamed from: a */
    public final String f52207a;

    /* JADX INFO: renamed from: b */
    public final C15406X f52208b;

    /* JADX INFO: renamed from: c */
    public final C15419c0 f52209c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<Unit> f52210d;

    /* JADX INFO: renamed from: e */
    public final int f52211e;

    public C15410Z(String str, C15406X c15406x, C15419c0 c15419c0, InterfaceC21222a<Unit> interfaceC21222a, int i10) {
        this.f52207a = str;
        this.f52208b = c15406x;
        this.f52209c = c15419c0;
        this.f52210d = interfaceC21222a;
        this.f52211e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15410Z)) {
            return false;
        }
        C15410Z c15410z = (C15410Z) obj;
        return C19981l.m26521c(this.f52207a, c15410z.f52207a) && C19981l.m26521c(this.f52208b, c15410z.f52208b) && C19981l.m26521c(this.f52209c, c15410z.f52209c) && C19981l.m26521c(this.f52210d, c15410z.f52210d) && this.f52211e == c15410z.f52211e;
    }

    public final int hashCode() {
        int iHashCode = this.f52207a.hashCode() * 31;
        C15406X c15406x = this.f52208b;
        int iHashCode2 = (iHashCode + (c15406x == null ? 0 : c15406x.hashCode())) * 31;
        C15419c0 c15419c0 = this.f52209c;
        int iHashCode3 = (iHashCode2 + (c15419c0 == null ? 0 : c15419c0.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a = this.f52210d;
        return Integer.hashCode(this.f52211e) + ((iHashCode3 + (interfaceC21222a != null ? interfaceC21222a.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuItem(id=");
        sb2.append(this.f52207a);
        sb2.append(", icon=");
        sb2.append(this.f52208b);
        sb2.append(", text=");
        sb2.append(this.f52209c);
        sb2.append(", onClick=");
        sb2.append(this.f52210d);
        sb2.append(", pinAction=");
        return C1592m.m2677b(this.f52211e, ")", sb2);
    }
}
