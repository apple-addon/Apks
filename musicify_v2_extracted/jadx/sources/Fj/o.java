package Fj;

import E1.C1049h;
import Gj.C1149a;
import V.C2512c;
import V.InterfaceC2532x;
import android.webkit.WebView;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.ui.fragment.WebViewFragment;
import com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTask;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import gk.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p311p0.g0;
import p507z1.AbstractC7027o;
import p507z1.H;
import p507z1.S;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4500a;

    public /* synthetic */ o(int i10) {
        this.f4500a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f4500a) {
            case 0:
                Iterable it = (Iterable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.iterator();
            case 1:
                return Unit.f62964a;
            case 2:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$28(((Boolean) obj).booleanValue());
            case 3:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        arrayList.add(cVarJ0.y0(0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 4:
                WebView it2 = (WebView) obj;
                int i10 = WebViewFragment.f50643a;
                kotlin.jvm.internal.l.g(it2, "it");
                it2.destroy();
                return Unit.f62964a;
            case 5:
                g0 g0Var = (g0) obj;
                Integer numB = g0Var.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue = numB.intValue();
                long j10 = g0Var.f67632f;
                int i11 = W.f86328c;
                return new C1049h(((int) (j10 & 4294967295L)) - iIntValue, 0);
            case 6:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i12 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
            case 7:
                ((Boolean) obj).booleanValue();
                int i13 = InternalDebugSettingsFragment.f49374l0;
                return Unit.f62964a;
            case 8:
                return CommerceAuthenticateTask.perform$lambda$2((AuthenticateResult) obj);
            case 9:
                return ((AMSAnyImpl) obj).wrap();
            case 10:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$4$lambda$3$lambda$2((z) obj);
            case 11:
                String it3 = (String) obj;
                kotlin.jvm.internal.l.g(it3, "it");
                return "{\"id\":\"" + it3 + "\",\"type\":\"library-playlists\"}";
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                String str = obj2 != null ? (String) obj2 : null;
                kotlin.jvm.internal.l.d(str);
                Object obj3 = list.get(1);
                return new AbstractC7027o.a(str, (kotlin.jvm.internal.l.c(obj3, Boolean.FALSE) || obj3 == null) ? null : (S) ((p308oi.l) H.f86256j.f11357b).invoke(obj3), null);
        }
    }
}
