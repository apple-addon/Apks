package p338q8;

import I2.a;
import I2.e;
import U8.b;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Vd extends M7 implements b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextToggleButton f71386g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomImageView f71387h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Monogram f71388i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ImageView f71389j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CustomTextView f71390k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f71391l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f71392m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f71393n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f71394o0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Vd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, null);
        super(fVar, view, (ImageView) objArrC[1], (FrameLayout) objArrC[2], (CustomImageView) objArrC[6], (FrameLayout) objArrC[0], (CustomImageView) objArrC[5], (CustomTextView) objArrC[8]);
        this.f71394o0 = -1L;
        ((ImageView) this.f70531c0).setTag(null);
        ((FrameLayout) this.f70532d0).setTag(null);
        CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) objArrC[10];
        this.f71386g0 = customTextToggleButton;
        customTextToggleButton.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[3];
        this.f71387h0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrC[4];
        this.f71388i0 = monogram;
        monogram.setTag(null);
        ImageView imageView = (ImageView) objArrC[7];
        this.f71389j0 = imageView;
        imageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[9];
        this.f71390k0 = customTextView;
        customTextView.setTag(null);
        this.f70526X.setTag(null);
        ((FrameLayout) this.f70533e0).setTag(null);
        ((CustomImageView) this.f70534f0).setTag(null);
        this.f70527Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71391l0 = new b(this, 1);
        this.f71392m0 = new b(this, 2);
        this.f71393n0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71394o0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71394o0 |= 8;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71394o0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f70529a0;
            int i11 = this.f70530b0;
            CollectionItemView collectionItemView = this.f70528Z;
            if (r10 != null) {
                r10.n(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f70529a0;
            int i12 = this.f70530b0;
            CollectionItemView collectionItemView2 = this.f70528Z;
            if (r11 != null) {
                r11.z(i12, view, collectionItemView2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r12 = this.f70529a0;
        int i13 = this.f70530b0;
        CollectionItemView collectionItemView3 = this.f70528Z;
        if (r12 != null) {
            r12.y(i13, view, collectionItemView3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f70528Z = collectionItemView;
            synchronized (this) {
                this.f71394o0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70530b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71394o0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70529a0 = (R0) obj;
        synchronized (this) {
            this.f71394o0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
        String strF;
        int color;
        boolean z10;
        int i13;
        String strF2;
        String strG;
        int iE;
        int i14;
        String str2;
        String str3;
        boolean z11;
        String imageUrl;
        int i15;
        int i16;
        String secondaryImageUrl;
        String strF3;
        int contentType;
        long j15;
        int i17;
        synchronized (this) {
            j10 = this.f71394o0;
            this.f71394o0 = 0L;
        }
        CollectionItemView collectionItemView = this.f70528Z;
        if ((57 & j10) != 0) {
            long j16 = j10 & 33;
            if (j16 != 0) {
                boolean zG = G0.G(collectionItemView);
                j11 = 0;
                j13 = 41;
                strF3 = G0.f(this.f30564d.getContext(), collectionItemView.getContentType(), collectionItemView.getSocialProfileFollowStatus(), 0, collectionItemView.getCaption());
                if (collectionItemView.getContentType() == 37) {
                    reason = collectionItemView.getTitle();
                } else {
                    reason = collectionItemView.getContentType() == 13 ? collectionItemView.getReason() : null;
                }
                int contentType2 = collectionItemView.getContentType();
                SocialProfileStatus socialProfileFollowStatus = collectionItemView.getSocialProfileFollowStatus();
                z10 = contentType2 != 13 && (socialProfileFollowStatus == SocialProfileStatus.PROFILE_FOLLOWING || socialProfileFollowStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED);
                j12 = 33;
                strF = G0.f(this.f30564d.getContext(), collectionItemView.getContentType(), collectionItemView.getSocialProfileFollowStatus(), -1, collectionItemView.getCaption());
                strF2 = G0.f(this.f30564d.getContext(), collectionItemView.getContentType(), collectionItemView.getSocialProfileFollowStatus(), 1, collectionItemView.getCaption());
                strG = G0.g(this.f30564d.getContext(), collectionItemView);
                iE = G0.e(collectionItemView);
                if (j16 != 0) {
                    j10 |= zG ? 524288L : 262144L;
                }
                secondaryImageUrl = collectionItemView.getSecondaryImageUrl();
                SocialProfileStatus socialProfileFollowStatus2 = collectionItemView.getSocialProfileFollowStatus();
                i12 = zG ? 0 : 8;
                boolean z12 = secondaryImageUrl != null;
                SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_FOLLOWING;
                if (socialProfileFollowStatus2 == socialProfileStatus) {
                    i11 = R.drawable.follow_button_shape_following;
                } else {
                    i11 = socialProfileFollowStatus2 == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? R.drawable.follow_button_shape_requested : R.drawable.follow_button_shape_default;
                }
                Context context = this.f30564d.getContext();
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
                strF3 = null;
                reason = null;
                strF = null;
                color = 0;
                z10 = false;
                strF2 = null;
                strG = null;
                iE = 0;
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
                str2 = strF3;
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
                str2 = strF3;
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
            strF = null;
            color = 0;
            z10 = false;
            i13 = 0;
            strF2 = null;
            strG = null;
            iE = 0;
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
            ((ImageView) this.f70531c0).setOnClickListener(this.f71391l0);
            ((FrameLayout) this.f70532d0).setOnClickListener(this.f71392m0);
            this.f71386g0.setOnClickListener(this.f71393n0);
        }
        if ((j14 & j12) != j11) {
            ((ImageView) this.f70531c0).setVisibility(i13);
            this.f71386g0.setBackground(new ColorDrawable(i11));
            this.f71386g0.setTextColor(color);
            a.a(this.f71386g0, z10);
            e.a(this.f71386g0, str2);
            this.f71386g0.setTextOff(strF);
            this.f71386g0.setTextOn(strF2);
            ImageView imageView = this.f71389j0;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(iE);
            this.f71389j0.setVisibility(i12);
            e.a(this.f71390k0, strG);
            this.f70526X.setVisibility(i14);
            G0.o(this.f70526X, str3);
            ((CustomImageView) this.f70534f0).setVisibility(i10);
            e.a(this.f70527Y, reason);
        }
        if ((j14 & j13) != j11) {
            this.f71387h0.setVisibility(i15);
            G0.m((InterfaceC6171w0) this.f30570k, this.f71387h0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f71388i0.setVisibility(i16);
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f70534f0, imageUrl, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j14 & 49) != j11) {
            this.f71388i0.setUserName(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71394o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71394o0 = 32L;
        }
        b0();
    }
}
