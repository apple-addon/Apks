package p338q8;

import Bj.a;
import I2.e;
import U8.b;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5838c5 extends AbstractC5821b5 implements b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final ViewDataBinding.f f71988q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f71989r0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f71990m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f71991n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f71992o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71993p0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(17);
        f71988q0 = fVar;
        fVar.a(0, new String[]{"layout_player_buttons"}, new int[]{8}, new int[]{R.layout.layout_player_buttons});
        fVar.a(7, new String[]{"constraint_player_media_controls"}, new int[]{9}, new int[]{R.layout.constraint_player_media_controls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71989r0 = sparseIntArray;
        sparseIntArray.put(R.id.current_player_item, 10);
        sparseIntArray.put(R.id.video_surface, 11);
        sparseIntArray.put(R.id.text_metadata_container, 12);
        sparseIntArray.put(R.id.sticky_header_clip_container, 13);
        sparseIntArray.put(R.id.sticky_header_container, 14);
        sparseIntArray.put(R.id.recycler_view_gradients, 15);
        sparseIntArray.put(R.id.queue_main_content, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5838c5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 17, f71988q0, f71989r0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        FrameLayout frameLayout = (FrameLayout) objArrC[7];
        ImageView imageView = (ImageView) objArrC[5];
        ImageView imageView2 = (ImageView) objArrC[6];
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        AbstractC5926h8 abstractC5926h8 = (AbstractC5926h8) objArrC[8];
        AbstractC6122t2 abstractC6122t2 = (AbstractC6122t2) objArrC[9];
        MaterialCardView materialCardView = (MaterialCardView) objArrC[1];
        PlayerTransitionImageView playerTransitionImageView = (PlayerTransitionImageView) objArrC[2];
        super(fVar, view, constraintLayout, frameLayout, imageView, imageView2, customTextView, customTextView2, abstractC5926h8, abstractC6122t2, materialCardView, playerTransitionImageView);
        this.f71993p0 = -1L;
        this.f71902X.setTag(null);
        this.f71903Y.setTag(null);
        this.f71904Z.setTag(null);
        this.f71905a0.setTag(null);
        this.f71906b0.setTag(null);
        this.f71907c0.setTag(null);
        AbstractC5926h8 abstractC5926h9 = this.f71908d0;
        if (abstractC5926h9 != null) {
            abstractC5926h9.l = this;
        }
        AbstractC6122t2 abstractC6122t3 = this.f71909e0;
        if (abstractC6122t3 != null) {
            abstractC6122t3.l = this;
        }
        this.f71910f0.setTag(null);
        this.f71911g0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71990m0 = new b(this, 1);
        this.f71991n0 = new b(this, 2);
        this.f71992o0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71993p0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71993p0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f71993p0 |= 8;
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
                this.f71993p0 |= 16;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71993p0 |= 4;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71993p0 |= 128;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f71993p0 |= 256;
            }
            return true;
        }
        if (i11 != 271) {
            return false;
        }
        synchronized (this) {
            this.f71993p0 |= 512;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View view2 = this.f30564d;
        if (i10 == 1) {
            e1 e1Var = this.f71912h0;
            CollectionItemView collectionItemView = this.f71914j0;
            PlaybackItem playbackItem = this.f71913i0;
            String str = this.f71916l0;
            if (e1Var != null) {
                e1Var.G0(playbackItem, collectionItemView, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 == 2) {
            e1 e1Var2 = this.f71912h0;
            PlaybackItem playbackItem2 = this.f71913i0;
            if (e1Var2 != null) {
                e1Var2.A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        e1 e1Var3 = this.f71912h0;
        CollectionItemView collectionItemView2 = this.f71914j0;
        PlaybackItem playbackItem3 = this.f71913i0;
        if (e1Var3 != null) {
            e1Var3.B0(view2.getContext(), playbackItem3, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            Y0 y10 = (Y0) obj;
            n0(0, y10);
            this.f71915k0 = y10;
            synchronized (this) {
                this.f71993p0 |= 1;
            }
            notifyPropertyChanged(330);
            b0();
            return true;
        }
        if (92 == i10) {
            PlaybackItem playbackItem = (PlaybackItem) obj;
            n0(2, playbackItem);
            this.f71913i0 = playbackItem;
            synchronized (this) {
                this.f71993p0 |= 4;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (91 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(3, collectionItemView);
            this.f71914j0 = collectionItemView;
            synchronized (this) {
                this.f71993p0 |= 8;
            }
            notifyPropertyChanged(91);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71912h0 = (e1) obj;
            synchronized (this) {
                this.f71993p0 |= 32;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (21 != i10) {
            return false;
        }
        this.f71916l0 = (String) obj;
        synchronized (this) {
            this.f71993p0 |= 64;
        }
        notifyPropertyChanged(21);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        Drawable drawable;
        String str2;
        float f10;
        boolean z10;
        int i10;
        int iP;
        boolean z11;
        long j11;
        int iP2;
        String title;
        boolean zIsExplicit;
        String string;
        Drawable drawableF;
        String artworkBGColor;
        int contentType;
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        synchronized (this) {
            j10 = this.f71993p0;
            this.f71993p0 = 0L;
        }
        Y0 y10 = this.f71915k0;
        PlaybackItem playbackItem = this.f71913i0;
        CollectionItemView collectionItemView = this.f71914j0;
        e1 e1Var = this.f71912h0;
        long j12 = 1540;
        long j13 = 1028;
        String strY0 = null;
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
                drawableF = a.f(this.f71904Z.getContext(), z12 ? R.drawable.ic_nowplaying_favorited : R.drawable.ic_nowplaying_favorite);
                if (z12) {
                    resources2 = this.f71904Z.getResources();
                    i12 = R.string.undo_favorite_button;
                } else {
                    resources2 = this.f71904Z.getResources();
                    i12 = R.string.favorite_button;
                }
                string = resources2.getString(i12);
            } else {
                string = null;
                drawableF = null;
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
                boolean zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                int iO = F.o(artworkBGColor);
                if (j15 != 0) {
                    j10 |= zA ? 4198400L : 2099200L;
                }
                int i13 = zA ? 0 : 8;
                if (zA) {
                    resources = this.f71905a0.getResources();
                    i11 = R.dimen.widget_padding_8;
                } else {
                    resources = this.f71905a0.getResources();
                    i11 = R.dimen.default_padding;
                }
                float dimension = resources.getDimension(i11);
                z11 = iO != -1;
                if ((j10 & j13) != 0) {
                    j10 |= z11 ? 81920L : 40960L;
                }
                boolean z13 = zIsExplicit;
                str = string;
                f10 = dimension;
                iP = iO;
                i10 = i13;
                drawable = drawableF;
                z10 = z13;
                str2 = title;
            } else {
                j13 = 1028;
                drawable = drawableF;
                str2 = title;
                i10 = 0;
                iP = 0;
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
            iP = 0;
            z11 = false;
        }
        long j16 = j10 & 1032;
        long j17 = j10 & 1060;
        if (j17 != 0 && e1Var != null) {
            strY0 = e1.y0(playbackItem);
        }
        String str3 = strY0;
        long j18 = j10 & j13;
        if (j18 != 0) {
            j11 = j10;
            iP2 = z11 ? iP : ViewDataBinding.p(this.f71910f0, R.color.artwork_background_color);
            if (!z11) {
                iP = ViewDataBinding.p(this.f71911g0, R.color.artwork_background_color);
            }
        } else {
            j11 = j10;
            iP2 = 0;
            iP = 0;
        }
        if ((j11 & j12) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71904Z.setContentDescription(str);
            }
            this.f71904Z.setImageDrawable(drawable);
        }
        if ((j11 & 1024) != 0) {
            this.f71904Z.setOnClickListener(this.f71991n0);
            this.f71905a0.setOnClickListener(this.f71992o0);
            this.f71906b0.setOnClickListener(this.f71990m0);
            this.f71911g0.setDefaultBackgroundVisible(false);
        }
        if (j18 != 0) {
            this.f71904Z.setVisibility(i10);
            I2.f.e(this.f71905a0, f10);
            this.f71909e0.p0(playbackItem);
            this.f71910f0.setCardBackgroundColor(iP2);
            this.f71911g0.setBackground(new ColorDrawable(iP));
        }
        if (j17 != 0) {
            e.a(this.f71906b0, str3);
        }
        if ((j11 & 1156) != 0) {
            e.a(this.f71907c0, str2);
        }
        if ((j11 & 1412) != 0) {
            T1.b(this.f71907c0, z10, str2);
        }
        if ((j11 & 1056) != 0) {
            this.f71908d0.o0(e1Var);
            this.f71909e0.q0(e1Var);
        }
        if ((j11 & 1025) != 0) {
            this.f71908d0.p0(y10);
            this.f71909e0.w0(y10);
        }
        if (j16 != 0) {
            this.f71909e0.o0(collectionItemView);
        }
        this.f71908d0.m();
        this.f71909e0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71993p0 != 0) {
                    return true;
                }
                return this.f71908d0.v() || this.f71909e0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71993p0 = 1024L;
        }
        this.f71908d0.x();
        this.f71909e0.x();
        b0();
    }
}
