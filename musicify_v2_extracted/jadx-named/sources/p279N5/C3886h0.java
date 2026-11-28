package p279N5;

import androidx.work.AbstractC9554c;
import kotlin.Unit;
import p258M5.C3624c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p892u5.C23421a;
import p920w0.C24154n4;
import p920w0.EnumC24162o4;

/* JADX INFO: renamed from: N5.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3886h0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13207a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f13208b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13209c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13210d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f13211e;

    public /* synthetic */ C3886h0(AbstractC9554c abstractC9554c, boolean z10, String str, C3890j0 c3890j0) {
        this.f13209c = abstractC9554c;
        this.f13208b = z10;
        this.f13210d = str;
        this.f13211e = c3890j0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String str;
        switch (this.f13207a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof C3878d0) {
                    ((AbstractC9554c) this.f13209c).stop(((C3878d0) th2).f13190a);
                }
                if (this.f13208b && (str = (String) this.f13210d) != null) {
                    C3890j0 c3890j0 = (C3890j0) this.f13211e;
                    C3624c c3624c = c3890j0.f13220f.f34582m;
                    int iHashCode = c3890j0.f13215a.hashCode();
                    c3624c.getClass();
                    C23421a.m29715c(iHashCode, str);
                }
                return Unit.f64582a;
            default:
                return new C24154n4(this.f13208b, (InterfaceC21222a) this.f13209c, (InterfaceC21222a) this.f13210d, (EnumC24162o4) obj, (InterfaceC21233l) this.f13211e);
        }
    }

    public /* synthetic */ C3886h0(boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC21233l interfaceC21233l) {
        this.f13208b = z10;
        this.f13209c = interfaceC21222a;
        this.f13210d = interfaceC21222a2;
        this.f13211e = interfaceC21233l;
    }
}
