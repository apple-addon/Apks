package p485X8;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22159R1;
import p829q8.AbstractC22656tb;
import p886u.C23380a;

/* JADX INFO: renamed from: X8.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7690F implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26251c;

    public /* synthetic */ ViewOnClickListenerC7690F(Object obj, int i10, Object obj2) {
        this.f26249a = i10;
        this.f26250b = obj;
        this.f26251c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.f26249a) {
            case 0:
                C23380a c23380aM29684a = new C23380a.d().m29684a();
                String url = ((Link) this.f26250b).getUrl();
                if (url != null) {
                    try {
                        Uri uri = Uri.parse(url);
                        String scheme = uri.getScheme();
                        C7735m0 c7735m0 = (C7735m0) this.f26251c;
                        if (scheme == null || scheme.length() == 0) {
                            Uri.Builder builderBuildUpon = uri.buildUpon();
                            builderBuildUpon.scheme("https");
                            c23380aM29684a.m29680a(c7735m0.f26400a, builderBuildUpon.build());
                        } else {
                            c23380aM29684a.m29680a(c7735m0.f26400a, Uri.parse(url));
                        }
                        return;
                    } catch (ActivityNotFoundException unused) {
                        return;
                    }
                }
                return;
            default:
                PlaylistFragment playlistFragment = (PlaylistFragment) this.f26250b;
                AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
                if (abstractC22656tb == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                ComposeView floatingAppBarContainer = abstractC22656tb.f75276d0;
                C19981l.m26524f(floatingAppBarContainer, "floatingAppBarContainer");
                floatingAppBarContainer.setVisibility(8);
                PlaylistPageController playlistPageController = playlistFragment.f40112g;
                if (playlistPageController == null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                Animator animatorAnimateHeader$default = PlaylistPageController.animateHeader$default(playlistPageController, false, 0L, null, 6, null);
                int iM19400d = C15557f1.m19400d(playlistFragment.getContext());
                int height = (iM19400d - ((AbstractC22159R1) this.f26251c).f72685X.getHeight()) / 2;
                AbstractC22656tb abstractC22656tb2 = playlistFragment.f40106d;
                if (abstractC22656tb2 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                int paddingTop = abstractC22656tb2.f75278f0.getPaddingTop();
                int i10 = (paddingTop - iM19400d) + height;
                AbstractC22656tb abstractC22656tb3 = playlistFragment.f40106d;
                if (abstractC22656tb3 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(abstractC22656tb3.f75278f0, PlaylistFragment.f40088g0, paddingTop, i10);
                objectAnimatorOfInt.setDuration(animatorAnimateHeader$default != null ? animatorAnimateHeader$default.getDuration() : 0L);
                PlaylistPageController.INSTANCE.getClass();
                objectAnimatorOfInt.setInterpolator(PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR);
                objectAnimatorOfInt.start();
                AbstractC22656tb abstractC22656tb4 = playlistFragment.f40106d;
                if (abstractC22656tb4 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                CollapsingToolbarLayout collapseLayout = abstractC22656tb4.f75273a0;
                C19981l.m26524f(collapseLayout, "collapseLayout");
                ViewGroup.LayoutParams layoutParams = collapseLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
                AppBarLayout.C17535e c17535e = (AppBarLayout.C17535e) layoutParams;
                c17535e.f55704a |= 2;
                collapseLayout.setLayoutParams(c17535e);
                AbstractC22656tb abstractC22656tb5 = playlistFragment.f40106d;
                if (abstractC22656tb5 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                AbstractC22159R1 nonUberSearchFilter = abstractC22656tb5.f75277e0;
                C19981l.m26524f(nonUberSearchFilter, "nonUberSearchFilter");
                playlistFragment.m15533D1(nonUberSearchFilter);
                return;
        }
    }
}
