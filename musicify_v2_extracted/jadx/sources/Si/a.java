package Si;

import Ei.g0;
import java.util.Set;
import kotlin.jvm.internal.l;
import p426uj.H;
import p426uj.l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f20654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f20655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f20656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<g0> f20659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H f20660g;

    public /* synthetic */ a(l0 l0Var, boolean z10, boolean z11, Set set, int i10) {
        this(l0Var, b.INFLEXIBLE, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, null);
    }

    public static a a(a aVar, b bVar, boolean z10, Set set, H h3, int i10) {
        l0 howThisTypeIsUsed = aVar.f20655b;
        if ((i10 & 2) != 0) {
            bVar = aVar.f20656c;
        }
        b flexibility = bVar;
        if ((i10 & 4) != 0) {
            z10 = aVar.f20657d;
        }
        boolean z11 = z10;
        boolean z12 = aVar.f20658e;
        if ((i10 & 16) != 0) {
            set = aVar.f20659f;
        }
        Set set2 = set;
        if ((i10 & 32) != 0) {
            h3 = aVar.f20660g;
        }
        aVar.getClass();
        l.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        l.g(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z11, z12, set2, h3);
    }

    public final Set<g0> b() {
        return this.f20659f;
    }

    public final a c(b flexibility) {
        l.g(flexibility, "flexibility");
        return a(this, flexibility, false, null, null, 61);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(aVar.f20660g, this.f20660g) && aVar.f20655b == this.f20655b && aVar.f20656c == this.f20656c && aVar.f20657d == this.f20657d && aVar.f20658e == this.f20658e;
    }

    public final int hashCode() {
        H h3 = this.f20660g;
        int iHashCode = h3 != null ? h3.hashCode() : 0;
        int iHashCode2 = this.f20655b.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.f20656c.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i10 = (iHashCode3 * 31) + (this.f20657d ? 1 : 0) + iHashCode3;
        return (i10 * 31) + (this.f20658e ? 1 : 0) + i10;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f20655b + ", flexibility=" + this.f20656c + ", isRaw=" + this.f20657d + ", isForAnnotationParameter=" + this.f20658e + ", visitedTypeParameters=" + this.f20659f + ", defaultType=" + this.f20660g + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(l0 howThisTypeIsUsed, b flexibility, boolean z10, boolean z11, Set<? extends g0> set, H h3) {
        l.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        l.g(flexibility, "flexibility");
        l.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f20654a = set;
        this.f20655b = howThisTypeIsUsed;
        this.f20656c = flexibility;
        this.f20657d = z10;
        this.f20658e = z11;
        this.f20659f = set;
        this.f20660g = h3;
    }
}
