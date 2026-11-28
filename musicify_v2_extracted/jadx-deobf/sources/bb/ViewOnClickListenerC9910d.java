package bb;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.C10958a2;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.social.lightidentity.C15221a.b;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p829q8.AbstractC22159R1;
import p829q8.AbstractC22462i7;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: bb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC9910d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36146a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36147b;

    public /* synthetic */ ViewOnClickListenerC9910d(Object obj, int i10) {
        this.f36146a = i10;
        this.f36147b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object obj = this.f36147b;
        switch (this.f36146a) {
            case 0:
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                boolean zIsReady = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).isReady() : false;
                C15221a c15221a = (C15221a) obj;
                c15221a.showLoader(zIsReady);
                C19960B c19960b = new C19960B();
                AbstractC22462i7 abstractC22462i7 = c15221a.f51660b;
                if (abstractC22462i7 != null) {
                    CustomEditText customEditText = abstractC22462i7.f74305d0;
                    String strValueOf = String.valueOf(customEditText != null ? customEditText.getText() : null);
                    c19960b.f64583a = !strValueOf.equals(c15221a.m19160f1().getUserName());
                    c15221a.m19160f1().setUserName(strValueOf);
                }
                if (!zIsReady) {
                    C11931r.m16059u0(c15221a.getActivity());
                    return;
                }
                if (c15221a.f51661c) {
                    AbstractC22462i7 abstractC22462i8 = c15221a.f51660b;
                    if ((abstractC22462i8 != null ? abstractC22462i8.f74309h0 : null) != null) {
                        JoinSocialSessionModel joinSocialSessionModelM19160f1 = c15221a.m19160f1();
                        AbstractC22462i7 abstractC22462i9 = c15221a.f51660b;
                        String str = abstractC22462i9 != null ? abstractC22462i9.f74309h0 : null;
                        C19981l.m26522d(str);
                        joinSocialSessionModelM19160f1.updateProfileImage(str);
                        return;
                    }
                }
                InterfaceC9131C viewLifecycleOwner = c15221a.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C9190x c9190xM1575g = C0911a.m1575g(viewLifecycleOwner);
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(c9190xM1575g, ExecutorC7857b.f26834b, null, c15221a.new b(c19960b, null), 2);
                return;
            case 1:
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                PlaylistPageController playlistPageController = playlistFragment.f40112g;
                if (playlistPageController == null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                Animator animatorAnimateHeader$default = PlaylistPageController.animateHeader$default(playlistPageController, false, 0L, null, 6, null);
                AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
                if (abstractC22656tb == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                AbstractC22159R1 uberSearchFilter = abstractC22656tb.f75281i0;
                C19981l.m26524f(uberSearchFilter, "uberSearchFilter");
                playlistFragment.m15533D1(uberSearchFilter);
                int iMo27126b = playlistFragment.m15549z1().mo27126b();
                if (animatorAnimateHeader$default != null) {
                    animatorAnimateHeader$default.addListener(new C10958a2(playlistFragment, iMo27126b));
                    return;
                }
                AbstractC22656tb abstractC22656tb2 = playlistFragment.f40106d;
                if (abstractC22656tb2 != null) {
                    abstractC22656tb2.f75281i0.f31017d.setBackgroundColor(iMo27126b);
                    return;
                } else {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
            case 2:
                String str2 = NewPlayerQueueViewFragment.f47753J0;
                C13655e1 c13655e1 = ((NewPlayerQueueViewFragment) obj).f48088a;
                Context context = view.getContext();
                c13655e1.getClass();
                C13655e1.m17294M0(context);
                return;
            default:
                AlbumPageController.setupPlaybackButtonListeners$lambda$53((AlbumPageController) obj, view);
                return;
        }
    }
}
