package p389Sb;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p195J3.C2446B;
import p438V0.C7017y;
import p568bc.C9934s;
import p568bc.C9940y;

/* JADX INFO: renamed from: Sb.z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6191z5 {

    /* JADX INFO: renamed from: a */
    public final C9934s f20873a;

    /* JADX INFO: renamed from: b */
    public final C9934s f20874b;

    /* JADX INFO: renamed from: c */
    public final C9934s f20875c;

    /* JADX INFO: renamed from: d */
    public final C9934s f20876d;

    /* JADX INFO: renamed from: e */
    public final C9934s f20877e;

    /* JADX INFO: renamed from: f */
    public final C9934s f20878f;

    /* JADX INFO: renamed from: g */
    public final C9934s f20879g;

    /* JADX INFO: renamed from: h */
    public final C9940y f20880h;

    /* JADX INFO: renamed from: i */
    public final long f20881i;

    /* JADX INFO: renamed from: j */
    public final long f20882j;

    public C6191z5(C9934s c9934s, C9934s c9934s2, C9934s c9934s3, C9934s c9934s4, C9934s c9934s5, C9934s c9934s6, C9934s c9934s7, C9940y c9940y, long j10, long j11) {
        this.f20873a = c9934s;
        this.f20874b = c9934s2;
        this.f20875c = c9934s3;
        this.f20876d = c9934s4;
        this.f20877e = c9934s5;
        this.f20878f = c9934s6;
        this.f20879g = c9934s7;
        this.f20880h = c9940y;
        this.f20881i = j10;
        this.f20882j = j11;
    }

    /* JADX INFO: renamed from: a */
    public final long m8457a(EnumC5891J5 selectionState) {
        C19981l.m26525g(selectionState, "selectionState");
        C9940y c9940y = this.f20880h;
        C19981l.m26525g(c9940y, "<this>");
        int i10 = C5898K5.f19857a[selectionState.ordinal()];
        if (i10 == 1) {
            return c9940y.f36420a;
        }
        if (i10 == 2) {
            return c9940y.f36421b;
        }
        if (i10 == 3) {
            return c9940y.f36422c;
        }
        throw new C8537n();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6191z5)) {
            return false;
        }
        C6191z5 c6191z5 = (C6191z5) obj;
        return C19981l.m26521c(this.f20873a, c6191z5.f20873a) && C19981l.m26521c(this.f20874b, c6191z5.f20874b) && C19981l.m26521c(this.f20875c, c6191z5.f20875c) && C19981l.m26521c(this.f20876d, c6191z5.f20876d) && C19981l.m26521c(this.f20877e, c6191z5.f20877e) && C19981l.m26521c(this.f20878f, c6191z5.f20878f) && C19981l.m26521c(this.f20879g, c6191z5.f20879g) && C19981l.m26521c(this.f20880h, c6191z5.f20880h) && C7017y.m9470c(this.f20881i, c6191z5.f20881i) && C7017y.m9470c(this.f20882j, c6191z5.f20882j);
    }

    public final int hashCode() {
        int iHashCode = (this.f20880h.hashCode() + ((this.f20879g.hashCode() + ((this.f20878f.hashCode() + ((this.f20877e.hashCode() + ((this.f20876d.hashCode() + ((this.f20875c.hashCode() + ((this.f20874b.hashCode() + (this.f20873a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f20882j) + C1362h.m2292b(iHashCode, 31, this.f20881i);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f20881i);
        String strM9476i2 = C7017y.m9476i(this.f20882j);
        StringBuilder sb2 = new StringBuilder("TrackCellColors(primaryText=");
        sb2.append(this.f20873a);
        sb2.append(", secondaryText=");
        sb2.append(this.f20874b);
        sb2.append(", secondaryVibrantText=");
        sb2.append(this.f20875c);
        sb2.append(", explicitBadge=");
        sb2.append(this.f20876d);
        sb2.append(", trackNumber=");
        sb2.append(this.f20877e);
        sb2.append(", leadingIcon=");
        sb2.append(this.f20878f);
        sb2.append(", trailingIcon=");
        sb2.append(this.f20879g);
        sb2.append(", background=");
        sb2.append(this.f20880h);
        sb2.append(", dividerColor=");
        sb2.append(strM9476i);
        sb2.append(", rippleColor=");
        return C2446B.m3847a(sb2, strM9476i2, ")");
    }
}
