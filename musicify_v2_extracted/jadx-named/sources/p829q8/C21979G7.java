package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.G7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21979G7 extends AbstractC21962F7 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f71710o0;

    /* JADX INFO: renamed from: g0 */
    public final ConstraintLayout f71711g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f71712h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f71713i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f71714j0;

    /* JADX INFO: renamed from: k0 */
    public final CustomTextView f71715k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f71716l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnLongClickListenerC6670c f71717m0;

    /* JADX INFO: renamed from: n0 */
    public long f71718n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71710o0 = sparseIntArray;
        sparseIntArray.put(R.id.linearLayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21979G7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f71710o0);
        View view2 = (View) objArrM11671C[4];
        super(interfaceC8877f, view, view2, (ImageView) objArrM11671C[2], (CustomImageView) objArrM11671C[3], (View) objArrM11671C[1]);
        this.f71718n0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71632X.setTag(null);
        this.f71633Y.setTag(null);
        ((CustomImageView) this.f71640f0).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f71711g0 = constraintLayout;
        constraintLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        this.f71712h0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[6];
        this.f71713i0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[7];
        this.f71714j0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[8];
        this.f71715k0 = customTextView4;
        customTextView4.setTag(null);
        this.f71639e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71716l0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71717m0 = new ViewOnLongClickListenerC6670c(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71718n0 |= 1;
            }
            return true;
        }
        if (i11 == 271) {
            synchronized (this) {
                this.f71718n0 |= 32;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71718n0 |= 64;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f71718n0 |= 128;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71718n0 |= 256;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71718n0 |= 512;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71635a0;
        int i11 = this.f71636b0;
        CollectionItemView collectionItemView = this.f71634Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71635a0;
        int i10 = this.f71636b0;
        CollectionItemView collectionItemView = this.f71634Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71634Z = collectionItemView;
            synchronized (this) {
                this.f71718n0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71636b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71718n0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (264 == i10) {
            this.f71637c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71718n0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isUsedInSwipingLists);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71635a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71718n0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f71638d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f71718n0 |= 16;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01bf A[PHI: r2
      0x01bf: PHI (r2v5 long) = (r2v4 long), (r2v35 long) binds: [B:102:0x0199, B:114:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x012d A[PHI: r2
      0x012d: PHI (r2v40 long) = (r2v1 long), (r2v44 long) binds: [B:58:0x0108, B:67:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0177 A[PHI: r2
      0x0177: PHI (r2v3 long) = (r2v2 long), (r2v37 long) binds: [B:84:0x015c, B:90:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        int iM28649N;
        boolean zIsExplicit;
        int i10;
        boolean z10;
        boolean z11;
        String strM19428k;
        String strM28648M;
        float imageAspectRatio;
        String imageUrl;
        String[] imageUrls;
        String str;
        int i11;
        float dimension;
        float fM28651P;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        int i12;
        float f10;
        int i13;
        String str2;
        String title;
        synchronized (this) {
            j10 = this.f71718n0;
            this.f71718n0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71634Z;
        int i14 = this.f71636b0;
        boolean z12 = this.f71637c0;
        int i15 = this.f71638d0;
        int i16 = 0;
        if ((1989 & j10) != 0) {
            long j13 = j10 & 1025;
            j11 = 0;
            if (j13 != 0) {
                iM28649N = C21996H7.m28649N(this.f31017d.getContext(), collectionItemView);
                boolean z13 = collectionItemView instanceof Playlist;
                strM19428k = z13 ? C15564i.m19428k(this.f31017d.getContext(), ((Playlist) collectionItemView).getLastModifiedDate()) : null;
                strM28648M = C21996H7.m28648M(this.f31017d.getContext(), collectionItemView);
                j12 = 1025;
                String strM19428k2 = z13 ? C15564i.m19428k(this.f31017d.getContext(), ((Playlist) collectionItemView).getLastModifiedDate()) : null;
                i10 = (strM19428k2 == null || strM19428k2.isEmpty()) ? 8 : 0;
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
                z10 = strM19428k == null;
                z11 = strM28648M == null;
                if (j13 != 0) {
                    j10 |= z10 ? 4096L : 2048L;
                }
                if ((j10 & 1025) != 0) {
                    j10 |= z11 ? 4194304L : 2097152L;
                }
            } else {
                j12 = 1025;
                iM28649N = 0;
                i10 = 0;
                z10 = false;
                z11 = false;
                strM19428k = null;
                strM28648M = null;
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
            iM28649N = 0;
            zIsExplicit = false;
            i10 = 0;
            z10 = false;
            z11 = false;
            strM19428k = null;
            strM28648M = null;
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
                    dimension = this.f71711g0.getResources().getDimension(R.dimen.smaller_margin);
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
            fM28651P = 0.0f;
        } else {
            if (j15 != j11) {
                j10 = z12 ? j10 | 1048576 : j10 | 524288;
            }
            if ((j10 & 1029) != j11) {
                fM28651P = C21996H7.m28651P(collectionItemView, z12);
            } else {
                fM28651P = 0.0f;
            }
        }
        if ((j10 & j12) != j11) {
            if (z10) {
                strM19428k = "";
            }
            if (z11) {
                strM28648M = "";
            }
            spannedFromHtml = Html.fromHtml(strM19428k);
            spannedFromHtml2 = Html.fromHtml(strM28648M);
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
            this.f71632X.setVisibility(i11);
        }
        if ((j10 & j12) != j11) {
            int i17 = i10;
            Spanned spanned = spannedFromHtml2;
            float f11 = imageAspectRatio;
            f10 = dimension;
            i13 = i16;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71632X, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            CustomImageView customImageView = (CustomImageView) this.f71640f0;
            int i18 = C21996H7.f71804c;
            int contentType = collectionItemView.getContentType();
            int i19 = R.dimen.large_list_artist_image_height;
            float dimension2 = customImageView.getContext().getResources().getDimension((contentType == 2 || contentType == 4 || contentType != 6) ? R.dimen.large_list_playlist_image_height : R.dimen.large_list_artist_image_height);
            ViewGroup.LayoutParams layoutParams = customImageView.getLayoutParams();
            layoutParams.width = (int) dimension2;
            customImageView.setLayoutParams(layoutParams);
            CustomImageView customImageView2 = (CustomImageView) this.f71640f0;
            int contentType2 = collectionItemView.getContentType();
            if (contentType2 == 2 || contentType2 == 4 || contentType2 != 6) {
                i19 = R.dimen.large_list_playlist_image_height;
            }
            float dimension3 = customImageView2.getContext().getResources().getDimension(i19);
            ViewGroup.LayoutParams layoutParams2 = customImageView2.getLayoutParams();
            layoutParams2.height = (int) dimension3;
            customImageView2.setLayoutParams(layoutParams2);
            ((CustomImageView) this.f71640f0).setAspectRatio(f11);
            ((CustomImageView) this.f71640f0).setBadgeContentItem(collectionItemView);
            C2177e.m3548a(this.f71712h0, spanned);
            this.f71712h0.setVisibility(iM28649N);
            C21972G0.m28632w(this.f71713i0, collectionItemView);
            C21972G0.m28605C(this.f71713i0, collectionItemView);
            C21972G0.m28629t(this.f71713i0, collectionItemView);
            C2177e.m3548a(this.f71714j0, spannedFromHtml);
            this.f71714j0.setVisibility(i17);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            c22245w2Mo11711p.m28831J(this.f71715k0, collectionItemView);
        } else {
            f10 = dimension;
            i13 = i16;
        }
        if (j17 != j11) {
            this.f71633Y.setVisibility(i13);
        }
        if ((j10 & 1024) != j11) {
            ((CustomImageView) this.f71640f0).setSmallBadgeSize(true);
            this.f71711g0.setOnClickListener(this.f71716l0);
            this.f71711g0.setOnLongClickListener(this.f71717m0);
        }
        if ((j10 & 1217) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f71640f0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 1026) != j11) {
            C2178f.m3554f(this.f71711g0, f10);
            this.f31023k.mo11711p().mo16523a(i14, this.f71639e0, null);
        }
        if ((j10 & 1029) != j11) {
            C2178f.m3551c(this.f71711g0, fM28651P);
        }
        if ((j10 & 1281) != j11) {
            str2 = str;
            C2177e.m3548a(this.f71713i0, str2);
        } else {
            str2 = str;
        }
        if ((j10 & 1793) != j11) {
            C22193T1.m28764b(this.f71713i0, z16, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71718n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71718n0 = 1024L;
        }
        m11684b0();
    }
}
