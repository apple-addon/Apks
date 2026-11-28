package p116F7;

import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.navigation.deeplink.C13396d;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3072d;
import p214K1.C3073e;
import p214K1.C3074f;
import p214K1.C3076h;
import p214K1.C3078j;
import p214K1.C3081m;
import p234L0.InterfaceC3430w;
import p292Nj.InterfaceC4065M0;
import p295O1.C4302p;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p985z1.C25644B;
import p985z1.C25650H;
import p985z1.C25653K;
import p985z1.C25694y;

/* JADX INFO: renamed from: F7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1325h implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4013a;

    public /* synthetic */ C1325h(int i10) {
        this.f4013a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4013a) {
            case 0:
                return Boolean.valueOf(BaseCollectionViewModel.trackDisplayItems_delegate$lambda$14$lambda$11((Pair) obj, (Pair) obj2));
            case 1:
                InterfaceC4065M0 interfaceC4065M0 = (InterfaceC4065M0) obj;
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj2;
                if (interfaceC4065M0 != null) {
                    return interfaceC4065M0;
                }
                if (aVar instanceof InterfaceC4065M0) {
                    return (InterfaceC4065M0) aVar;
                }
                return null;
            case 2:
                ActivityC9033t activity = (ActivityC9033t) obj2;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g(activity, "activity");
                if (activity.m12337M().m12166Q()) {
                    int i10 = C13396d.f46854a;
                } else {
                    ComponentCallbacksC9028o componentCallbacksC9028oM12158E = activity.m12337M().m12158E("b");
                    C11378b c11378b = componentCallbacksC9028oM12158E instanceof C11378b ? (C11378b) componentCallbacksC9028oM12158E : null;
                    if (c11378b != null) {
                        c11378b.dismissAllowingStateLoss();
                    }
                    C11378b.c cVar = new C11378b.c();
                    cVar.f41406a = activity.getString(R.string.personal_mix_error_dialog_title);
                    cVar.f41407b = activity.getString(R.string.not_subscribed_personal_mix_dialog_message);
                    cVar.f41408c = C10076o.m14386p(new C11378b.d(activity.getString(R.string.ok), null));
                    C11378b.m15723e1(cVar).show(activity.m12337M(), "b");
                }
                return Unit.f64582a;
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                C25694y c25694y = (C25694y) obj2;
                Object objM31963a = C25650H.m31963a(new C3076h(c25694y.f88338a), C25650H.f88180s, interfaceC3430w);
                Object objM31963a2 = C25650H.m31963a(new C3078j(c25694y.f88339b), C25650H.f88181t, interfaceC3430w);
                Object objM31963a3 = C25650H.m31963a(new C4302p(c25694y.f88340c), C25650H.f88185x, interfaceC3430w);
                C3081m c3081m = C3081m.f9996c;
                Object objM31963a4 = C25650H.m31963a(c25694y.f88341d, C25650H.f88174m, interfaceC3430w);
                C25644B c25644b = C25644B.f88150c;
                Object objM31963a5 = C25650H.m31963a(c25694y.f88342e, C25653K.f88193a, interfaceC3430w);
                C3074f c3074f = C3074f.f9976d;
                return C10076o.m14386p(objM31963a, objM31963a2, objM31963a3, objM31963a4, objM31963a5, C25650H.m31963a(c25694y.f88343f, C25650H.f88158C, interfaceC3430w), C25650H.m31963a(new C3073e(c25694y.f88344g), C25653K.f88195c, interfaceC3430w), C25650H.m31963a(new C3072d(c25694y.f88345h), C25650H.f88182u, interfaceC3430w), C25650H.m31963a(c25694y.f88346i, C25653K.f88196d, interfaceC3430w));
        }
    }
}
