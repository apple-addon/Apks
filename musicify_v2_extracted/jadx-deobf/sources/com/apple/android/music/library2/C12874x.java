package com.apple.android.music.library2;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.C14262w;
import com.apple.android.music.radio2.C14262w.d;
import com.apple.android.music.radio2.RadioEpoxyController;
import com.apple.android.music.utils.C15588t0;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0690g;
import p343Q7.C4755n;
import p364R7.C5034a;
import p829q8.AbstractC21993H4;

/* JADX INFO: renamed from: com.apple.android.music.library2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12874x implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45528a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f45529b;

    public /* synthetic */ C12874x(BaseActivityFragment baseActivityFragment, int i10) {
        this.f45528a = i10;
        this.f45529b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        RadioEpoxyController radioEpoxyController;
        BaseActivityFragment baseActivityFragment = this.f45529b;
        switch (this.f45528a) {
            case 0:
                LibraryState newState = (LibraryState) obj;
                int i10 = LibraryTabbedContentFragment.f45366W;
                C19981l.m26525g(newState, "newState");
                int i11 = LibraryTabbedContentFragment.C12808a.f45387a[newState.ordinal()];
                if (i11 == 1 || i11 == 2) {
                    LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) baseActivityFragment;
                    libraryTabbedContentFragment.m16583l(true);
                    libraryTabbedContentFragment.setToolbarCollapseViewVisible(true);
                    libraryTabbedContentFragment.initializeToolbarCollapseViewVisible(libraryTabbedContentFragment.m16634t1());
                    boolean z10 = newState == LibraryState.LIBRARY_EDIT_CATEGORIES;
                    AbstractC21993H4 abstractC21993H4 = libraryTabbedContentFragment.f45379f;
                    if (abstractC21993H4 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    TabLayout slidingTabs = abstractC21993H4.f71793b0;
                    C19981l.m26524f(slidingTabs, "slidingTabs");
                    slidingTabs.setVisibility(z10 ? 8 : 0);
                    if (z10) {
                        AbstractC21993H4 abstractC21993H5 = libraryTabbedContentFragment.f45379f;
                        if (abstractC21993H5 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        if (abstractC21993H5.f71792a0.getAdapter() instanceof C12856f) {
                            return;
                        }
                        AbstractC21993H4 abstractC21993H6 = libraryTabbedContentFragment.f45379f;
                        if (abstractC21993H6 != null) {
                            abstractC21993H6.f71792a0.setAdapter(new C12856f(libraryTabbedContentFragment));
                            return;
                        } else {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                    }
                    AbstractC21993H4 abstractC21993H7 = libraryTabbedContentFragment.f45379f;
                    if (abstractC21993H7 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    if (abstractC21993H7.f71792a0.getAdapter() instanceof C12856f) {
                        AbstractC21993H4 abstractC21993H8 = libraryTabbedContentFragment.f45379f;
                        if (abstractC21993H8 != null) {
                            abstractC21993H8.f71792a0.setAdapter(libraryTabbedContentFragment.f45380g);
                            return;
                        } else {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            default:
                C11590T0 c11590t0 = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
                if ((enumC11592U0 == null ? -1 : C14262w.a.f49542a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(c11590t0 != null ? c11590t0.f41890a : null);
                    return;
                }
                C14262w c14262w = (C14262w) baseActivityFragment;
                C11590T0<List<EditorialElement>> value = c14262w.m17703y1().getRadioGroupingsLiveResult().getValue();
                if (value != null) {
                    C5034a c5034a = (C5034a) c11590t0.f41892c;
                    List<EditorialElement> list = value.f41892c;
                    C11590T0<MediaEntity[]> value2 = c14262w.m17703y1().getRadioRecentsLiveResult().getValue();
                    MediaEntity[] mediaEntityArr = value2 != null ? value2.f41892c : null;
                    C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value3 = c14262w.m17702x1().getSocialBadgingLiveResult().getValue();
                    c14262w.m16043t1(new C0690g(c14262w, (List) list, mediaEntityArr, (Map) (value3 != null ? (Map) value3.f41892c : null), c5034a));
                    C4755n.f15926a.getClass();
                    if (C4755n.a.m7038e(c5034a) == null || (radioEpoxyController = c14262w.f49536h) == null) {
                        return;
                    }
                    radioEpoxyController.addModelBuildListener(c14262w.new d());
                    return;
                }
                return;
        }
    }
}
