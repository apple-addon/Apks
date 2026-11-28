package p290o0;

import D1.f;
import O1.a;
import O1.b;
import O1.c;
import O1.n;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.jvm.internal.l;
import p024b0.C3021l1;
import p042bi.x;
import p507z1.A;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.C7031t;
import p507z1.P;
import p507z1.Q;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C7015c f66323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f.a f66324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<C7015c.d<A>> f66329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f66330h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f66332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X f66333k;
    public C7031t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f66334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Q f66335n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f66338q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f66331i = a.f66311a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f66336o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f66337p = -1;

    public e(C7015c c7015c, X x10, f.a aVar, int i10, boolean z10, int i11, int i12, List list) {
        this.f66323a = c7015c;
        this.f66324b = aVar;
        this.f66325c = i10;
        this.f66326d = z10;
        this.f66327e = i11;
        this.f66328f = i12;
        this.f66329g = list;
        this.f66333k = x10;
    }

    public final int a(int i10, n nVar) {
        int i11 = this.f66336o;
        int i12 = this.f66337p;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jA = b.a(0, i10, 0, Log.LOG_LEVEL_OFF);
        if (this.f66328f > 1) {
            c cVar = this.f66330h;
            X x10 = this.f66333k;
            c cVar2 = this.f66332j;
            l.d(cVar2);
            c cVarA = c.a.a(cVar, nVar, x10, cVar2, this.f66324b);
            this.f66330h = cVarA;
            jA = cVarA.a(this.f66328f, jA);
        }
        int iA = C3021l1.a(b(jA, nVar).f86401e);
        int i13 = a.i(jA);
        if (iA < i13) {
            iA = i13;
        }
        this.f66336o = i10;
        this.f66337p = iA;
        return iA;
    }

    public final C7030s b(long j10, n nVar) {
        C7031t c7031tE = e(nVar);
        long jA = b.a(c7031tE.b(), this.f66325c, j10, this.f66326d);
        boolean z10 = this.f66326d;
        int i10 = this.f66325c;
        int i11 = this.f66327e;
        return new C7030s(c7031tE, jA, ((z10 || !(i10 == 2 || i10 == 4 || i10 == 5)) && i11 >= 1) ? i11 : 1, i10);
    }

    public final boolean c(long j10, n nVar) {
        this.f66338q = (this.f66338q << 2) | 3;
        if (this.f66328f > 1) {
            c cVar = this.f66330h;
            X x10 = this.f66333k;
            c cVar2 = this.f66332j;
            l.d(cVar2);
            c cVarA = c.a.a(cVar, nVar, x10, cVar2, this.f66324b);
            this.f66330h = cVarA;
            j10 = cVarA.a(this.f66328f, j10);
        }
        Q q2 = this.f66335n;
        if (q2 != null) {
            C7030s c7030s = q2.f86314b;
            if (!c7030s.f86397a.a()) {
                P p8 = q2.f86313a;
                if (nVar == p8.f86310h) {
                    long j11 = p8.f86312j;
                    if (a.b(j10, j11) || (a.h(j10) == a.h(j11) && a.j(j10) == a.j(j11) && a.g(j10) >= c7030s.f86401e && !c7030s.f86399c)) {
                        Q q10 = this.f66335n;
                        l.d(q10);
                        if (a.b(j10, q10.f86313a.f86312j)) {
                            return false;
                        }
                        Q q11 = this.f66335n;
                        l.d(q11);
                        this.f66335n = f(nVar, j10, q11.f86314b);
                        return true;
                    }
                }
            }
        }
        this.f66335n = f(nVar, j10, b(j10, nVar));
        return true;
    }

    public final void d(c cVar) {
        long jA;
        c cVar2 = this.f66332j;
        if (cVar != null) {
            int i10 = a.f66312b;
            jA = a.a(cVar.getDensity(), cVar.y1());
        } else {
            jA = a.f66311a;
        }
        if (cVar2 == null) {
            this.f66332j = cVar;
            this.f66331i = jA;
        } else if (cVar == null || this.f66331i != jA) {
            this.f66332j = cVar;
            this.f66331i = jA;
            this.f66338q = (this.f66338q << 2) | 1;
            this.l = null;
            this.f66335n = null;
            this.f66337p = -1;
            this.f66336o = -1;
        }
    }

    public final C7031t e(n nVar) {
        C7031t c7031t = this.l;
        if (c7031t == null || nVar != this.f66334m || c7031t.a()) {
            this.f66334m = nVar;
            C7015c c7015c = this.f66323a;
            X xA = Y.a(this.f66333k, nVar);
            c cVar = this.f66332j;
            l.d(cVar);
            f.a aVar = this.f66324b;
            List list = this.f66329g;
            if (list == null) {
                list = x.f36258a;
            }
            c7031t = new C7031t(c7015c, xA, list, cVar, aVar);
        }
        this.l = c7031t;
        return c7031t;
    }

    public final Q f(n nVar, long j10, C7030s c7030s) {
        float fMin = Math.min(c7030s.f86397a.b(), c7030s.f86400d);
        C7015c c7015c = this.f66323a;
        X x10 = this.f66333k;
        List list = this.f66329g;
        if (list == null) {
            list = x.f36258a;
        }
        int i10 = this.f66327e;
        boolean z10 = this.f66326d;
        int i11 = this.f66325c;
        c cVar = this.f66332j;
        l.d(cVar);
        return new Q(new P(c7015c, x10, list, i10, z10, i11, cVar, nVar, this.f66324b, j10), c7030s, b.d(j10, (((long) C3021l1.a(fMin)) << 32) | (((long) C3021l1.a(c7030s.f86401e)) & 4294967295L)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        sb2.append(this.f66335n != null ? "<TextLayoutResult>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) a.b(this.f66331i));
        sb2.append(", history=");
        sb2.append(this.f66338q);
        sb2.append(", constraints=");
        Q q2 = this.f66335n;
        sb2.append(q2 != null ? new a(q2.f86313a.f86312j) : "null");
        sb2.append(')');
        return sb2.toString();
    }
}
