package mh;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1363i;
import p150H.C1787a;
import p295O1.C4292f;
import p419U0.C6543c;
import p419U0.C6546f;
import p438V0.AbstractC7014v;
import p438V0.C7001k0;

/* JADX INFO: renamed from: mh.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20666G {

    /* JADX INFO: renamed from: a */
    public final float f67139a;

    /* JADX INFO: renamed from: b */
    public final float f67140b;

    /* JADX INFO: renamed from: c */
    public final float f67141c;

    /* JADX INFO: renamed from: d */
    public final long f67142d;

    /* JADX INFO: renamed from: e */
    public final long f67143e;

    /* JADX INFO: renamed from: f */
    public final List<C20707z> f67144f;

    /* JADX INFO: renamed from: g */
    public final float f67145g;

    /* JADX INFO: renamed from: h */
    public final AbstractC7014v f67146h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC20698q f67147i;

    /* JADX INFO: renamed from: j */
    public final int f67148j;

    public C20666G() {
        throw null;
    }

    public C20666G(float f10, float f11, float f12, long j10, long j11, List list, float f13, AbstractC7014v abstractC7014v, InterfaceC20698q interfaceC20698q, int i10) {
        this.f67139a = f10;
        this.f67140b = f11;
        this.f67141c = f12;
        this.f67142d = j10;
        this.f67143e = j11;
        this.f67144f = list;
        this.f67145g = f13;
        this.f67146h = abstractC7014v;
        this.f67147i = interfaceC20698q;
        this.f67148j = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20666G)) {
            return false;
        }
        C20666G c20666g = (C20666G) obj;
        return C4292f.m6472e(this.f67139a, c20666g.f67139a) && Float.compare(this.f67140b, c20666g.f67140b) == 0 && Float.compare(this.f67141c, c20666g.f67141c) == 0 && C6546f.m8832a(this.f67142d, c20666g.f67142d) && C6543c.m8812b(this.f67143e, c20666g.f67143e) && C19981l.m26521c(this.f67144f, c20666g.f67144f) && Float.compare(this.f67145g, c20666g.f67145g) == 0 && C19981l.m26521c(this.f67146h, c20666g.f67146h) && C19981l.m26521c(this.f67147i, c20666g.f67147i) && this.f67148j == c20666g.f67148j;
    }

    public final int hashCode() {
        int iM2290b = C1361g.m2290b(this.f67145g, C1363i.m2293d(C1362h.m2292b(C1362h.m2292b(C1361g.m2290b(this.f67141c, C1361g.m2290b(this.f67140b, Float.hashCode(this.f67139a) * 31, 31), 31), 31, this.f67142d), 31, this.f67143e), 31, this.f67144f), 31);
        AbstractC7014v abstractC7014v = this.f67146h;
        int iHashCode = (iM2290b + (abstractC7014v == null ? 0 : abstractC7014v.hashCode())) * 31;
        InterfaceC20698q interfaceC20698q = this.f67147i;
        return Integer.hashCode(this.f67148j) + ((iHashCode + (interfaceC20698q != null ? interfaceC20698q.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f67139a);
        String strM8838g = C6546f.m8838g(this.f67142d);
        String strM8818h = C6543c.m8818h(this.f67143e);
        String strM9444a = C7001k0.m9444a(this.f67148j);
        StringBuilder sbM3022h = C1787a.m3022h("RenderEffectParams(blurRadius=", strM6473g, ", noiseFactor=");
        sbM3022h.append(this.f67140b);
        sbM3022h.append(", scale=");
        sbM3022h.append(this.f67141c);
        sbM3022h.append(", contentSize=");
        sbM3022h.append(strM8838g);
        sbM3022h.append(", contentOffset=");
        sbM3022h.append(strM8818h);
        sbM3022h.append(", tints=");
        sbM3022h.append(this.f67144f);
        sbM3022h.append(", tintAlphaModulate=");
        sbM3022h.append(this.f67145g);
        sbM3022h.append(", mask=");
        sbM3022h.append(this.f67146h);
        sbM3022h.append(", progressive=");
        sbM3022h.append(this.f67147i);
        sbM3022h.append(", blurTileMode=");
        sbM3022h.append(strM9444a);
        sbM3022h.append(")");
        return sbM3022h.toString();
    }
}
