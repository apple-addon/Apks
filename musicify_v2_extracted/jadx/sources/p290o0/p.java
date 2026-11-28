package p290o0;

import D1.f;
import F9.j;
import I.W;
import O0.i;
import V0.C;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.Y;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lo0/p;", "Lo1/Y;", "Lo0/q;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p extends Y<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f66421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.a f66422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f66425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C f66427h;

    public p(String str, X x10, f.a aVar, int i10, boolean z10, int i11, int i12, C c10) {
        this.f66420a = str;
        this.f66421b = x10;
        this.f66422c = aVar;
        this.f66423d = i10;
        this.f66424e = z10;
        this.f66425f = i11;
        this.f66426g = i12;
        this.f66427h = c10;
    }

    @Override // p291o1.Y
    public final i.c a() {
        q qVar = new q();
        qVar.f66428L = this.f66420a;
        qVar.f66429M = this.f66421b;
        qVar.f66430Q = this.f66422c;
        qVar.f66431T = this.f66423d;
        qVar.f66432U = this.f66424e;
        qVar.f66433V = this.f66425f;
        qVar.f66434W = this.f66426g;
        qVar.f66435X = this.f66427h;
        return qVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p291o1.Y
    public final void c(i.c cVar) {
        boolean z10;
        q qVar = (q) cVar;
        C c10 = qVar.f66435X;
        C c11 = this.f66427h;
        boolean zC = l.c(c11, c10);
        qVar.f66435X = c11;
        boolean z11 = false;
        boolean z12 = true;
        X x10 = this.f66421b;
        if (zC) {
            X x11 = qVar.f66429M;
            if (x10 == x11) {
                x10.getClass();
            } else if (!x10.f86331a.b(x11.f86331a)) {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        String str = qVar.f66428L;
        String str2 = this.f66420a;
        if (!l.c(str, str2)) {
            qVar.f66428L = str2;
            qVar.f66439b0 = null;
            z11 = true;
        }
        boolean z13 = !qVar.f66429M.c(x10);
        qVar.f66429M = x10;
        int i10 = qVar.f66434W;
        int i11 = this.f66426g;
        if (i10 != i11) {
            qVar.f66434W = i11;
            z13 = true;
        }
        int i12 = qVar.f66433V;
        int i13 = this.f66425f;
        if (i12 != i13) {
            qVar.f66433V = i13;
            z13 = true;
        }
        boolean z14 = qVar.f66432U;
        boolean z15 = this.f66424e;
        if (z14 != z15) {
            qVar.f66432U = z15;
            z13 = true;
        }
        f.a aVar = qVar.f66430Q;
        f.a aVar2 = this.f66422c;
        if (!l.c(aVar, aVar2)) {
            qVar.f66430Q = aVar2;
            z13 = true;
        }
        int i14 = qVar.f66431T;
        int i15 = this.f66423d;
        if (i14 == i15) {
            z12 = z13;
        } else {
            qVar.f66431T = i15;
        }
        if (z11 || z12) {
            f fVarR2 = qVar.r2();
            String str3 = qVar.f66428L;
            X x12 = qVar.f66429M;
            f.a aVar3 = qVar.f66430Q;
            int i16 = qVar.f66431T;
            boolean z16 = qVar.f66432U;
            int i17 = qVar.f66433V;
            int i18 = qVar.f66434W;
            fVarR2.f66339a = str3;
            fVarR2.f66340b = x12;
            fVarR2.f66341c = aVar3;
            fVarR2.f66342d = i16;
            fVarR2.f66343e = z16;
            fVarR2.f66344f = i17;
            fVarR2.f66345g = i18;
            fVarR2.f66356s = (fVarR2.f66356s << 2) | 2;
            fVarR2.c();
        }
        if (qVar.f14366H) {
            if (z11 || (z10 && qVar.f66438a0 != null)) {
                C5571k.g(qVar).Q();
            }
            if (z11 || z12) {
                C5571k.g(qVar).P();
                C5583s.a(qVar);
            }
            if (z10) {
                C5583s.a(qVar);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (l.c(this.f66427h, pVar.f66427h) && l.c(this.f66420a, pVar.f66420a) && l.c(this.f66421b, pVar.f66421b) && l.c(this.f66422c, pVar.f66422c)) {
            return this.f66423d == pVar.f66423d && this.f66424e == pVar.f66424e && this.f66425f == pVar.f66425f && this.f66426g == pVar.f66426g;
        }
        return false;
    }

    public final int hashCode() {
        int iB = (((j.b(W.a(this.f66423d, (this.f66422c.hashCode() + J3.C.c(this.f66420a.hashCode() * 31, 31, this.f66421b)) * 31, 31), 31, this.f66424e) + this.f66425f) * 31) + this.f66426g) * 31;
        C c10 = this.f66427h;
        return iB + (c10 != null ? c10.hashCode() : 0);
    }
}
