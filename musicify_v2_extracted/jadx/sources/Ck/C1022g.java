package Ck;

import Nj.C1699g;
import androidx.fragment.app.ActivityC2871t;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1022g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2323a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2328f;

    public /* synthetic */ C1022g(Nj.G g10, Q.k kVar, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f2324b = aVar;
        this.f2325c = interfaceC7000t0;
        this.f2327e = g10;
        this.f2328f = kVar;
        this.f2326d = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        NavHostFragment navHostFragmentB;
        Object obj = this.f2325c;
        Object obj2 = this.f2327e;
        Object obj3 = this.f2326d;
        Object obj4 = this.f2328f;
        Object obj5 = this.f2324b;
        switch (this.f2323a) {
            case 0:
                Q.b bVar = (Q.b) ((InterfaceC7000t0) obj).getValue();
                if (bVar != null) {
                    C1699g.c((Nj.G) obj2, null, null, new C1024i.b((Q.k) obj4, bVar, null), 3);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj3;
                if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                    ((p308oi.a) obj5).invoke();
                }
                interfaceC7000t0.setValue(Boolean.FALSE);
                break;
            default:
                BannerTargetLocation bannerTargetLocation = com.apple.android.music.radio2.w.f48228U;
                com.apple.android.music.radio2.w wVar = (com.apple.android.music.radio2.w) obj5;
                wVar.removeErrorPage();
                ActivityC2871t activity = wVar.getActivity();
                MainContentActivity mainContentActivity = activity instanceof MainContentActivity ? (MainContentActivity) activity : null;
                R7.a aVar = kotlin.jvm.internal.l.c((mainContentActivity == null || (navHostFragmentB = mainContentActivity.b()) == null) ? null : navHostFragmentB.getTag(), "RADIO") ? (R7.a) obj4 : null;
                RadioEpoxyController radioEpoxyController = wVar.f48236h;
                if (radioEpoxyController != null) {
                    radioEpoxyController.addModelBuildListener(new com.apple.android.music.radio2.x(wVar));
                }
                RadioEpoxyController radioEpoxyController2 = wVar.f48236h;
                if (radioEpoxyController2 != null) {
                    radioEpoxyController2.setData((List) obj, (MediaEntity[]) obj3, (Map) obj2, aVar);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C1022g(com.apple.android.music.radio2.w wVar, List list, MediaEntity[] mediaEntityArr, Map map, R7.a aVar) {
        this.f2324b = wVar;
        this.f2325c = list;
        this.f2326d = mediaEntityArr;
        this.f2327e = map;
        this.f2328f = aVar;
    }
}
