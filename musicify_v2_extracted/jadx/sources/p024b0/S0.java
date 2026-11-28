package p024b0;

import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S0 f34355f = new S0(null, null, null, null, null, 63);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<R0, Unit> f34356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<R0, Unit> f34357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<R0, Unit> f34358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<R0, Unit> f34359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l<R0, Unit> f34360e;

    public S0() {
        this(null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S0)) {
            return false;
        }
        S0 s10 = (S0) obj;
        return this.f34356a == s10.f34356a && this.f34357b == s10.f34357b && this.f34358c == s10.f34358c && this.f34359d == s10.f34359d && this.f34360e == s10.f34360e;
    }

    public final int hashCode() {
        l<R0, Unit> lVar = this.f34356a;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        l<R0, Unit> lVar2 = this.f34357b;
        int iHashCode2 = (iHashCode + (lVar2 != null ? lVar2.hashCode() : 0)) * 31;
        l<R0, Unit> lVar3 = this.f34358c;
        int iHashCode3 = (iHashCode2 + (lVar3 != null ? lVar3.hashCode() : 0)) * 961;
        l<R0, Unit> lVar4 = this.f34359d;
        int iHashCode4 = (iHashCode3 + (lVar4 != null ? lVar4.hashCode() : 0)) * 31;
        l<R0, Unit> lVar5 = this.f34360e;
        return iHashCode4 + (lVar5 != null ? lVar5.hashCode() : 0);
    }

    public S0(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, int i10) {
        lVar = (i10 & 1) != 0 ? null : lVar;
        lVar2 = (i10 & 2) != 0 ? null : lVar2;
        lVar3 = (i10 & 4) != 0 ? null : lVar3;
        lVar4 = (i10 & 16) != 0 ? null : lVar4;
        lVar5 = (i10 & 32) != 0 ? null : lVar5;
        this.f34356a = lVar;
        this.f34357b = lVar2;
        this.f34358c = lVar3;
        this.f34359d = lVar4;
        this.f34360e = lVar5;
    }
}
