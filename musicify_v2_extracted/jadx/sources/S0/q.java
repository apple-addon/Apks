package S0;

import V0.C2559z;
import kotlin.Metadata;
import p252m1.InterfaceC5453k;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/q;", "Lo1/Y;", "LS0/s;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class q extends Y<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.c f18939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18940b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.c f18941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC5453k f18942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2559z f18944f;

    public q(Z0.c cVar, O0.c cVar2, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z) {
        this.f18939a = cVar;
        this.f18941c = cVar2;
        this.f18942d = interfaceC5453k;
        this.f18943e = f10;
        this.f18944f = c2559z;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        s sVar = new s();
        sVar.f18945L = this.f18939a;
        sVar.f18946M = this.f18940b;
        sVar.f18947Q = this.f18941c;
        sVar.f18948T = this.f18942d;
        sVar.f18949U = this.f18943e;
        sVar.f18950V = this.f18944f;
        return sVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        s sVar = (s) cVar;
        boolean z10 = sVar.f18946M;
        Z0.c cVar2 = this.f18939a;
        boolean z11 = this.f18940b;
        boolean z12 = z10 != z11 || (z11 && !U0.f.a(sVar.f18945L.h(), cVar2.h()));
        sVar.f18945L = cVar2;
        sVar.f18946M = z11;
        sVar.f18947Q = this.f18941c;
        sVar.f18948T = this.f18942d;
        sVar.f18949U = this.f18943e;
        sVar.f18950V = this.f18944f;
        if (z12) {
            C5571k.g(sVar).P();
        }
        C5583s.a(sVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.l.c(this.f18939a, qVar.f18939a) && this.f18940b == qVar.f18940b && kotlin.jvm.internal.l.c(this.f18941c, qVar.f18941c) && kotlin.jvm.internal.l.c(this.f18942d, qVar.f18942d) && Float.compare(this.f18943e, qVar.f18943e) == 0 && kotlin.jvm.internal.l.c(this.f18944f, qVar.f18944f);
    }

    public final int hashCode() {
        int iB = F9.g.b(this.f18943e, (this.f18942d.hashCode() + ((this.f18941c.hashCode() + F9.j.b(this.f18939a.hashCode() * 31, 31, this.f18940b)) * 31)) * 31, 31);
        C2559z c2559z = this.f18944f;
        return iB + (c2559z == null ? 0 : c2559z.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f18939a + ", sizeToIntrinsics=" + this.f18940b + ", alignment=" + this.f18941c + ", contentScale=" + this.f18942d + ", alpha=" + this.f18943e + ", colorFilter=" + this.f18944f + ')';
    }
}
