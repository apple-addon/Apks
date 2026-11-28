package p520Z2;

import p179I8.C2316a;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8088U implements InterfaceC7616s.b {

    /* JADX INFO: renamed from: a */
    public final boolean f28077a;

    public C8088U(boolean z10) {
        this.f28077a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8088U) && this.f28077a == ((C8088U) obj).f28077a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28077a);
    }

    public final String toString() {
        return C2316a.m3648a(new StringBuilder("EnabledModifier(enabled="), this.f28077a, ')');
    }
}
