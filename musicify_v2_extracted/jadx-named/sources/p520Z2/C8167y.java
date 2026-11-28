package p520Z2;

import p170I.C2084W;
import p651g3.C18641a;

/* JADX INFO: renamed from: Z2.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8167y {

    /* JADX INFO: renamed from: a */
    public final EnumC8062G0 f28322a;

    /* JADX INFO: renamed from: b */
    public final int f28323b;

    /* JADX INFO: renamed from: c */
    public final int f28324c;

    public C8167y(EnumC8062G0 enumC8062G0, int i10, int i11) {
        this.f28322a = enumC8062G0;
        this.f28323b = i10;
        this.f28324c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8167y)) {
            return false;
        }
        C8167y c8167y = (C8167y) obj;
        return this.f28322a == c8167y.f28322a && this.f28323b == c8167y.f28323b && this.f28324c == c8167y.f28324c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28324c) + C2084W.m3470a(this.f28323b, this.f28322a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BoxChildSelector(type=" + this.f28322a + ", horizontalAlignment=" + ((Object) C18641a.a.m24778b(this.f28323b)) + ", verticalAlignment=" + ((Object) C18641a.b.m24780b(this.f28324c)) + ')';
    }
}
