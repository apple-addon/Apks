package p497Y;

import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p292Nj.C4054H;
import p293O.C4260w;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;
import p356R.C4907d;
import p419U0.C6544d;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.C21008k;
import p786o1.InterfaceC20948A;
import p803oi.InterfaceC21222a;
import p874t1.C23246b;
import p874t1.InterfaceC23245a;

/* JADX INFO: renamed from: Y.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7875i extends InterfaceC4280i.c implements InterfaceC23245a, InterfaceC20948A {

    /* JADX INFO: renamed from: L */
    public C4260w f26882L;

    /* JADX INFO: renamed from: M */
    public boolean f26883M;

    /* JADX INFO: renamed from: r2 */
    public static final C6544d m10318r2(C7875i c7875i, AbstractC20995d0 abstractC20995d0, C23246b c23246b) {
        C6544d c6544d;
        if (c7875i.f14548H && c7875i.f26883M) {
            AbstractC20995d0 abstractC20995d0M27769f = C21008k.m27769f(c7875i);
            if (!abstractC20995d0.mo27548n1().f14548H) {
                abstractC20995d0 = null;
            }
            if (abstractC20995d0 != null && (c6544d = (C6544d) c23246b.invoke()) != null) {
                return c6544d.m8829k(abstractC20995d0M27769f.mo26996N(abstractC20995d0, false).m8824f());
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [Y.g] */
    @Override // p874t1.InterfaceC23245a
    /* JADX INFO: renamed from: Y1 */
    public final Object mo10319Y1(final AbstractC20995d0 abstractC20995d0, final C23246b c23246b, AbstractC18775c abstractC18775c) {
        Object objM6146e = C4054H.m6146e(new C7874h(this, abstractC20995d0, c23246b, new InterfaceC21222a() { // from class: Y.g
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                AbstractC20995d0 abstractC20995d1 = abstractC20995d0;
                C23246b c23246b2 = c23246b;
                C7875i c7875i = this.f26864a;
                C6544d c6544dM10318r2 = C7875i.m10318r2(c7875i, abstractC20995d1, c23246b2);
                if (c6544dM10318r2 == null) {
                    return null;
                }
                C4260w c4260w = c7875i.f26882L;
                if (C4298l.m6491b(c4260w.f14464X, 0L)) {
                    C4907d.m7141c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return c6544dM10318r2.m8829k(c4260w.m6425u2(c6544dM10318r2, c4260w.f14464X, 0L) ^ (-9223372034707292160L));
            }
        }, null), abstractC18775c);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: j */
    public final void mo8509j(InterfaceC20458A interfaceC20458A) {
        this.f26883M = true;
    }
}
