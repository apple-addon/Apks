package p520Z2;

import p480X2.InterfaceC7616s;
import p759m3.AbstractC20570b;

/* JADX INFO: renamed from: Z2.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8065I implements InterfaceC7616s.b {

    /* JADX INFO: renamed from: a */
    public final AbstractC20570b.a f28040a;

    public C8065I(AbstractC20570b.a aVar) {
        this.f28040a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8065I) && this.f28040a.equals(((C8065I) obj).f28040a);
    }

    public final int hashCode() {
        return this.f28040a.hashCode();
    }

    public final String toString() {
        return "CornerRadiusModifier(radius=" + this.f28040a + ')';
    }
}
