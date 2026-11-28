package com.apple.android.music.player;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.RomanLiteralUtils;
import com.apple.android.music.model.Song;
import java.util.Objects;
import p338q8.InterfaceC5979kb;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 extends W2 implements InterfaceC5979kb {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DecelerateInterpolator f45950d = new DecelerateInterpolator(1.2f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView.f f45951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e1 f45952c;

    public E0(RecyclerView.f fVar, e1 e1Var) {
        this.f45951b = fVar;
        this.f45952c = e1Var;
    }

    @Override // p338q8.W2
    public final void C(ImageView imageView, CollectionItemView collectionItemView, boolean z10) {
        RecyclerView.f fVar = this.f45951b;
        if ((fVar instanceof p100ea.a) && ((p100ea.a) fVar).f57195k) {
            imageView.setImageResource(R.drawable.actionitemhandle);
        } else {
            imageView.setImageDrawable(null);
        }
    }

    public final void P(View view, int i10, boolean z10) {
        float f10;
        if (view.getAnimation() != null) {
            view.getAnimation().cancel();
        }
        CardView cardView = (CardView) view.findViewById(R.id.fullplayerSongImage);
        if (cardView == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.artwork_image);
        if (viewFindViewById != null) {
            viewFindViewById.getVisibility();
        }
        Integer num = (Integer) view.getTag(R.id.prev_playback_state);
        Boolean bool = (Boolean) view.getTag(R.id.prev_playback_seeking);
        if (num == null || bool == null || num.intValue() != i10 || bool.booleanValue() != z10) {
            view.setTag(R.id.prev_playback_state, Integer.valueOf(i10));
            view.setTag(R.id.prev_playback_seeking, Boolean.valueOf(z10));
            float scaleX = view.getScaleX();
            float scaleY = view.getScaleY();
            float cardElevation = cardView.getCardElevation();
            float dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.player_image_shadow_elevation);
            if (i10 == 2) {
                dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.player_image_shadow_elevation_paused);
                f10 = 0.85f;
            } else {
                f10 = z10 ? 0.95f : 1.0f;
            }
            if (!view.isAttachedToWindow() || !view.isShown() || !view.isLaidOut()) {
                view.setScaleX(f10);
                view.setScaleY(f10);
                cardView.setCardElevation(dimensionPixelSize);
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, scaleX, f10);
            ObjectAnimator duration = objectAnimatorOfFloat.setDuration(300L);
            DecelerateInterpolator decelerateInterpolator = f45950d;
            duration.setInterpolator(decelerateInterpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, scaleY, f10);
            objectAnimatorOfFloat2.setDuration(300L).setInterpolator(decelerateInterpolator);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cardView, "cardElevation", cardElevation, dimensionPixelSize);
            objectAnimatorOfFloat3.setDuration(300L).setInterpolator(decelerateInterpolator);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    public final void Q(ImageView imageView, Y0 y10, PlaybackItem playbackItem, CollectionItemView collectionItemView) {
        boolean z10;
        boolean z11 = false;
        int contentType = playbackItem != null ? playbackItem.getContentType() : 0;
        int contentType2 = collectionItemView != null ? collectionItemView.getContentType() : 0;
        int i10 = y10.f46306c;
        if (playbackItem != null) {
            playbackItem.getCollectionName();
            playbackItem.isLiveRadio();
        }
        if (collectionItemView != null) {
            collectionItemView.getNameRaw();
            if (collectionItemView instanceof RadioStation) {
                RadioStation radioStation = (RadioStation) collectionItemView;
                if (radioStation.getStreamType() == RadioStation.StreamType.Other) {
                    radioStation.isLiveRadio();
                    Objects.toString(radioStation.getStreamType());
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (i10 > 300 && (contentType == 30 || contentType == 27 || contentType == 14 || contentType == 42 || (contentType2 == 9 && !y10.f46304a && !z10))) {
            z11 = true;
        }
        if (imageView.getId() == R.id.previous_rewind) {
            if (z11) {
                imageView.setImageResource(R.drawable.ic_nowplaying_back30);
                imageView.setContentDescription(imageView.getContext().getString(R.string.ax_backwards_30));
                imageView.setEnabled(true);
                return;
            } else {
                imageView.setImageResource(R.drawable.ic_nowplaying_rewind);
                imageView.setContentDescription(imageView.getContext().getString(R.string.upnext_button_previous_track));
                imageView.setEnabled(y10.f46308e);
                return;
            }
        }
        if (imageView.getId() == R.id.next_fast_forward) {
            if (z11) {
                imageView.setImageResource(R.drawable.ic_nowplaying_forward30);
                imageView.setContentDescription(imageView.getContext().getString(R.string.ax_forward_30));
                imageView.setEnabled(true);
                return;
            } else {
                imageView.setImageResource(R.drawable.ic_nowplaying_fforward);
                imageView.setContentDescription(imageView.getContext().getString(R.string.upnext_button_next_track));
                imageView.setEnabled(y10.f46309f);
                return;
            }
        }
        if (imageView.getId() == R.id.mini_player_next_btn) {
            if (z11) {
                imageView.setImageResource(R.drawable.ic_nowplaying_mp_fforward30);
                imageView.setContentDescription(imageView.getContext().getString(R.string.ax_forward_30));
                imageView.setEnabled(true);
                return;
            } else {
                imageView.setImageResource(R.drawable.ic_nowplaying_mp_fforward);
                imageView.setContentDescription(imageView.getContext().getString(R.string.upnext_button_next_track));
                imageView.setEnabled(y10.f46309f);
                return;
            }
        }
        if (imageView.getId() == R.id.mini_player_back_btn) {
            if (z11) {
                imageView.setImageResource(R.drawable.ic_nowplaying_mp_rewind30);
                imageView.setContentDescription(imageView.getContext().getString(R.string.ax_backwards_30));
                imageView.setEnabled(true);
            } else {
                imageView.setImageResource(R.drawable.ic_nowplaying_mp_rewind);
                imageView.setContentDescription(imageView.getContext().getString(R.string.upnext_button_previous_track));
                imageView.setEnabled(y10.f46308e);
            }
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void c(CustomTextView view, CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof Song)) {
            super.c(view, collectionItemView);
            return;
        }
        if (collectionItemView.getWorkName() == null) {
            String title = collectionItemView.getTitle();
            boolean zIsExplicit = collectionItemView.isExplicit();
            com.apple.android.music.utils.i1 i1Var = com.apple.android.music.utils.i1.f51301b;
            kotlin.jvm.internal.l.g(view, "view");
            com.apple.android.music.utils.i1.s(view, title, zIsExplicit);
            p338q8.G0.t(view, collectionItemView);
            return;
        }
        if (collectionItemView.getShowWorkAsDisplayName() == 0) {
            if (collectionItemView.getMovementName() == null) {
                view.setText(collectionItemView.getTitle());
                return;
            } else {
                view.setText(collectionItemView.getWorkName().concat(": ").concat(collectionItemView.getMovementName()));
                return;
            }
        }
        if (collectionItemView.getMovementName() != null) {
            view.setText(RomanLiteralUtils.getRomanLiteral(collectionItemView.getMovementNumber()) + ". " + collectionItemView.getMovementName());
            return;
        }
        String title2 = collectionItemView.getTitle();
        boolean zIsExplicit2 = collectionItemView.isExplicit();
        com.apple.android.music.utils.i1 i1Var2 = com.apple.android.music.utils.i1.f51301b;
        kotlin.jvm.internal.l.g(view, "view");
        com.apple.android.music.utils.i1.s(view, title2, zIsExplicit2);
        p338q8.G0.t(view, collectionItemView);
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final com.apple.android.music.common.R0 f(Context context, Z6.f fVar) {
        return this.f45952c;
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        if (view.getId() == R.id.header_section_a_container) {
            float dimension = (int) view.getContext().getResources().getDimension(R.dimen.default_padding);
            super.u(view, dimension, dimension, collectionItemView, i10);
        } else if (view.getId() == R.id.title_text_wrapper) {
            super.u(view, 0.0f, 0.0f, collectionItemView, i10);
        }
    }

    @Override // p338q8.W2, androidx.databinding.f
    public final InterfaceC5979kb o() {
        return this;
    }
}
