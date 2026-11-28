package p920w0;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p025B3.C0236h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p424U5.C6655p;
import p438V0.C7017y;
import p539a0.AbstractC8358a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p963y0.C25230I;
import p963y0.C25233L;
import p963y0.EnumC25257m;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23864A {

    /* JADX INFO: renamed from: a */
    public static final C23864A f79700a = new C23864A();

    /* JADX INFO: renamed from: b */
    public static final float f79701b;

    /* JADX INFO: renamed from: c */
    public static final float f79702c;

    /* JADX INFO: renamed from: d */
    public static final float f79703d;

    /* JADX INFO: renamed from: e */
    public static final float f79704e;

    static {
        EnumC25257m enumC25257m = C25233L.f86153a;
        f79701b = C25233L.f86158f;
        f79702c = 640;
        f79703d = 56;
        f79704e = 125;
    }

    /* JADX INFO: renamed from: b */
    public static long m30259b(InterfaceC25604n interfaceC25604n) {
        return C7017y.m9469b(C24173q0.m30426e(C25230I.f86135a, interfaceC25604n), 0.32f);
    }

    /* JADX INFO: renamed from: a */
    public final void m30260a(InterfaceC4280i.a aVar, float f10, float f11, AbstractC8358a abstractC8358a, long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        final InterfaceC4280i.a aVar2;
        final float f12;
        final float f13;
        final AbstractC8358a abstractC8358a2;
        final long j11;
        InterfaceC4280i.a aVar3;
        float f14;
        float f15;
        long jM30426e;
        AbstractC8358a abstractC8358a3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1364277227);
        int i11 = i10 | 9654;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 9363) != 9362)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                aVar3 = InterfaceC4280i.a.f14547a;
                f14 = C25233L.f86157e;
                f15 = C25233L.f86156d;
                AbstractC8358a abstractC8358a4 = ((C24066c4) c25613qMo31819i.mo31835y(C24074d4.f80856a)).f80815e;
                jM30426e = C24173q0.m30426e(C25233L.f86155c, c25613qMo31819i);
                abstractC8358a3 = abstractC8358a4;
            } else {
                c25613qMo31819i.mo31803I();
                aVar3 = aVar;
                f14 = f10;
                f15 = f11;
                abstractC8358a3 = abstractC8358a;
                jM30426e = j10;
            }
            c25613qMo31819i.m31918Z();
            String strM491l = C0236h.m491l(c25613qMo31819i, R.string.m3c_bottom_sheet_drag_handle_description);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar3, 0.0f, C24130k4.f81134a, 1);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM491l);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6655p(strM491l, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(C24281v.m30493b(interfaceC4280iM8150h, false, (InterfaceC21233l) objMo31795A), abstractC8358a3, jM30426e, 0L, 0.0f, 0.0f, null, C1853i.m3073c(-1039573072, true, new C24235z(f14, f15), c25613qMo31819i), c25613q, 12582912, 120);
            f13 = f15;
            abstractC8358a2 = abstractC8358a3;
            j11 = jM30426e;
            f12 = f14;
            aVar2 = aVar3;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            aVar2 = aVar;
            f12 = f10;
            f13 = f11;
            abstractC8358a2 = abstractC8358a;
            j11 = j10;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(aVar2, f12, f13, abstractC8358a2, j11, i10) { // from class: w0.y

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i.a f81800b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f81801c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f81802d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AbstractC8358a f81803e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ long f81804f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(196609);
                    AbstractC8358a abstractC8358a5 = this.f81803e;
                    long j12 = this.f81804f;
                    this.f81799a.m30260a(this.f81800b, this.f81801c, this.f81802d, abstractC8358a5, j12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
