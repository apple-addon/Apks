package p970y7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p150H.C1787a;
import p170I.C2084W;
import p195J3.C2446B;
import p438V0.C7017y;

/* JADX INFO: renamed from: y7.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25328v {

    /* JADX INFO: renamed from: a */
    public final long f86963a;

    /* JADX INFO: renamed from: b */
    public final int f86964b;

    /* JADX INFO: renamed from: c */
    public final long f86965c;

    /* JADX INFO: renamed from: d */
    public final String f86966d;

    public C25328v(int i10, long j10, long j11, String contentDescription) {
        C19981l.m26525g(contentDescription, "contentDescription");
        this.f86963a = j10;
        this.f86964b = i10;
        this.f86965c = j11;
        this.f86966d = contentDescription;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25328v)) {
            return false;
        }
        C25328v c25328v = (C25328v) obj;
        return C7017y.m9470c(this.f86963a, c25328v.f86963a) && this.f86964b == c25328v.f86964b && C7017y.m9470c(this.f86965c, c25328v.f86965c) && C19981l.m26521c(this.f86966d, c25328v.f86966d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return this.f86966d.hashCode() + C1362h.m2292b(C2084W.m3470a(this.f86964b, Long.hashCode(this.f86963a) * 31, 31), 31, this.f86965c);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f86963a);
        String strM9476i2 = C7017y.m9476i(this.f86965c);
        StringBuilder sbM3022h = C1787a.m3022h("SwipeActionVisuals(background=", strM9476i, ", iconRes=");
        sbM3022h.append(this.f86964b);
        sbM3022h.append(", iconColor=");
        sbM3022h.append(strM9476i2);
        sbM3022h.append(", contentDescription=");
        return C2446B.m3847a(sbM3022h, this.f86966d, ")");
    }
}
