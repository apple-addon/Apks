package p170I;

import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.collection.mediaapi.fragment.C11037x1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.listennow.ListenNowUnsubscribedViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.C14958f;
import com.apple.android.music.settings2.fragment.C14959g;
import com.apple.android.music.settings2.fragment.C14960h;
import com.apple.android.music.settings2.fragment.C14962j;
import com.apple.android.music.settings2.fragment.C14967o;
import com.apple.mediaservices.amskit.bindings.CollectInfoMaps;
import com.apple.mediaservices.amskit.bindings.NativeLibraryConfig;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.tools.InfoMap;
import p151H0.C1852h;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p388Sa.C5796d0;
import p388Sa.C5802g0;
import p418U.InterfaceC6502E;
import p438V0.AbstractC6974U;
import p438V0.C6975V;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p920w0.C23877B5;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2052F0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6667a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6668b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6669c;

    public /* synthetic */ C2052F0(Object obj, int i10, Object obj2) {
        this.f6667a = i10;
        this.f6668b = obj;
        this.f6669c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f6668b;
        Object obj3 = this.f6669c;
        switch (this.f6667a) {
            case 0:
                C2046C0 c2046c0 = (C2046C0) obj2;
                C2046C0<?> c2046c1 = (C2046C0) obj3;
                c2046c0.f6631j.add(c2046c1);
                return new C2064L0(c2046c0, c2046c1);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                C4101g.m6221c((InterfaceC4052G) obj2, null, null, new C11037x1(playlistEditFragment, zBooleanValue, null), 3);
                playlistEditFragment.m15518D1();
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHOW_ON_PROFILE, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f64582a;
            case 2:
                C25549S DisposableEffect = (C25549S) obj;
                int i10 = LibraryPinsFragment.f45101Q;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                Boolean bool = (Boolean) ((InterfaceC25623t0) obj2).getValue();
                bool.booleanValue();
                ((InterfaceC25623t0) obj3).setValue(bool);
                return new LibraryPinsFragment.C12691c();
            case 3:
                return ListenNowUnsubscribedViewModel.addSource$lambda$4((ListenNowUnsubscribedViewModel) obj2, (MutableLiveData) obj3, (MediaApiEngagementResponse) obj);
            case 4:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                int i11 = AccountSettingsSubscriptionFragment.f50647h;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                InterfaceC6502E.m8744f(LazyColumn, null, C14967o.f50930a, 3);
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj3;
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                if (((C5802g0) interfaceC25623t0.getValue()).f19539b.isEmpty()) {
                    C5796d0 c5796d0 = ((C5802g0) interfaceC25623t0.getValue()).f19540c;
                    if (c5796d0 != null) {
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1062087352, new C14958f(c5796d0), true), 3);
                        if (c5796d0.f19525f != null || !((Collection) c5796d0.f19526g).isEmpty()) {
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-772942467, new C14959g(c5796d0, accountSettingsSubscriptionFragment.f50653f), true), 3);
                        }
                        if (c5796d0.f19527h != null || c5796d0.f19528i != null) {
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1450137510, new C14960h(c5796d0, accountSettingsSubscriptionFragment.f50654g), true), 3);
                        }
                    }
                } else {
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1437098918, new C14962j(((C5802g0) interfaceC25623t0.getValue()).f19539b, accountSettingsSubscriptionFragment.f50652e), true), 3);
                }
                return Unit.f64582a;
            case 5:
                return NativeLibraryConfig.map$lambda$1((NativeLibraryConfig) obj2, (InfoMap) obj3, (CollectInfoMaps) obj);
            default:
                C6975V.m9371b((InterfaceC7568e) obj, (AbstractC6974U) obj2, ((C23877B5.a) obj3).mo9332a());
                return Unit.f64582a;
        }
    }
}
