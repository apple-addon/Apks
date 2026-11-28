package Ck;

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
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.ui.modal.i1;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2374b;

    public /* synthetic */ l0(Object obj, int i10) {
        this.f2373a = i10;
        this.f2374b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Long l;
        int i10 = 1;
        Object obj2 = this.f2374b;
        switch (this.f2373a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.L1(Float.intBitsToFloat((int) (((r0) obj2).f2236t.d().f21743a >> 32)));
                return Unit.f62964a;
            case 1:
                Throwable th2 = (Throwable) obj;
                EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) obj2;
                editorialGroupingViewFragment.f43264h = null;
                if (th2 == null) {
                    new Handler(Looper.getMainLooper()).post(new T4.C(editorialGroupingViewFragment, i10));
                } else {
                    th2.toString();
                }
                return Unit.f62964a;
            case 2:
                p359r9.d dVar = (p359r9.d) obj;
                Error error = dVar.f74878a;
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                System.identityHashCode(manageCollaboratorsFragment.d1().getEndCollabLiveData());
                Objects.toString(error);
                Loader loader = manageCollaboratorsFragment.f38792d;
                if (loader != null) {
                    loader.b();
                }
                Error error2 = dVar.f74878a;
                if (error2 != null || (l = dVar.f74879b) == null || l.longValue() <= 0) {
                    Objects.toString(error2);
                } else {
                    ManageCollabViewModel manageCollabViewModelD1 = manageCollaboratorsFragment.d1();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("endCollab", true);
                    bundle.putLong("collab_new_PID", l.longValue());
                    manageCollabViewModelD1.setResultBundle(bundle);
                    ExtensionsKt.w(manageCollaboratorsFragment);
                }
                return Unit.f62964a;
            case 3:
                A7.b label = (A7.b) obj;
                kotlin.jvm.internal.l.g(label, "label");
                Bundle bundle2 = new Bundle();
                bundle2.putString("adamId", label.f353a);
                bundle2.putInt("intent_key_content_type", 45);
                M9.p.p(E1.M.g((AlbumPageFragment) obj2), R.id.curator_label_fragment, bundle2, null, null, 12);
                return Unit.f62964a;
            case 4:
                StoreListener.b signInData = (StoreListener.b) obj;
                kotlin.jvm.internal.l.g(signInData, "signInData");
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                Objects.toString(storePageFragment);
                storePageFragment.A1().setUserName(null);
                storePageFragment.A1().setPassword(null);
                return Unit.f62964a;
            case 5:
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
            case 6:
                String description = (String) obj;
                kotlin.jvm.internal.l.g(description, "description");
                i1 i1Var = new i1(description);
                int i11 = CuratorLabelFragment.f47557c;
                ((CuratorLabelFragment) obj2).showModalBottomSheet(i1Var);
                return Unit.f62964a;
            default:
                return PageViewContext.AnonymousClass1.handleAuthentication$lambda$1((PageViewContext) obj2, (PageViewState) obj);
        }
    }
}
