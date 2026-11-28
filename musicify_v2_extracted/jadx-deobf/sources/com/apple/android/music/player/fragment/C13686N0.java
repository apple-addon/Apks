package com.apple.android.music.player.fragment;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ViewSwitcher;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13820g1;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22275Xf;
import p829q8.AbstractC22298Z4;
import p829q8.AbstractC22519la;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13686N0 implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public boolean f47746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f47747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerSongViewFragment f47748c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC22275Xf f47749d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f47750e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19960B f47751f;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.N0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends PlayerSongViewFragment.AnimationAnimationListenerC13747a {

        /* JADX INFO: renamed from: a */
        public final TextureView f47752a;

        public a(PlayerSongViewFragment playerSongViewFragment) {
            AbstractC22275Xf abstractC22275XfM17411P1;
            AbstractC22298Z4 abstractC22298Z4 = playerSongViewFragment.f47975o0;
            this.f47752a = (abstractC22298Z4 == null || (abstractC22275XfM17411P1 = PlayerSongViewFragment.m17411P1(abstractC22298Z4)) == null) ? null : abstractC22275XfM17411P1.f73300b0;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            C13820g1.m17453b(this.f47752a);
            if (animation != null) {
                animation.setAnimationListener(null);
            }
        }
    }

    public C13686N0(boolean z10, PlayerSongViewFragment playerSongViewFragment, AbstractC22275Xf abstractC22275Xf, float f10, C19960B c19960b) {
        this.f47747b = z10;
        this.f47748c = playerSongViewFragment;
        this.f47749d = abstractC22275Xf;
        this.f47750e = f10;
        this.f47751f = c19960b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m17325a() {
        AbstractC22298Z4 abstractC22298Z4;
        ViewSwitcher viewSwitcher;
        View view;
        ViewSwitcher viewSwitcher2;
        ViewSwitcher viewSwitcher3;
        Animation outAnimation;
        if (this.f47746a) {
            String str = PlayerSongViewFragment.f47959t0;
            return;
        }
        this.f47746a = true;
        PlayerSongViewFragment playerSongViewFragment = this.f47748c;
        Float fValueOf = null;
        if (this.f47747b) {
            String str2 = PlayerSongViewFragment.f47959t0;
            AbstractC22298Z4 abstractC22298Z5 = playerSongViewFragment.f47975o0;
            if (abstractC22298Z5 != null && (viewSwitcher3 = abstractC22298Z5.f73401d0) != null && (outAnimation = viewSwitcher3.getOutAnimation()) != null) {
                outAnimation.setAnimationListener(new a(playerSongViewFragment));
            }
            AbstractC22298Z4 abstractC22298Z6 = playerSongViewFragment.f47975o0;
            if (abstractC22298Z6 != null && (viewSwitcher2 = abstractC22298Z6.f73401d0) != null) {
                viewSwitcher2.showNext();
            }
            AbstractC22275Xf abstractC22275Xf = this.f47749d;
            if (abstractC22275Xf != null && (view = abstractC22275Xf.f31017d) != null) {
                fValueOf = Float.valueOf(view.getAlpha());
            }
            if (C19981l.m26520b(fValueOf, 0.0f)) {
                abstractC22275Xf.f31017d.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (C13820g1.m17455d(playerSongViewFragment.f48090c, this.f47750e, EditorialVideo.Flavor.DETAIL_TALL) == null) {
            String str3 = PlayerSongViewFragment.f47959t0;
            return;
        }
        String str4 = PlayerSongViewFragment.f47959t0;
        boolean z10 = this.f47751f.f64583a;
        Animator animator = playerSongViewFragment.f47977q0;
        if (animator != null) {
            animator.cancel();
        }
        if (playerSongViewFragment.isHidden() || !playerSongViewFragment.m17446h1(3)) {
            if (!playerSongViewFragment.isHidden() && (abstractC22298Z4 = playerSongViewFragment.f47975o0) != null && (viewSwitcher = abstractC22298Z4.f73401d0) != null) {
                viewSwitcher.setAlpha(1.0f);
            }
            AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
            if (abstractC22519la == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            abstractC22519la.f74594g0.setAlpha(0.0f);
            if (z10) {
                C13592E0 c13592e0 = playerSongViewFragment.f47963c0;
                AbstractC22519la abstractC22519la2 = playerSongViewFragment.f47962b0;
                if (abstractC22519la2 != null) {
                    playerSongViewFragment.m17437F1(c13592e0, abstractC22519la2.f74586Y, playerSongViewFragment.f48090c);
                    return;
                } else {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
            }
            return;
        }
        AbstractC22298Z4 abstractC22298Z7 = playerSongViewFragment.f47975o0;
        ViewSwitcher viewSwitcher4 = abstractC22298Z7 != null ? abstractC22298Z7.f73401d0 : null;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewSwitcher4, (Property<ViewSwitcher, Float>) property, 1.0f);
        objectAnimatorOfFloat.setDuration(playerSongViewFragment.getResources().getInteger(R.integer.config_longAnimTime));
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        AbstractC22519la abstractC22519la3 = playerSongViewFragment.f47962b0;
        if (abstractC22519la3 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(abstractC22519la3.f74594g0, (Property<MaterialCardView, Float>) property, 0.0f);
        objectAnimatorOfFloat2.setDuration(playerSongViewFragment.getResources().getInteger(R.integer.config_mediumAnimTime));
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        if (z10) {
            objectAnimatorOfFloat2.addListener(new C13670F0(playerSongViewFragment));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new C13668E0(playerSongViewFragment));
        animatorSet.start();
    }

    @Override // p803oi.InterfaceC21222a
    public final /* bridge */ /* synthetic */ Unit invoke() {
        m17325a();
        return Unit.f64582a;
    }
}
