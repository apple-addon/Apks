package p128Fj;

import android.webkit.WebView;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.p586ui.fragment.WebViewFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0973h;
import p149Gj.C1710a;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p660gk.C18831z;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p807p0.C21335g0;
import p985z1.AbstractC25684o;
import p985z1.C25650H;
import p985z1.C25660S;
import p985z1.C25664W;

/* JADX INFO: renamed from: Fj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1466o implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4520a;

    public /* synthetic */ C1466o(int i10) {
        this.f4520a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f4520a) {
            case 0:
                Iterable it = (Iterable) obj;
                C19981l.m26525g(it, "it");
                return it.iterator();
            case 1:
                return Unit.f64582a;
            case 2:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$28(((Boolean) obj).booleanValue());
            case 3:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            case 4:
                WebView it2 = (WebView) obj;
                int i10 = WebViewFragment.f52016a;
                C19981l.m26525g(it2, "it");
                it2.destroy();
                return Unit.f64582a;
            case 5:
                C21335g0 c21335g0 = (C21335g0) obj;
                Integer numM28093b = c21335g0.m28093b();
                if (numM28093b == null) {
                    return null;
                }
                int iIntValue = numM28093b.intValue();
                long j10 = c21335g0.f69312f;
                int i11 = C25664W.f88246c;
                return new C0973h(((int) (j10 & 4294967295L)) - iIntValue, 0);
            case 6:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                int i12 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 7:
                ((Boolean) obj).booleanValue();
                int i13 = InternalDebugSettingsFragment.f50743l0;
                return Unit.f64582a;
            case 8:
                return CommerceAuthenticateTask.perform$lambda$2((AuthenticateResult) obj);
            case 9:
                return ((AMSAnyImpl) obj).wrap();
            case 10:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$4$lambda$3$lambda$2((C18831z) obj);
            case 11:
                String it3 = (String) obj;
                C19981l.m26525g(it3, "it");
                return "{\"id\":\"" + it3 + "\",\"type\":\"library-playlists\"}";
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                String str = obj2 != null ? (String) obj2 : null;
                C19981l.m26522d(str);
                Object obj3 = list.get(1);
                return new AbstractC25684o.a(str, (C19981l.m26521c(obj3, Boolean.FALSE) || obj3 == null) ? null : (C25660S) ((InterfaceC21233l) C25650H.f88171j.f11483b).invoke(obj3), null);
        }
    }
}
