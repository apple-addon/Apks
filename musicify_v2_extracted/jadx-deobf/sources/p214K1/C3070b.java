package p214K1;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C7017y;

/* JADX INFO: renamed from: K1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3070b implements InterfaceC3079k {

    /* JADX INFO: renamed from: a */
    public final AbstractC6987d0 f9969a;

    /* JADX INFO: renamed from: b */
    public final float f9970b;

    public C3070b(AbstractC6987d0 abstractC6987d0, float f10) {
        this.f9969a = abstractC6987d0;
        this.f9970b = f10;
    }

    @Override // p214K1.InterfaceC3079k
    /* JADX INFO: renamed from: a */
    public final long mo4889a() {
        int i10 = C7017y.f23613j;
        return C7017y.f23612i;
    }

    @Override // p214K1.InterfaceC3079k
    /* JADX INFO: renamed from: d */
    public final AbstractC7014v mo4890d() {
        return this.f9969a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3070b)) {
            return false;
        }
        C3070b c3070b = (C3070b) obj;
        return C19981l.m26521c(this.f9969a, c3070b.f9969a) && Float.compare(this.f9970b, c3070b.f9970b) == 0;
    }

    @Override // p214K1.InterfaceC3079k
    public final float getAlpha() {
        return this.f9970b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9970b) + (this.f9969a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f9969a);
        sb2.append(", alpha=");
        return C1787a.m3019e(sb2, this.f9970b, ')');
    }
}
