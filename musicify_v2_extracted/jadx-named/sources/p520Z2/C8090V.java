package p520Z2;

import kotlin.jvm.internal.C19981l;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8090V {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s f28079a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7616s f28080b;

    public C8090V() {
        this((InterfaceC7616s) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8090V)) {
            return false;
        }
        C8090V c8090v = (C8090V) obj;
        return C19981l.m26521c(this.f28079a, c8090v.f28079a) && C19981l.m26521c(this.f28080b, c8090v.f28080b);
    }

    public final int hashCode() {
        return this.f28080b.hashCode() + (this.f28079a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtractedSizeAndCornerModifiers(sizeAndCornerModifiers=" + this.f28079a + ", nonSizeOrCornerModifiers=" + this.f28080b + ')';
    }

    public C8090V(InterfaceC7616s interfaceC7616s, InterfaceC7616s interfaceC7616s2) {
        this.f28079a = interfaceC7616s;
        this.f28080b = interfaceC7616s2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C8090V(InterfaceC7616s interfaceC7616s, int i10) {
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        this(aVar, (i10 & 2) != 0 ? aVar : interfaceC7616s);
    }
}
