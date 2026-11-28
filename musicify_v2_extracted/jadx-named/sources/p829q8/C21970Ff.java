package p829q8;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Ff */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21970Ff extends AbstractC21953Ef implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: c0 */
    public final FrameLayout f71666c0;

    /* JADX INFO: renamed from: d0 */
    public final Monogram f71667d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomImageView f71668e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f71669f0;

    /* JADX INFO: renamed from: g0 */
    public long f71670g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21970Ff(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[3]);
        this.f71670g0 = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f71666c0 = frameLayout;
        frameLayout.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[1];
        this.f71667d0 = monogram;
        monogram.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        this.f71668e0 = customImageView;
        customImageView.setTag(null);
        this.f71596X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71669f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f71670g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71670g0 |= 16;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71670g0 |= 32;
            }
            return true;
        }
        if (i11 != 68) {
            return false;
        }
        synchronized (this) {
            this.f71670g0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71597Y;
        CollectionItemView collectionItemView = this.f71598Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2734x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (241 == i10) {
            this.f71599a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71670g0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isPageHeader);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            mo28599o0((CollectionItemView) obj);
            return true;
        }
        if (342 == i10) {
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71597Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f71670g0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d2 A[PHI: r2
      0x00d2: PHI (r2v1 long) = (r2v0 long), (r2v47 long) binds: [B:7:0x0018, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        float dimension2;
        float dimension3;
        float dimension4;
        float dimension5;
        float dimension6;
        int i10;
        int i11;
        int i12;
        int i13;
        String title;
        String string;
        String caption;
        String str;
        String str2;
        int i14;
        int i15;
        String imageUrl;
        int i16;
        Resources resources;
        int i17;
        synchronized (this) {
            j10 = this.f71670g0;
            this.f71670g0 = 0L;
        }
        boolean z10 = this.f71599a0;
        CollectionItemView collectionItemView = this.f71598Z;
        long j11 = 195;
        long j12 = 8192;
        long j13 = 130;
        if ((j10 & 195) == 0) {
            j11 = 195;
            j12 = 8192;
            dimension = 0.0f;
            dimension2 = 0.0f;
            dimension3 = 0.0f;
            dimension4 = 0.0f;
            dimension5 = 0.0f;
            dimension6 = 0.0f;
        } else {
            if ((j10 & 130) != 0) {
                j10 |= z10 ? 170525184L : 85262592L;
            }
            if ((j10 & 195) != 0) {
                j10 = z10 ? j10 | 8192 : j10 | 4096;
            }
            if ((j10 & 130) != 0) {
                dimension5 = this.f71596X.getResources().getDimension(z10 ? R.dimen.profile_badge_caption_foryou_size : R.dimen.profile_badge_caption_size);
                Resources resources2 = this.f71668e0.getResources();
                dimension2 = z10 ? resources2.getDimension(R.dimen.profile_foryou) : resources2.getDimension(R.dimen.profile_actionbar_image);
                dimension6 = z10 ? this.f71667d0.getResources().getDimension(R.dimen.profile_foryou) : this.f71667d0.getResources().getDimension(R.dimen.profile_actionbar_image);
                dimension = z10 ? this.f71666c0.getResources().getDimension(R.dimen.profile_foryou) : this.f71666c0.getResources().getDimension(R.dimen.profile_actionbar);
                dimension3 = this.f71596X.getResources().getDimension(z10 ? R.dimen.profile_badge_foryou_padding : R.dimen.profile_badge_actionbar_padding);
                if (z10) {
                    resources = this.f71667d0.getResources();
                    i17 = R.dimen.profile_foryou_monogram_textsize;
                } else {
                    resources = this.f71667d0.getResources();
                    i17 = R.dimen.profile_actionbar_monogram_textsize;
                }
                dimension4 = resources.getDimension(i17);
            } else {
                j11 = 195;
                j12 = 8192;
                dimension = 0.0f;
                dimension2 = 0.0f;
                dimension3 = 0.0f;
                dimension4 = 0.0f;
                dimension5 = 0.0f;
                dimension6 = 0.0f;
            }
        }
        int i18 = 0;
        if ((241 & j10) != r4) {
            if ((j10 & 145) != r4) {
                title = collectionItemView != null ? collectionItemView.getTitle() : null;
                string = this.f71666c0.getResources().getString(R.string.ax_view_profile_button, title);
            } else {
                title = null;
                string = null;
            }
            long j14 = j10 & 161;
            if (j14 != r4) {
                imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
                boolean z11 = imageUrl == null;
                boolean z12 = imageUrl != null;
                if (j14 != r4) {
                    j10 |= z11 ? 536870912L : 268435456L;
                }
                if ((j10 & 161) != 0) {
                    j10 |= z12 ? 8388608L : 4194304L;
                }
                i14 = z11 ? 0 : 8;
                i15 = z12 ? 0 : 8;
            } else {
                i14 = 0;
                i15 = 0;
                imageUrl = null;
            }
            long j15 = j10 & 193;
            if (j15 != r4) {
                caption = collectionItemView != null ? collectionItemView.getCaption() : null;
                boolean z13 = caption != null;
                if (j15 != r4) {
                    j10 |= z13 ? 32768L : 16384L;
                }
                i16 = z13 ? 0 : 8;
            } else {
                i16 = 0;
                caption = null;
            }
            long j16 = j10 & 129;
            if (j16 != r4) {
                boolean zIsAvailable = collectionItemView != null ? collectionItemView.isAvailable() : false;
                if (j16 != r4) {
                    j10 |= !zIsAvailable ? 2048L : 1024L;
                }
                if (!zIsAvailable) {
                    i18 = 8;
                }
            }
            i12 = i14;
            i13 = i16;
            i10 = i18;
            str = imageUrl;
            i11 = i15;
        } else {
            j13 = 130;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            title = null;
            string = null;
            caption = null;
            str = null;
        }
        if ((j10 & j12) != r4 && collectionItemView != null) {
            caption = collectionItemView.getCaption();
        }
        long j17 = j10 & j11;
        if (j17 != r4) {
            str2 = z10 ? caption : null;
        } else {
            str2 = null;
        }
        if ((j10 & j13) != r4) {
            FrameLayout frameLayout = this.f71666c0;
            DateFormat dateFormat = C21972G0.f71679a;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int i19 = (int) dimension;
            layoutParams.width = i19;
            frameLayout.setLayoutParams(layoutParams);
            FrameLayout frameLayout2 = this.f71666c0;
            ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
            layoutParams2.height = i19;
            frameLayout2.setLayoutParams(layoutParams2);
            Monogram monogram = this.f71667d0;
            ViewGroup.LayoutParams layoutParams3 = monogram.getLayoutParams();
            int i20 = (int) dimension6;
            layoutParams3.width = i20;
            monogram.setLayoutParams(layoutParams3);
            Monogram monogram2 = this.f71667d0;
            ViewGroup.LayoutParams layoutParams4 = monogram2.getLayoutParams();
            layoutParams4.height = i20;
            monogram2.setLayoutParams(layoutParams4);
            this.f71667d0.setInitialsSize(dimension4);
            CustomImageView customImageView = this.f71668e0;
            ViewGroup.LayoutParams layoutParams5 = customImageView.getLayoutParams();
            int i21 = (int) dimension2;
            layoutParams5.width = i21;
            customImageView.setLayoutParams(layoutParams5);
            CustomImageView customImageView2 = this.f71668e0;
            ViewGroup.LayoutParams layoutParams6 = customImageView2.getLayoutParams();
            layoutParams6.height = i21;
            customImageView2.setLayoutParams(layoutParams6);
            CustomTextView customTextView = this.f71596X;
            ViewGroup.LayoutParams layoutParams7 = customTextView.getLayoutParams();
            int i22 = (int) dimension5;
            layoutParams7.width = i22;
            customTextView.setLayoutParams(layoutParams7);
            CustomTextView customTextView2 = this.f71596X;
            ViewGroup.LayoutParams layoutParams8 = customTextView2.getLayoutParams();
            layoutParams8.height = i22;
            customTextView2.setLayoutParams(layoutParams8);
            C21972G0.m28634y(this.f71596X, dimension3);
            C21972G0.m28603A(this.f71596X, dimension3, 0.0f);
        }
        if ((j10 & 129) != r4) {
            this.f71666c0.setVisibility(i10);
        }
        if ((j10 & 128) != r4) {
            this.f71666c0.setOnClickListener(this.f71669f0);
        }
        if ((j10 & 145) != r4) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f71666c0.setContentDescription(string);
            }
            this.f71667d0.setUserName(title);
        }
        if ((j10 & 161) != r4) {
            this.f71667d0.setVisibility(i12);
            this.f71668e0.setVisibility(i11);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71668e0, str, null, null, null, null, null, null, 0.0f, null);
        }
        if (j17 != r4) {
            C2177e.m3548a(this.f71596X, str2);
        }
        if ((j10 & 193) != r4) {
            this.f71596X.setVisibility(i13);
        }
    }

    @Override // p829q8.AbstractC21953Ef
    /* JADX INFO: renamed from: o0 */
    public final void mo28599o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f71598Z = collectionItemView;
        synchronized (this) {
            this.f71670g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71670g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71670g0 = 128L;
        }
        m11684b0();
    }
}
