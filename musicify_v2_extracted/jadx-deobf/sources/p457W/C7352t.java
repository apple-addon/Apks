package p457W;

import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p234L0.C3408a;
import p295O1.C4299m;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p498Y0.C7880e;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;
import p920w0.C23958N2;
import p920w0.C24154n4;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: W.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7352t implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24937a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24938b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24939c;

    public /* synthetic */ C7352t(Object obj, int i10, Object obj2) {
        this.f24937a = i10;
        this.f24938b = obj;
        this.f24939c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24939c;
        Object obj3 = this.f24938b;
        switch (this.f24937a) {
            case 0:
                ((C7880e) obj3).m10327h(((Number) ((C2098c) obj).m3481d()).floatValue());
                ((C7350s) obj2).f24903c.invoke();
                return Unit.f64582a;
            case 1:
                InterfaceC20458A lc2 = (InterfaceC20458A) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(lc2, "lc");
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj3;
                if (interfaceC20458A != null && interfaceC20458A.mo26998b()) {
                    ((InterfaceC25623t0) obj2).setValue(Boolean.valueOf(C3408a.m5300e(lc2.mo27004y(0L), C4299m.m6495c(lc2.mo26997a())).m8827i(C3408a.m5300e(interfaceC20458A.mo27004y(0L), C4299m.m6495c(interfaceC20458A.mo26997a())))));
                }
                return Unit.f64582a;
            case 2:
                return UIKitAndroidWebViewKt.toWebResourceResponseInjectScripts$lambda$0((WebContainerScripts) obj3, (HTTPResponse) obj2, (String) obj);
            case 3:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                ((AbstractC23310c.a) obj3).m29624g((String) obj2, it);
                return Unit.f64582a;
            case 4:
                C24249H.m30468h(((String) obj3) + ", " + ((String) obj2), (InterfaceC24253L) obj);
                return Unit.f64582a;
            default:
                InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj;
                float fMo31756a = ((C24154n4) obj3).f81236d.f84565j.mo31756a();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L));
                if (!Float.isNaN(fMo31756a) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    float fFloatValue = ((Number) ((C2098c) obj2).m3481d()).floatValue();
                    interfaceC6967M.mo9355r0(C23958N2.m30306d(interfaceC6967M, fFloatValue));
                    interfaceC6967M.mo9351f1(C23958N2.m30307e(interfaceC6967M, fFloatValue));
                    interfaceC6967M.mo9357y0(C7009q.m9456a(0.5f, (fMo31756a + fIntBitsToFloat) / fIntBitsToFloat));
                }
                return Unit.f64582a;
        }
    }
}
