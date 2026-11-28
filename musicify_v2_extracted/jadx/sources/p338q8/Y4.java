package p338q8;

import Bj.a;
import I2.e;
import U8.b;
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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y4 extends X4 implements b.a {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final ViewDataBinding.f f71613C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final SparseIntArray f71614D0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final b f71615A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public long f71616B0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final b f71617y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final b f71618z0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(23);
        f71613C0 = fVar;
        fVar.a(0, new String[]{"bubble_tip_standard", "bubble_tip_standard"}, new int[]{9, 10}, new int[]{R.layout.bubble_tip_standard, R.layout.bubble_tip_standard});
        fVar.a(7, new String[]{"constraint_player_media_controls"}, new int[]{8}, new int[]{R.layout.constraint_player_media_controls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71614D0 = sparseIntArray;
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
    public Y4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 23, f71613C0, f71614D0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        FrameLayout frameLayout = (FrameLayout) objArrC[7];
        View view2 = (View) objArrC[17];
        super(fVar, view, constraintLayout, frameLayout, view2, (ImageView) objArrC[5], (ImageView) objArrC[6], (FrameLayout) objArrC[22], (RecyclerView) objArrC[15], (MaterialCardView) objArrC[1], (CustomTextView) objArrC[4], (CustomTextView) objArrC[3], (CustomTextView) objArrC[21], (AbstractC6122t2) objArrC[8], (AlphaGradientFrameLayout) objArrC[14], (Guideline) objArrC[16], (LinearLayout) objArrC[13], (PlayerTransitionImageView) objArrC[2], (T0) objArrC[10], (ImageView) objArrC[18], (T0) objArrC[9], (TextureView) objArrC[12], (VocalAttenuationControl) objArrC[19], (View) objArrC[20]);
        this.f71616B0 = -1L;
        this.f71498X.setTag(null);
        this.f71499Y.setTag(null);
        this.f71501a0.setTag(null);
        this.f71502b0.setTag(null);
        this.f71505e0.setTag(null);
        this.f71506f0.setTag(null);
        this.f71507g0.setTag(null);
        AbstractC6122t2 abstractC6122t2 = this.f71509i0;
        if (abstractC6122t2 != null) {
            abstractC6122t2.l = this;
        }
        this.f71513m0.setTag(null);
        T0 t9 = this.f71514n0;
        if (t9 != null) {
            t9.l = this;
        }
        T0 t10 = this.f71516p0;
        if (t10 != null) {
            t10.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.f71617y0 = new b(this, 2);
        this.f71618z0 = new b(this, 3);
        this.f71615A0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71616B0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71616B0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f71616B0 |= 4;
                }
                return true;
            }
            if (i11 == 441) {
                synchronized (this) {
                    this.f71616B0 |= 256;
                }
                return true;
            }
            if (i11 == 137) {
                synchronized (this) {
                    this.f71616B0 |= 512;
                }
                return true;
            }
            if (i11 != 271) {
                return false;
            }
            synchronized (this) {
                this.f71616B0 |= 1024;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71616B0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71616B0 |= 16;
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
            this.f71616B0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View view2 = this.f30564d;
        if (i10 == 1) {
            e1 e1Var = this.f71520t0;
            CollectionItemView collectionItemView = this.f71522v0;
            PlaybackItem playbackItem = this.f71521u0;
            String str = this.f71524x0;
            if (e1Var != null) {
                e1Var.G0(playbackItem, collectionItemView, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 == 2) {
            e1 e1Var2 = this.f71520t0;
            PlaybackItem playbackItem2 = this.f71521u0;
            if (e1Var2 != null) {
                e1Var2.A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        e1 e1Var3 = this.f71520t0;
        CollectionItemView collectionItemView2 = this.f71522v0;
        PlaybackItem playbackItem3 = this.f71521u0;
        if (e1Var3 != null) {
            e1Var3.B0(view2.getContext(), playbackItem3, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            r0((Y0) obj);
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
            return true;
        }
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (95 == i10) {
            q0((e1) obj);
            return true;
        }
        if (21 != i10) {
            return false;
        }
        setArtistId((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        float f10;
        String str;
        String str2;
        String str3;
        int i10;
        int iP;
        boolean z10;
        Drawable drawableF;
        boolean z11;
        long j13;
        int iP2;
        float dimension;
        int i11;
        int iO;
        boolean z12;
        String artistName;
        boolean zIsExplicit;
        String title;
        Resources resources;
        int i12;
        int contentType;
        String artworkBGColor;
        synchronized (this) {
            j10 = this.f71616B0;
            this.f71616B0 = 0L;
        }
        Y0 y10 = this.f71523w0;
        PlaybackItem playbackItem = this.f71521u0;
        CollectionItemView collectionItemView = this.f71522v0;
        e1 e1Var = this.f71520t0;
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
                boolean zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                j12 = 3076;
                iO = F.o(artworkBGColor);
                if (j15 != 0) {
                    j10 |= zA ? 8396800L : 4198400L;
                }
                i11 = zA ? 0 : 8;
                if (zA) {
                    j11 = 2820;
                    dimension = this.f71502b0.getResources().getDimension(R.dimen.widget_padding_8);
                } else {
                    j11 = 2820;
                    dimension = this.f71502b0.getResources().getDimension(R.dimen.default_padding);
                }
                z12 = iO != -1;
                if ((j10 & 2052) != 0) {
                    j10 |= z12 ? 2129920L : 1064960L;
                }
            } else {
                j11 = 2820;
                j12 = 3076;
                dimension = 0.0f;
                i11 = 0;
                iO = 0;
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
                drawableF = z13 ? a.f(this.f71501a0.getContext(), R.drawable.ic_nowplaying_favorited) : a.f(this.f71501a0.getContext(), R.drawable.ic_nowplaying_favorite);
                if (z13) {
                    resources = this.f71501a0.getResources();
                    i12 = R.string.undo_favorite_button;
                } else {
                    resources = this.f71501a0.getResources();
                    i12 = R.string.favorite_button;
                }
                String string = resources.getString(i12);
                f10 = dimension;
                z11 = zIsExplicit;
                i10 = i11;
                z10 = z12;
                str2 = title;
                iP = iO;
                str3 = string;
                str = artistName;
            } else {
                j14 = 2052;
                f10 = dimension;
                z11 = zIsExplicit;
                str = artistName;
                drawableF = null;
                i10 = i11;
                z10 = z12;
                str2 = title;
                iP = iO;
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
            iP = 0;
            z10 = false;
            drawableF = null;
            z11 = false;
        }
        long j17 = j10 & 2064;
        long j18 = j10 & 2112;
        long j19 = j10 & j14;
        if (j19 != 0) {
            j13 = j10;
            iP2 = z10 ? iP : ViewDataBinding.p(this.f71513m0, R.color.artwork_background_color);
            if (!z10) {
                iP = ViewDataBinding.p(this.f71505e0, R.color.artwork_background_color);
            }
        } else {
            j13 = j10;
            iP2 = 0;
            iP = 0;
        }
        if ((j13 & j12) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71501a0.setContentDescription(str3);
            }
            this.f71501a0.setImageDrawable(drawableF);
        }
        if ((j13 & 2048) != 0) {
            this.f71501a0.setOnClickListener(this.f71617y0);
            this.f71502b0.setOnClickListener(this.f71618z0);
            this.f71506f0.setOnClickListener(this.f71615A0);
            this.f71513m0.setDefaultBackgroundVisible(false);
            this.f71514n0.o0(this.f30564d.getResources().getDimension(R.dimen.default_padding));
            this.f71514n0.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f71514n0.u0(-1.0f);
            this.f71514n0.A0(true);
            this.f71514n0.setTitle(this.f30564d.getResources().getString(R.string.bubble_tip_lyrics_translation_pronunciation_title));
            this.f71514n0.w0(this.f30564d.getResources().getString(R.string.bubble_tip_lyrics_translation_pronunciation_subtitle));
            this.f71516p0.o0(this.f30564d.getResources().getDimension(R.dimen.default_padding));
            this.f71516p0.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f71516p0.u0(-1.0f);
            this.f71516p0.A0(true);
            this.f71516p0.s0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f71516p0.p0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f71516p0.q0(a.f(this.f30564d.getContext(), R.drawable.ic_bubbletip_micandstars));
            this.f71516p0.setTitle(this.f30564d.getResources().getString(R.string.bubble_tip_va_title));
            this.f71516p0.w0(this.f30564d.getResources().getString(R.string.bubble_tip_va_subtitle));
        }
        if (j19 != 0) {
            this.f71501a0.setVisibility(i10);
            I2.f.e(this.f71502b0, f10);
            this.f71505e0.setCardBackgroundColor(iP);
            e.a(this.f71506f0, str);
            this.f71509i0.p0(playbackItem);
            this.f71513m0.setBackground(new ColorDrawable(iP2));
        }
        if ((j13 & 2308) != 0) {
            e.a(this.f71507g0, str2);
        }
        if ((j13 & j11) != 0) {
            T1.b(this.f71507g0, z11, str2);
        }
        if (j17 != 0) {
            this.f71509i0.o0(collectionItemView);
        }
        if (j18 != 0) {
            this.f71509i0.q0(e1Var);
        }
        if ((j13 & 2049) != 0) {
            this.f71509i0.w0(y10);
        }
        this.f71509i0.m();
        this.f71516p0.m();
        this.f71514n0.m();
    }

    @Override // p338q8.X4
    public final void o0(CollectionItemView collectionItemView) {
        n0(4, collectionItemView);
        this.f71522v0 = collectionItemView;
        synchronized (this) {
            this.f71616B0 |= 16;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.X4
    public final void p0(PlaybackItem playbackItem) {
        n0(2, playbackItem);
        this.f71521u0 = playbackItem;
        synchronized (this) {
            this.f71616B0 |= 4;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.X4
    public final void q0(e1 e1Var) {
        this.f71520t0 = e1Var;
        synchronized (this) {
            this.f71616B0 |= 64;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.X4
    public final void r0(Y0 y10) {
        n0(0, y10);
        this.f71523w0 = y10;
        synchronized (this) {
            this.f71616B0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // p338q8.X4
    public final void setArtistId(String str) {
        this.f71524x0 = str;
        synchronized (this) {
            this.f71616B0 |= 128;
        }
        notifyPropertyChanged(21);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71616B0 != 0) {
                    return true;
                }
                return this.f71509i0.v() || this.f71516p0.v() || this.f71514n0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71616B0 = 2048L;
        }
        this.f71509i0.x();
        this.f71516p0.x();
        this.f71514n0.x();
        b0();
    }
}
