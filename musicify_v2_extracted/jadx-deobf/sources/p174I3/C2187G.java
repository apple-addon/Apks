package p174I3;

import com.apple.android.music.commerce.activities.ActivityC11278p;
import com.apple.android.music.library.LibraryRecentlyAddedViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2672a3;
import p196J4.C2754o1;
import p196J4.C2767q2;
import p434Uf.AbstractC6765E;
import p661h.C18832a;
import p661h.InterfaceC18833b;
import p803oi.InterfaceC21233l;
import p926w6.C24320c;
import p974yb.C25372d;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2187G implements C0549w.a, C2672a3.g, BinderC2721i4.f, InterfaceC18833b, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7048a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7049b;

    public /* synthetic */ C2187G(Object obj, int i10) {
        this.f7048a = i10;
        this.f7049b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((LibraryRecentlyAddedViewModel) this.f7049b).lambda$onStart$1((C24320c) obj);
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a result = (C18832a) obj;
        int i10 = ActivityC11278p.f41198i0;
        C19981l.m26525g(result, "result");
        InterfaceC21233l<C25372d, Unit> interfaceC21233lConsumePendingPrivacySplashCallback = ((ActivityC11278p) this.f7049b).m15656U().consumePendingPrivacySplashCallback();
        if (interfaceC21233lConsumePendingPrivacySplashCallback != null) {
            interfaceC21233lConsumePendingPrivacySplashCallback.invoke(new C25372d());
        }
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f7049b).f8482f.f8187t.mo4109g0();
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        return c2572g2.m4227r(eVar, AbstractC6765E.m9119E((C25744w) this.f7049b));
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f7048a) {
            case 0:
                cVar.onIsPlayingChanged(((C2243s0) this.f7049b).m3614m());
                break;
            default:
                cVar.onDeviceInfoChanged(((C2754o1.c) this.f7049b).f8969a.f8917s);
                break;
        }
    }
}
