package I;

import Nj.C1699g;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.collection.mediaapi.fragment.C3334x1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.listennow.ListenNowUnsubscribedViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.C4075f;
import com.apple.android.music.settings2.fragment.C4076g;
import com.apple.mediaservices.amskit.bindings.CollectInfoMaps;
import com.apple.mediaservices.amskit.bindings.NativeLibraryConfig;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import org.bytedeco.javacpp.tools.InfoMap;
import p446w0.B5;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6604c;

    public /* synthetic */ F0(Object obj, int i10, Object obj2) {
        this.f6602a = i10;
        this.f6603b = obj;
        this.f6604c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f6603b;
        Object obj3 = this.f6604c;
        switch (this.f6602a) {
            case 0:
                C0 c10 = (C0) obj2;
                C0<?> c11 = (C0) obj3;
                c10.f6567j.add(c11);
                return new L0(c10, c11);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                C1699g.c((Nj.G) obj2, null, null, new C3334x1(playlistEditFragment, zBooleanValue, null), 3);
                playlistEditFragment.D1();
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHOW_ON_PROFILE, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f62964a;
            case 2:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i10 = LibraryPinsFragment.f43875Q;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                Boolean bool = (Boolean) ((InterfaceC7000t0) obj2).getValue();
                bool.booleanValue();
                ((InterfaceC7000t0) obj3).setValue(bool);
                return new LibraryPinsFragment.c();
            case 3:
                return ListenNowUnsubscribedViewModel.addSource$lambda$4((ListenNowUnsubscribedViewModel) obj2, (MutableLiveData) obj3, (MediaApiEngagementResponse) obj);
            case 4:
                U.E LazyColumn = (U.E) obj;
                int i11 = AccountSettingsSubscriptionFragment.f49278h;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                U.E.f(LazyColumn, null, com.apple.android.music.settings2.fragment.o.f49559a, 3);
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj3;
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                if (((Sa.g0) interfaceC7000t0.getValue()).f19292b.isEmpty()) {
                    Sa.d0 d0Var = ((Sa.g0) interfaceC7000t0.getValue()).f19293c;
                    if (d0Var != null) {
                        U.E.f(LazyColumn, null, new H0.h(1062087352, new C4075f(d0Var), true), 3);
                        if (d0Var.f19278f != null || !((Collection) d0Var.f19279g).isEmpty()) {
                            U.E.f(LazyColumn, null, new H0.h(-772942467, new C4076g(d0Var, accountSettingsSubscriptionFragment.f49284f), true), 3);
                        }
                        if (d0Var.f19280h != null || d0Var.f19281i != null) {
                            U.E.f(LazyColumn, null, new H0.h(1450137510, new com.apple.android.music.settings2.fragment.h(d0Var, accountSettingsSubscriptionFragment.f49285g), true), 3);
                        }
                    }
                } else {
                    U.E.f(LazyColumn, null, new H0.h(1437098918, new com.apple.android.music.settings2.fragment.j(((Sa.g0) interfaceC7000t0.getValue()).f19292b, accountSettingsSubscriptionFragment.f49283e), true), 3);
                }
                return Unit.f62964a;
            case 5:
                return NativeLibraryConfig.map$lambda$1((NativeLibraryConfig) obj2, (InfoMap) obj3, (CollectInfoMaps) obj);
            default:
                V0.V.b((X0.e) obj, (V0.U) obj2, ((B5.a) obj3).a());
                return Unit.f62964a;
        }
    }
}
