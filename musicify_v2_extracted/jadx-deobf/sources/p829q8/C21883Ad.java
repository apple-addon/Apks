package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.views.SocialBadgeView;
import java.util.Collection;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Ad */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21883Ad extends AbstractC22760zd {

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f71278p0;

    /* JADX INFO: renamed from: l0 */
    public final ContentArtDancingBarView f71279l0;

    /* JADX INFO: renamed from: m0 */
    public final CustomImageView f71280m0;

    /* JADX INFO: renamed from: n0 */
    public final SocialBadgeView f71281n0;

    /* JADX INFO: renamed from: o0 */
    public long f71282o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71278p0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.image_view_container, 11);
        sparseIntArray.put(R.id.text_layout, 12);
    }

    public C21883Ad(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, f71278p0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[10];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[8];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[4];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        C8889p c8889p = new C8889p((ViewStub) objArrM11671C[1]);
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrM11671C[6];
        super(interfaceC8877f, view, customTextView, customTextView2, frameLayout, customImageView, c8889p, contentArtDancingBarView, (CustomTextView) objArrM11671C[9]);
        this.f71282o0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f75797X.setTag(null);
        this.f75798Y.setTag(null);
        this.f75799Z.setTag(null);
        this.f75800a0.setTag(null);
        this.f75801b0.f31052e = this;
        this.f75802c0.setTag(null);
        ((RelativeLayout) objArrM11671C[0]).setTag(null);
        ContentArtDancingBarView contentArtDancingBarView2 = (ContentArtDancingBarView) objArrM11671C[3];
        this.f71279l0 = contentArtDancingBarView2;
        contentArtDancingBarView2.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrM11671C[5];
        this.f71280m0 = customImageView2;
        customImageView2.setTag(null);
        SocialBadgeView socialBadgeView = (SocialBadgeView) objArrM11671C[7];
        this.f71281n0 = socialBadgeView;
        socialBadgeView.setTag(null);
        this.f75803d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
                this.f71282o0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71282o0 |= 256;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f71282o0 |= 512;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71282o0 |= 1024;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71282o0 |= 2048;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (45 == i10) {
            this.f75810k0 = (InterfaceC22696w0) obj;
            return true;
        }
        if (92 == i10) {
            mo28568q0((CollectionItemView) obj);
            return true;
        }
        if (219 == i10) {
            mo28570s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28566o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            mo28571t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28569r0((InterfaceC11571R0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fd A[PHI: r2
      0x00fd: PHI (r2v2 long) = (r2v1 long), (r2v31 long) binds: [B:34:0x00e7, B:40:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
        int iM28653I;
        boolean zIsPlaying;
        int positionInPlaylist;
        String title;
        synchronized (this) {
            j10 = this.f71282o0;
            this.f71282o0 = 0L;
        }
        CollectionItemView collectionItemView = this.f75804e0;
        boolean z13 = this.f75808i0;
        boolean z14 = this.f75809j0;
        int i16 = this.f75806g0;
        boolean z15 = this.f75807h0;
        InterfaceC11571R0 interfaceC11571R0 = this.f75805f0;
        Collection<CollectionItemView> collection = null;
        float f10 = 0.0f;
        if ((12033 & j10) != 0) {
            long j13 = j10 & 8193;
            if (j13 != 0) {
                iM28653I = C22014I8.m28653I(collectionItemView);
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
                iM28653I = 0;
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
                i10 = iM28653I;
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
                i10 = iM28653I;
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
            this.f75810k0.mo11711p().m28829H(this.f75797X, collectionItemView);
            C21972G0.m28629t(this.f75797X, collectionItemView);
            this.f75810k0.mo11711p().mo24262m(this.f75797X, collectionItemView);
            this.f75810k0.mo11711p().mo18848d(this.f75797X, collectionItemView, false);
            this.f75810k0.mo11711p().mo15250j(this.f75798Y, i11);
            this.f75799Z.setVisibility(i14);
            int i19 = i13;
            this.f75800a0.setVisibility(i19);
            this.f75800a0.setAspectRatio(f10);
            if (this.f75801b0.m11719a()) {
                this.f75801b0.f31049b.mo11688j0(75, collectionItemView);
            }
            int i20 = i15;
            this.f75802c0.setVisibility(i20);
            this.f75802c0.setAspectRatio(f10);
            this.f75802c0.setContentItemForDancingBar(collectionItemView);
            this.f75802c0.setPlaying(z10);
            this.f71279l0.setVisibility(i19);
            this.f71279l0.setAspectRatio(f10);
            this.f71279l0.setContentItemForDancingBar(collectionItemView);
            this.f71279l0.setPlaying(z10);
            this.f71280m0.setVisibility(i20);
            this.f71280m0.setAspectRatio(f10);
            this.f71281n0.setVisibility(i20);
            this.f71281n0.setBadgeContentItem(collectionItemView);
            this.f75803d0.setMaxLines(i10);
            this.f75810k0.mo11711p().mo15909s(this.f75803d0, collectionItemView);
            C21972G0.m28629t(this.f75803d0, collectionItemView);
        }
        if ((j10 & j11) != 0) {
            C21972G0.m28622m(this.f75810k0, this.f75800a0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            C21972G0.m28622m(this.f75810k0, this.f71280m0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 8320) != 0 && this.f75801b0.m11719a()) {
            this.f75801b0.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if ((j10 & 8196) != 0) {
            if (this.f75801b0.m11719a()) {
                this.f75801b0.f31049b.mo11688j0(219, Boolean.valueOf(z13));
            }
            if (this.f75801b0.m11719a()) {
                this.f75801b0.f31049b.mo11688j0(77, Integer.valueOf(i12));
            }
            if (!this.f75801b0.m11719a()) {
                this.f75801b0.f31048a.setVisibility(i12);
            }
        }
        if ((j10 & 8200) != 0 && this.f75801b0.m11719a()) {
            this.f75801b0.f31049b.mo11688j0(13, Boolean.valueOf(z14));
        }
        if ((j10 & 8208) != 0 && this.f75801b0.m11719a()) {
            this.f75801b0.f31049b.mo11688j0(76, Integer.valueOf(i16));
        }
        if ((j10 & 8224) != 0 && this.f75801b0.m11719a()) {
            this.f75801b0.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z15));
        }
        if ((j10 & 9217) != 0) {
            str2 = str;
            C2177e.m3548a(this.f75803d0, str2);
        } else {
            str2 = str;
        }
        if ((j10 & 11265) != 0) {
            C22193T1.m28764b(this.f75803d0, zIsExplicit, str2);
        }
        ViewDataBinding viewDataBinding = this.f75801b0.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // p829q8.AbstractC22760zd
    /* JADX INFO: renamed from: o0 */
    public final void mo28566o0(boolean z10) {
        this.f75809j0 = z10;
        synchronized (this) {
            this.f71282o0 |= 8;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22760zd
    /* JADX INFO: renamed from: p0 */
    public final void mo28567p0(InterfaceC22696w0 interfaceC22696w0) {
        this.f75810k0 = interfaceC22696w0;
    }

    @Override // p829q8.AbstractC22760zd
    /* JADX INFO: renamed from: q0 */
    public final void mo28568q0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f75804e0 = collectionItemView;
        synchronized (this) {
            this.f71282o0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22760zd
    /* JADX INFO: renamed from: r0 */
    public final void mo28569r0(InterfaceC11571R0 interfaceC11571R0) {
        this.f75805f0 = interfaceC11571R0;
        synchronized (this) {
            this.f71282o0 |= 128;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22760zd
    /* JADX INFO: renamed from: s0 */
    public final void mo28570s0(boolean z10) {
        this.f75808i0 = z10;
        synchronized (this) {
            this.f71282o0 |= 4;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22760zd
    public final void setPosition(int i10) {
        this.f75806g0 = i10;
        synchronized (this) {
            this.f71282o0 |= 16;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22760zd
    /* JADX INFO: renamed from: t0 */
    public final void mo28571t0(boolean z10) {
        this.f75807h0 = z10;
        synchronized (this) {
            this.f71282o0 |= 32;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71282o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71282o0 = 8192L;
        }
        m11684b0();
    }
}
