package p558b0;

import kotlin.Unit;
import p150H.C1787a;
import p170I.C2098c;
import p170I.C2134o;
import p438V0.C7010r;
import p438V0.InterfaceC6969O;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p478X0.InterfaceC7570g;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p920w0.C24009U5;

/* JADX INFO: renamed from: b0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9658a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34988a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f34989b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34990c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34991d;

    public /* synthetic */ C9658a(float f10, InterfaceC6969O interfaceC6969O, C7010r c7010r) {
        this.f34989b = f10;
        this.f34990c = interfaceC6969O;
        this.f34991d = c7010r;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f34988a) {
            case 0:
                float f10 = this.f34989b;
                InterfaceC6969O interfaceC6969O = (InterfaceC6969O) this.f34990c;
                C7010r c7010r = (C7010r) this.f34991d;
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                interfaceC7566c.mo10035Z1();
                C7564a.b bVarMo10004E1 = interfaceC7566c.mo10004E1();
                long jM10022d = bVarMo10004E1.m10022d();
                bVarMo10004E1.m10019a().save();
                try {
                    C7565b c7565b = bVarMo10004E1.f25717a;
                    InterfaceC7570g.m10053e(c7565b, f10, 0.0f, 2);
                    c7565b.mo10030d(0L, 45.0f);
                    InterfaceC7568e.m10041U0(interfaceC7566c, interfaceC6969O, 0L, 0.0f, c7010r, 0, 46);
                    return Unit.f64582a;
                } finally {
                    C1787a.m3023i(bVarMo10004E1, jM10022d);
                }
            default:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C2098c<Float, C2134o> c2098c = ((C24009U5) this.f34991d).f80432U;
                AbstractC20556y0.a.m27088k(aVar, (AbstractC20556y0) this.f34990c, (int) (c2098c != null ? c2098c.m3481d().floatValue() : this.f34989b), 0);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C9658a(AbstractC20556y0 abstractC20556y0, C24009U5 c24009u5, float f10) {
        this.f34990c = abstractC20556y0;
        this.f34991d = c24009u5;
        this.f34989b = f10;
    }
}
