package X8;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.utils.f1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import p338q8.AbstractC6131tb;
import p338q8.R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25902c;

    public /* synthetic */ F(Object obj, int i10, Object obj2) {
        this.f25900a = i10;
        this.f25901b = obj;
        this.f25902c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.f25900a) {
            case 0:
                p409u.a aVarA = new u.a.d().a();
                String url = ((Link) this.f25901b).getUrl();
                if (url != null) {
                    try {
                        Uri uri = Uri.parse(url);
                        String scheme = uri.getScheme();
                        m0 m0Var = (m0) this.f25902c;
                        if (scheme == null || scheme.length() == 0) {
                            Uri.Builder builderBuildUpon = uri.buildUpon();
                            builderBuildUpon.scheme("https");
                            aVarA.a(m0Var.f26051a, builderBuildUpon.build());
                        } else {
                            aVarA.a(m0Var.f26051a, Uri.parse(url));
                        }
                        return;
                    } catch (ActivityNotFoundException unused) {
                        return;
                    }
                }
                return;
            default:
                PlaylistFragment playlistFragment = (PlaylistFragment) this.f25901b;
                AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
                if (abstractC6131tb == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                ComposeView floatingAppBarContainer = abstractC6131tb.f73568d0;
                kotlin.jvm.internal.l.f(floatingAppBarContainer, "floatingAppBarContainer");
                floatingAppBarContainer.setVisibility(8);
                PlaylistPageController playlistPageController = playlistFragment.f38940g;
                if (playlistPageController == null) {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
                Animator animatorAnimateHeader$default = PlaylistPageController.animateHeader$default(playlistPageController, false, 0L, null, 6, null);
                int iD = f1.d(playlistFragment.getContext());
                int height = (iD - ((R1) this.f25902c).f70977X.getHeight()) / 2;
                AbstractC6131tb abstractC6131tb2 = playlistFragment.f38934d;
                if (abstractC6131tb2 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                int paddingTop = abstractC6131tb2.f73570f0.getPaddingTop();
                int i10 = (paddingTop - iD) + height;
                AbstractC6131tb abstractC6131tb3 = playlistFragment.f38934d;
                if (abstractC6131tb3 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(abstractC6131tb3.f73570f0, PlaylistFragment.f38916g0, paddingTop, i10);
                objectAnimatorOfInt.setDuration(animatorAnimateHeader$default != null ? animatorAnimateHeader$default.getDuration() : 0L);
                PlaylistPageController.INSTANCE.getClass();
                objectAnimatorOfInt.setInterpolator(PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR);
                objectAnimatorOfInt.start();
                AbstractC6131tb abstractC6131tb4 = playlistFragment.f38934d;
                if (abstractC6131tb4 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                CollapsingToolbarLayout collapseLayout = abstractC6131tb4.f73565a0;
                kotlin.jvm.internal.l.f(collapseLayout, "collapseLayout");
                ViewGroup.LayoutParams layoutParams = collapseLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
                AppBarLayout.e eVar = (AppBarLayout.e) layoutParams;
                eVar.f54257a |= 2;
                collapseLayout.setLayoutParams(eVar);
                AbstractC6131tb abstractC6131tb5 = playlistFragment.f38934d;
                if (abstractC6131tb5 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                R1 nonUberSearchFilter = abstractC6131tb5.f73569e0;
                kotlin.jvm.internal.l.f(nonUberSearchFilter, "nonUberSearchFilter");
                playlistFragment.D1(nonUberSearchFilter);
                return;
        }
    }
}
