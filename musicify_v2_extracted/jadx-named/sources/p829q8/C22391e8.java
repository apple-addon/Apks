package p829q8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import p041Bj.C0433a;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.e8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22391e8 extends AbstractC22373d8 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f73944n0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f73945j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f73946k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f73947l0;

    /* JADX INFO: renamed from: m0 */
    public long f73948m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73944n0 = sparseIntArray;
        sparseIntArray.put(R.id.video_surface, 7);
        sparseIntArray.put(R.id.text_metadata_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22391e8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, f73944n0);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[5], (ImageView) objArrM11671C[6], (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (MaterialCardView) objArrM11671C[1], (LinearLayout) objArrM11671C[8], (PlayerTransitionImageView) objArrM11671C[2], (TextureView) objArrM11671C[7]);
        this.f73948m0 = -1L;
        this.f73855X.setTag(null);
        this.f73856Y.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        this.f73857Z.setTag(null);
        this.f73858a0.setTag(null);
        this.f73859b0.setTag(null);
        this.f73861d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73945j0 = new ViewOnClickListenerC6669b(this, 2);
        this.f73946k0 = new ViewOnClickListenerC6669b(this, 3);
        this.f73947l0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73948m0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73948m0 |= 2;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73948m0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f73948m0 |= 32;
            }
            return true;
        }
        if (i11 != 271) {
            return false;
        }
        synchronized (this) {
            this.f73948m0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        View view2 = this.f31017d;
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f73863f0;
            CollectionItemView collectionItemView = this.f73865h0;
            PlaybackItem playbackItem = this.f73864g0;
            String str = this.f73866i0;
            if (c13655e1 != null) {
                c13655e1.m17305G0(playbackItem, collectionItemView, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 == 2) {
            C13655e1 c13655e2 = this.f73863f0;
            PlaybackItem playbackItem2 = this.f73864g0;
            if (c13655e2 != null) {
                c13655e2.m17299A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        C13655e1 c13655e3 = this.f73863f0;
        CollectionItemView collectionItemView2 = this.f73865h0;
        PlaybackItem playbackItem3 = this.f73864g0;
        if (c13655e3 != null) {
            c13655e3.m17300B0(view2.getContext(), playbackItem3, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (91 == i10) {
            mo28875o0((CollectionItemView) obj);
            return true;
        }
        if (92 == i10) {
            mo28876p0((PlaybackItem) obj);
            return true;
        }
        if (95 == i10) {
            mo28877q0((C13655e1) obj);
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
        Drawable drawableM810f;
        String str;
        int i10;
        boolean zIsExplicit;
        int iM11677p;
        boolean z10;
        float f10;
        int iM11677p2;
        String title;
        String artworkBGColor;
        int contentType;
        Resources resources;
        int i11;
        int likeState;
        Context context;
        int i12;
        synchronized (this) {
            j10 = this.f73948m0;
            this.f73948m0 = 0L;
        }
        PlaybackItem playbackItem = this.f73864g0;
        C13655e1 c13655e1 = this.f73863f0;
        long j13 = 178;
        String strM17298y0 = null;
        float dimension = 0.0f;
        if ((246 & j10) != 0) {
            if ((j10 & 178) == 0 || playbackItem == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = playbackItem.isExplicit();
                title = playbackItem.getTitle();
            }
            long j14 = j10 & 194;
            if (j14 != 0) {
                if (playbackItem != null) {
                    likeState = playbackItem.getLikeState();
                    j11 = 0;
                } else {
                    j11 = 0;
                    likeState = 0;
                }
                boolean z11 = likeState == 2;
                if (j14 != 0) {
                    j10 |= z11 ? 32768L : 16384L;
                }
                if (z11) {
                    context = this.f73855X.getContext();
                    i12 = R.drawable.ic_nowplaying_favorited;
                } else {
                    context = this.f73855X.getContext();
                    i12 = R.drawable.ic_nowplaying_favorite;
                }
                drawableM810f = C0433a.m810f(context, i12);
            } else {
                j11 = 0;
                drawableM810f = null;
            }
            long j15 = j10 & 130;
            if (j15 != j11) {
                if (playbackItem != null) {
                    contentType = playbackItem.getContentType();
                    artworkBGColor = playbackItem.getArtworkBGColor();
                } else {
                    artworkBGColor = null;
                    contentType = 0;
                }
                boolean zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                j12 = 194;
                iM11677p = C15493F.m19335o(artworkBGColor);
                if (j15 != j11) {
                    j10 |= zM15430a ? 131584L : 65792L;
                }
                i10 = zM15430a ? 0 : 8;
                if (zM15430a) {
                    resources = this.f73856Y.getResources();
                    i11 = R.dimen.widget_padding_8;
                } else {
                    resources = this.f73856Y.getResources();
                    i11 = R.dimen.default_padding;
                }
                dimension = resources.getDimension(i11);
                z10 = iM11677p != -1;
                if ((j10 & 130) != j11) {
                    j10 |= z10 ? 10240L : 5120L;
                }
            } else {
                j12 = 194;
                j13 = 178;
                i10 = 0;
                iM11677p = 0;
                z10 = false;
            }
            f10 = dimension;
            str = title;
        } else {
            j11 = 0;
            j12 = 194;
            j13 = 178;
            drawableM810f = null;
            str = null;
            i10 = 0;
            zIsExplicit = false;
            iM11677p = 0;
            z10 = false;
            f10 = 0.0f;
        }
        long j16 = j10 & 134;
        if (j16 != j11 && c13655e1 != null) {
            strM17298y0 = C13655e1.m17298y0(playbackItem);
        }
        long j17 = 130 & j10;
        if (j17 != j11) {
            iM11677p2 = z10 ? iM11677p : ViewDataBinding.m11677p(this.f73859b0, R.color.artwork_background_color);
            if (!z10) {
                iM11677p = ViewDataBinding.m11677p(this.f73861d0, R.color.artwork_background_color);
            }
        } else {
            iM11677p = 0;
            iM11677p2 = 0;
        }
        if ((j10 & 128) != j11) {
            this.f73855X.setOnClickListener(this.f73945j0);
            this.f73856Y.setOnClickListener(this.f73946k0);
            this.f73857Z.setOnClickListener(this.f73947l0);
            this.f73861d0.setDefaultBackgroundVisible(false);
        }
        if (j17 != j11) {
            this.f73855X.setVisibility(i10);
            C2178f.m3553e(this.f73856Y, f10);
            this.f73859b0.setCardBackgroundColor(iM11677p2);
            this.f73861d0.setBackground(new ColorDrawable(iM11677p));
        }
        if ((j10 & j12) != j11) {
            this.f73855X.setImageDrawable(drawableM810f);
        }
        if (j16 != j11) {
            C2177e.m3548a(this.f73857Z, strM17298y0);
        }
        if ((146 & j10) != j11) {
            C2177e.m3548a(this.f73858a0, str);
        }
        if ((j10 & j13) != j11) {
            C22193T1.m28764b(this.f73858a0, zIsExplicit, str);
        }
    }

    @Override // p829q8.AbstractC22373d8
    /* JADX INFO: renamed from: o0 */
    public final void mo28875o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f73865h0 = collectionItemView;
        synchronized (this) {
            this.f73948m0 |= 1;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22373d8
    /* JADX INFO: renamed from: p0 */
    public final void mo28876p0(PlaybackItem playbackItem) {
        m11695n0(1, playbackItem);
        this.f73864g0 = playbackItem;
        synchronized (this) {
            this.f73948m0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22373d8
    /* JADX INFO: renamed from: q0 */
    public final void mo28877q0(C13655e1 c13655e1) {
        this.f73863f0 = c13655e1;
        synchronized (this) {
            this.f73948m0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22373d8
    public final void setArtistId(String str) {
        this.f73866i0 = str;
        synchronized (this) {
            this.f73948m0 |= 8;
        }
        notifyPropertyChanged(21);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73948m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73948m0 = 128L;
        }
        m11684b0();
    }
}
