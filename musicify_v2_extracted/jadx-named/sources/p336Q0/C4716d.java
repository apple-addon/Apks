package p336Q0;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p863s1.C23012b;

/* JADX INFO: renamed from: Q0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4716d {

    /* JADX INFO: renamed from: a */
    public final int f15802a;

    /* JADX INFO: renamed from: b */
    public final long f15803b;

    /* JADX INFO: renamed from: c */
    public final EnumC4717e f15804c;

    /* JADX INFO: renamed from: d */
    public final C23012b f15805d;

    public C4716d(int i10, long j10, EnumC4717e enumC4717e, C23012b c23012b) {
        this.f15802a = i10;
        this.f15803b = j10;
        this.f15804c = enumC4717e;
        this.f15805d = c23012b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4716d)) {
            return false;
        }
        C4716d c4716d = (C4716d) obj;
        return this.f15802a == c4716d.f15802a && this.f15803b == c4716d.f15803b && this.f15804c == c4716d.f15804c && C19981l.m26521c(this.f15805d, c4716d.f15805d);
    }

    public final int hashCode() {
        int iHashCode = (this.f15804c.hashCode() + C1362h.m2292b(Integer.hashCode(this.f15802a) * 31, 31, this.f15803b)) * 31;
        C23012b c23012b = this.f15805d;
        return iHashCode + (c23012b == null ? 0 : c23012b.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f15802a + ", timestamp=" + this.f15803b + ", type=" + this.f15804c + ", structureCompat=" + this.f15805d + ')';
    }
}
