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

/* JADX INFO: renamed from: q8.yd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22743yd extends AbstractC22726xd {

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f75668q0;

    /* JADX INFO: renamed from: j0 */
    public final FrameLayout f75669j0;

    /* JADX INFO: renamed from: k0 */
    public final ContentArtDancingBarView f75670k0;

    /* JADX INFO: renamed from: l0 */
    public final CustomImageView f75671l0;

    /* JADX INFO: renamed from: m0 */
    public final ContentArtDancingBarView f75672m0;

    /* JADX INFO: renamed from: n0 */
    public final SocialBadgeView f75673n0;

    /* JADX INFO: renamed from: o0 */
    public final CustomTextView f75674o0;

    /* JADX INFO: renamed from: p0 */
    public long f75675p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75668q0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.image_view_container, 11);
        sparseIntArray.put(R.id.text_layout, 12);
    }

    public C22743yd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, f75668q0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[10];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[5];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[3];
        C8889p c8889p = new C8889p((ViewStub) objArrM11671C[1]);
        super(interfaceC8877f, view, customTextView, frameLayout, customImageView, c8889p);
        this.f75675p0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f75578X.setTag(null);
        this.f75579Y.setTag(null);
        this.f75580Z.setTag(null);
        this.f75581a0.f31052e = this;
        ((RelativeLayout) objArrM11671C[0]).setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrM11671C[2];
        this.f75669j0 = frameLayout2;
        frameLayout2.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrM11671C[4];
        this.f75670k0 = contentArtDancingBarView;
        contentArtDancingBarView.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrM11671C[6];
        this.f75671l0 = customImageView2;
        customImageView2.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView2 = (ContentArtDancingBarView) objArrM11671C[7];
        this.f75672m0 = contentArtDancingBarView2;
        contentArtDancingBarView2.setTag(null);
        SocialBadgeView socialBadgeView = (SocialBadgeView) objArrM11671C[8];
        this.f75673n0 = socialBadgeView;
        socialBadgeView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[9];
        this.f75674o0 = customTextView2;
        customTextView2.setTag(null);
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
                this.f75675p0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f75675p0 |= 512;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f75675p0 |= 1024;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f75675p0 |= 2048;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f75675p0 |= 4096;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (45 == i10) {
            this.f75588h0 = (InterfaceC22696w0) obj;
            return true;
        }
        if (92 == i10) {
            mo29085q0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            mo29087s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (219 == i10) {
            mo29088t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo29083o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            mo29089u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo29086r0((InterfaceC11571R0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        String[] imageUrls;
        String title;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean zIsExplicit;
        String str;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        int i15;
        int i16;
        String str2;
        int iM28653I;
        boolean zIsPlaying;
        synchronized (this) {
            j10 = this.f75675p0;
            this.f75675p0 = 0L;
        }
        CollectionItemView collectionItemView = this.f75582b0;
        boolean z14 = this.f75589i0;
        boolean z15 = this.f75586f0;
        boolean z16 = this.f75587g0;
        int i17 = this.f75584d0;
        boolean z17 = this.f75585e0;
        InterfaceC11571R0 interfaceC11571R0 = this.f75583c0;
        Collection<CollectionItemView> socialProfiles = null;
        float imageAspectRatio = 0.0f;
        if ((24065 & j10) != 0) {
            long j13 = j10 & 16385;
            if (j13 != 0) {
                iM28653I = C22014I8.m28653I(collectionItemView);
                if (collectionItemView != null) {
                    socialProfiles = collectionItemView.getSocialProfiles();
                    zIsPlaying = collectionItemView.isPlaying();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    socialProfiles = null;
                    zIsPlaying = false;
                }
                if (j13 != 0) {
                    j10 |= zIsPlaying ? 1048576L : 524288L;
                }
                z10 = socialProfiles != null;
                i11 = zIsPlaying ? 0 : 8;
                if ((j10 & 16385) != 0) {
                    j10 = z10 ? j10 | 4194304 : j10 | 2097152;
                }
            } else {
                imageAspectRatio = 0.0f;
                socialProfiles = null;
                z10 = false;
                iM28653I = 0;
                zIsPlaying = false;
                i11 = 0;
            }
            if ((j10 & 22529) == 0 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 17921) == 0 || collectionItemView == null) {
                imageUrls = null;
                str = null;
                j12 = 4194304;
            } else {
                String imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
                str = imageUrl;
                j12 = 4194304;
            }
            i10 = iM28653I;
            z11 = zIsPlaying;
            j11 = 17921;
        } else {
            j11 = 17921;
            j12 = 4194304;
            imageUrls = null;
            title = null;
            z10 = false;
            i10 = 0;
            z11 = false;
            i11 = 0;
            zIsExplicit = false;
            i17 = i17;
            str = null;
        }
        long j14 = j10 & 16392;
        if (j14 != 0) {
            if (j14 != 0) {
                j10 |= z15 ? 1073741824L : 536870912L;
            }
            i12 = z15 ? 0 : 8;
        } else {
            i12 = 0;
        }
        if ((j10 & j12) == 0) {
            z12 = false;
        } else {
            if ((socialProfiles != null ? socialProfiles.size() : 0) > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        long j15 = j10 & 16385;
        if (j15 != 0) {
            if (!z10) {
                z12 = false;
            }
            if (j15 != 0) {
                j10 |= z12 ? 16842752L : 8421376L;
            }
            i13 = z12 ? 8 : 0;
            int i18 = z12 ? 0 : 8;
            z13 = i18 == 0;
            if ((j10 & 16385) != 0) {
                j10 |= z13 ? 67371008L : 33685504L;
            }
            i14 = i18;
            i15 = z13 ? 0 : 8;
        } else {
            i13 = 0;
            z13 = false;
            i14 = 0;
            i15 = 0;
        }
        long j16 = j10 & 16385;
        if (j16 != 0) {
            boolean z18 = z13 ? z11 : false;
            if (j16 != 0) {
                j10 |= z18 ? 268435456L : 134217728L;
            }
            i16 = z18 ? 0 : 8;
        } else {
            i16 = 0;
        }
        if ((j10 & 16385) != 0) {
            C21972G0.m28629t(this.f75578X, collectionItemView);
            this.f75588h0.mo11711p().mo24262m(this.f75578X, collectionItemView);
            this.f75588h0.mo11711p().mo18848d(this.f75578X, collectionItemView, false);
            this.f75579Y.setVisibility(i14);
            this.f75580Z.setAspectRatio(imageAspectRatio);
            if (this.f75581a0.m11719a()) {
                this.f75581a0.f31049b.mo11688j0(75, collectionItemView);
            }
            this.f75669j0.setVisibility(i13);
            this.f75670k0.setVisibility(i11);
            this.f75670k0.setAspectRatio(imageAspectRatio);
            this.f75670k0.setContentItemForDancingBar(collectionItemView);
            this.f75670k0.setPlaying(z11);
            this.f75671l0.setAspectRatio(imageAspectRatio);
            int i19 = i15;
            this.f75671l0.setVisibility(i19);
            this.f75672m0.setVisibility(i16);
            this.f75672m0.setAspectRatio(imageAspectRatio);
            this.f75672m0.setContentItemForDancingBar(collectionItemView);
            this.f75672m0.setPlaying(z11);
            this.f75673n0.setBadgeContentItem(collectionItemView);
            this.f75673n0.setVisibility(i19);
            this.f75674o0.setMaxLines(i10);
            this.f75588h0.mo11711p().mo15909s(this.f75674o0, collectionItemView);
            C21972G0.m28629t(this.f75674o0, collectionItemView);
        }
        if ((j10 & j11) != 0) {
            String[] strArr = imageUrls;
            C21972G0.m28622m(this.f75588h0, this.f75580Z, str, collectionItemView, null, null, strArr, null, null, 0.0f, null);
            C21972G0.m28622m(this.f75588h0, this.f75671l0, str, collectionItemView, null, null, strArr, null, null, 0.0f, null);
        }
        if ((j10 & 16640) != 0 && this.f75581a0.m11719a()) {
            this.f75581a0.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if ((j10 & 16392) != 0) {
            if (this.f75581a0.m11719a()) {
                this.f75581a0.f31049b.mo11688j0(219, Boolean.valueOf(z15));
            }
            if (!this.f75581a0.m11719a()) {
                this.f75581a0.f31048a.setVisibility(i12);
            }
        }
        if ((j10 & 16388) != 0 && this.f75581a0.m11719a()) {
            this.f75581a0.f31049b.mo11688j0(C13449BR.isAvailable, Boolean.valueOf(z14));
        }
        if ((j10 & 16400) != 0 && this.f75581a0.m11719a()) {
            this.f75581a0.f31049b.mo11688j0(13, Boolean.valueOf(z16));
        }
        if ((j10 & 16416) != 0 && this.f75581a0.m11719a()) {
            this.f75581a0.f31049b.mo11688j0(76, Integer.valueOf(i17));
        }
        if ((j10 & 16448) != 0 && this.f75581a0.m11719a()) {
            this.f75581a0.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z17));
        }
        if ((j10 & 18433) != 0) {
            str2 = title;
            C2177e.m3548a(this.f75674o0, str2);
        } else {
            str2 = title;
        }
        if ((j10 & 22529) != 0) {
            C22193T1.m28764b(this.f75674o0, zIsExplicit, str2);
        }
        ViewDataBinding viewDataBinding = this.f75581a0.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: o0 */
    public final void mo29083o0(boolean z10) {
        this.f75587g0 = z10;
        synchronized (this) {
            this.f75675p0 |= 16;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: p0 */
    public final void mo29084p0(InterfaceC22696w0 interfaceC22696w0) {
        this.f75588h0 = interfaceC22696w0;
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: q0 */
    public final void mo29085q0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f75582b0 = collectionItemView;
        synchronized (this) {
            this.f75675p0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: r0 */
    public final void mo29086r0(InterfaceC11571R0 interfaceC11571R0) {
        this.f75583c0 = interfaceC11571R0;
        synchronized (this) {
            this.f75675p0 |= 256;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: s0 */
    public final void mo29087s0(boolean z10) {
        this.f75589i0 = z10;
        synchronized (this) {
            this.f75675p0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
    }

    @Override // p829q8.AbstractC22726xd
    public final void setPosition(int i10) {
        this.f75584d0 = i10;
        synchronized (this) {
            this.f75675p0 |= 32;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: t0 */
    public final void mo29088t0(boolean z10) {
        this.f75586f0 = z10;
        synchronized (this) {
            this.f75675p0 |= 8;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22726xd
    /* JADX INFO: renamed from: u0 */
    public final void mo29089u0(boolean z10) {
        this.f75585e0 = z10;
        synchronized (this) {
            this.f75675p0 |= 64;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75675p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75675p0 = 16384L;
        }
        m11684b0();
    }
}
