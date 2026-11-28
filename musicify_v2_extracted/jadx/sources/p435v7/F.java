package p435v7;

import F9.g;
import G4.A;
import J3.C;
import O0.e;
import O1.f;
import S.C2057e;
import kotlin.jvm.internal.l;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f77434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f77435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e.a f77436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2057e.InterfaceC0196e f77437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f77438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f77439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f77440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H f77441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J f77442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I f77443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f77444k;
    public final t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u f77445m;

    public F(G mode, X x10, e.a aVar, C2057e.InterfaceC0196e horizontalArrangement, float f10, float f11, float f12, H h3, J j10, I i10, s sVar, t tVar, u uVar) {
        l.g(mode, "mode");
        l.g(horizontalArrangement, "horizontalArrangement");
        this.f77434a = mode;
        this.f77435b = x10;
        this.f77436c = aVar;
        this.f77437d = horizontalArrangement;
        this.f77438e = f10;
        this.f77439f = f11;
        this.f77440g = f12;
        this.f77441h = h3;
        this.f77442i = j10;
        this.f77443j = i10;
        this.f77444k = sVar;
        this.l = tVar;
        this.f77445m = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f77434a == f10.f77434a && this.f77435b.equals(f10.f77435b) && this.f77436c.equals(f10.f77436c) && l.c(this.f77437d, f10.f77437d) && f.e(this.f77438e, f10.f77438e) && f.e(this.f77439f, f10.f77439f) && f.e(this.f77440g, f10.f77440g) && this.f77441h.equals(f10.f77441h) && this.f77442i.equals(f10.f77442i) && this.f77443j.equals(f10.f77443j) && this.f77444k.equals(f10.f77444k) && this.l.equals(f10.l) && this.f77445m.equals(f10.f77445m);
    }

    public final int hashCode() {
        return this.f77445m.hashCode() + ((this.l.hashCode() + ((this.f77444k.hashCode() + ((this.f77443j.hashCode() + ((this.f77442i.hashCode() + ((this.f77441h.hashCode() + g.b(this.f77440g, g.b(this.f77439f, g.b(this.f77438e, (this.f77437d.hashCode() + g.b(this.f77436c.f14357a, C.c(this.f77434a.hashCode() * 31, 31, this.f77435b), 31)) * 31, 31), 31), 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strG = f.g(this.f77438e);
        String strG2 = f.g(this.f77439f);
        String strG3 = f.g(this.f77440g);
        StringBuilder sb2 = new StringBuilder("CollectionHeaderLayoutConfig(mode=");
        sb2.append(this.f77434a);
        sb2.append(", captionStyle=");
        sb2.append(this.f77435b);
        sb2.append(", horizontalAlignment=");
        sb2.append(this.f77436c);
        sb2.append(", horizontalArrangement=");
        sb2.append(this.f77437d);
        sb2.append(", edgePadding=");
        sb2.append(strG);
        sb2.append(", bottomPadding=");
        A.c(sb2, strG2, ", metadataHeight=", strG3, ", spacing=");
        sb2.append(this.f77441h);
        sb2.append(", title=");
        sb2.append(this.f77442i);
        sb2.append(", subtitle=");
        sb2.append(this.f77443j);
        sb2.append(", artwork=");
        sb2.append(this.f77444k);
        sb2.append(", buttons=");
        sb2.append(this.l);
        sb2.append(", divider=");
        sb2.append(this.f77445m);
        sb2.append(")");
        return sb2.toString();
    }
}
