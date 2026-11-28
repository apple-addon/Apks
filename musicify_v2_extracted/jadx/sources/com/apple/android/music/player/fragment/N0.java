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
import com.apple.android.music.player.g1;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;
import p338q8.AbstractC5995la;
import p338q8.Xf;
import p338q8.Z4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f46476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Xf f46478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f46479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f46480f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends PlayerSongViewFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextureView f46481a;

        public a(PlayerSongViewFragment playerSongViewFragment) {
            Xf xfP1;
            Z4 z10 = playerSongViewFragment.f46703o0;
            this.f46481a = (z10 == null || (xfP1 = PlayerSongViewFragment.P1(z10)) == null) ? null : xfP1.f71592b0;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            g1.b(this.f46481a);
            if (animation != null) {
                animation.setAnimationListener(null);
            }
        }
    }

    public N0(boolean z10, PlayerSongViewFragment playerSongViewFragment, Xf xf2, float f10, kotlin.jvm.internal.B b10) {
        this.f46476b = z10;
        this.f46477c = playerSongViewFragment;
        this.f46478d = xf2;
        this.f46479e = f10;
        this.f46480f = b10;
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
    public final void a() {
        Z4 z10;
        ViewSwitcher viewSwitcher;
        View view;
        ViewSwitcher viewSwitcher2;
        ViewSwitcher viewSwitcher3;
        Animation outAnimation;
        if (this.f46475a) {
            String str = PlayerSongViewFragment.f46687t0;
            return;
        }
        this.f46475a = true;
        PlayerSongViewFragment playerSongViewFragment = this.f46477c;
        Float fValueOf = null;
        if (this.f46476b) {
            String str2 = PlayerSongViewFragment.f46687t0;
            Z4 z11 = playerSongViewFragment.f46703o0;
            if (z11 != null && (viewSwitcher3 = z11.f71693d0) != null && (outAnimation = viewSwitcher3.getOutAnimation()) != null) {
                outAnimation.setAnimationListener(new a(playerSongViewFragment));
            }
            Z4 z12 = playerSongViewFragment.f46703o0;
            if (z12 != null && (viewSwitcher2 = z12.f71693d0) != null) {
                viewSwitcher2.showNext();
            }
            Xf xf2 = this.f46478d;
            if (xf2 != null && (view = xf2.f30564d) != null) {
                fValueOf = Float.valueOf(view.getAlpha());
            }
            if (kotlin.jvm.internal.l.b(fValueOf, 0.0f)) {
                xf2.f30564d.setAlpha(1.0f);
                return;
            }
            return;
        }
        if (g1.d(playerSongViewFragment.f46818c, this.f46479e, EditorialVideo.Flavor.DETAIL_TALL) == null) {
            String str3 = PlayerSongViewFragment.f46687t0;
            return;
        }
        String str4 = PlayerSongViewFragment.f46687t0;
        boolean z13 = this.f46480f.f62965a;
        Animator animator = playerSongViewFragment.f46705q0;
        if (animator != null) {
            animator.cancel();
        }
        if (playerSongViewFragment.isHidden() || !playerSongViewFragment.h1(3)) {
            if (!playerSongViewFragment.isHidden() && (z10 = playerSongViewFragment.f46703o0) != null && (viewSwitcher = z10.f71693d0) != null) {
                viewSwitcher.setAlpha(1.0f);
            }
            AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
            if (abstractC5995la == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            abstractC5995la.f72886g0.setAlpha(0.0f);
            if (z13) {
                com.apple.android.music.player.E0 e10 = playerSongViewFragment.f46691c0;
                AbstractC5995la abstractC5995la2 = playerSongViewFragment.f46690b0;
                if (abstractC5995la2 != null) {
                    playerSongViewFragment.F1(e10, abstractC5995la2.f72878Y, playerSongViewFragment.f46818c);
                    return;
                } else {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
            }
            return;
        }
        Z4 z14 = playerSongViewFragment.f46703o0;
        ViewSwitcher viewSwitcher4 = z14 != null ? z14.f71693d0 : null;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewSwitcher4, (Property<ViewSwitcher, Float>) property, 1.0f);
        objectAnimatorOfFloat.setDuration(playerSongViewFragment.getResources().getInteger(R.integer.config_longAnimTime));
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        AbstractC5995la abstractC5995la3 = playerSongViewFragment.f46690b0;
        if (abstractC5995la3 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(abstractC5995la3.f72886g0, (Property<MaterialCardView, Float>) property, 0.0f);
        objectAnimatorOfFloat2.setDuration(playerSongViewFragment.getResources().getInteger(R.integer.config_mediumAnimTime));
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        if (z13) {
            objectAnimatorOfFloat2.addListener(new F0(playerSongViewFragment));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new E0(playerSongViewFragment));
        animatorSet.start();
    }

    @Override // p308oi.a
    public final /* bridge */ /* synthetic */ Unit invoke() {
        a();
        return Unit.f62964a;
    }
}
