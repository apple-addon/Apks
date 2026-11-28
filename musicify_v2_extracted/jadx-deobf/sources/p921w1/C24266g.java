package p921w1;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: w1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24266g {

    /* JADX INFO: renamed from: a */
    public final String f81962a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<Boolean> f81963b;

    public C24266g(String str, InterfaceC21222a<Boolean> interfaceC21222a) {
        this.f81962a = str;
        this.f81963b = interfaceC21222a;
    }

    /* JADX INFO: renamed from: a */
    public final String m30482a() {
        return this.f81962a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24266g)) {
            return false;
        }
        C24266g c24266g = (C24266g) obj;
        return C19981l.m26521c(this.f81962a, c24266g.f81962a) && this.f81963b == c24266g.f81963b;
    }

    public final int hashCode() {
        return this.f81963b.hashCode() + (this.f81962a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f81962a + ", action=" + this.f81963b + ')';
    }
}
