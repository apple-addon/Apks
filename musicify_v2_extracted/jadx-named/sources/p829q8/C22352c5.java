package p829q8;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import p041Bj.C0433a;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.c5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22352c5 extends AbstractC22334b5 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: q0 */
    public static final ViewDataBinding.C8869f f73696q0;

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f73697r0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f73698m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnClickListenerC6669b f73699n0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnClickListenerC6669b f73700o0;

    /* JADX INFO: renamed from: p0 */
    public long f73701p0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(17);
        f73696q0 = c8869f;
        c8869f.m11700a(0, new String[]{"layout_player_buttons"}, new int[]{8}, new int[]{R.layout.layout_player_buttons});
        c8869f.m11700a(7, new String[]{"constraint_player_media_controls"}, new int[]{9}, new int[]{R.layout.constraint_player_media_controls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73697r0 = sparseIntArray;
        sparseIntArray.put(R.id.current_player_item, 10);
        sparseIntArray.put(R.id.video_surface, 11);
        sparseIntArray.put(R.id.text_metadata_container, 12);
        sparseIntArray.put(R.id.sticky_header_clip_container, 13);
        sparseIntArray.put(R.id.sticky_header_container, 14);
        sparseIntArray.put(R.id.recycler_view_gradients, 15);
        sparseIntArray.put(R.id.queue_main_content, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22352c5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 17, f73696q0, f73697r0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[7];
        ImageView imageView = (ImageView) objArrM11671C[5];
        ImageView imageView2 = (ImageView) objArrM11671C[6];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        AbstractC22445h8 abstractC22445h8 = (AbstractC22445h8) objArrM11671C[8];
        AbstractC22647t2 abstractC22647t2 = (AbstractC22647t2) objArrM11671C[9];
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[1];
        PlayerTransitionImageView playerTransitionImageView = (PlayerTransitionImageView) objArrM11671C[2];
        super(interfaceC8877f, view, constraintLayout, frameLayout, imageView, imageView2, customTextView, customTextView2, abstractC22445h8, abstractC22647t2, materialCardView, playerTransitionImageView);
        this.f73701p0 = -1L;
        this.f73610X.setTag(null);
        this.f73611Y.setTag(null);
        this.f73612Z.setTag(null);
        this.f73613a0.setTag(null);
        this.f73614b0.setTag(null);
        this.f73615c0.setTag(null);
        AbstractC22445h8 abstractC22445h9 = this.f73616d0;
        if (abstractC22445h9 != null) {
            abstractC22445h9.f31024l = this;
        }
        AbstractC22647t2 abstractC22647t3 = this.f73617e0;
        if (abstractC22647t3 != null) {
            abstractC22647t3.f31024l = this;
        }
        this.f73618f0.setTag(null);
        this.f73619g0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73698m0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73699n0 = new ViewOnClickListenerC6669b(this, 2);
        this.f73700o0 = new ViewOnClickListenerC6669b(this, 3);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73701p0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73701p0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f73701p0 |= 8;
                }
                return true;
            }
            if (i10 != 4) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73701p0 |= 16;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73701p0 |= 4;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73701p0 |= 128;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f73701p0 |= 256;
            }
            return true;
        }
        if (i11 != 271) {
            return false;
        }
        synchronized (this) {
            this.f73701p0 |= 512;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View view2 = this.f31017d;
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f73620h0;
            CollectionItemView collectionItemView = this.f73622j0;
            PlaybackItem playbackItem = this.f73621i0;
            String str = this.f73624l0;
            if (c13655e1 != null) {
                c13655e1.m17305G0(playbackItem, collectionItemView, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 == 2) {
            C13655e1 c13655e2 = this.f73620h0;
            PlaybackItem playbackItem2 = this.f73621i0;
            if (c13655e2 != null) {
                c13655e2.m17299A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        C13655e1 c13655e3 = this.f73620h0;
        CollectionItemView collectionItemView2 = this.f73622j0;
        PlaybackItem playbackItem3 = this.f73621i0;
        if (c13655e3 != null) {
            c13655e3.m17300B0(view2.getContext(), playbackItem3, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            C13638Y0 c13638y0 = (C13638Y0) obj;
            m11695n0(0, c13638y0);
            this.f73623k0 = c13638y0;
            synchronized (this) {
                this.f73701p0 |= 1;
            }
            notifyPropertyChanged(330);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            PlaybackItem playbackItem = (PlaybackItem) obj;
            m11695n0(2, playbackItem);
            this.f73621i0 = playbackItem;
            synchronized (this) {
                this.f73701p0 |= 4;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (91 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(3, collectionItemView);
            this.f73622j0 = collectionItemView;
            synchronized (this) {
                this.f73701p0 |= 8;
            }
            notifyPropertyChanged(91);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73620h0 = (C13655e1) obj;
            synchronized (this) {
                this.f73701p0 |= 32;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (21 != i10) {
            return false;
        }
        this.f73624l0 = (String) obj;
        synchronized (this) {
            this.f73701p0 |= 64;
        }
        notifyPropertyChanged(21);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        Drawable drawable;
        String str2;
        float f10;
        boolean z10;
        int i10;
        int iM11677p;
        boolean z11;
        long j11;
        int iM11677p2;
        String title;
        boolean zIsExplicit;
        String string;
        Drawable drawableM810f;
        String artworkBGColor;
        int contentType;
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        synchronized (this) {
            j10 = this.f73701p0;
            this.f73701p0 = 0L;
        }
        C13638Y0 c13638y0 = this.f73623k0;
        PlaybackItem playbackItem = this.f73621i0;
        CollectionItemView collectionItemView = this.f73622j0;
        C13655e1 c13655e1 = this.f73620h0;
        long j12 = 1540;
        long j13 = 1028;
        String strM17298y0 = null;
        if ((1956 & j10) != 0) {
            if ((j10 & 1412) == 0 || playbackItem == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = playbackItem.isExplicit();
                title = playbackItem.getTitle();
            }
            long j14 = j10 & 1540;
            if (j14 != 0) {
                boolean z12 = (playbackItem != null ? playbackItem.getLikeState() : 0) == 2;
                if (j14 != 0) {
                    j10 |= z12 ? 1310720L : 655360L;
                }
                drawableM810f = C0433a.m810f(this.f73612Z.getContext(), z12 ? R.drawable.ic_nowplaying_favorited : R.drawable.ic_nowplaying_favorite);
                if (z12) {
                    resources2 = this.f73612Z.getResources();
                    i12 = R.string.undo_favorite_button;
                } else {
                    resources2 = this.f73612Z.getResources();
                    i12 = R.string.favorite_button;
                }
                string = resources2.getString(i12);
            } else {
                string = null;
                drawableM810f = null;
            }
            long j15 = j10 & 1028;
            if (j15 != 0) {
                if (playbackItem != null) {
                    contentType = playbackItem.getContentType();
                    artworkBGColor = playbackItem.getArtworkBGColor();
                } else {
                    artworkBGColor = null;
                    contentType = 0;
                }
                boolean zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                int iM19335o = C15493F.m19335o(artworkBGColor);
                if (j15 != 0) {
                    j10 |= zM15430a ? 4198400L : 2099200L;
                }
                int i13 = zM15430a ? 0 : 8;
                if (zM15430a) {
                    resources = this.f73613a0.getResources();
                    i11 = R.dimen.widget_padding_8;
                } else {
                    resources = this.f73613a0.getResources();
                    i11 = R.dimen.default_padding;
                }
                float dimension = resources.getDimension(i11);
                z11 = iM19335o != -1;
                if ((j10 & j13) != 0) {
                    j10 |= z11 ? 81920L : 40960L;
                }
                boolean z13 = zIsExplicit;
                str = string;
                f10 = dimension;
                iM11677p = iM19335o;
                i10 = i13;
                drawable = drawableM810f;
                z10 = z13;
                str2 = title;
            } else {
                j13 = 1028;
                drawable = drawableM810f;
                str2 = title;
                i10 = 0;
                iM11677p = 0;
                z11 = false;
                z10 = zIsExplicit;
                str = string;
                f10 = 0.0f;
            }
        } else {
            j12 = 1540;
            j13 = 1028;
            str = null;
            drawable = null;
            str2 = null;
            f10 = 0.0f;
            z10 = false;
            i10 = 0;
            iM11677p = 0;
            z11 = false;
        }
        long j16 = j10 & 1032;
        long j17 = j10 & 1060;
        if (j17 != 0 && c13655e1 != null) {
            strM17298y0 = C13655e1.m17298y0(playbackItem);
        }
        String str3 = strM17298y0;
        long j18 = j10 & j13;
        if (j18 != 0) {
            j11 = j10;
            iM11677p2 = z11 ? iM11677p : ViewDataBinding.m11677p(this.f73618f0, R.color.artwork_background_color);
            if (!z11) {
                iM11677p = ViewDataBinding.m11677p(this.f73619g0, R.color.artwork_background_color);
            }
        } else {
            j11 = j10;
            iM11677p2 = 0;
            iM11677p = 0;
        }
        if ((j11 & j12) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f73612Z.setContentDescription(str);
            }
            this.f73612Z.setImageDrawable(drawable);
        }
        if ((j11 & 1024) != 0) {
            this.f73612Z.setOnClickListener(this.f73699n0);
            this.f73613a0.setOnClickListener(this.f73700o0);
            this.f73614b0.setOnClickListener(this.f73698m0);
            this.f73619g0.setDefaultBackgroundVisible(false);
        }
        if (j18 != 0) {
            this.f73612Z.setVisibility(i10);
            C2178f.m3553e(this.f73613a0, f10);
            this.f73617e0.mo29051p0(playbackItem);
            this.f73618f0.setCardBackgroundColor(iM11677p2);
            this.f73619g0.setBackground(new ColorDrawable(iM11677p));
        }
        if (j17 != 0) {
            C2177e.m3548a(this.f73614b0, str3);
        }
        if ((j11 & 1156) != 0) {
            C2177e.m3548a(this.f73615c0, str2);
        }
        if ((j11 & 1412) != 0) {
            C22193T1.m28764b(this.f73615c0, z10, str2);
        }
        if ((j11 & 1056) != 0) {
            this.f73616d0.mo28928o0(c13655e1);
            this.f73617e0.mo29052q0(c13655e1);
        }
        if ((j11 & 1025) != 0) {
            this.f73616d0.mo28929p0(c13638y0);
            this.f73617e0.mo29058w0(c13638y0);
        }
        if (j16 != 0) {
            this.f73617e0.mo29050o0(collectionItemView);
        }
        this.f73616d0.m11692m();
        this.f73617e0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73701p0 != 0) {
                    return true;
                }
                return this.f73616d0.mo11696v() || this.f73617e0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73701p0 = 1024L;
        }
        this.f73616d0.mo11697x();
        this.f73617e0.mo11697x();
        m11684b0();
    }
}
