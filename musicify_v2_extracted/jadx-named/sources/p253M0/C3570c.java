package p253M0;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p108F.C1185L;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3570c extends C3569b {

    /* JADX INFO: renamed from: o */
    public final C3569b f12014o;

    /* JADX INFO: renamed from: p */
    public boolean f12015p;

    public C3570c(long j10, C3579l c3579l, InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2, C3569b c3569b) {
        super(j10, c3579l, interfaceC21233l, interfaceC21233l2);
        this.f12014o = c3569b;
        c3569b.mo5490k();
    }

    @Override // p253M0.C3569b, p253M0.AbstractC3574g
    /* JADX INFO: renamed from: c */
    public final void mo5483c() {
        if (this.f12022c) {
            return;
        }
        super.mo5483c();
        if (this.f12015p) {
            return;
        }
        this.f12015p = true;
        this.f12014o.mo5491l();
    }

    @Override // p253M0.C3569b
    /* JADX INFO: renamed from: w */
    public final AbstractC3576i mo5498w() {
        C3570c c3570c;
        C3569b c3569b = this.f12014o;
        if (c3569b.f12013m || c3569b.f12022c) {
            return new AbstractC3576i.a(this);
        }
        C1185L<InterfaceC3590w> c1185l = this.f12008h;
        long j10 = this.f12021b;
        HashMap mapM5529b = c1185l != null ? C3581n.m5529b(c3569b.mo5487g(), this, this.f12014o.mo5484d()) : null;
        Object obj = C3581n.f12048c;
        synchronized (obj) {
            try {
                C3581n.m5530c(this);
                if (c1185l == null || c1185l.f3567d == 0) {
                    c3570c = this;
                    c3570c.m5508a();
                    Unit unit = Unit.f64582a;
                } else {
                    c3570c = this;
                    AbstractC3576i abstractC3576iM5506z = c3570c.m5506z(this.f12014o.mo5487g(), c1185l, mapM5529b, this.f12014o.mo5484d());
                    if (!C19981l.m26521c(abstractC3576iM5506z, AbstractC3576i.b.f12025a)) {
                        return abstractC3576iM5506z;
                    }
                    C1185L<InterfaceC3590w> c1185lMo5499x = c3570c.f12014o.mo5499x();
                    if (c1185lMo5499x != null) {
                        c1185lMo5499x.m2053j(c1185l);
                    } else {
                        c3570c.f12014o.mo5480B(c1185l);
                        c3570c.f12008h = null;
                    }
                }
                if (C19981l.m26527i(c3570c.f12014o.mo5487g(), j10) < 0) {
                    c3570c.f12014o.m5505v();
                }
                C3569b c3569b2 = c3570c.f12014o;
                c3569b2.mo5494r(c3569b2.mo5484d().m5524e(j10).m5523d(c3570c.f12010j));
                c3570c.f12014o.m5502A(j10);
                C3569b c3569b3 = c3570c.f12014o;
                int i10 = c3570c.f12023d;
                c3570c.f12023d = -1;
                if (i10 >= 0) {
                    int[] iArr = c3569b3.f12011k;
                    C19981l.m26525g(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i10;
                    c3569b3.f12011k = iArrCopyOf;
                } else {
                    c3569b3.getClass();
                }
                C3569b c3569b4 = c3570c.f12014o;
                C3579l c3579l = c3570c.f12010j;
                c3569b4.getClass();
                synchronized (obj) {
                    c3569b4.f12010j = c3569b4.f12010j.m5526g(c3579l);
                    Unit unit2 = Unit.f64582a;
                    C3569b c3569b5 = c3570c.f12014o;
                    int[] iArrM26714E = c3570c.f12011k;
                    c3569b5.getClass();
                    if (iArrM26714E.length != 0) {
                        int[] iArr2 = c3569b5.f12011k;
                        if (iArr2.length != 0) {
                            iArrM26714E = C20236f0.m26714E(iArr2, iArrM26714E);
                        }
                        c3569b5.f12011k = iArrM26714E;
                    }
                }
                c3570c.f12013m = true;
                if (!c3570c.f12015p) {
                    c3570c.f12015p = true;
                    c3570c.f12014o.mo5491l();
                }
                return AbstractC3576i.b.f12025a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
