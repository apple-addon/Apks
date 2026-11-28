package com.apple.android.music.library2;

import Ck.C1022g;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.RadioEpoxyController;
import com.apple.android.music.radio2.w.d;
import com.apple.android.music.utils.C4175t0;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p338q8.H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f44300b;

    public /* synthetic */ x(BaseActivityFragment baseActivityFragment, int i10) {
        this.f44299a = i10;
        this.f44300b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        RadioEpoxyController radioEpoxyController;
        BaseActivityFragment baseActivityFragment = this.f44300b;
        switch (this.f44299a) {
            case 0:
                LibraryState newState = (LibraryState) obj;
                int i10 = LibraryTabbedContentFragment.f44138W;
                kotlin.jvm.internal.l.g(newState, "newState");
                int i11 = LibraryTabbedContentFragment.a.f44158a[newState.ordinal()];
                if (i11 == 1 || i11 == 2) {
                    LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) baseActivityFragment;
                    libraryTabbedContentFragment.l(true);
                    libraryTabbedContentFragment.setToolbarCollapseViewVisible(true);
                    libraryTabbedContentFragment.initializeToolbarCollapseViewVisible(libraryTabbedContentFragment.t1());
                    boolean z10 = newState == LibraryState.LIBRARY_EDIT_CATEGORIES;
                    H4 h10 = libraryTabbedContentFragment.f44151f;
                    if (h10 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    TabLayout slidingTabs = h10.f70085b0;
                    kotlin.jvm.internal.l.f(slidingTabs, "slidingTabs");
                    slidingTabs.setVisibility(z10 ? 8 : 0);
                    if (z10) {
                        H4 h11 = libraryTabbedContentFragment.f44151f;
                        if (h11 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        if (h11.f70084a0.getAdapter() instanceof C3648f) {
                            return;
                        }
                        H4 h12 = libraryTabbedContentFragment.f44151f;
                        if (h12 != null) {
                            h12.f70084a0.setAdapter(new C3648f(libraryTabbedContentFragment));
                            return;
                        } else {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                    }
                    H4 h13 = libraryTabbedContentFragment.f44151f;
                    if (h13 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    if (h13.f70084a0.getAdapter() instanceof C3648f) {
                        H4 h14 = libraryTabbedContentFragment.f44151f;
                        if (h14 != null) {
                            h14.f70084a0.setAdapter(libraryTabbedContentFragment.f44152g);
                            return;
                        } else {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            default:
                T0 t9 = (T0) obj;
                BannerTargetLocation bannerTargetLocation = com.apple.android.music.radio2.w.f48228U;
                U0 u9 = t9 != null ? t9.f40702a : null;
                if ((u9 == null ? -1 : com.apple.android.music.radio2.w.a.f48241a[u9.ordinal()]) != 1) {
                    Objects.toString(t9 != null ? t9.f40702a : null);
                    return;
                }
                com.apple.android.music.radio2.w wVar = (com.apple.android.music.radio2.w) baseActivityFragment;
                T0<List<EditorialElement>> value = wVar.y1().getRadioGroupingsLiveResult().getValue();
                if (value != null) {
                    R7.a aVar = (R7.a) t9.f40704c;
                    List<EditorialElement> list = value.f40704c;
                    T0<MediaEntity[]> value2 = wVar.y1().getRadioRecentsLiveResult().getValue();
                    MediaEntity[] mediaEntityArr = value2 != null ? value2.f40704c : null;
                    T0<Map<String, List<C4175t0<String, SocialProfile>>>> value3 = wVar.x1().getSocialBadgingLiveResult().getValue();
                    wVar.t1(new C1022g(wVar, (List) list, mediaEntityArr, (Map) (value3 != null ? (Map) value3.f40704c : null), aVar));
                    Q7.n.f15730a.getClass();
                    if (Q7.n.a.e(aVar) == null || (radioEpoxyController = wVar.f48236h) == null) {
                        return;
                    }
                    radioEpoxyController.addModelBuildListener(wVar.new d());
                    return;
                }
                return;
        }
    }
}
