package p559b1;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p170I.C2084W;
import p438V0.AbstractC7014v;

/* JADX INFO: renamed from: b1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9755p extends AbstractC9752m {

    /* JADX INFO: renamed from: H */
    public final float f35510H;

    /* JADX INFO: renamed from: a */
    public final String f35511a;

    /* JADX INFO: renamed from: b */
    public final Object f35512b;

    /* JADX INFO: renamed from: c */
    public final int f35513c;

    /* JADX INFO: renamed from: d */
    public final AbstractC7014v f35514d;

    /* JADX INFO: renamed from: e */
    public final float f35515e;

    /* JADX INFO: renamed from: f */
    public final AbstractC7014v f35516f;

    /* JADX INFO: renamed from: g */
    public final float f35517g;

    /* JADX INFO: renamed from: h */
    public final float f35518h;

    /* JADX INFO: renamed from: j */
    public final int f35519j;

    /* JADX INFO: renamed from: k */
    public final int f35520k;

    /* JADX INFO: renamed from: l */
    public final float f35521l;

    /* JADX INFO: renamed from: x */
    public final float f35522x;

    /* JADX INFO: renamed from: y */
    public final float f35523y;

    public C9755p() {
        throw null;
    }

    public C9755p(String str, List list, int i10, AbstractC7014v abstractC7014v, float f10, AbstractC7014v abstractC7014v2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
        this.f35511a = str;
        this.f35512b = list;
        this.f35513c = i10;
        this.f35514d = abstractC7014v;
        this.f35515e = f10;
        this.f35516f = abstractC7014v2;
        this.f35517g = f11;
        this.f35518h = f12;
        this.f35519j = i11;
        this.f35520k = i12;
        this.f35521l = f13;
        this.f35522x = f14;
        this.f35523y = f15;
        this.f35510H = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9755p.class != obj.getClass()) {
            return false;
        }
        C9755p c9755p = (C9755p) obj;
        return C19981l.m26521c(this.f35511a, c9755p.f35511a) && C19981l.m26521c(this.f35514d, c9755p.f35514d) && this.f35515e == c9755p.f35515e && C19981l.m26521c(this.f35516f, c9755p.f35516f) && this.f35517g == c9755p.f35517g && this.f35518h == c9755p.f35518h && this.f35519j == c9755p.f35519j && this.f35520k == c9755p.f35520k && this.f35521l == c9755p.f35521l && this.f35522x == c9755p.f35522x && this.f35523y == c9755p.f35523y && this.f35510H == c9755p.f35510H && this.f35513c == c9755p.f35513c && C19981l.m26521c(this.f35512b, c9755p.f35512b);
    }

    public final int hashCode() {
        int iHashCode = (this.f35512b.hashCode() + (this.f35511a.hashCode() * 31)) * 31;
        AbstractC7014v abstractC7014v = this.f35514d;
        int iM2290b = C1361g.m2290b(this.f35515e, (iHashCode + (abstractC7014v != null ? abstractC7014v.hashCode() : 0)) * 31, 31);
        AbstractC7014v abstractC7014v2 = this.f35516f;
        return Integer.hashCode(this.f35513c) + C1361g.m2290b(this.f35510H, C1361g.m2290b(this.f35523y, C1361g.m2290b(this.f35522x, C1361g.m2290b(this.f35521l, C2084W.m3470a(this.f35520k, C2084W.m3470a(this.f35519j, C1361g.m2290b(this.f35518h, C1361g.m2290b(this.f35517g, (iM2290b + (abstractC7014v2 != null ? abstractC7014v2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
