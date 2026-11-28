package p035bb;

import Nj.C1699g;
import Nj.Y;
import Xj.b;
import Xj.c;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.C;
import androidx.lifecycle.C2925x;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.library.a;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.fragment.a2;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.social.lightidentity.a.b;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.l;
import p338q8.AbstractC5942i7;
import p338q8.AbstractC6131tb;
import p338q8.R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35600b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f35599a = i10;
        this.f35600b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object obj = this.f35600b;
        switch (this.f35599a) {
            case 0:
                MediaLibrary mediaLibraryD0 = a.d0();
                boolean zIsReady = mediaLibraryD0 != null ? ((a) mediaLibraryD0).isReady() : false;
                com.apple.android.music.social.lightidentity.a aVar = (com.apple.android.music.social.lightidentity.a) obj;
                aVar.showLoader(zIsReady);
                B b10 = new B();
                AbstractC5942i7 abstractC5942i7 = aVar.f50289b;
                if (abstractC5942i7 != null) {
                    CustomEditText customEditText = abstractC5942i7.f72597d0;
                    String strValueOf = String.valueOf(customEditText != null ? customEditText.getText() : null);
                    b10.f62965a = !strValueOf.equals(aVar.f1().getUserName());
                    aVar.f1().setUserName(strValueOf);
                }
                if (!zIsReady) {
                    r.u0(aVar.getActivity());
                    return;
                }
                if (aVar.f50290c) {
                    AbstractC5942i7 abstractC5942i8 = aVar.f50289b;
                    if ((abstractC5942i8 != null ? abstractC5942i8.f72601h0 : null) != null) {
                        JoinSocialSessionModel joinSocialSessionModelF1 = aVar.f1();
                        AbstractC5942i7 abstractC5942i9 = aVar.f50289b;
                        String str = abstractC5942i9 != null ? abstractC5942i9.f72601h0 : null;
                        l.d(str);
                        joinSocialSessionModelF1.updateProfileImage(str);
                        return;
                    }
                }
                C viewLifecycleOwner = aVar.getViewLifecycleOwner();
                l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C2925x c2925xG = E.a.g(viewLifecycleOwner);
                c cVar = Y.f13596a;
                C1699g.c(c2925xG, b.f26480b, null, aVar.new b(b10, null), 2);
                return;
            case 1:
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                PlaylistPageController playlistPageController = playlistFragment.f38940g;
                if (playlistPageController == null) {
                    l.m("playlistPageController");
                    throw null;
                }
                Animator animatorAnimateHeader$default = PlaylistPageController.animateHeader$default(playlistPageController, false, 0L, null, 6, null);
                AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
                if (abstractC6131tb == null) {
                    l.m("mBinding");
                    throw null;
                }
                R1 uberSearchFilter = abstractC6131tb.f73573i0;
                l.f(uberSearchFilter, "uberSearchFilter");
                playlistFragment.D1(uberSearchFilter);
                int iB = playlistFragment.z1().b();
                if (animatorAnimateHeader$default != null) {
                    animatorAnimateHeader$default.addListener(new a2(playlistFragment, iB));
                    return;
                }
                AbstractC6131tb abstractC6131tb2 = playlistFragment.f38934d;
                if (abstractC6131tb2 != null) {
                    abstractC6131tb2.f73573i0.f30564d.setBackgroundColor(iB);
                    return;
                } else {
                    l.m("mBinding");
                    throw null;
                }
            case 2:
                String str2 = NewPlayerQueueViewFragment.f46482J0;
                e1 e1Var = ((NewPlayerQueueViewFragment) obj).f46816a;
                Context context = view.getContext();
                e1Var.getClass();
                e1.M0(context);
                return;
            default:
                AlbumPageController.setupPlaybackButtonListeners$lambda$53((AlbumPageController) obj, view);
                return;
        }
    }
}
