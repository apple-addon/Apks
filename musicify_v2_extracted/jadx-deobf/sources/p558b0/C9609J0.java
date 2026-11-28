package p558b0;

import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p108F.C1180G;
import p151H0.C1854j;
import p253M0.InterfaceC3590w;
import p293O.EnumC4150D0;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p984z0.C25538M;
import p985z1.C25659Q;

/* JADX INFO: renamed from: b0.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9609J0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34790b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34791c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34792d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f34793e;

    public /* synthetic */ C9609J0(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f34789a = i11;
        this.f34791c = obj;
        this.f34792d = obj2;
        this.f34793e = obj3;
        this.f34790b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f34789a) {
            case 0:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C9612K0 c9612k0 = (C9612K0) this.f34791c;
                C9625O1 c9625o1Invoke = c9612k0.f34806d.invoke();
                C25659Q c25659q = c9625o1Invoke != null ? c9625o1Invoke.f34860a : null;
                boolean z10 = ((InterfaceC20514d0) this.f34792d).getLayoutDirection() == EnumC4300n.Rtl;
                AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) this.f34793e;
                C6544d c6544dM13969a = C9604H1.m13969a(aVar, c9612k0.f34804b, c9612k0.f34805c, c25659q, z10, abstractC20556y0.f66670a);
                EnumC4150D0 enumC4150D0 = EnumC4150D0.Horizontal;
                int i10 = abstractC20556y0.f66670a;
                C9610J1 c9610j1 = c9612k0.f34803a;
                c9610j1.m13978a(enumC4150D0, c6544dM13969a, this.f34790b, i10);
                AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, Math.round(-c9610j1.f34795a.mo31756a()), 0);
                return Unit.f64582a;
            default:
                if (obj == ((C25538M) this.f34791c)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof InterfaceC3590w) {
                    int i11 = ((C1854j) this.f34792d).f5992a - this.f34790b;
                    C1180G c1180g = (C1180G) this.f34793e;
                    int iM2057a = c1180g.m2057a(obj);
                    c1180g.m2023h(Math.min(i11, iM2057a >= 0 ? c1180g.f3532c[iM2057a] : Log.LOG_LEVEL_OFF), obj);
                }
                return Unit.f64582a;
        }
    }
}
