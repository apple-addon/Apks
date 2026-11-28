package p338q8;

import Bj.a;
import I2.e;
import U8.b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.e8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5875e8 extends AbstractC5858d8 implements b.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f72236n0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f72237j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f72238k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f72239l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72240m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72236n0 = sparseIntArray;
        sparseIntArray.put(R.id.video_surface, 7);
        sparseIntArray.put(R.id.text_metadata_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5875e8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, null, f72236n0);
        super(fVar, view, (ImageView) objArrC[5], (ImageView) objArrC[6], (CustomTextView) objArrC[4], (CustomTextView) objArrC[3], (MaterialCardView) objArrC[1], (LinearLayout) objArrC[8], (PlayerTransitionImageView) objArrC[2], (TextureView) objArrC[7]);
        this.f72240m0 = -1L;
        this.f72147X.setTag(null);
        this.f72148Y.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        this.f72149Z.setTag(null);
        this.f72150a0.setTag(null);
        this.f72151b0.setTag(null);
        this.f72153d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72237j0 = new b(this, 2);
        this.f72238k0 = new b(this, 3);
        this.f72239l0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72240m0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72240m0 |= 2;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72240m0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72240m0 |= 32;
            }
            return true;
        }
        if (i11 != 271) {
            return false;
        }
        synchronized (this) {
            this.f72240m0 |= 64;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View view2 = this.f30564d;
        if (i10 == 1) {
            e1 e1Var = this.f72155f0;
            CollectionItemView collectionItemView = this.f72157h0;
            PlaybackItem playbackItem = this.f72156g0;
            String str = this.f72158i0;
            if (e1Var != null) {
                e1Var.G0(playbackItem, collectionItemView, str, view2.getContext(), view);
                return;
            }
            return;
        }
        if (i10 == 2) {
            e1 e1Var2 = this.f72155f0;
            PlaybackItem playbackItem2 = this.f72156g0;
            if (e1Var2 != null) {
                e1Var2.A0(view2.getContext(), playbackItem2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        e1 e1Var3 = this.f72155f0;
        CollectionItemView collectionItemView2 = this.f72157h0;
        PlaybackItem playbackItem3 = this.f72156g0;
        if (e1Var3 != null) {
            e1Var3.B0(view2.getContext(), playbackItem3, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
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
        Drawable drawableF;
        String str;
        int i10;
        boolean zIsExplicit;
        int iP;
        boolean z10;
        float f10;
        int iP2;
        String title;
        String artworkBGColor;
        int contentType;
        Resources resources;
        int i11;
        int likeState;
        Context context;
        int i12;
        synchronized (this) {
            j10 = this.f72240m0;
            this.f72240m0 = 0L;
        }
        PlaybackItem playbackItem = this.f72156g0;
        e1 e1Var = this.f72155f0;
        long j13 = 178;
        String strY0 = null;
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
                    context = this.f72147X.getContext();
                    i12 = R.drawable.ic_nowplaying_favorited;
                } else {
                    context = this.f72147X.getContext();
                    i12 = R.drawable.ic_nowplaying_favorite;
                }
                drawableF = a.f(context, i12);
            } else {
                j11 = 0;
                drawableF = null;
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
                boolean zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                j12 = 194;
                iP = F.o(artworkBGColor);
                if (j15 != j11) {
                    j10 |= zA ? 131584L : 65792L;
                }
                i10 = zA ? 0 : 8;
                if (zA) {
                    resources = this.f72148Y.getResources();
                    i11 = R.dimen.widget_padding_8;
                } else {
                    resources = this.f72148Y.getResources();
                    i11 = R.dimen.default_padding;
                }
                dimension = resources.getDimension(i11);
                z10 = iP != -1;
                if ((j10 & 130) != j11) {
                    j10 |= z10 ? 10240L : 5120L;
                }
            } else {
                j12 = 194;
                j13 = 178;
                i10 = 0;
                iP = 0;
                z10 = false;
            }
            f10 = dimension;
            str = title;
        } else {
            j11 = 0;
            j12 = 194;
            j13 = 178;
            drawableF = null;
            str = null;
            i10 = 0;
            zIsExplicit = false;
            iP = 0;
            z10 = false;
            f10 = 0.0f;
        }
        long j16 = j10 & 134;
        if (j16 != j11 && e1Var != null) {
            strY0 = e1.y0(playbackItem);
        }
        long j17 = 130 & j10;
        if (j17 != j11) {
            iP2 = z10 ? iP : ViewDataBinding.p(this.f72151b0, R.color.artwork_background_color);
            if (!z10) {
                iP = ViewDataBinding.p(this.f72153d0, R.color.artwork_background_color);
            }
        } else {
            iP = 0;
            iP2 = 0;
        }
        if ((j10 & 128) != j11) {
            this.f72147X.setOnClickListener(this.f72237j0);
            this.f72148Y.setOnClickListener(this.f72238k0);
            this.f72149Z.setOnClickListener(this.f72239l0);
            this.f72153d0.setDefaultBackgroundVisible(false);
        }
        if (j17 != j11) {
            this.f72147X.setVisibility(i10);
            I2.f.e(this.f72148Y, f10);
            this.f72151b0.setCardBackgroundColor(iP2);
            this.f72153d0.setBackground(new ColorDrawable(iP));
        }
        if ((j10 & j12) != j11) {
            this.f72147X.setImageDrawable(drawableF);
        }
        if (j16 != j11) {
            e.a(this.f72149Z, strY0);
        }
        if ((146 & j10) != j11) {
            e.a(this.f72150a0, str);
        }
        if ((j10 & j13) != j11) {
            T1.b(this.f72150a0, zIsExplicit, str);
        }
    }

    @Override // p338q8.AbstractC5858d8
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f72157h0 = collectionItemView;
        synchronized (this) {
            this.f72240m0 |= 1;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.AbstractC5858d8
    public final void p0(PlaybackItem playbackItem) {
        n0(1, playbackItem);
        this.f72156g0 = playbackItem;
        synchronized (this) {
            this.f72240m0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC5858d8
    public final void q0(e1 e1Var) {
        this.f72155f0 = e1Var;
        synchronized (this) {
            this.f72240m0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5858d8
    public final void setArtistId(String str) {
        this.f72158i0 = str;
        synchronized (this) {
            this.f72240m0 |= 8;
        }
        notifyPropertyChanged(21);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72240m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72240m0 = 128L;
        }
        b0();
    }
}
