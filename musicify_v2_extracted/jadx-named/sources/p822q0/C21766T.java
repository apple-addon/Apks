package p822q0;

import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;

/* JADX INFO: renamed from: q0.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21766T<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21738E0 f70720a;

    /* JADX INFO: renamed from: b */
    public final C1852h f70721b;

    public C21766T(InterfaceC21738E0 interfaceC21738E0, C1852h c1852h) {
        this.f70720a = interfaceC21738E0;
        this.f70721b = c1852h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21766T)) {
            return false;
        }
        C21766T c21766t = (C21766T) obj;
        return C19981l.m26521c(this.f70720a, c21766t.f70720a) && this.f70721b.equals(c21766t.f70721b);
    }

    public final int hashCode() {
        InterfaceC21738E0 interfaceC21738E0 = this.f70720a;
        return this.f70721b.hashCode() + ((interfaceC21738E0 == null ? 0 : interfaceC21738E0.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f70720a + ", transition=" + this.f70721b + ')';
    }
}
