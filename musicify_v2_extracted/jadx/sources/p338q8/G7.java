package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G7 extends F7 implements b.a, c.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f70002o0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ConstraintLayout f70003g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f70004h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f70005i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f70006j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CustomTextView f70007k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f70008l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final c f70009m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f70010n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70002o0 = sparseIntArray;
        sparseIntArray.put(R.id.linearLayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, f70002o0);
        View view2 = (View) objArrC[4];
        super(fVar, view, view2, (ImageView) objArrC[2], (CustomImageView) objArrC[3], (View) objArrC[1]);
        this.f70010n0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69924X.setTag(null);
        this.f69925Y.setTag(null);
        ((CustomImageView) this.f69932f0).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f70003g0 = constraintLayout;
        constraintLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        this.f70004h0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[6];
        this.f70005i0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[7];
        this.f70006j0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[8];
        this.f70007k0 = customTextView4;
        customTextView4.setTag(null);
        this.f69931e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70008l0 = new b(this, 1);
        this.f70009m0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70010n0 |= 1;
            }
            return true;
        }
        if (i11 == 271) {
            synchronized (this) {
                this.f70010n0 |= 32;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70010n0 |= 64;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f70010n0 |= 128;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70010n0 |= 256;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f70010n0 |= 512;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f69927a0;
        int i11 = this.f69928b0;
        CollectionItemView collectionItemView = this.f69926Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f69927a0;
        int i10 = this.f69928b0;
        CollectionItemView collectionItemView = this.f69926Z;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f69926Z = collectionItemView;
            synchronized (this) {
                this.f70010n0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69928b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70010n0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (264 == i10) {
            this.f69929c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70010n0 |= 4;
            }
            notifyPropertyChanged(BR.isUsedInSwipingLists);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f69927a0 = (R0) obj;
            synchronized (this) {
                this.f70010n0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f69930d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f70010n0 |= 16;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01bf A[PHI: r2
      0x01bf: PHI (r2v5 long) = (r2v4 long), (r2v35 long) binds: [B:102:0x0199, B:114:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x012d A[PHI: r2
      0x012d: PHI (r2v40 long) = (r2v1 long), (r2v44 long) binds: [B:58:0x0108, B:67:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0177 A[PHI: r2
      0x0177: PHI (r2v3 long) = (r2v2 long), (r2v37 long) binds: [B:84:0x015c, B:90:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        int iN;
        boolean zIsExplicit;
        int i10;
        boolean z10;
        boolean z11;
        String strK;
        String strM;
        float imageAspectRatio;
        String imageUrl;
        String[] imageUrls;
        String str;
        int i11;
        float dimension;
        float fP;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        int i12;
        float f10;
        int i13;
        String str2;
        String title;
        synchronized (this) {
            j10 = this.f70010n0;
            this.f70010n0 = 0L;
        }
        CollectionItemView collectionItemView = this.f69926Z;
        int i14 = this.f69928b0;
        boolean z12 = this.f69929c0;
        int i15 = this.f69930d0;
        int i16 = 0;
        if ((1989 & j10) != 0) {
            long j13 = j10 & 1025;
            j11 = 0;
            if (j13 != 0) {
                iN = H7.N(this.f30564d.getContext(), collectionItemView);
                boolean z13 = collectionItemView instanceof Playlist;
                strK = z13 ? C4153i.k(this.f30564d.getContext(), ((Playlist) collectionItemView).getLastModifiedDate()) : null;
                strM = H7.M(this.f30564d.getContext(), collectionItemView);
                j12 = 1025;
                String strK2 = z13 ? C4153i.k(this.f30564d.getContext(), ((Playlist) collectionItemView).getLastModifiedDate()) : null;
                i10 = (strK2 == null || strK2.isEmpty()) ? 8 : 0;
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
                z10 = strK == null;
                z11 = strM == null;
                if (j13 != 0) {
                    j10 |= z10 ? 4096L : 2048L;
                }
                if ((j10 & 1025) != 0) {
                    j10 |= z11 ? 4194304L : 2097152L;
                }
            } else {
                j12 = 1025;
                iN = 0;
                i10 = 0;
                z10 = false;
                z11 = false;
                strK = null;
                strM = null;
                imageAspectRatio = 0.0f;
            }
            if ((j10 & 1793) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 1217) == 0 || collectionItemView == null) {
                str = title;
                imageUrl = null;
                imageUrls = null;
            } else {
                imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
                str = title;
            }
        } else {
            j11 = 0;
            j12 = 1025;
            iN = 0;
            zIsExplicit = false;
            i10 = 0;
            z10 = false;
            z11 = false;
            strK = null;
            strM = null;
            imageAspectRatio = 0.0f;
            imageUrl = null;
            imageUrls = null;
            str = null;
        }
        if ((j10 & 1042) != j11) {
            long j14 = j10 & 1026;
            if (j14 == j11) {
                dimension = 0.0f;
            } else {
                boolean z14 = i14 == 0;
                if (j14 != j11) {
                    j10 |= z14 ? 16384L : 8192L;
                }
                if (z14) {
                    dimension = this.f70003g0.getResources().getDimension(R.dimen.smaller_margin);
                } else {
                    dimension = 0.0f;
                }
            }
            boolean z15 = i14 == i15;
            if ((j10 & 1042) != j11) {
                j10 |= z15 ? 65536L : 32768L;
            }
            i11 = z15 ? 8 : 0;
        } else {
            i11 = 0;
            dimension = 0.0f;
        }
        long j15 = j10 & 1061;
        if (j15 == j11) {
            fP = 0.0f;
        } else {
            if (j15 != j11) {
                j10 = z12 ? j10 | 1048576 : j10 | 524288;
            }
            if ((j10 & 1029) != j11) {
                fP = H7.P(collectionItemView, z12);
            } else {
                fP = 0.0f;
            }
        }
        if ((j10 & j12) != j11) {
            if (z10) {
                strK = "";
            }
            if (z11) {
                strM = "";
            }
            spannedFromHtml = Html.fromHtml(strK);
            spannedFromHtml2 = Html.fromHtml(strM);
        } else {
            spannedFromHtml = null;
            spannedFromHtml2 = null;
        }
        long j16 = j10 & 524288;
        boolean z16 = zIsExplicit;
        if (j16 == j11) {
            i12 = 0;
        } else {
            boolean z17 = (collectionItemView != null ? collectionItemView.getLikeState() : 0) == 2;
            if (j16 != j11) {
                j10 |= z17 ? 262144L : 131072L;
            }
            if (z17) {
                i12 = 0;
            } else {
                i12 = 4;
            }
        }
        long j17 = j10 & 1061;
        if (j17 != j11) {
            i16 = z12 ? 8 : i12;
        }
        if ((j10 & 1042) != j11) {
            this.f69924X.setVisibility(i11);
        }
        if ((j10 & j12) != j11) {
            int i17 = i10;
            Spanned spanned = spannedFromHtml2;
            float f11 = imageAspectRatio;
            f10 = dimension;
            i13 = i16;
            G0.m((InterfaceC6171w0) this.f30570k, this.f69924X, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            CustomImageView customImageView = (CustomImageView) this.f69932f0;
            int i18 = H7.f70096c;
            int contentType = collectionItemView.getContentType();
            int i19 = R.dimen.large_list_artist_image_height;
            float dimension2 = customImageView.getContext().getResources().getDimension((contentType == 2 || contentType == 4 || contentType != 6) ? R.dimen.large_list_playlist_image_height : R.dimen.large_list_artist_image_height);
            ViewGroup.LayoutParams layoutParams = customImageView.getLayoutParams();
            layoutParams.width = (int) dimension2;
            customImageView.setLayoutParams(layoutParams);
            CustomImageView customImageView2 = (CustomImageView) this.f69932f0;
            int contentType2 = collectionItemView.getContentType();
            if (contentType2 == 2 || contentType2 == 4 || contentType2 != 6) {
                i19 = R.dimen.large_list_playlist_image_height;
            }
            float dimension3 = customImageView2.getContext().getResources().getDimension(i19);
            ViewGroup.LayoutParams layoutParams2 = customImageView2.getLayoutParams();
            layoutParams2.height = (int) dimension3;
            customImageView2.setLayoutParams(layoutParams2);
            ((CustomImageView) this.f69932f0).setAspectRatio(f11);
            ((CustomImageView) this.f69932f0).setBadgeContentItem(collectionItemView);
            e.a(this.f70004h0, spanned);
            this.f70004h0.setVisibility(iN);
            G0.w(this.f70005i0, collectionItemView);
            G0.C(this.f70005i0, collectionItemView);
            G0.t(this.f70005i0, collectionItemView);
            e.a(this.f70006j0, spannedFromHtml);
            this.f70006j0.setVisibility(i17);
            W2 w2P = this.f30570k.p();
            w2P.J(this.f70007k0, collectionItemView);
        } else {
            f10 = dimension;
            i13 = i16;
        }
        if (j17 != j11) {
            this.f69925Y.setVisibility(i13);
        }
        if ((j10 & 1024) != j11) {
            ((CustomImageView) this.f69932f0).setSmallBadgeSize(true);
            this.f70003g0.setOnClickListener(this.f70008l0);
            this.f70003g0.setOnLongClickListener(this.f70009m0);
        }
        if ((j10 & 1217) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f69932f0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 1026) != j11) {
            I2.f.f(this.f70003g0, f10);
            this.f30570k.p().a(i14, this.f69931e0, null);
        }
        if ((j10 & 1029) != j11) {
            I2.f.c(this.f70003g0, fP);
        }
        if ((j10 & 1281) != j11) {
            str2 = str;
            e.a(this.f70005i0, str2);
        } else {
            str2 = str;
        }
        if ((j10 & 1793) != j11) {
            T1.b(this.f70005i0, z16, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70010n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70010n0 = 1024L;
        }
        b0();
    }
}
