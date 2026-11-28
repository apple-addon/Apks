package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2173a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Hb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22000Hb extends AbstractC21983Gb implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f71809n0;

    /* JADX INFO: renamed from: h0 */
    public final RelativeLayout f71810h0;

    /* JADX INFO: renamed from: i0 */
    public final ImageView f71811i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnClickListenerC6669b f71812j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnLongClickListenerC6670c f71813k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f71814l0;

    /* JADX INFO: renamed from: m0 */
    public long f71815m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71809n0 = sparseIntArray;
        sparseIntArray.put(R.id.profile_image_container, 8);
        sparseIntArray.put(R.id.profile_list_text_layout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22000Hb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f71809n0);
        Monogram monogram = (Monogram) objArrM11671C[1];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        super(interfaceC8877f, view, monogram, customImageView, (CustomTextToggleButton) objArrM11671C[7], (CustomImageView) objArrM11671C[3], (CustomTextView) objArrM11671C[6], (CustomTextView) objArrM11671C[5]);
        this.f71815m0 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f71810h0 = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[4];
        this.f71811i0 = imageView;
        imageView.setTag(null);
        this.f71725X.setTag(null);
        this.f71726Y.setTag(null);
        this.f71727Z.setTag(null);
        this.f71728a0.setTag(null);
        this.f71729b0.setTag(null);
        this.f71730c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71812j0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71813k0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f71814l0 = new ViewOnClickListenerC6669b(this, 3);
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
                this.f71815m0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71815m0 |= 32;
            }
            return true;
        }
        if (i11 == 301) {
            synchronized (this) {
                this.f71815m0 |= 64;
            }
            return true;
        }
        if (i11 != 404) {
            return false;
        }
        synchronized (this) {
            this.f71815m0 |= 128;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f71732e0;
            int i11 = this.f71733f0;
            SocialProfile socialProfile = this.f71731d0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, socialProfile);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f71732e0;
        int i12 = this.f71733f0;
        SocialProfile socialProfile2 = this.f71731d0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15848y(i12, view, socialProfile2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71732e0;
        int i10 = this.f71733f0;
        SocialProfile socialProfile = this.f71731d0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, socialProfile);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            mo28636o0((SocialProfile) obj);
            return true;
        }
        if (302 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (196 == i10) {
            mo28638q0(((Float) obj).floatValue());
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28637p0((InterfaceC11571R0) obj);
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
        String strM28616g;
        String title;
        SocialProfileStatus socialProfileFollowStatus;
        String string;
        String str;
        String str2;
        int i10;
        int iM28614e;
        boolean z10;
        int i11;
        int i12;
        int i13;
        boolean z11;
        float f10;
        int i14;
        long j15;
        String networkBadgeUrl;
        synchronized (this) {
            j10 = this.f71815m0;
            this.f71815m0 = 0L;
        }
        SocialProfile socialProfile = this.f71731d0;
        float f11 = this.f71734g0;
        long j16 = 321;
        boolean z12 = false;
        float f12 = 0.0f;
        if ((481 & j10) != 0) {
            long j17 = j10 & 257;
            if (j17 != 0) {
                boolean zM28609G = C21972G0.m28609G(socialProfile);
                j11 = 0;
                strM28616g = C21972G0.m28616g(this.f31017d.getContext(), socialProfile);
                iM28614e = C21972G0.m28614e(socialProfile);
                if (j17 != 0) {
                    j10 |= zM28609G ? 65536L : 32768L;
                }
                title = socialProfile.getTitle();
                float imageAspectRatio = socialProfile.getImageAspectRatio();
                int i15 = zM28609G ? 0 : 8;
                boolean z13 = strM28616g != null;
                if ((j10 & 257) != 0) {
                    j10 |= z13 ? 1024L : 512L;
                }
                i13 = z13 ? 0 : 8;
                i12 = i15;
                f12 = imageAspectRatio;
            } else {
                j11 = 0;
                strM28616g = null;
                title = null;
                iM28614e = 0;
                i12 = 0;
                i13 = 0;
            }
            long j18 = j10 & 385;
            if (j18 != j11) {
                socialProfileFollowStatus = socialProfile != null ? socialProfile.getSocialProfileFollowStatus() : null;
                j12 = 8192;
                z10 = socialProfileFollowStatus == SocialProfileStatus.PROFILE_NOT_FOLLOWING;
                j13 = 524288;
                int iM28613d = C21972G0.m28613d(socialProfileFollowStatus);
                if (j18 != j11) {
                    j10 = z10 ? j10 | 1048576 : j10 | 524288;
                }
                string = this.f31017d.getContext().getString(iM28613d);
            } else {
                j12 = 8192;
                j13 = 524288;
                socialProfileFollowStatus = null;
                string = null;
                z10 = false;
            }
            long j19 = j10 & 321;
            if (j19 != j11) {
                networkBadgeUrl = socialProfile != null ? socialProfile.getNetworkBadgeUrl() : null;
                z11 = networkBadgeUrl != null;
                if (j19 != j11) {
                    j10 = z11 ? j10 | 16384 : j10 | j12;
                }
            } else {
                networkBadgeUrl = null;
                z11 = false;
            }
            long j20 = j10 & 289;
            if (j20 != j11) {
                String imageUrl = socialProfile != null ? socialProfile.getImageUrl() : null;
                boolean z14 = imageUrl == null;
                boolean z15 = imageUrl != null;
                if (j20 != j11) {
                    j10 |= z14 ? 4194304L : 2097152L;
                }
                if ((j10 & 289) != j11) {
                    j10 |= z15 ? 4096L : 2048L;
                }
                i11 = z14 ? 8 : 0;
                int i16 = z15 ? 8 : 0;
                j14 = j10;
                str2 = imageUrl;
                i10 = i16;
            } else {
                j14 = j10;
                str2 = null;
                i10 = 0;
                i11 = 0;
            }
            f10 = f12;
            str = networkBadgeUrl;
        } else {
            j11 = 0;
            j12 = 8192;
            j13 = 524288;
            j14 = j10;
            j16 = 321;
            strM28616g = null;
            title = null;
            socialProfileFollowStatus = null;
            string = null;
            str = null;
            str2 = null;
            i10 = 0;
            iM28614e = 0;
            z10 = false;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            z11 = false;
            f10 = 0.0f;
        }
        boolean z16 = ((j14 & j12) == j11 || socialProfile == null) ? false : socialProfile.isVerified;
        boolean z17 = (j14 & j13) != j11 && socialProfileFollowStatus == SocialProfileStatus.PROFILE_SELF;
        long j21 = j14 & j16;
        if (j21 != j11) {
            if (z11) {
                z16 = true;
            }
            if (j21 != j11) {
                j15 = j14 | (z16 ? 16777216L : 8388608L);
            } else {
                j15 = j14;
            }
            i14 = z16 ? 0 : 8;
            j14 = j15;
        } else {
            i14 = 0;
        }
        long j22 = j14 & 385;
        if (j22 != j11) {
            if (z10) {
                z17 = true;
            }
            if (j22 != j11) {
                j14 = z17 ? j14 | 262144 : j14 | 131072;
            }
        } else {
            z17 = false;
        }
        boolean z18 = (j14 & 131072) != j11 && socialProfileFollowStatus == SocialProfileStatus.PROFILE_NONE;
        long j23 = j14 & 385;
        if (j23 != j11) {
            if (z17) {
                z18 = true;
            }
            if (j23 != j11) {
                j14 |= z18 ? 67108864L : 33554432L;
            }
            z12 = !z18;
        }
        boolean z19 = z12;
        long j24 = j14;
        if ((j24 & 256) != j11) {
            this.f71810h0.setOnClickListener(this.f71812j0);
            this.f71810h0.setOnLongClickListener(this.f71813k0);
            this.f71727Z.setOnClickListener(this.f71814l0);
        }
        if ((j24 & 264) != j11) {
            C21972G0.m28635z(this.f71810h0, f11);
            C21972G0.m28634y(this.f71810h0, f11);
        }
        if ((j24 & 257) != j11) {
            ImageView imageView = this.f71811i0;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(iM28614e);
            this.f71811i0.setVisibility(i12);
            this.f71725X.setUserName(title);
            this.f71726Y.setAspectRatio(f10);
            C2177e.m3548a(this.f71729b0, strM28616g);
            this.f71729b0.setVisibility(i13);
            C2177e.m3548a(this.f71730c0, title);
        }
        if ((j24 & 289) != j11) {
            this.f71725X.setVisibility(i10);
            this.f71726Y.setVisibility(i11);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71726Y, str2, null, null, EnumC12444i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((j24 & 385) != j11) {
            C2173a.m3547a(this.f71727Z, z19);
            C2177e.m3548a(this.f71727Z, string);
        }
        if ((j24 & j16) != j11) {
            this.f71728a0.setVisibility(i14);
            C21972G0.m28624o(this.f71728a0, str);
        }
    }

    @Override // p829q8.AbstractC21983Gb
    /* JADX INFO: renamed from: o0 */
    public final void mo28636o0(SocialProfile socialProfile) {
        m11695n0(0, socialProfile);
        this.f71731d0 = socialProfile;
        synchronized (this) {
            this.f71815m0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC21983Gb
    /* JADX INFO: renamed from: p0 */
    public final void mo28637p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f71732e0 = interfaceC11571R0;
        synchronized (this) {
            this.f71815m0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC21983Gb
    /* JADX INFO: renamed from: q0 */
    public final void mo28638q0(float f10) {
        this.f71734g0 = f10;
        synchronized (this) {
            this.f71815m0 |= 8;
        }
        notifyPropertyChanged(C13449BR.includedLayoutMargins);
        m11684b0();
    }

    @Override // p829q8.AbstractC21983Gb
    public final void setPosition(int i10) {
        this.f71733f0 = i10;
        synchronized (this) {
            this.f71815m0 |= 4;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71815m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71815m0 = 256L;
        }
        m11684b0();
    }
}
