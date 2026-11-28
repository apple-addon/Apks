package p446w0;

import java.time.LocalDate;
import java.util.Locale;
import p425ui.f;
import p466x0.L;
import p466x0.N;
import p466x0.P;
import p506z0.C0;

/* JADX INFO: renamed from: w0.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6472p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f79581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f79582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f79583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f79584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f79585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f79586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f79587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0 f79588h;

    public C6472p1(Long l, Long l10, Long l11, f fVar, int i10, Z3 z10, Locale locale) {
        P pK;
        this.f79581a = fVar;
        this.f79582b = locale;
        N n10 = new N(locale);
        this.f79583c = n10;
        this.f79584d = C4.f.h(z10);
        if (l11 != null) {
            pK = n10.f(l11.longValue());
            if (!fVar.g(pK.f82552a)) {
                L lG = n10.g();
                pK = n10.k(LocalDate.of(lG.f82542a, lG.f82543b, 1));
            }
        } else {
            L lG2 = n10.g();
            pK = n10.k(LocalDate.of(lG2.f82542a, lG2.f82543b, 1));
        }
        this.f79585e = C4.f.h(pK);
        this.f79586f = C4.f.h(null);
        this.f79587g = C4.f.h(null);
        f(l, l10);
        this.f79588h = C4.f.h(new C6534y1(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a() {
        return ((C6534y1) this.f79588h.getValue()).f79991a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        return ((P) this.f79585e.getValue()).f82556e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Long c() {
        L l = (L) this.f79587g.getValue();
        if (l != null) {
            return Long.valueOf(l.f82545d);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Long d() {
        L l = (L) this.f79586f.getValue();
        if (l != null) {
            return Long.valueOf(l.f82545d);
        }
        return null;
    }

    public final void e(long j10) {
        P pF = this.f79583c.f(j10);
        if (this.f79581a.g(pF.f82552a)) {
            this.f79585e.setValue(pF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final void f(Long l, Long l10) {
        L lB;
        L lB2;
        f fVar = this.f79581a;
        N n10 = this.f79583c;
        if (l != null) {
            lB = n10.b(l.longValue());
            if (!fVar.g(lB.f82542a)) {
                lB = null;
            }
        } else {
            lB = null;
        }
        if (l10 != null) {
            lB2 = n10.b(l10.longValue());
            if (!fVar.g(lB2.f82542a)) {
                lB2 = null;
            }
        } else {
            lB2 = null;
        }
        C0 c10 = this.f79587g;
        C0 c11 = this.f79586f;
        if (lB == null || (lB2 != null && lB.f82545d > lB2.f82545d)) {
            c11.setValue(null);
            c10.setValue(null);
        } else {
            c11.setValue(lB);
            c10.setValue(lB2);
        }
    }
}
