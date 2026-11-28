package p786o1;

import com.google.android.gms.internal.measurement.C17183j2;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: o1.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20966J {

    /* JADX INFO: renamed from: a */
    public final C20956E f68199a;

    /* JADX INFO: renamed from: b */
    public boolean f68200b;

    /* JADX INFO: renamed from: c */
    public boolean f68201c;

    /* JADX INFO: renamed from: e */
    public boolean f68203e;

    /* JADX INFO: renamed from: f */
    public boolean f68204f;

    /* JADX INFO: renamed from: g */
    public boolean f68205g;

    /* JADX INFO: renamed from: h */
    public int f68206h;

    /* JADX INFO: renamed from: i */
    public int f68207i;

    /* JADX INFO: renamed from: j */
    public boolean f68208j;

    /* JADX INFO: renamed from: k */
    public boolean f68209k;

    /* JADX INFO: renamed from: l */
    public int f68210l;

    /* JADX INFO: renamed from: m */
    public boolean f68211m;

    /* JADX INFO: renamed from: n */
    public boolean f68212n;

    /* JADX INFO: renamed from: o */
    public int f68213o;

    /* JADX INFO: renamed from: q */
    public C20976O f68215q;

    /* JADX INFO: renamed from: d */
    public C20956E.d f68202d = C20956E.d.Idle;

    /* JADX INFO: renamed from: p */
    public final C20981T f68214p = new C20981T(this);

    public C20966J(C20956E c20956e) {
        this.f68199a = c20956e;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC20995d0 m27620a() {
        return this.f68199a.f68163i0.f68352d;
    }

    /* JADX INFO: renamed from: b */
    public final void m27621b() {
        C20956E.d dVar = this.f68199a.f68165j0.f68202d;
        if (dVar == C20956E.d.LayingOut || dVar == C20956E.d.LookaheadLayingOut) {
            if (this.f68214p.f68308d0) {
                m27626g(true);
            } else {
                m27625f(true);
            }
        }
        if (dVar == C20956E.d.LookaheadLayingOut) {
            C20976O c20976o = this.f68215q;
            if (c20976o == null || !c20976o.f68257X) {
                m27627h(true);
            } else {
                m27628i(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27622c(long j10) {
        C20976O c20976o = this.f68215q;
        if (c20976o != null) {
            C20956E.d dVar = C20956E.d.LookaheadMeasuring;
            C20966J c20966j = c20976o.f68265f;
            c20966j.f68202d = dVar;
            c20966j.f68203e = false;
            c20976o.f68261b0 = j10;
            C20956E c20956e = c20966j.f68199a;
            C20949A0 snapshotObserver = C20964I.m27619a(c20956e).getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(c20956e, snapshotObserver.f68114b, c20976o.f68262c0);
            c20966j.f68204f = true;
            c20966j.f68205g = true;
            boolean zM21554e = C17183j2.m21554e(c20956e);
            C20981T c20981t = c20966j.f68214p;
            if (zM21554e) {
                c20981t.f68303Y = true;
                c20981t.f68304Z = true;
            } else {
                c20981t.f68302X = true;
            }
            c20966j.f68202d = C20956E.d.Idle;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27623d(int i10) {
        int i11 = this.f68210l;
        this.f68210l = i10;
        if ((i11 == 0) != (i10 == 0)) {
            C20956E c20956eM27563H = this.f68199a.m27563H();
            C20966J c20966j = c20956eM27563H != null ? c20956eM27563H.f68165j0 : null;
            if (c20966j != null) {
                if (i10 == 0) {
                    c20966j.m27623d(c20966j.f68210l - 1);
                } else {
                    c20966j.m27623d(c20966j.f68210l + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m27624e(int i10) {
        int i11 = this.f68213o;
        this.f68213o = i10;
        if ((i11 == 0) != (i10 == 0)) {
            C20956E c20956eM27563H = this.f68199a.m27563H();
            C20966J c20966j = c20956eM27563H != null ? c20956eM27563H.f68165j0 : null;
            if (c20966j != null) {
                if (i10 == 0) {
                    c20966j.m27624e(c20966j.f68213o - 1);
                } else {
                    c20966j.m27624e(c20966j.f68213o + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m27625f(boolean z10) {
        if (this.f68209k != z10) {
            this.f68209k = z10;
            if (z10 && !this.f68208j) {
                m27623d(this.f68210l + 1);
            } else {
                if (z10 || this.f68208j) {
                    return;
                }
                m27623d(this.f68210l - 1);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m27626g(boolean z10) {
        if (this.f68208j != z10) {
            this.f68208j = z10;
            if (z10 && !this.f68209k) {
                m27623d(this.f68210l + 1);
            } else {
                if (z10 || this.f68209k) {
                    return;
                }
                m27623d(this.f68210l - 1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m27627h(boolean z10) {
        if (this.f68212n != z10) {
            this.f68212n = z10;
            if (z10 && !this.f68211m) {
                m27624e(this.f68213o + 1);
            } else {
                if (z10 || this.f68211m) {
                    return;
                }
                m27624e(this.f68213o - 1);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m27628i(boolean z10) {
        if (this.f68211m != z10) {
            this.f68211m = z10;
            if (z10 && !this.f68212n) {
                m27624e(this.f68213o + 1);
            } else {
                if (z10 || this.f68212n) {
                    return;
                }
                m27624e(this.f68213o - 1);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m27629j() {
        C20981T c20981t = this.f68214p;
        Object obj = c20981t.f68299U;
        C20956E c20956e = this.f68199a;
        C20966J c20966j = c20981t.f68310f;
        if ((obj != null || c20966j.m27620a().mo27064d() != null) && c20981t.f68298T) {
            c20981t.f68298T = false;
            c20981t.f68299U = c20966j.m27620a().mo27064d();
            C20956E c20956eM27563H = c20956e.m27563H();
            if (c20956eM27563H != null) {
                C20956E.m27553g0(c20956eM27563H, false, 7);
            }
        }
        C20976O c20976o = this.f68215q;
        if (c20976o != null) {
            Object obj2 = c20976o.f68260a0;
            C20966J c20966j2 = c20976o.f68265f;
            if (obj2 == null) {
                AbstractC20974N abstractC20974NMo27547l1 = c20966j2.m27620a().mo27547l1();
                C19981l.m26522d(abstractC20974NMo27547l1);
                if (abstractC20974NMo27547l1.f68243M.mo27064d() == null) {
                    return;
                }
            }
            if (c20976o.f68259Z) {
                c20976o.f68259Z = false;
                AbstractC20974N abstractC20974NMo27547l2 = c20966j2.m27620a().mo27547l1();
                C19981l.m26522d(abstractC20974NMo27547l2);
                c20976o.f68260a0 = abstractC20974NMo27547l2.f68243M.mo27064d();
                if (C17183j2.m21554e(c20956e)) {
                    C20956E c20956eM27563H2 = c20956e.m27563H();
                    if (c20956eM27563H2 != null) {
                        C20956E.m27553g0(c20956eM27563H2, false, 7);
                        return;
                    }
                    return;
                }
                C20956E c20956eM27563H3 = c20956e.m27563H();
                if (c20956eM27563H3 != null) {
                    C20956E.m27552e0(c20956eM27563H3, false, 7);
                }
            }
        }
    }
}
