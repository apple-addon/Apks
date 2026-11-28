package p829q8;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import java.text.DateFormat;
import p173I2.C2173a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Vd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22239Vd extends AbstractC22081M7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public final CustomTextToggleButton f73094g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomImageView f73095h0;

    /* JADX INFO: renamed from: i0 */
    public final Monogram f73096i0;

    /* JADX INFO: renamed from: j0 */
    public final ImageView f73097j0;

    /* JADX INFO: renamed from: k0 */
    public final CustomTextView f73098k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f73099l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f73100m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnClickListenerC6669b f73101n0;

    /* JADX INFO: renamed from: o0 */
    public long f73102o0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22239Vd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, null);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[1], (FrameLayout) objArrM11671C[2], (CustomImageView) objArrM11671C[6], (FrameLayout) objArrM11671C[0], (CustomImageView) objArrM11671C[5], (CustomTextView) objArrM11671C[8]);
        this.f73102o0 = -1L;
        ((ImageView) this.f72239c0).setTag(null);
        ((FrameLayout) this.f72240d0).setTag(null);
        CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) objArrM11671C[10];
        this.f73094g0 = customTextToggleButton;
        customTextToggleButton.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[3];
        this.f73095h0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[4];
        this.f73096i0 = monogram;
        monogram.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[7];
        this.f73097j0 = imageView;
        imageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[9];
        this.f73098k0 = customTextView;
        customTextView.setTag(null);
        this.f72234X.setTag(null);
        ((FrameLayout) this.f72241e0).setTag(null);
        ((CustomImageView) this.f72242f0).setTag(null);
        this.f72235Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73099l0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73100m0 = new ViewOnClickListenerC6669b(this, 2);
        this.f73101n0 = new ViewOnClickListenerC6669b(this, 3);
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
                this.f73102o0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73102o0 |= 8;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73102o0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f72237a0;
            int i11 = this.f72238b0;
            CollectionItemView collectionItemView = this.f72236Z;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo15844n(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f72237a0;
            int i12 = this.f72238b0;
            CollectionItemView collectionItemView2 = this.f72236Z;
            if (interfaceC11571R1 != null) {
                interfaceC11571R1.mo2737z(i12, view, collectionItemView2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R2 = this.f72237a0;
        int i13 = this.f72238b0;
        CollectionItemView collectionItemView3 = this.f72236Z;
        if (interfaceC11571R2 != null) {
            interfaceC11571R2.mo15848y(i13, view, collectionItemView3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72236Z = collectionItemView;
            synchronized (this) {
                this.f73102o0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72238b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73102o0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72237a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73102o0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        int i10;
        int i11;
        int i12;
        String str;
        String reason;
        String strM28615f;
        int color;
        boolean z10;
        int i13;
        String strM28615f2;
        String strM28616g;
        int iM28614e;
        int i14;
        String str2;
        String str3;
        boolean z11;
        String imageUrl;
        int i15;
        int i16;
        String secondaryImageUrl;
        String strM28615f3;
        int contentType;
        long j15;
        int i17;
        synchronized (this) {
            j10 = this.f73102o0;
            this.f73102o0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72236Z;
        if ((57 & j10) != 0) {
            long j16 = j10 & 33;
            if (j16 != 0) {
                boolean zM28609G = C21972G0.m28609G(collectionItemView);
                j11 = 0;
                j13 = 41;
                strM28615f3 = C21972G0.m28615f(this.f31017d.getContext(), collectionItemView.getContentType(), collectionItemView.getSocialProfileFollowStatus(), 0, collectionItemView.getCaption());
                if (collectionItemView.getContentType() == 37) {
                    reason = collectionItemView.getTitle();
                } else {
                    reason = collectionItemView.getContentType() == 13 ? collectionItemView.getReason() : null;
                }
                int contentType2 = collectionItemView.getContentType();
                SocialProfileStatus socialProfileFollowStatus = collectionItemView.getSocialProfileFollowStatus();
                z10 = contentType2 != 13 && (socialProfileFollowStatus == SocialProfileStatus.PROFILE_FOLLOWING || socialProfileFollowStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED);
                j12 = 33;
                strM28615f = C21972G0.m28615f(this.f31017d.getContext(), collectionItemView.getContentType(), collectionItemView.getSocialProfileFollowStatus(), -1, collectionItemView.getCaption());
                strM28615f2 = C21972G0.m28615f(this.f31017d.getContext(), collectionItemView.getContentType(), collectionItemView.getSocialProfileFollowStatus(), 1, collectionItemView.getCaption());
                strM28616g = C21972G0.m28616g(this.f31017d.getContext(), collectionItemView);
                iM28614e = C21972G0.m28614e(collectionItemView);
                if (j16 != 0) {
                    j10 |= zM28609G ? 524288L : 262144L;
                }
                secondaryImageUrl = collectionItemView.getSecondaryImageUrl();
                SocialProfileStatus socialProfileFollowStatus2 = collectionItemView.getSocialProfileFollowStatus();
                i12 = zM28609G ? 0 : 8;
                boolean z12 = secondaryImageUrl != null;
                SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_FOLLOWING;
                if (socialProfileFollowStatus2 == socialProfileStatus) {
                    i11 = R.drawable.follow_button_shape_following;
                } else {
                    i11 = socialProfileFollowStatus2 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? R.drawable.follow_button_shape_requested : R.drawable.follow_button_shape_default;
                }
                Context context = this.f31017d.getContext();
                if (socialProfileFollowStatus2 == socialProfileStatus) {
                    i17 = R.color.system_green;
                } else {
                    i17 = socialProfileFollowStatus2 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? R.color.secondary_label_color : R.color.white;
                }
                color = context.getColor(i17);
                if ((j10 & 33) != 0) {
                    j10 |= z12 ? 8192L : 4096L;
                }
                i14 = z12 ? 0 : 8;
            } else {
                j11 = 0;
                j12 = 33;
                j13 = 41;
                secondaryImageUrl = null;
                strM28615f3 = null;
                reason = null;
                strM28615f = null;
                color = 0;
                z10 = false;
                strM28615f2 = null;
                strM28616g = null;
                iM28614e = 0;
                i14 = 0;
                i11 = 0;
                i12 = 0;
            }
            String title = ((j10 & 49) == j11 || collectionItemView == null) ? null : collectionItemView.getTitle();
            long j17 = j10 & j13;
            if (j17 != j11) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                    imageUrl = null;
                }
                long j18 = j10;
                boolean z13 = contentType != 13;
                if (j17 != j11) {
                    j18 |= z13 ? 131584L : 65792L;
                }
                if ((j18 & j12) != j11) {
                    j18 |= z13 ? 32768L : 16384L;
                }
                long j19 = j18 & j12;
                int i18 = (j19 == j11 || z13) ? 0 : 4;
                z11 = z13;
                if (j19 != j11) {
                    boolean z14 = contentType == 13;
                    if (j19 != j11) {
                        j15 = j18 | (z14 ? 2097152L : 1048576L);
                    } else {
                        j15 = j18;
                    }
                    i10 = z14 ? 0 : 8;
                    j14 = j15;
                } else {
                    j14 = j18;
                    i10 = 0;
                }
                str2 = strM28615f3;
                str = title;
                i13 = i18;
                str3 = secondaryImageUrl;
            } else {
                String str4 = secondaryImageUrl;
                long j20 = j10;
                i11 = i11;
                i12 = i12;
                j14 = j20;
                i10 = 0;
                z11 = false;
                imageUrl = null;
                str2 = strM28615f3;
                str = title;
                str3 = str4;
                i13 = 0;
            }
        } else {
            j11 = 0;
            j12 = 33;
            j13 = 41;
            j14 = j10;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            str = null;
            reason = null;
            strM28615f = null;
            color = 0;
            z10 = false;
            i13 = 0;
            strM28615f2 = null;
            strM28616g = null;
            iM28614e = 0;
            i14 = 0;
            str2 = null;
            str3 = null;
            z11 = false;
            imageUrl = null;
        }
        boolean z15 = (j14 & 131072) != j11 && imageUrl == null;
        boolean z16 = ((j14 & 512) == j11 || imageUrl == null) ? false : true;
        long j21 = j14 & j13;
        if (j21 != j11) {
            if (!z11) {
                z16 = false;
            }
            if (!z11) {
                z15 = false;
            }
            if (j21 != j11) {
                j14 |= z16 ? 128L : 64L;
            }
            if ((j14 & j13) != j11) {
                j14 |= z15 ? 2048L : 1024L;
            }
            int i19 = z16 ? 0 : 8;
            i16 = z15 ? 0 : 8;
            i15 = i19;
        } else {
            i15 = 0;
            i16 = 0;
        }
        if ((j14 & 32) != j11) {
            ((ImageView) this.f72239c0).setOnClickListener(this.f73099l0);
            ((FrameLayout) this.f72240d0).setOnClickListener(this.f73100m0);
            this.f73094g0.setOnClickListener(this.f73101n0);
        }
        if ((j14 & j12) != j11) {
            ((ImageView) this.f72239c0).setVisibility(i13);
            this.f73094g0.setBackground(new ColorDrawable(i11));
            this.f73094g0.setTextColor(color);
            C2173a.m3547a(this.f73094g0, z10);
            C2177e.m3548a(this.f73094g0, str2);
            this.f73094g0.setTextOff(strM28615f);
            this.f73094g0.setTextOn(strM28615f2);
            ImageView imageView = this.f73097j0;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(iM28614e);
            this.f73097j0.setVisibility(i12);
            C2177e.m3548a(this.f73098k0, strM28616g);
            this.f72234X.setVisibility(i14);
            C21972G0.m28624o(this.f72234X, str3);
            ((CustomImageView) this.f72242f0).setVisibility(i10);
            C2177e.m3548a(this.f72235Y, reason);
        }
        if ((j14 & j13) != j11) {
            this.f73095h0.setVisibility(i15);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73095h0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f73096i0.setVisibility(i16);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f72242f0, imageUrl, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j14 & 49) != j11) {
            this.f73096i0.setUserName(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73102o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73102o0 = 32L;
        }
        m11684b0();
    }
}
