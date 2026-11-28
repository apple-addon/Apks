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

/* JADX INFO: renamed from: q8.yd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6218yd extends AbstractC6201xd {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f73960q0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final FrameLayout f73961j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final ContentArtDancingBarView f73962k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final CustomImageView f73963l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final ContentArtDancingBarView f73964m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final SocialBadgeView f73965n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final CustomTextView f73966o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73967p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73960q0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.image_view_container, 11);
        sparseIntArray.put(R.id.text_layout, 12);
    }

    public C6218yd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, null, f73960q0);
        CustomTextView customTextView = (CustomTextView) objArrC[10];
        FrameLayout frameLayout = (FrameLayout) objArrC[5];
        CustomImageView customImageView = (CustomImageView) objArrC[3];
        p pVar = new p((ViewStub) objArrC[1]);
        super(fVar, view, customTextView, frameLayout, customImageView, pVar);
        this.f73967p0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73870X.setTag(null);
        this.f73871Y.setTag(null);
        this.f73872Z.setTag(null);
        this.f73873a0.f30598e = this;
        ((RelativeLayout) objArrC[0]).setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrC[2];
        this.f73961j0 = frameLayout2;
        frameLayout2.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrC[4];
        this.f73962k0 = contentArtDancingBarView;
        contentArtDancingBarView.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrC[6];
        this.f73963l0 = customImageView2;
        customImageView2.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView2 = (ContentArtDancingBarView) objArrC[7];
        this.f73964m0 = contentArtDancingBarView2;
        contentArtDancingBarView2.setTag(null);
        SocialBadgeView socialBadgeView = (SocialBadgeView) objArrC[8];
        this.f73965n0 = socialBadgeView;
        socialBadgeView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[9];
        this.f73966o0 = customTextView2;
        customTextView2.setTag(null);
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
                this.f73967p0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73967p0 |= 512;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f73967p0 |= 1024;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73967p0 |= 2048;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73967p0 |= 4096;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (45 == i10) {
            this.f73880h0 = (InterfaceC6171w0) obj;
            return true;
        }
        if (92 == i10) {
            q0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (219 == i10) {
            t0(((Boolean) obj).booleanValue());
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
            u0(((Boolean) obj).booleanValue());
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

    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
        int I10;
        boolean zIsPlaying;
        synchronized (this) {
            j10 = this.f73967p0;
            this.f73967p0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73874b0;
        boolean z14 = this.f73881i0;
        boolean z15 = this.f73878f0;
        boolean z16 = this.f73879g0;
        int i17 = this.f73876d0;
        boolean z17 = this.f73877e0;
        R0 r10 = this.f73875c0;
        Collection<CollectionItemView> socialProfiles = null;
        float imageAspectRatio = 0.0f;
        if ((24065 & j10) != 0) {
            long j13 = j10 & 16385;
            if (j13 != 0) {
                I10 = I8.I(collectionItemView);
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
                I10 = 0;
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
            i10 = I10;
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
            G0.t(this.f73870X, collectionItemView);
            this.f73880h0.p().m(this.f73870X, collectionItemView);
            this.f73880h0.p().d(this.f73870X, collectionItemView, false);
            this.f73871Y.setVisibility(i14);
            this.f73872Z.setAspectRatio(imageAspectRatio);
            if (this.f73873a0.a()) {
                this.f73873a0.f30595b.j0(75, collectionItemView);
            }
            this.f73961j0.setVisibility(i13);
            this.f73962k0.setVisibility(i11);
            this.f73962k0.setAspectRatio(imageAspectRatio);
            this.f73962k0.setContentItemForDancingBar(collectionItemView);
            this.f73962k0.setPlaying(z11);
            this.f73963l0.setAspectRatio(imageAspectRatio);
            int i19 = i15;
            this.f73963l0.setVisibility(i19);
            this.f73964m0.setVisibility(i16);
            this.f73964m0.setAspectRatio(imageAspectRatio);
            this.f73964m0.setContentItemForDancingBar(collectionItemView);
            this.f73964m0.setPlaying(z11);
            this.f73965n0.setBadgeContentItem(collectionItemView);
            this.f73965n0.setVisibility(i19);
            this.f73966o0.setMaxLines(i10);
            this.f73880h0.p().s(this.f73966o0, collectionItemView);
            G0.t(this.f73966o0, collectionItemView);
        }
        if ((j10 & j11) != 0) {
            String[] strArr = imageUrls;
            G0.m(this.f73880h0, this.f73872Z, str, collectionItemView, null, null, strArr, null, null, 0.0f, null);
            G0.m(this.f73880h0, this.f73963l0, str, collectionItemView, null, null, strArr, null, null, 0.0f, null);
        }
        if ((j10 & 16640) != 0 && this.f73873a0.a()) {
            this.f73873a0.f30595b.j0(95, r10);
        }
        if ((j10 & 16392) != 0) {
            if (this.f73873a0.a()) {
                this.f73873a0.f30595b.j0(219, Boolean.valueOf(z15));
            }
            if (!this.f73873a0.a()) {
                this.f73873a0.f30594a.setVisibility(i12);
            }
        }
        if ((j10 & 16388) != 0 && this.f73873a0.a()) {
            this.f73873a0.f30595b.j0(BR.isAvailable, Boolean.valueOf(z14));
        }
        if ((j10 & 16400) != 0 && this.f73873a0.a()) {
            this.f73873a0.f30595b.j0(13, Boolean.valueOf(z16));
        }
        if ((j10 & 16416) != 0 && this.f73873a0.a()) {
            this.f73873a0.f30595b.j0(76, Integer.valueOf(i17));
        }
        if ((j10 & 16448) != 0 && this.f73873a0.a()) {
            this.f73873a0.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z17));
        }
        if ((j10 & 18433) != 0) {
            str2 = title;
            e.a(this.f73966o0, str2);
        } else {
            str2 = title;
        }
        if ((j10 & 22529) != 0) {
            T1.b(this.f73966o0, zIsExplicit, str2);
        }
        ViewDataBinding viewDataBinding = this.f73873a0.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // p338q8.AbstractC6201xd
    public final void o0(boolean z10) {
        this.f73879g0 = z10;
        synchronized (this) {
            this.f73967p0 |= 16;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC6201xd
    public final void p0(InterfaceC6171w0 interfaceC6171w0) {
        this.f73880h0 = interfaceC6171w0;
    }

    @Override // p338q8.AbstractC6201xd
    public final void q0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f73874b0 = collectionItemView;
        synchronized (this) {
            this.f73967p0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6201xd
    public final void r0(R0 r10) {
        this.f73875c0 = r10;
        synchronized (this) {
            this.f73967p0 |= 256;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6201xd
    public final void s0(boolean z10) {
        this.f73881i0 = z10;
        synchronized (this) {
            this.f73967p0 |= 4;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
    }

    @Override // p338q8.AbstractC6201xd
    public final void setPosition(int i10) {
        this.f73876d0 = i10;
        synchronized (this) {
            this.f73967p0 |= 32;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC6201xd
    public final void t0(boolean z10) {
        this.f73878f0 = z10;
        synchronized (this) {
            this.f73967p0 |= 8;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC6201xd
    public final void u0(boolean z10) {
        this.f73877e0 = z10;
        synchronized (this) {
            this.f73967p0 |= 64;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73967p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73967p0 = 16384L;
        }
        b0();
    }
}
