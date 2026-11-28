package p338q8;

import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.views.SocialBadgeView;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ad extends AbstractC6235zd {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f69570p0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final ContentArtDancingBarView f69571l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final CustomImageView f69572m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final SocialBadgeView f69573n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f69574o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69570p0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.image_view_container, 11);
        sparseIntArray.put(R.id.text_layout, 12);
    }

    public Ad(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, null, f69570p0);
        CustomTextView customTextView = (CustomTextView) objArrC[10];
        CustomTextView customTextView2 = (CustomTextView) objArrC[8];
        FrameLayout frameLayout = (FrameLayout) objArrC[4];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        p pVar = new p((ViewStub) objArrC[1]);
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrC[6];
        super(fVar, view, customTextView, customTextView2, frameLayout, customImageView, pVar, contentArtDancingBarView, (CustomTextView) objArrC[9]);
        this.f69574o0 = -1L;
        k(InterfaceC6171w0.class);
        this.f74089X.setTag(null);
        this.f74090Y.setTag(null);
        this.f74091Z.setTag(null);
        this.f74092a0.setTag(null);
        this.f74093b0.f30598e = this;
        this.f74094c0.setTag(null);
        ((RelativeLayout) objArrC[0]).setTag(null);
        ContentArtDancingBarView contentArtDancingBarView2 = (ContentArtDancingBarView) objArrC[3];
        this.f69571l0 = contentArtDancingBarView2;
        contentArtDancingBarView2.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrC[5];
        this.f69572m0 = customImageView2;
        customImageView2.setTag(null);
        SocialBadgeView socialBadgeView = (SocialBadgeView) objArrC[7];
        this.f69573n0 = socialBadgeView;
        socialBadgeView.setTag(null);
        this.f74095d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f69574o0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f69574o0 |= 256;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f69574o0 |= 512;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f69574o0 |= 1024;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f69574o0 |= 2048;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (45 == i10) {
            this.f74102k0 = (InterfaceC6171w0) obj;
            return true;
        }
        if (92 == i10) {
            q0((CollectionItemView) obj);
            return true;
        }
        if (219 == i10) {
            s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        r0((R0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fd A[PHI: r2
      0x00fd: PHI (r2v2 long) = (r2v1 long), (r2v31 long) binds: [B:34:0x00e7, B:40:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        String imageUrl;
        String[] imageUrls;
        String str;
        boolean zIsExplicit;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        int i14;
        int i15;
        String str2;
        float imageAspectRatio;
        Collection<CollectionItemView> socialProfiles;
        int I10;
        boolean zIsPlaying;
        int positionInPlaylist;
        String title;
        synchronized (this) {
            j10 = this.f69574o0;
            this.f69574o0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74096e0;
        boolean z13 = this.f74100i0;
        boolean z14 = this.f74101j0;
        int i16 = this.f74098g0;
        boolean z15 = this.f74099h0;
        R0 r10 = this.f74097f0;
        Collection<CollectionItemView> collection = null;
        float f10 = 0.0f;
        if ((12033 & j10) != 0) {
            long j13 = j10 & 8193;
            if (j13 != 0) {
                I10 = I8.I(collectionItemView);
                if (collectionItemView != null) {
                    socialProfiles = collectionItemView.getSocialProfiles();
                    zIsPlaying = collectionItemView.isPlaying();
                    positionInPlaylist = collectionItemView.getPositionInPlaylist();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    socialProfiles = null;
                    zIsPlaying = false;
                    positionInPlaylist = 0;
                }
                z11 = socialProfiles != null;
                if (j13 != 0) {
                    j10 = z11 ? j10 | 524288 : j10 | 262144;
                }
            } else {
                imageAspectRatio = 0.0f;
                socialProfiles = null;
                I10 = 0;
                zIsPlaying = false;
                positionInPlaylist = 0;
                z11 = false;
            }
            if ((j10 & 11265) == 0 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 8961) == 0 || collectionItemView == null) {
                str = title;
                j11 = 8961;
                imageUrls = null;
                i10 = I10;
                collection = socialProfiles;
                f10 = imageAspectRatio;
                imageUrl = null;
                z10 = zIsPlaying;
                j12 = 524288;
                i11 = positionInPlaylist;
            } else {
                str = title;
                collection = socialProfiles;
                f10 = imageAspectRatio;
                imageUrl = collectionItemView.getImageUrl();
                i10 = I10;
                imageUrls = collectionItemView.getImageUrls();
                j11 = 8961;
                z10 = zIsPlaying;
                j12 = 524288;
                i11 = positionInPlaylist;
            }
        } else {
            j11 = 8961;
            j12 = 524288;
            imageUrl = null;
            imageUrls = null;
            str = null;
            zIsExplicit = false;
            i10 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
        }
        long j14 = j10 & 8196;
        if (j14 == 0) {
            i12 = 0;
        } else {
            if (j14 != 0) {
                j10 |= z13 ? 8388608L : 4194304L;
            }
            if (z13) {
                i12 = 0;
            } else {
                i12 = 8;
            }
        }
        if ((j10 & j12) == 0) {
            z12 = false;
        } else {
            if ((collection != null ? collection.size() : 0) > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        long j15 = j10 & 8193;
        if (j15 != 0) {
            if (!z11) {
                z12 = false;
            }
            if (j15 != 0) {
                j10 |= z12 ? 32768L : 16384L;
            }
            int i17 = z12 ? 8 : 0;
            boolean z16 = i17 == 0;
            boolean z17 = i17 == 0;
            if ((j10 & 8193) != 0) {
                j10 |= z16 ? 33554432L : 16777216L;
            }
            if ((j10 & 8193) != 0) {
                j10 |= z17 ? 131072L : 65536L;
            }
            char c10 = z16 ? '\b' : (char) 0;
            int i18 = z17 ? 8 : 0;
            boolean z18 = c10 == 0;
            if ((j10 & 8193) != 0) {
                j10 |= z18 ? 2097152L : 1048576L;
            }
            i13 = i17;
            i14 = i18;
            i15 = z18 ? 0 : 8;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if ((j10 & 8193) != 0) {
            this.f74102k0.p().H(this.f74089X, collectionItemView);
            G0.t(this.f74089X, collectionItemView);
            this.f74102k0.p().m(this.f74089X, collectionItemView);
            this.f74102k0.p().d(this.f74089X, collectionItemView, false);
            this.f74102k0.p().j(this.f74090Y, i11);
            this.f74091Z.setVisibility(i14);
            int i19 = i13;
            this.f74092a0.setVisibility(i19);
            this.f74092a0.setAspectRatio(f10);
            if (this.f74093b0.a()) {
                this.f74093b0.f30595b.j0(75, collectionItemView);
            }
            int i20 = i15;
            this.f74094c0.setVisibility(i20);
            this.f74094c0.setAspectRatio(f10);
            this.f74094c0.setContentItemForDancingBar(collectionItemView);
            this.f74094c0.setPlaying(z10);
            this.f69571l0.setVisibility(i19);
            this.f69571l0.setAspectRatio(f10);
            this.f69571l0.setContentItemForDancingBar(collectionItemView);
            this.f69571l0.setPlaying(z10);
            this.f69572m0.setVisibility(i20);
            this.f69572m0.setAspectRatio(f10);
            this.f69573n0.setVisibility(i20);
            this.f69573n0.setBadgeContentItem(collectionItemView);
            this.f74095d0.setMaxLines(i10);
            this.f74102k0.p().s(this.f74095d0, collectionItemView);
            G0.t(this.f74095d0, collectionItemView);
        }
        if ((j10 & j11) != 0) {
            G0.m(this.f74102k0, this.f74092a0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            G0.m(this.f74102k0, this.f69572m0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 8320) != 0 && this.f74093b0.a()) {
            this.f74093b0.f30595b.j0(95, r10);
        }
        if ((j10 & 8196) != 0) {
            if (this.f74093b0.a()) {
                this.f74093b0.f30595b.j0(219, Boolean.valueOf(z13));
            }
            if (this.f74093b0.a()) {
                this.f74093b0.f30595b.j0(77, Integer.valueOf(i12));
            }
            if (!this.f74093b0.a()) {
                this.f74093b0.f30594a.setVisibility(i12);
            }
        }
        if ((j10 & 8200) != 0 && this.f74093b0.a()) {
            this.f74093b0.f30595b.j0(13, Boolean.valueOf(z14));
        }
        if ((j10 & 8208) != 0 && this.f74093b0.a()) {
            this.f74093b0.f30595b.j0(76, Integer.valueOf(i16));
        }
        if ((j10 & 8224) != 0 && this.f74093b0.a()) {
            this.f74093b0.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z15));
        }
        if ((j10 & 9217) != 0) {
            str2 = str;
            e.a(this.f74095d0, str2);
        } else {
            str2 = str;
        }
        if ((j10 & 11265) != 0) {
            T1.b(this.f74095d0, zIsExplicit, str2);
        }
        ViewDataBinding viewDataBinding = this.f74093b0.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // p338q8.AbstractC6235zd
    public final void o0(boolean z10) {
        this.f74101j0 = z10;
        synchronized (this) {
            this.f69574o0 |= 8;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC6235zd
    public final void p0(InterfaceC6171w0 interfaceC6171w0) {
        this.f74102k0 = interfaceC6171w0;
    }

    @Override // p338q8.AbstractC6235zd
    public final void q0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f74096e0 = collectionItemView;
        synchronized (this) {
            this.f69574o0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6235zd
    public final void r0(R0 r10) {
        this.f74097f0 = r10;
        synchronized (this) {
            this.f69574o0 |= 128;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6235zd
    public final void s0(boolean z10) {
        this.f74100i0 = z10;
        synchronized (this) {
            this.f69574o0 |= 4;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC6235zd
    public final void setPosition(int i10) {
        this.f74098g0 = i10;
        synchronized (this) {
            this.f69574o0 |= 16;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC6235zd
    public final void t0(boolean z10) {
        this.f74099h0 = z10;
        synchronized (this) {
            this.f69574o0 |= 32;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69574o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69574o0 = 8192L;
        }
        b0();
    }
}
