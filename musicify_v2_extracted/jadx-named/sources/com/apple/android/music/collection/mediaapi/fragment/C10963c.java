package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p546a7.ViewOnClickListenerC8435h;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10963c implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40270a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f40271b;

    public /* synthetic */ C10963c(BaseActivityFragment baseActivityFragment, int i10) {
        this.f40270a = i10;
        this.f40271b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        int i10 = 1;
        BaseActivityFragment baseActivityFragment = this.f40271b;
        switch (this.f40270a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$5((AddMusicPickerSheetFragment) baseActivityFragment, (List) obj);
                break;
            case 1:
                C11155i it = (C11155i) obj;
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                C19981l.m26525g(it, "it");
                Objects.toString(it.f40798a);
                PlaylistFragment playlistFragment = (PlaylistFragment) baseActivityFragment;
                if (playlistFragment.getF39480e().isShown()) {
                    playlistFragment.getF39480e().m16160b();
                }
                EnumC11154h enumC11154hM15597a = it.m15597a();
                switch (enumC11154hM15597a == null ? -1 : PlaylistFragment.C10895b.f40119a[enumC11154hM15597a.ordinal()]) {
                    case 1:
                        if (playlistFragment.getContext() instanceof BaseActivity) {
                            Context context = playlistFragment.getContext();
                            C19981l.m26523e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
                            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = ((BaseActivity) context).m12337M().m12158E("b");
                            C11378b c11378b = componentCallbacksC9028oM12158E instanceof C11378b ? (C11378b) componentCallbacksC9028oM12158E : null;
                            if (c11378b != null) {
                                c11378b.dismissAllowingStateLoss();
                            }
                            C11378b.c cVar = new C11378b.c();
                            cVar.f41406a = playlistFragment.getString(R.string.personal_mix_error_dialog_title);
                            cVar.f41407b = playlistFragment.getString(R.string.no_personal_mix_dialog_message);
                            cVar.f41409d = false;
                            cVar.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), new ViewOnClickListenerC8435h(playlistFragment, i10)));
                            playlistFragment.showCommonDialog(cVar);
                        }
                        break;
                    case 2:
                        C11931r.m16059u0(playlistFragment.requireActivity());
                        break;
                    case 3:
                        playlistFragment.showUpsell();
                        break;
                    case 4:
                        if (playlistFragment.isAdded()) {
                            C0953M.m1666g(playlistFragment).m6721f();
                        }
                        break;
                    case 5:
                        playlistFragment.showResponseErrorPage(true);
                        break;
                    case 6:
                        C11378b.c cVar2 = new C11378b.c();
                        cVar2.f41406a = playlistFragment.getString(R.string.collab_error_title_maxusers);
                        cVar2.f41407b = playlistFragment.getString(R.string.collab_error_message_maxusers);
                        cVar2.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar2);
                        break;
                    case 7:
                        C11378b.c cVar3 = new C11378b.c();
                        cVar3.f41406a = playlistFragment.getString(R.string.collab_error_title_max_pending);
                        cVar3.f41407b = playlistFragment.getString(R.string.collab_error_message_max_pending);
                        cVar3.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar3);
                        break;
                    case 8:
                        C11378b.c cVar4 = new C11378b.c();
                        cVar4.f41406a = playlistFragment.getString(R.string.collab_error_title_invite_expiry);
                        cVar4.f41407b = playlistFragment.getString(R.string.collab_error_message_invite_expiry);
                        cVar4.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar4);
                        break;
                    case 9:
                        C11378b.c cVar5 = new C11378b.c();
                        cVar5.f41406a = playlistFragment.getString(R.string.collab_error_title_unavailable);
                        cVar5.f41407b = playlistFragment.getString(R.string.collab_error_message_unavailable);
                        cVar5.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar5);
                        break;
                    case 10:
                        C11378b.c cVar6 = new C11378b.c();
                        cVar6.f41406a = playlistFragment.getString(R.string.collab_error_title_generic_joincollab);
                        cVar6.f41407b = playlistFragment.getString(R.string.collab_error_message_generic_joincollab);
                        cVar6.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar6);
                        break;
                    case 11:
                        C11378b.c cVar7 = new C11378b.c();
                        cVar7.f41406a = playlistFragment.getString(R.string.collab_error_title_u13);
                        cVar7.f41407b = playlistFragment.getString(R.string.collab_error_message_u13);
                        cVar7.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.ok), null));
                        playlistFragment.showCommonDialog(cVar7);
                        break;
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) baseActivityFragment;
                if (libraryDetailsPageFragment.f45039h0.getVisibility() != 0) {
                    libraryDetailsPageFragment.f45039h0.setVisibility(0);
                }
                if (libraryDetailsPageFragment.f45036e0.isArtistDetailPage()) {
                    if (bool.booleanValue()) {
                        if (libraryDetailsPageFragment.f45043l0.getVisibility() != 0) {
                            libraryDetailsPageFragment.f45043l0.setVisibility(0);
                        }
                        if (libraryDetailsPageFragment.f45042k0.getVisibility() != 8) {
                            libraryDetailsPageFragment.f45042k0.setVisibility(8);
                        }
                        if (libraryDetailsPageFragment.f45022L.getVisibility() != 8) {
                            libraryDetailsPageFragment.f45022L.setVisibility(8);
                        }
                    } else {
                        if (libraryDetailsPageFragment.f45043l0.getVisibility() != 8) {
                            libraryDetailsPageFragment.f45043l0.setVisibility(8);
                        }
                        if (libraryDetailsPageFragment.f45022L.getVisibility() != 0) {
                            libraryDetailsPageFragment.f45022L.setVisibility(0);
                        }
                        if (libraryDetailsPageFragment.f45042k0.getVisibility() != 0) {
                            libraryDetailsPageFragment.f45042k0.setVisibility(0);
                        }
                    }
                    ViewGroup.LayoutParams layoutParams = libraryDetailsPageFragment.f45046o0.f75156i0.getLayoutParams();
                    layoutParams.height = -2;
                    libraryDetailsPageFragment.f45046o0.f75156i0.setLayoutParams(layoutParams);
                    break;
                }
                break;
        }
    }
}
