package p064Ck;

import androidx.fragment.app.ActivityC9033t;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.C14262w;
import com.apple.android.music.radio2.C14263x;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p335Q.C4700b;
import p335Q.InterfaceC4709k;
import p364R7.C5034a;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0690g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2322a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2323b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2324c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f2325d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f2326e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f2327f;

    public /* synthetic */ C0690g(InterfaceC4052G interfaceC4052G, InterfaceC4709k interfaceC4709k, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f2323b = interfaceC21222a;
        this.f2324c = interfaceC25623t0;
        this.f2326e = interfaceC4052G;
        this.f2327f = interfaceC4709k;
        this.f2325d = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        NavHostFragment navHostFragmentMo5700b;
        Object obj = this.f2324c;
        Object obj2 = this.f2326e;
        Object obj3 = this.f2325d;
        Object obj4 = this.f2327f;
        Object obj5 = this.f2323b;
        switch (this.f2322a) {
            case 0:
                C4700b c4700b = (C4700b) ((InterfaceC25623t0) obj).getValue();
                if (c4700b != null) {
                    C4101g.m6221c((InterfaceC4052G) obj2, null, null, new C0694i.b((InterfaceC4709k) obj4, c4700b, null), 3);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj3;
                if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                    ((InterfaceC21222a) obj5).invoke();
                }
                interfaceC25623t0.setValue(Boolean.FALSE);
                break;
            default:
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                C14262w c14262w = (C14262w) obj5;
                c14262w.removeErrorPage();
                ActivityC9033t activity = c14262w.getActivity();
                MainContentActivity mainContentActivity = activity instanceof MainContentActivity ? (MainContentActivity) activity : null;
                C5034a c5034a = C19981l.m26521c((mainContentActivity == null || (navHostFragmentMo5700b = mainContentActivity.mo5700b()) == null) ? null : navHostFragmentMo5700b.getTag(), "RADIO") ? (C5034a) obj4 : null;
                RadioEpoxyController radioEpoxyController = c14262w.f49536h;
                if (radioEpoxyController != null) {
                    radioEpoxyController.addModelBuildListener(new C14263x(c14262w));
                }
                RadioEpoxyController radioEpoxyController2 = c14262w.f49536h;
                if (radioEpoxyController2 != null) {
                    radioEpoxyController2.setData((List) obj, (MediaEntity[]) obj3, (Map) obj2, c5034a);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C0690g(C14262w c14262w, List list, MediaEntity[] mediaEntityArr, Map map, C5034a c5034a) {
        this.f2323b = c14262w;
        this.f2324c = list;
        this.f2325d = mediaEntityArr;
        this.f2326e = map;
        this.f2327f = c5034a;
    }
}
