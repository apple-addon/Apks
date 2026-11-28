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
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.RomanLiteralUtils;
import com.apple.android.music.model.Song;
import com.apple.android.music.utils.C15566i1;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p524Z6.InterfaceC8239f;
import p620ea.C18261a;
import p829q8.C21972G0;
import p829q8.C22245W2;
import p829q8.InterfaceC22502kb;

/* JADX INFO: renamed from: com.apple.android.music.player.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13592E0 extends C22245W2 implements InterfaceC22502kb {

    /* JADX INFO: renamed from: d */
    public static final DecelerateInterpolator f47215d = new DecelerateInterpolator(1.2f);

    /* JADX INFO: renamed from: b */
    public final RecyclerView.AbstractC9405f f47216b;

    /* JADX INFO: renamed from: c */
    public final C13655e1 f47217c;

    public C13592E0(RecyclerView.AbstractC9405f abstractC9405f, C13655e1 c13655e1) {
        this.f47216b = abstractC9405f;
        this.f47217c = c13655e1;
    }

    @Override // p829q8.C22245W2
    /* JADX INFO: renamed from: C */
    public final void mo15906C(ImageView imageView, CollectionItemView collectionItemView, boolean z10) {
        RecyclerView.AbstractC9405f abstractC9405f = this.f47216b;
        if ((abstractC9405f instanceof C18261a) && ((C18261a) abstractC9405f).f58710k) {
            imageView.setImageResource(R.drawable.actionitemhandle);
        } else {
            imageView.setImageDrawable(null);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m17202P(View view, int i10, boolean z10) {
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
            DecelerateInterpolator decelerateInterpolator = f47215d;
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
    /* JADX INFO: renamed from: Q */
    public final void m17203Q(ImageView imageView, C13638Y0 c13638y0, PlaybackItem playbackItem, CollectionItemView collectionItemView) {
        boolean z10;
        boolean z11 = false;
        int contentType = playbackItem != null ? playbackItem.getContentType() : 0;
        int contentType2 = collectionItemView != null ? collectionItemView.getContentType() : 0;
        int i10 = c13638y0.f47576c;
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
        if (i10 > 300 && (contentType == 30 || contentType == 27 || contentType == 14 || contentType == 42 || (contentType2 == 9 && !c13638y0.f47574a && !z10))) {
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
                imageView.setEnabled(c13638y0.f47578e);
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
                imageView.setEnabled(c13638y0.f47579f);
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
                imageView.setEnabled(c13638y0.f47579f);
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
                imageView.setEnabled(c13638y0.f47578e);
            }
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: c */
    public final void mo17204c(CustomTextView view, CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof Song)) {
            super.mo17204c(view, collectionItemView);
            return;
        }
        if (collectionItemView.getWorkName() == null) {
            String title = collectionItemView.getTitle();
            boolean zIsExplicit = collectionItemView.isExplicit();
            C15566i1 c15566i1 = C15566i1.f52682b;
            C19981l.m26525g(view, "view");
            C15566i1.m19451s(view, title, zIsExplicit);
            C21972G0.m28629t(view, collectionItemView);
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
        C15566i1 c15566i2 = C15566i1.f52682b;
        C19981l.m26525g(view, "view");
        C15566i1.m19451s(view, title2, zIsExplicit2);
        C21972G0.m28629t(view, collectionItemView);
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: f */
    public final InterfaceC11571R0 mo15248f(Context context, InterfaceC8239f interfaceC8239f) {
        return this.f47217c;
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: u */
    public final void mo17205u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        if (view.getId() == R.id.header_section_a_container) {
            float dimension = (int) view.getContext().getResources().getDimension(R.dimen.default_padding);
            super.mo17205u(view, dimension, dimension, collectionItemView, i10);
        } else if (view.getId() == R.id.title_text_wrapper) {
            super.mo17205u(view, 0.0f, 0.0f, collectionItemView, i10);
        }
    }

    @Override // p829q8.C22245W2, androidx.databinding.InterfaceC8877f
    /* JADX INFO: renamed from: o */
    public final InterfaceC22502kb mo11710o() {
        return this;
    }
}
