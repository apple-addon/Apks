package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p343Q7.C4746e;
import p408Ta.C6429s;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10938U0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40214a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40215b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40216c;

    public /* synthetic */ C10938U0(Object obj, int i10, Object obj2) {
        this.f40214a = i10;
        this.f40215b = obj;
        this.f40216c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC21222a<Unit> interfaceC21222a;
        Object obj = this.f40215b;
        Object obj2 = this.f40216c;
        switch (this.f40214a) {
            case 0:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                int integer = playlistEditFragment.getResources().getInteger(R.integer.slide_animation_duration);
                C6429s.f21652a.getClass();
                C6429s.m8670g((InterfaceC4052G) obj2, integer);
                PlaylistEditViewModel playlistEditViewModelM15517A1 = playlistEditFragment.m15517A1();
                Context contextRequireContext = playlistEditFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                playlistEditViewModelM15517A1.goToEditCoverFragment(contextRequireContext);
                playlistEditFragment.m15518D1();
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.EDIT_COVER, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f64582a;
            case 1:
                int i10 = LibraryPinsFragment.f45101Q;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj2;
                int i11 = 0;
                for (Object obj3 : (List) interfaceC25623t0.getValue()) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    MediaEntity mediaEntity = (MediaEntity) obj3;
                    mediaEntity.getTitle();
                    mediaEntity.getId();
                    i11 = i12;
                }
                ((LibraryPinsFragment) obj).m16518z1().cacheNewItemPositions((List) interfaceC25623t0.getValue());
                return Unit.f64582a;
            case 2:
                int i13 = LibraryComposeContentFragment.f45610U;
                InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) obj2;
                C4746e c4746e = (C4746e) interfaceC25623t1.getValue();
                if (c4746e != null && (interfaceC21222a = c4746e.f15900g) != null) {
                    interfaceC21222a.invoke();
                }
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                C4746e c4746e2 = (C4746e) interfaceC25623t1.getValue();
                Object obj4 = c4746e2 != null ? c4746e2.f15903j : null;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getClass();
                C13332c.m16937h(libraryComposeContentFragment, clickTargetType, clickActionType, "GetStarted", obj4, null, null, null, "mli_start", null, 512);
                ((ActionBannerViewModel) libraryComposeContentFragment.f45622g.getValue()).dismissBanner();
                return Unit.f64582a;
            default:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj2;
                return "declineFollowRequests rejected for " + ((String) obj) + " httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
        }
    }
}
