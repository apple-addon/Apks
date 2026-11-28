package com.apple.android.music.collection.mediaapi.fragment;

import Ta.C2393s;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.FcKind;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39040c;

    public /* synthetic */ U0(Object obj, int i10, Object obj2) {
        this.f39038a = i10;
        this.f39039b = obj;
        this.f39040c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        p308oi.a<Unit> aVar;
        Object obj = this.f39039b;
        Object obj2 = this.f39040c;
        switch (this.f39038a) {
            case 0:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                int integer = playlistEditFragment.getResources().getInteger(R.integer.slide_animation_duration);
                C2393s.f21386a.getClass();
                C2393s.g((Nj.G) obj2, integer);
                PlaylistEditViewModel playlistEditViewModelA1 = playlistEditFragment.A1();
                Context contextRequireContext = playlistEditFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                playlistEditViewModelA1.goToEditCoverFragment(contextRequireContext);
                playlistEditFragment.D1();
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.EDIT_COVER, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f62964a;
            case 1:
                int i10 = LibraryPinsFragment.f43875Q;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj2;
                int i11 = 0;
                for (Object obj3 : (List) interfaceC7000t0.getValue()) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    MediaEntity mediaEntity = (MediaEntity) obj3;
                    mediaEntity.getTitle();
                    mediaEntity.getId();
                    i11 = i12;
                }
                ((LibraryPinsFragment) obj).z1().cacheNewItemPositions((List) interfaceC7000t0.getValue());
                return Unit.f62964a;
            case 2:
                int i13 = LibraryComposeContentFragment.f44381U;
                InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) obj2;
                Q7.e eVar = (Q7.e) interfaceC7000t1.getValue();
                if (eVar != null && (aVar = eVar.f15704g) != null) {
                    aVar.invoke();
                }
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                Q7.e eVar2 = (Q7.e) interfaceC7000t1.getValue();
                Object obj4 = eVar2 != null ? eVar2.f15707j : null;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getClass();
                com.apple.android.music.metrics.c.h(libraryComposeContentFragment, clickTargetType, clickActionType, "GetStarted", obj4, null, null, null, "mli_start", null, 512);
                ((ActionBannerViewModel) libraryComposeContentFragment.f44393g.getValue()).dismissBanner();
                return Unit.f62964a;
            default:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj2;
                return "declineFollowRequests rejected for " + ((String) obj) + " httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
        }
    }
}
