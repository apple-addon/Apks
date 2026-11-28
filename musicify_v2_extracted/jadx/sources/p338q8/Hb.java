package p338q8;

import I2.a;
import I2.e;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Hb extends Gb implements b.a, c.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f70101n0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final RelativeLayout f70102h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ImageView f70103i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f70104j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final c f70105k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f70106l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f70107m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70101n0 = sparseIntArray;
        sparseIntArray.put(R.id.profile_image_container, 8);
        sparseIntArray.put(R.id.profile_list_text_layout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Hb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, f70101n0);
        Monogram monogram = (Monogram) objArrC[1];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        super(fVar, view, monogram, customImageView, (CustomTextToggleButton) objArrC[7], (CustomImageView) objArrC[3], (CustomTextView) objArrC[6], (CustomTextView) objArrC[5]);
        this.f70107m0 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f70102h0 = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArrC[4];
        this.f70103i0 = imageView;
        imageView.setTag(null);
        this.f70017X.setTag(null);
        this.f70018Y.setTag(null);
        this.f70019Z.setTag(null);
        this.f70020a0.setTag(null);
        this.f70021b0.setTag(null);
        this.f70022c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70104j0 = new b(this, 1);
        this.f70105k0 = new c(this, 2);
        this.f70106l0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70107m0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70107m0 |= 32;
            }
            return true;
        }
        if (i11 == 301) {
            synchronized (this) {
                this.f70107m0 |= 64;
            }
            return true;
        }
        if (i11 != 404) {
            return false;
        }
        synchronized (this) {
            this.f70107m0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f70024e0;
            int i11 = this.f70025f0;
            SocialProfile socialProfile = this.f70023d0;
            if (r10 != null) {
                r10.z(i11, view, socialProfile);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f70024e0;
        int i12 = this.f70025f0;
        SocialProfile socialProfile2 = this.f70023d0;
        if (r11 != null) {
            r11.y(i12, view, socialProfile2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70024e0;
        int i10 = this.f70025f0;
        SocialProfile socialProfile = this.f70023d0;
        if (r10 != null) {
            return r10.s(i10, view, socialProfile);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            o0((SocialProfile) obj);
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
            q0(((Float) obj).floatValue());
            return true;
        }
        if (95 != i10) {
            return false;
        }
        p0((R0) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        String strG;
        String title;
        SocialProfileStatus socialProfileFollowStatus;
        String string;
        String str;
        String str2;
        int i10;
        int iE;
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
            j10 = this.f70107m0;
            this.f70107m0 = 0L;
        }
        SocialProfile socialProfile = this.f70023d0;
        float f11 = this.f70026g0;
        long j16 = 321;
        boolean z12 = false;
        float f12 = 0.0f;
        if ((481 & j10) != 0) {
            long j17 = j10 & 257;
            if (j17 != 0) {
                boolean zG = G0.G(socialProfile);
                j11 = 0;
                strG = G0.g(this.f30564d.getContext(), socialProfile);
                iE = G0.e(socialProfile);
                if (j17 != 0) {
                    j10 |= zG ? 65536L : 32768L;
                }
                title = socialProfile.getTitle();
                float imageAspectRatio = socialProfile.getImageAspectRatio();
                int i15 = zG ? 0 : 8;
                boolean z13 = strG != null;
                if ((j10 & 257) != 0) {
                    j10 |= z13 ? 1024L : 512L;
                }
                i13 = z13 ? 0 : 8;
                i12 = i15;
                f12 = imageAspectRatio;
            } else {
                j11 = 0;
                strG = null;
                title = null;
                iE = 0;
                i12 = 0;
                i13 = 0;
            }
            long j18 = j10 & 385;
            if (j18 != j11) {
                socialProfileFollowStatus = socialProfile != null ? socialProfile.getSocialProfileFollowStatus() : null;
                j12 = 8192;
                z10 = socialProfileFollowStatus == SocialProfileStatus.PROFILE_NOT_FOLLOWING;
                j13 = 524288;
                int iD = G0.d(socialProfileFollowStatus);
                if (j18 != j11) {
                    j10 = z10 ? j10 | 1048576 : j10 | 524288;
                }
                string = this.f30564d.getContext().getString(iD);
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
            strG = null;
            title = null;
            socialProfileFollowStatus = null;
            string = null;
            str = null;
            str2 = null;
            i10 = 0;
            iE = 0;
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
            this.f70102h0.setOnClickListener(this.f70104j0);
            this.f70102h0.setOnLongClickListener(this.f70105k0);
            this.f70019Z.setOnClickListener(this.f70106l0);
        }
        if ((j24 & 264) != j11) {
            G0.z(this.f70102h0, f11);
            G0.y(this.f70102h0, f11);
        }
        if ((j24 & 257) != j11) {
            ImageView imageView = this.f70103i0;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(iE);
            this.f70103i0.setVisibility(i12);
            this.f70017X.setUserName(title);
            this.f70018Y.setAspectRatio(f10);
            e.a(this.f70021b0, strG);
            this.f70021b0.setVisibility(i13);
            e.a(this.f70022c0, title);
        }
        if ((j24 & 289) != j11) {
            this.f70017X.setVisibility(i10);
            this.f70018Y.setVisibility(i11);
            G0.m((InterfaceC6171w0) this.f30570k, this.f70018Y, str2, null, null, EnumC3607i0.CIRCLE, null, null, null, 0.0f, null);
        }
        if ((j24 & 385) != j11) {
            a.a(this.f70019Z, z19);
            e.a(this.f70019Z, string);
        }
        if ((j24 & j16) != j11) {
            this.f70020a0.setVisibility(i14);
            G0.o(this.f70020a0, str);
        }
    }

    @Override // p338q8.Gb
    public final void o0(SocialProfile socialProfile) {
        n0(0, socialProfile);
        this.f70023d0 = socialProfile;
        synchronized (this) {
            this.f70107m0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.Gb
    public final void p0(R0 r10) {
        this.f70024e0 = r10;
        synchronized (this) {
            this.f70107m0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.Gb
    public final void q0(float f10) {
        this.f70026g0 = f10;
        synchronized (this) {
            this.f70107m0 |= 8;
        }
        notifyPropertyChanged(BR.includedLayoutMargins);
        b0();
    }

    @Override // p338q8.Gb
    public final void setPosition(int i10) {
        this.f70025f0 = i10;
        synchronized (this) {
            this.f70107m0 |= 4;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70107m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70107m0 = 256L;
        }
        b0();
    }
}
