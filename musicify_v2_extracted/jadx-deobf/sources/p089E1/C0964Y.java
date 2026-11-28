package p089E1;

import kotlin.jvm.internal.C19981l;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0964Y {

    /* JADX INFO: renamed from: a */
    public final C25672c f3108a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0942B f3109b;

    public C0964Y(C25672c c25672c, InterfaceC0942B interfaceC0942B) {
        this.f3108a = c25672c;
        this.f3109b = interfaceC0942B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0964Y)) {
            return false;
        }
        C0964Y c0964y = (C0964Y) obj;
        return C19981l.m26521c(this.f3108a, c0964y.f3108a) && C19981l.m26521c(this.f3109b, c0964y.f3109b);
    }

    public final int hashCode() {
        return this.f3109b.hashCode() + (this.f3108a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f3108a) + ", offsetMapping=" + this.f3109b + ')';
    }
}
