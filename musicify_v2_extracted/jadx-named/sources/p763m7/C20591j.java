package p763m7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;

/* JADX INFO: renamed from: m7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20591j {

    /* JADX INFO: renamed from: a */
    public final float f66811a;

    /* JADX INFO: renamed from: b */
    public final boolean f66812b;

    /* JADX INFO: renamed from: c */
    public final int f66813c;

    /* JADX INFO: renamed from: d */
    public final Integer f66814d;

    public C20591j(float f10, boolean z10, int i10, Integer num) {
        this.f66811a = f10;
        this.f66812b = z10;
        this.f66813c = i10;
        this.f66814d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20591j)) {
            return false;
        }
        C20591j c20591j = (C20591j) obj;
        return Float.compare(this.f66811a, c20591j.f66811a) == 0 && this.f66812b == c20591j.f66812b && this.f66813c == c20591j.f66813c && C19981l.m26521c(this.f66814d, c20591j.f66814d);
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f66813c, C1364j.m2296b(Float.hashCode(this.f66811a) * 31, 31, this.f66812b), 31);
        Integer num = this.f66814d;
        return iM3470a + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "SectionStyle(topPadding=" + this.f66811a + ", shouldAddSpacer=" + this.f66812b + ", backgroundColor=" + this.f66813c + ", artworkBGColorForText=" + this.f66814d + ")";
    }
}
