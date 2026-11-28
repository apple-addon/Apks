package p829q8;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.VocalAttenuationControl;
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

/* JADX INFO: renamed from: q8.Y4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22281Y4 extends AbstractC22264X4 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: C0 */
    public static final ViewDataBinding.C8869f f73321C0;

    /* JADX INFO: renamed from: D0 */
    public static final SparseIntArray f73322D0;

    /* JADX INFO: renamed from: A0 */
    public final ViewOnClickListenerC6669b f73323A0;

    /* JADX INFO: renamed from: B0 */
    public long f73324B0;

    /* JADX INFO: renamed from: y0 */
    public final ViewOnClickListenerC6669b f73325y0;

    /* JADX INFO: renamed from: z0 */
    public final ViewOnClickListenerC6669b f73326z0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(23);
        f73321C0 = c8869f;
        c8869f.m11700a(0, new String[]{"bubble_tip_standard", "bubble_tip_standard"}, new int[]{9, 10}, new int[]{R.layout.bubble_tip_standard, R.layout.bubble_tip_standard});
        c8869f.m11700a(7, new String[]{"constraint_player_media_controls"}, new int[]{8}, new int[]{R.layout.constraint_player_media_controls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73322D0 = sparseIntArray;
        sparseIntArray.put(R.id.current_player_item, 11);
        sparseIntArray.put(R.id.video_surface, 12);
        sparseIntArray.put(R.id.text_metadata_container, 13);
        sparseIntArray.put(R.id.recycler_view_gradients, 14);
        sparseIntArray.put(R.id.lyrics_main_content, 15);
        sparseIntArray.put(R.id.tap_target_guideline, 16);
        sparseIntArray.put(R.id.controls_tap_target, 17);
        sparseIntArray.put(R.id.translations_button, 18);
        sparseIntArray.put(R.id.vocal_ctrl, 19);
        sparseIntArray.put(R.id.vocal_ctrl_drag_limits, 20);
        sparseIntArray.put(R.id.no_lyrics_available_message, 21);
        sparseIntArray.put(R.id.loading_progress, 22);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22281Y4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 23, f73321C0, f73322D0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[7];
        View view2 = (View) objArrM11671C[17];
        super(interfaceC8877f, view, constraintLayout, frameLayout, view2, (ImageView) objArrM11671C[5], (ImageView) objArrM11671C[6], (FrameLayout) objArrM11671C[22], (RecyclerView) objArrM11671C[15], (MaterialCardView) objArrM11671C[1], (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[21], (AbstractC22647t2) objArrM11671C[8], (AlphaGradientFrameLayout) objArrM11671C[14], (Guideline) objArrM11671C[16], (LinearLayout) objArrM11671C[13], (PlayerTransitionImageView) objArrM11671C[2], (AbstractC22192T0) objArrM11671C[10], (ImageView) objArrM11671C[18], (AbstractC22192T0) objArrM11671C[9], (TextureView) objArrM11671C[12], (VocalAttenuationControl) objArrM11671C[19], (View) objArrM11671C[20]);
        this.f73324B0 = -1L;
        this.f73206X.setTag(null);
        this.f73207Y.setTag(null);
        this.f73209a0.setTag(null);
        this.f73210b0.setTag(null);
        this.f73213e0.setTag(null);
        this.f73214f0.setTag(null);
        this.f73215g0.setTag(null);
        AbstractC22647t2 abstractC22647t2 = this.f73217i0;
        if (abstractC22647t2 != null) {
            abstractC22647t2.f31024l = this;
        }
        this.f73221m0.setTag(null);
        AbstractC22192T0 abstractC22192T0 = this.f73222n0;
        if (abstractC22192T0 != null) {
            abstractC22192T0.f31024l = this;
        }
        AbstractC22192T0 abstractC22192T1 = this.f73224p0;
        if (abstractC22192T1 != null) {
            abstractC22192T1.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.f73325y0 = new ViewOnClickListenerC6669b(this, 2);
        this.f73326z0 = new ViewOnClickListenerC6669b(this, 3);
        this.f73323A0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73324B0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73324B0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f73324B0 |= 4;
                }
                return true;
            }
            if (i11 == 441) {
                synchronized (this) {
                    this.f73324B0 |= 256;
                }
                return true;
            }
            if (i11 == 137) {
                synchronized (this) {
                    this.f73324B0 |= 512;
                }
                return true;
            }
            if (i11 != 271) {
                return false;
            }
            synchronized (this) {
                this.f73324B0 |= 1024;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73324B0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73324B0 |= 16;
            }
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73324B0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View view2 = this.f31017d;
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f73228t0;
            CollectionItemView collectionItemView = this.f73230v0;
            PlaybackItem playbackItem = this.f73229u0;
            String str = this.f73232x0;
            if (c13655e1 != null) {
                c13655e1.m17305G0(playbackItem, collectionItemView, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 == 2) {
            C13655e1 c13655e2 = this.f73228t0;
            PlaybackItem playbackItem2 = this.f73229u0;
            if (c13655e2 != null) {
                c13655e2.m17299A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        C13655e1 c13655e3 = this.f73228t0;
        CollectionItemView collectionItemView2 = this.f73230v0;
        PlaybackItem playbackItem3 = this.f73229u0;
        if (c13655e3 != null) {
            c13655e3.m17300B0(view2.getContext(), playbackItem3, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo28847r0((C13638Y0) obj);
            return true;
        }
        if (92 == i10) {
            mo28845p0((PlaybackItem) obj);
            return true;
        }
        if (91 == i10) {
            mo28844o0((CollectionItemView) obj);
            return true;
        }
        if (95 == i10) {
            mo28846q0((C13655e1) obj);
            return true;
        }
        if (21 != i10) {
            return false;
        }
        setArtistId((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        float f10;
        String str;
        String str2;
        String str3;
        int i10;
        int iM11677p;
        boolean z10;
        Drawable drawableM810f;
        boolean z11;
        long j13;
        int iM11677p2;
        float dimension;
        int i11;
        int iM19335o;
        boolean z12;
        String artistName;
        boolean zIsExplicit;
        String title;
        Resources resources;
        int i12;
        int contentType;
        String artworkBGColor;
        synchronized (this) {
            j10 = this.f73324B0;
            this.f73324B0 = 0L;
        }
        C13638Y0 c13638y0 = this.f73231w0;
        PlaybackItem playbackItem = this.f73229u0;
        CollectionItemView collectionItemView = this.f73230v0;
        C13655e1 c13655e1 = this.f73228t0;
        long j14 = 2052;
        if ((3844 & j10) != 0) {
            long j15 = j10 & 2052;
            if (j15 != 0) {
                if (playbackItem != null) {
                    artistName = playbackItem.getArtistName();
                    contentType = playbackItem.getContentType();
                    artworkBGColor = playbackItem.getArtworkBGColor();
                } else {
                    artistName = null;
                    contentType = 0;
                    artworkBGColor = null;
                }
                boolean zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                j12 = 3076;
                iM19335o = C15493F.m19335o(artworkBGColor);
                if (j15 != 0) {
                    j10 |= zM15430a ? 8396800L : 4198400L;
                }
                i11 = zM15430a ? 0 : 8;
                if (zM15430a) {
                    j11 = 2820;
                    dimension = this.f73210b0.getResources().getDimension(R.dimen.widget_padding_8);
                } else {
                    j11 = 2820;
                    dimension = this.f73210b0.getResources().getDimension(R.dimen.default_padding);
                }
                z12 = iM19335o != -1;
                if ((j10 & 2052) != 0) {
                    j10 |= z12 ? 2129920L : 1064960L;
                }
            } else {
                j11 = 2820;
                j12 = 3076;
                dimension = 0.0f;
                i11 = 0;
                iM19335o = 0;
                z12 = false;
                artistName = null;
            }
            if ((j10 & j11) == 0 || playbackItem == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = playbackItem.isExplicit();
                title = playbackItem.getTitle();
            }
            long j16 = j10 & j12;
            if (j16 != 0) {
                boolean z13 = (playbackItem != null ? playbackItem.getLikeState() : 0) == 2;
                if (j16 != 0) {
                    j10 |= z13 ? 655360L : 327680L;
                }
                drawableM810f = z13 ? C0433a.m810f(this.f73209a0.getContext(), R.drawable.ic_nowplaying_favorited) : C0433a.m810f(this.f73209a0.getContext(), R.drawable.ic_nowplaying_favorite);
                if (z13) {
                    resources = this.f73209a0.getResources();
                    i12 = R.string.undo_favorite_button;
                } else {
                    resources = this.f73209a0.getResources();
                    i12 = R.string.favorite_button;
                }
                String string = resources.getString(i12);
                f10 = dimension;
                z11 = zIsExplicit;
                i10 = i11;
                z10 = z12;
                str2 = title;
                iM11677p = iM19335o;
                str3 = string;
                str = artistName;
            } else {
                j14 = 2052;
                f10 = dimension;
                z11 = zIsExplicit;
                str = artistName;
                drawableM810f = null;
                i10 = i11;
                z10 = z12;
                str2 = title;
                iM11677p = iM19335o;
                str3 = null;
            }
        } else {
            j14 = 2052;
            j11 = 2820;
            j12 = 3076;
            f10 = 0.0f;
            str = null;
            str2 = null;
            str3 = null;
            i10 = 0;
            iM11677p = 0;
            z10 = false;
            drawableM810f = null;
            z11 = false;
        }
        long j17 = j10 & 2064;
        long j18 = j10 & 2112;
        long j19 = j10 & j14;
        if (j19 != 0) {
            j13 = j10;
            iM11677p2 = z10 ? iM11677p : ViewDataBinding.m11677p(this.f73221m0, R.color.artwork_background_color);
            if (!z10) {
                iM11677p = ViewDataBinding.m11677p(this.f73213e0, R.color.artwork_background_color);
            }
        } else {
            j13 = j10;
            iM11677p2 = 0;
            iM11677p = 0;
        }
        if ((j13 & j12) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f73209a0.setContentDescription(str3);
            }
            this.f73209a0.setImageDrawable(drawableM810f);
        }
        if ((j13 & 2048) != 0) {
            this.f73209a0.setOnClickListener(this.f73325y0);
            this.f73210b0.setOnClickListener(this.f73326z0);
            this.f73214f0.setOnClickListener(this.f73323A0);
            this.f73221m0.setDefaultBackgroundVisible(false);
            this.f73222n0.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.default_padding));
            this.f73222n0.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f73222n0.mo28758u0(-1.0f);
            this.f73222n0.mo28751A0(true);
            this.f73222n0.setTitle(this.f31017d.getResources().getString(R.string.bubble_tip_lyrics_translation_pronunciation_title));
            this.f73222n0.mo28760w0(this.f31017d.getResources().getString(R.string.bubble_tip_lyrics_translation_pronunciation_subtitle));
            this.f73224p0.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.default_padding));
            this.f73224p0.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f73224p0.mo28758u0(-1.0f);
            this.f73224p0.mo28751A0(true);
            this.f73224p0.mo28756s0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f73224p0.mo28753p0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f73224p0.mo28754q0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_bubbletip_micandstars));
            this.f73224p0.setTitle(this.f31017d.getResources().getString(R.string.bubble_tip_va_title));
            this.f73224p0.mo28760w0(this.f31017d.getResources().getString(R.string.bubble_tip_va_subtitle));
        }
        if (j19 != 0) {
            this.f73209a0.setVisibility(i10);
            C2178f.m3553e(this.f73210b0, f10);
            this.f73213e0.setCardBackgroundColor(iM11677p);
            C2177e.m3548a(this.f73214f0, str);
            this.f73217i0.mo29051p0(playbackItem);
            this.f73221m0.setBackground(new ColorDrawable(iM11677p2));
        }
        if ((j13 & 2308) != 0) {
            C2177e.m3548a(this.f73215g0, str2);
        }
        if ((j13 & j11) != 0) {
            C22193T1.m28764b(this.f73215g0, z11, str2);
        }
        if (j17 != 0) {
            this.f73217i0.mo29050o0(collectionItemView);
        }
        if (j18 != 0) {
            this.f73217i0.mo29052q0(c13655e1);
        }
        if ((j13 & 2049) != 0) {
            this.f73217i0.mo29058w0(c13638y0);
        }
        this.f73217i0.m11692m();
        this.f73224p0.m11692m();
        this.f73222n0.m11692m();
    }

    @Override // p829q8.AbstractC22264X4
    /* JADX INFO: renamed from: o0 */
    public final void mo28844o0(CollectionItemView collectionItemView) {
        m11695n0(4, collectionItemView);
        this.f73230v0 = collectionItemView;
        synchronized (this) {
            this.f73324B0 |= 16;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22264X4
    /* JADX INFO: renamed from: p0 */
    public final void mo28845p0(PlaybackItem playbackItem) {
        m11695n0(2, playbackItem);
        this.f73229u0 = playbackItem;
        synchronized (this) {
            this.f73324B0 |= 4;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22264X4
    /* JADX INFO: renamed from: q0 */
    public final void mo28846q0(C13655e1 c13655e1) {
        this.f73228t0 = c13655e1;
        synchronized (this) {
            this.f73324B0 |= 64;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22264X4
    /* JADX INFO: renamed from: r0 */
    public final void mo28847r0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f73231w0 = c13638y0;
        synchronized (this) {
            this.f73324B0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // p829q8.AbstractC22264X4
    public final void setArtistId(String str) {
        this.f73232x0 = str;
        synchronized (this) {
            this.f73324B0 |= 128;
        }
        notifyPropertyChanged(21);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73324B0 != 0) {
                    return true;
                }
                return this.f73217i0.mo11696v() || this.f73224p0.mo11696v() || this.f73222n0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73324B0 = 2048L;
        }
        this.f73217i0.mo11697x();
        this.f73224p0.mo11697x();
        this.f73222n0.mo11697x();
        m11684b0();
    }
}
