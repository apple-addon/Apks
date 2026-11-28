package p064Ck;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.p586ui.modal.C15438i1;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p007A7.C0089b;
import p089E1.C0953M;
import p262M9.C3671p;
import p402T4.RunnableC6284C;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p850r9.C22934d;

/* JADX INFO: renamed from: Ck.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0701l0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2373b;

    public /* synthetic */ C0701l0(Object obj, int i10) {
        this.f2372a = i10;
        this.f2373b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Long l;
        int i10 = 1;
        Object obj2 = this.f2373b;
        switch (this.f2372a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9344L1(Float.intBitsToFloat((int) (((C0713r0) obj2).f2235t.m3481d().f22019a >> 32)));
                return Unit.f64582a;
            case 1:
                Throwable th2 = (Throwable) obj;
                EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) obj2;
                editorialGroupingViewFragment.f44480h = null;
                if (th2 == null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC6284C(editorialGroupingViewFragment, i10));
                } else {
                    th2.toString();
                }
                return Unit.f64582a;
            case 2:
                C22934d c22934d = (C22934d) obj;
                Error error = c22934d.f76600a;
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                System.identityHashCode(manageCollaboratorsFragment.m15497d1().getEndCollabLiveData());
                Objects.toString(error);
                Loader loader = manageCollaboratorsFragment.f39963d;
                if (loader != null) {
                    loader.m16160b();
                }
                Error error2 = c22934d.f76600a;
                if (error2 != null || (l = c22934d.f76601b) == null || l.longValue() <= 0) {
                    Objects.toString(error2);
                } else {
                    ManageCollabViewModel manageCollabViewModelM15497d1 = manageCollaboratorsFragment.m15497d1();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("endCollab", true);
                    bundle.putLong("collab_new_PID", l.longValue());
                    manageCollabViewModelM15497d1.setResultBundle(bundle);
                    ExtensionsKt.m19317w(manageCollaboratorsFragment);
                }
                return Unit.f64582a;
            case 3:
                C0089b label = (C0089b) obj;
                C19981l.m26525g(label, "label");
                Bundle bundle2 = new Bundle();
                bundle2.putString("adamId", label.f316a);
                bundle2.putInt("intent_key_content_type", 45);
                C3671p.m5699p(C0953M.m1666g((AlbumPageFragment) obj2), R.id.curator_label_fragment, bundle2, null, null, 12);
                return Unit.f64582a;
            case 4:
                StoreListener.C15522b signInData = (StoreListener.C15522b) obj;
                C19981l.m26525g(signInData, "signInData");
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                Objects.toString(storePageFragment);
                storePageFragment.mo15664A1().setUserName(null);
                storePageFragment.mo15664A1().setPassword(null);
                return Unit.f64582a;
            case 5:
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            case 6:
                String description = (String) obj;
                C19981l.m26525g(description, "description");
                C15438i1 c15438i1 = new C15438i1(description);
                int i11 = CuratorLabelFragment.f48844c;
                ((CuratorLabelFragment) obj2).showModalBottomSheet(c15438i1);
                return Unit.f64582a;
            default:
                return PageViewContext.C159881.handleAuthentication$lambda$1((PageViewContext) obj2, (PageViewState) obj);
        }
    }
}
