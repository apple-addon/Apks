package Va;

import Ta.C2381f;
import Ta.C2390o;
import Ta.k0;
import java.util.List;

/* JADX INFO: renamed from: Va.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2560a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2390o f23549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f23550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C2381f> f23551c;

    public C2560a(C2390o c2390o, k0 k0Var, List<C2381f> list) {
        this.f23549a = c2390o;
        this.f23550b = k0Var;
        this.f23551c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2560a)) {
            return false;
        }
        C2560a c2560a = (C2560a) obj;
        return kotlin.jvm.internal.l.c(this.f23549a, c2560a.f23549a) && kotlin.jvm.internal.l.c(this.f23550b, c2560a.f23550b) && kotlin.jvm.internal.l.c(this.f23551c, c2560a.f23551c);
    }

    public final int hashCode() {
        return this.f23551c.hashCode() + ((this.f23550b.f21327a.hashCode() + (this.f23549a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "InputBubbleProperties(haloProperties=" + this.f23549a + ", postProcessProperties=" + this.f23550b + ", colorBlobs=" + this.f23551c + ")";
    }
}
