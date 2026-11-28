package p829q8;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2173a;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.bf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22344bf extends AbstractC22326af {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f73654n0;

    /* JADX INFO: renamed from: m0 */
    public long f73655m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73654n0 = sparseIntArray;
        sparseIntArray.put(R.id.swiping_grid_l_friend_container, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (303 == i10) {
            this.f73578j0 = (String) obj;
            synchronized (this) {
                this.f73655m0 |= 1;
            }
            notifyPropertyChanged(C13449BR.nonProfileFollowButtonText);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73575g0 = (String) obj;
            synchronized (this) {
                this.f73655m0 |= 2;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (404 == i10) {
            this.f73580l0 = (SocialProfileStatus) obj;
            synchronized (this) {
                this.f73655m0 |= 4;
            }
            notifyPropertyChanged(404);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f73574f0 = (String) obj;
            synchronized (this) {
                this.f73655m0 |= 8;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73577i0 = (String) obj;
            synchronized (this) {
                this.f73655m0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73579k0 = (Integer) obj;
            synchronized (this) {
                this.f73655m0 |= 32;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73576h0 = (String) obj;
        synchronized (this) {
            this.f73655m0 |= 64;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x01ec A[PHI: r40
      0x01ec: PHI (r40v4 long) = (r40v3 long), (r40v6 long) binds: [B:133:0x01d3, B:142:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0142  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int color;
        int i10;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        String strM28615f;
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
        String strM28615f2;
        String strM28615f3;
        int i16;
        int i17;
        boolean z13;
        int i18;
        synchronized (this) {
            j10 = this.f73655m0;
            this.f73655m0 = 0L;
        }
        String str4 = this.f73578j0;
        String str5 = this.f73575g0;
        SocialProfileStatus socialProfileStatus = this.f73580l0;
        String str6 = this.f73574f0;
        String str7 = this.f73577i0;
        Integer num = this.f73579k0;
        String str8 = this.f73576h0;
        if ((j10 & 165) == 0 || (j10 & 132) == 0) {
            j11 = 165;
            color = 0;
            i10 = 0;
        } else {
            Context context = this.f31017d.getContext();
            DateFormat dateFormat = C21972G0.f71679a;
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
            int iM11674e0 = ViewDataBinding.m11674e0(num);
            if ((j10 & j11) != 0) {
                strM28615f3 = C21972G0.m28615f(this.f31017d.getContext(), iM11674e0, socialProfileStatus, 0, str4);
                strM28615f2 = C21972G0.m28615f(this.f31017d.getContext(), iM11674e0, socialProfileStatus, 1, str4);
                strM28615f = C21972G0.m28615f(this.f31017d.getContext(), iM11674e0, socialProfileStatus, -1, str4);
            } else {
                strM28615f = null;
                strM28615f2 = null;
                strM28615f3 = null;
            }
            long j13 = j10 & 160;
            if (j13 != 0) {
                boolean z14 = iM11674e0 == 37;
                boolean z15 = iM11674e0 != 13;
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
                    DateFormat dateFormat2 = C21972G0.f71679a;
                    if (iM11674e0 == 13 && (socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOWING || socialProfileStatus == SocialProfileStatus.PROFILE_FOLLOW_REQUESTED)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    str2 = strM28615f2;
                    i11 = i16;
                    str = strM28615f3;
                    i13 = iM11674e0;
                    i12 = i17;
                    z10 = z13;
                } else {
                    str2 = strM28615f2;
                    i11 = i16;
                    str = strM28615f3;
                    i13 = iM11674e0;
                    i12 = i17;
                    z10 = false;
                }
            } else {
                i16 = 0;
            }
            i17 = 0;
            if ((j10 & 164) != 0) {
                DateFormat dateFormat3 = C21972G0.f71679a;
                if (iM11674e0 == 13) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                str2 = strM28615f2;
                i11 = i16;
                str = strM28615f3;
                i13 = iM11674e0;
                i12 = i17;
                z10 = z13;
            } else {
                str2 = strM28615f2;
                i11 = i16;
                str = strM28615f3;
                i13 = iM11674e0;
                i12 = i17;
                z10 = false;
            }
        } else {
            j10 = j10;
            strM28615f = null;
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
            this.f73566X.setVisibility(i12);
            this.f73571c0.setVisibility(i11);
        }
        if ((j10 & 132) != 0) {
            this.f73567Y.setBackgroundResource(i10);
            this.f73567Y.setTextColor(color);
        }
        if ((j10 & 164) != 0) {
            C2173a.m3547a(this.f73567Y, z10);
        }
        if ((j10 & j11) != 0) {
            C2177e.m3548a(this.f73567Y, str);
            this.f73567Y.setTextOff(strM28615f);
            this.f73567Y.setTextOn(str2);
        }
        if ((j10 & 168) != 0) {
            this.f73568Z.setVisibility(i15);
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73568Z, str6, null, null, false, EnumC19326a.SQUARE_CENTER_CROP, EnumC12444i0.CIRCLE, null, i13, false);
        }
        if ((j10 & 130) != 0) {
            this.f73568Z.setBackgroundColor(str5);
        }
        if ((j10 & 200) != 0) {
            this.f73569a0.setVisibility(i14);
            this.f73569a0.setUserName(str3);
        }
        if ((j10 & 144) != 0) {
            C2177e.m3548a(this.f73572d0, str9);
        }
        if ((j10 & 192) != 0) {
            C2177e.m3548a(this.f73573e0, str8);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73655m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73655m0 = 128L;
        }
        m11684b0();
    }
}
