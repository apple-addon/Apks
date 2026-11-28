package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3270c implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f39095b;

    public /* synthetic */ C3270c(BaseActivityFragment baseActivityFragment, int i10) {
        this.f39094a = i10;
        this.f39095b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        int i10 = 1;
        BaseActivityFragment baseActivityFragment = this.f39095b;
        switch (this.f39094a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$5((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                break;
            case 1:
                com.apple.android.music.collection.mediaapi.viewmodel.i it = (com.apple.android.music.collection.mediaapi.viewmodel.i) obj;
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                kotlin.jvm.internal.l.g(it, "it");
                Objects.toString(it.f39620a);
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                if (playlistFragment.getF38316e().isShown()) {
                    playlistFragment.getF38316e().b();
                }
                com.apple.android.music.collection.mediaapi.viewmodel.h hVarA = it.a();
                switch (hVarA == null ? -1 : PlaylistFragment.b.f38946a[hVarA.ordinal()]) {
                    case 1:
                        if (playlistFragment.getContext() instanceof BaseActivity) {
                            Context context = playlistFragment.getContext();
                            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
                            ComponentCallbacksC2867o componentCallbacksC2867oE = ((BaseActivity) context).M().E("b");
                            C3368b c3368b = componentCallbacksC2867oE instanceof C3368b ? (C3368b) componentCallbacksC2867oE : null;
                            if (c3368b != null) {
                                c3368b.dismissAllowingStateLoss();
                            }
                            C3368b.c cVar = new C3368b.c();
                            cVar.f40223a = playlistFragment.getString(R.string.personal_mix_error_dialog_title);
                            cVar.f40224b = playlistFragment.getString(R.string.no_personal_mix_dialog_message);
                            cVar.f40226d = false;
                            cVar.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), new p009a7.h(playlistFragment, i10)));
                            playlistFragment.showCommonDialog(cVar);
                        }
                        break;
                    case 2:
                        com.apple.android.music.common.r.u0(playlistFragment.requireActivity());
                        break;
                    case 3:
                        playlistFragment.showUpsell();
                        break;
                    case 4:
                        if (playlistFragment.isAdded()) {
                            E1.M.g(playlistFragment).f();
                        }
                        break;
                    case 5:
                        playlistFragment.showResponseErrorPage(true);
                        break;
                    case 6:
                        C3368b.c cVar2 = new C3368b.c();
                        cVar2.f40223a = playlistFragment.getString(R.string.collab_error_title_maxusers);
                        cVar2.f40224b = playlistFragment.getString(R.string.collab_error_message_maxusers);
                        cVar2.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar2);
                        break;
                    case 7:
                        C3368b.c cVar3 = new C3368b.c();
                        cVar3.f40223a = playlistFragment.getString(R.string.collab_error_title_max_pending);
                        cVar3.f40224b = playlistFragment.getString(R.string.collab_error_message_max_pending);
                        cVar3.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar3);
                        break;
                    case 8:
                        C3368b.c cVar4 = new C3368b.c();
                        cVar4.f40223a = playlistFragment.getString(R.string.collab_error_title_invite_expiry);
                        cVar4.f40224b = playlistFragment.getString(R.string.collab_error_message_invite_expiry);
                        cVar4.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar4);
                        break;
                    case 9:
                        C3368b.c cVar5 = new C3368b.c();
                        cVar5.f40223a = playlistFragment.getString(R.string.collab_error_title_unavailable);
                        cVar5.f40224b = playlistFragment.getString(R.string.collab_error_message_unavailable);
                        cVar5.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar5);
                        break;
                    case 10:
                        C3368b.c cVar6 = new C3368b.c();
                        cVar6.f40223a = playlistFragment.getString(R.string.collab_error_title_generic_joincollab);
                        cVar6.f40224b = playlistFragment.getString(R.string.collab_error_message_generic_joincollab);
                        cVar6.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar6);
                        break;
                    case 11:
                        C3368b.c cVar7 = new C3368b.c();
                        cVar7.f40223a = playlistFragment.getString(R.string.collab_error_title_u13);
                        cVar7.f40224b = playlistFragment.getString(R.string.collab_error_message_u13);
                        cVar7.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar7);
                        break;
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                if (libraryDetailsPageFragment.f43813h0.getVisibility() != 0) {
                    libraryDetailsPageFragment.f43813h0.setVisibility(0);
                }
                if (libraryDetailsPageFragment.f43810e0.isArtistDetailPage()) {
                    if (bool.booleanValue()) {
                        if (libraryDetailsPageFragment.f43817l0.getVisibility() != 0) {
                            libraryDetailsPageFragment.f43817l0.setVisibility(0);
                        }
                        if (libraryDetailsPageFragment.f43816k0.getVisibility() != 8) {
                            libraryDetailsPageFragment.f43816k0.setVisibility(8);
                        }
                        if (libraryDetailsPageFragment.f43796L.getVisibility() != 8) {
                            libraryDetailsPageFragment.f43796L.setVisibility(8);
                        }
                    } else {
                        if (libraryDetailsPageFragment.f43817l0.getVisibility() != 8) {
                            libraryDetailsPageFragment.f43817l0.setVisibility(8);
                        }
                        if (libraryDetailsPageFragment.f43796L.getVisibility() != 0) {
                            libraryDetailsPageFragment.f43796L.setVisibility(0);
                        }
                        if (libraryDetailsPageFragment.f43816k0.getVisibility() != 0) {
                            libraryDetailsPageFragment.f43816k0.setVisibility(0);
                        }
                    }
                    ViewGroup.LayoutParams layoutParams = libraryDetailsPageFragment.f43820o0.f73448i0.getLayoutParams();
                    layoutParams.height = -2;
                    libraryDetailsPageFragment.f43820o0.f73448i0.setLayoutParams(layoutParams);
                    break;
                }
                break;
        }
    }
}
