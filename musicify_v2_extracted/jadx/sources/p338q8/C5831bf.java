package p338q8;

import I2.a;
import I2.e;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.bf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5831bf extends AbstractC5814af {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f71946n0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f71947m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71946n0 = sparseIntArray;
        sparseIntArray.put(R.id.swiping_grid_l_friend_container, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (303 == i10) {
            this.f71870j0 = (String) obj;
            synchronized (this) {
                this.f71947m0 |= 1;
            }
            notifyPropertyChanged(BR.nonProfileFollowButtonText);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71867g0 = (String) obj;
            synchronized (this) {
                this.f71947m0 |= 2;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (404 == i10) {
            this.f71872l0 = (SocialProfileStatus) obj;
            synchronized (this) {
                this.f71947m0 |= 4;
            }
            notifyPropertyChanged(404);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f71866f0 = (String) obj;
            synchronized (this) {
                this.f71947m0 |= 8;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71869i0 = (String) obj;
            synchronized (this) {
                this.f71947m0 |= 16;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71871k0 = (Integer) obj;
            synchronized (this) {
                this.f71947m0 |= 32;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71868h0 = (String) obj;
        synchronized (this) {
            this.f71947m0 |= 64;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x01ec A[PHI: r40
      0x01ec: PHI (r40v4 long) = (r40v3 long), (r40v6 long) binds: [B:133:0x01d3, B:142:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0142  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int color;
        int i10;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        String strF;
        String str;
        String str2;
        int i11;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        boolean z12;
        String str3;
        int i14;
        int i15;
        String strF2;
        String strF3;
        int i16;
        int i17;
        boolean z13;
        int i18;
        synchronized (this) {
            j10 = this.f71947m0;
            this.f71947m0 = 0L;
        }
        String str4 = this.f71870j0;
        String str5 = this.f71867g0;
        SocialProfileStatus socialProfileStatus = this.f71872l0;
        String str6 = this.f71866f0;
        String str7 = this.f71869i0;
        Integer num = this.f71871k0;
        String str8 = this.f71868h0;
        if ((j10 & 165) == 0 || (j10 & 132) == 0) {
            j11 = 165;
            color = 0;
            i10 = 0;
        } else {
            Context context = this.f30564d.getContext();
            DateFormat dateFormat = G0.f69971a;
            SocialProfileStatus socialProfileStatus2 = SocialProfileStatus.PROFILE_FOLLOWING;
            if (socialProfileStatus == socialProfileStatus2) {
                i18 = R.color.system_green;
                j11 = 165;
            } else {
                j11 = 165;
                i18 = socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? R.color.secondary_label_color : R.color.white;
            }
            color = context.getColor(i18);
            if (socialProfileStatus == socialProfileStatus2) {
                i10 = R.drawable.follow_button_shape_following;
            } else {
                i10 = socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED ? R.drawable.follow_button_shape_requested : R.drawable.follow_button_shape_default;
            }
        }
        if ((232 & j10) != 0) {
            zIsEmpty = TextUtils.isEmpty(str6);
            if ((j10 & 168) != 0) {
                j10 = zIsEmpty ? j10 | 512 : j10 | 256;
            }
            if ((j10 & 200) != 0) {
                j10 |= zIsEmpty ? 8192L : 4096L;
            }
        } else {
            zIsEmpty = false;
        }
        long j12 = j10 & 144;
        if (j12 != 0) {
            zIsEmpty2 = TextUtils.isEmpty(str7);
            if (j12 != 0) {
                j10 |= zIsEmpty2 ? 131072L : 65536L;
            }
        } else {
            zIsEmpty2 = false;
        }
        String str9 = null;
        if ((j10 & 173) != 0) {
            int iE0 = ViewDataBinding.e0(num);
            if ((j10 & j11) != 0) {
                strF3 = G0.f(this.f30564d.getContext(), iE0, socialProfileStatus, 0, str4);
                strF2 = G0.f(this.f30564d.getContext(), iE0, socialProfileStatus, 1, str4);
                strF = G0.f(this.f30564d.getContext(), iE0, socialProfileStatus, -1, str4);
            } else {
                strF = null;
                strF2 = null;
                strF3 = null;
            }
            long j13 = j10 & 160;
            if (j13 != 0) {
                boolean z14 = iE0 == 37;
                boolean z15 = iE0 != 13;
                if (j13 != 0) {
                    j10 |= z14 ? 8388608L : 4194304L;
                }
                if ((j10 & 160) != 0) {
                    j10 |= z15 ? 2097152L : 1048576L;
                }
                i16 = z14 ? 8 : 0;
                if (!z15) {
                    i17 = 8;
                }
                if ((j10 & 164) != 0) {
                    DateFormat dateFormat2 = G0.f69971a;
                    if (iE0 == 13 && (socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOWING || socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    str2 = strF2;
                    i11 = i16;
                    str = strF3;
                    i13 = iE0;
                    i12 = i17;
                    z10 = z13;
                } else {
                    str2 = strF2;
                    i11 = i16;
                    str = strF3;
                    i13 = iE0;
                    i12 = i17;
                    z10 = false;
                }
            } else {
                i16 = 0;
            }
            i17 = 0;
            if ((j10 & 164) != 0) {
                DateFormat dateFormat3 = G0.f69971a;
                if (iE0 == 13) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                str2 = strF2;
                i11 = i16;
                str = strF3;
                i13 = iE0;
                i12 = i17;
                z10 = z13;
            } else {
                str2 = strF2;
                i11 = i16;
                str = strF3;
                i13 = iE0;
                i12 = i17;
                z10 = false;
            }
        } else {
            j10 = j10;
            strF = null;
            str = null;
            str2 = null;
            i11 = 0;
            z10 = false;
            i12 = 0;
            i13 = 0;
        }
        long j14 = j10 & 200;
        if (j14 != 0) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str8);
            z11 = true;
            z12 = !zIsEmpty3;
            if (j14 != 0) {
                j10 |= !zIsEmpty3 ? 2048L : 1024L;
            }
        } else {
            z11 = true;
            z12 = false;
        }
        boolean z16 = ((j10 & 256) == 0 || i13 == 37) ? false : z11;
        long j15 = j10 & 200;
        if (j15 != 0) {
            boolean z17 = z12 ? zIsEmpty : false;
            String str10 = zIsEmpty ? str8 : null;
            if (j15 != 0) {
                j10 |= z17 ? 32768L : 16384L;
            }
            i14 = z17 ? 0 : 8;
            str3 = str10;
        } else {
            str3 = null;
            i14 = 0;
        }
        if ((j10 & 144) != 0) {
            if (zIsEmpty2) {
                str7 = "";
            }
            str9 = str7;
        }
        long j16 = j10 & 168;
        if (j16 == 0) {
            i15 = 0;
        } else {
            if (!zIsEmpty) {
                z11 = z16;
            }
            if (j16 != 0) {
                j10 |= z11 ? 524288L : 262144L;
            }
            if (z11) {
                i15 = 4;
            } else {
                i15 = 0;
            }
        }
        if ((j10 & 160) != 0) {
            this.f71858X.setVisibility(i12);
            this.f71863c0.setVisibility(i11);
        }
        if ((j10 & 132) != 0) {
            this.f71859Y.setBackgroundResource(i10);
            this.f71859Y.setTextColor(color);
        }
        if ((j10 & 164) != 0) {
            a.a(this.f71859Y, z10);
        }
        if ((j10 & j11) != 0) {
            e.a(this.f71859Y, str);
            this.f71859Y.setTextOff(strF);
            this.f71859Y.setTextOn(str2);
        }
        if ((j10 & 168) != 0) {
            this.f71860Z.setVisibility(i15);
            G0.n((InterfaceC6171w0) this.f30570k, this.f71860Z, str6, null, null, false, p199j7.a.SQUARE_CENTER_CROP, EnumC3607i0.CIRCLE, null, i13, false);
        }
        if ((j10 & 130) != 0) {
            this.f71860Z.setBackgroundColor(str5);
        }
        if ((j10 & 200) != 0) {
            this.f71861a0.setVisibility(i14);
            this.f71861a0.setUserName(str3);
        }
        if ((j10 & 144) != 0) {
            e.a(this.f71864d0, str9);
        }
        if ((j10 & 192) != 0) {
            e.a(this.f71865e0, str8);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71947m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71947m0 = 128L;
        }
        b0();
    }
}
