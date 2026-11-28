package p786o1;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1180G;
import p108F.C1188O;
import p195J3.C2497f;
import p295O1.C4296j;
import p295O1.EnumC4300n;
import p438V0.InterfaceC6967M;
import p757m1.AbstractC20507a;
import p757m1.C20505Y;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20974N extends AbstractC20970L implements InterfaceC20506Z {

    /* JADX INFO: renamed from: M */
    public final AbstractC20995d0 f68243M;

    /* JADX INFO: renamed from: T */
    public LinkedHashMap f68245T;

    /* JADX INFO: renamed from: V */
    public InterfaceC20510b0 f68247V;

    /* JADX INFO: renamed from: Q */
    public long f68244Q = 0;

    /* JADX INFO: renamed from: U */
    public final C20505Y f68246U = new C20505Y(this);

    /* JADX INFO: renamed from: W */
    public final C1180G<AbstractC20507a> f68248W = C1188O.m2059a();

    public AbstractC20974N(AbstractC20995d0 abstractC20995d0) {
        this.f68243M = abstractC20995d0;
    }

    /* JADX INFO: renamed from: S0 */
    public static final void m27649S0(AbstractC20974N abstractC20974N, InterfaceC20510b0 interfaceC20510b0) {
        LinkedHashMap linkedHashMap;
        if (interfaceC20510b0 != null) {
            abstractC20974N.m27083Y((((long) interfaceC20510b0.mo8763e()) & 4294967295L) | (((long) interfaceC20510b0.mo8764g()) << 32));
        } else {
            abstractC20974N.m27083Y(0L);
        }
        if (!C19981l.m26521c(abstractC20974N.f68247V, interfaceC20510b0) && interfaceC20510b0 != null && ((((linkedHashMap = abstractC20974N.f68245T) != null && !linkedHashMap.isEmpty()) || !interfaceC20510b0.mo8765j().isEmpty()) && !C19981l.m26521c(interfaceC20510b0.mo8765j(), abstractC20974N.f68245T))) {
            C20976O c20976o = abstractC20974N.f68243M.f68382M.f68165j0.f68215q;
            C19981l.m26522d(c20976o);
            c20976o.f68254U.m27701g();
            LinkedHashMap linkedHashMap2 = abstractC20974N.f68245T;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                abstractC20974N.f68245T = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC20510b0.mo8765j());
        }
        abstractC20974N.f68247V = interfaceC20510b0;
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: A0 */
    public final AbstractC20970L mo27633A0() {
        AbstractC20995d0 abstractC20995d0 = this.f68243M.f68386V;
        if (abstractC20995d0 != null) {
            return abstractC20995d0.mo27547l1();
        }
        return null;
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: B0 */
    public final long mo27634B0() {
        return this.f68244Q;
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: O0 */
    public final void mo27637O0() {
        mo27070X(this.f68244Q, 0.0f, null);
    }

    @Override // p786o1.AbstractC20970L, p786o1.InterfaceC20984W
    /* JADX INFO: renamed from: T1 */
    public final C20956E mo27638T1() {
        return this.f68243M.f68382M;
    }

    /* JADX INFO: renamed from: V0 */
    public final long m27650V0() {
        return (((long) this.f66670a) << 32) | (((long) this.f66671b) & 4294967295L);
    }

    /* JADX INFO: renamed from: W0 */
    public void mo27651W0() {
        mo27646w0().mo8766n();
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: X */
    public final void mo27070X(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        m27652X0(j10);
        if (this.f68224k) {
            return;
        }
        mo27651W0();
    }

    /* JADX INFO: renamed from: X0 */
    public final void m27652X0(long j10) {
        if (!C4296j.m6482b(this.f68244Q, j10)) {
            this.f68244Q = j10;
            AbstractC20995d0 abstractC20995d0 = this.f68243M;
            C20976O c20976o = abstractC20995d0.f68382M.f68165j0.f68215q;
            if (c20976o != null) {
                c20976o.m27664n0();
            }
            AbstractC20970L.m27632J0(abstractC20995d0);
        }
        if (this.f68225l) {
            return;
        }
        m27643n0(mo27646w0());
    }

    /* JADX INFO: renamed from: Y0 */
    public final long m27653Y0(AbstractC20974N abstractC20974N, boolean z10) {
        long jM6484d = 0;
        while (!this.equals(abstractC20974N)) {
            if (!this.f68223j || !z10) {
                jM6484d = C4296j.m6484d(jM6484d, this.f68244Q);
            }
            AbstractC20995d0 abstractC20995d0 = this.f68243M.f68386V;
            C19981l.m26522d(abstractC20995d0);
            this = abstractC20995d0.mo27547l1();
            C19981l.m26522d(this);
        }
        return jM6484d;
    }

    @Override // p757m1.InterfaceC20516e0, p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: d */
    public final Object mo27064d() {
        return this.f68243M.mo27064d();
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: e1 */
    public final InterfaceC20458A mo27640e1() {
        return this.f68246U;
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f68243M.getDensity();
    }

    @Override // p757m1.InterfaceC20549v
    public final EnumC4300n getLayoutDirection() {
        return this.f68243M.f68382M.f68152c0;
    }

    @Override // p786o1.AbstractC20970L, p757m1.InterfaceC20549v
    /* JADX INFO: renamed from: k0 */
    public final boolean mo9773k0() {
        return true;
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: p0 */
    public final AbstractC20970L mo27644p0() {
        AbstractC20995d0 abstractC20995d0 = this.f68243M.f68385U;
        if (abstractC20995d0 != null) {
            return abstractC20995d0.mo27547l1();
        }
        return null;
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: u0 */
    public final boolean mo27645u0() {
        return this.f68247V != null;
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: w0 */
    public final InterfaceC20510b0 mo27646w0() {
        InterfaceC20510b0 interfaceC20510b0 = this.f68247V;
        if (interfaceC20510b0 != null) {
            return interfaceC20510b0;
        }
        throw C2497f.m3983a("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f68243M.mo6325y1();
    }
}
