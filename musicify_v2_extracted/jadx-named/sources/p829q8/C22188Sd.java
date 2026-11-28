package p829q8;

import ai.C8544u;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.Monogram;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Sd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22188Sd extends AbstractC22171Rd {

    /* JADX INFO: renamed from: h0 */
    public long f72827h0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (90 == i10) {
            mo28735p0((Integer) obj);
            return true;
        }
        if (89 == i10) {
            mo28734o0((Integer) obj);
            return true;
        }
        if (339 != i10) {
            return false;
        }
        mo28736q0((List) obj);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        boolean z13;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        C8544u c8544u;
        C8544u c8544u2;
        C8544u c8544u3;
        String str10;
        String str11;
        String str12;
        synchronized (this) {
            j10 = this.f72827h0;
            this.f72827h0 = 0L;
        }
        Integer num = this.f72743f0;
        Integer num2 = this.f72744g0;
        List<C8544u<String, String, String>> list = this.f72742e0;
        long j13 = j10 & 12;
        long j14 = 4294967296L;
        if (j13 != 0) {
            if (list != null) {
                c8544u = (C8544u) ViewDataBinding.m11679t(2, list);
                c8544u2 = (C8544u) ViewDataBinding.m11679t(1, list);
                c8544u3 = (C8544u) ViewDataBinding.m11679t(0, list);
                j11 = 12;
            } else {
                j11 = 12;
                c8544u = null;
                c8544u2 = null;
                c8544u3 = null;
            }
            z13 = list == null;
            if (j13 != 0) {
                j10 = z13 ? j10 | 8589934592L : j10 | 4294967296L;
            }
            if (c8544u != null) {
                str4 = (String) c8544u.f29535c;
                str10 = (String) c8544u.f29534b;
                str = (String) c8544u.f29533a;
            } else {
                str = null;
                str4 = null;
                str10 = null;
            }
            if (c8544u2 != null) {
                str5 = (String) c8544u2.f29535c;
                j12 = 32;
                str11 = (String) c8544u2.f29534b;
                str2 = (String) c8544u2.f29533a;
            } else {
                j12 = 32;
                str2 = null;
                str5 = null;
                str11 = null;
            }
            if (c8544u3 != null) {
                str12 = (String) c8544u3.f29534b;
                str6 = (String) c8544u3.f29535c;
                str3 = (String) c8544u3.f29533a;
            } else {
                str3 = null;
                str12 = null;
                str6 = null;
            }
            z12 = str4 == null;
            zIsEmpty = TextUtils.isEmpty(str10);
            boolean zIsEmpty3 = TextUtils.isEmpty(str);
            boolean z18 = str5 == null;
            zIsEmpty2 = TextUtils.isEmpty(str11);
            boolean zIsEmpty4 = TextUtils.isEmpty(str2);
            boolean zIsEmpty5 = TextUtils.isEmpty(str12);
            z14 = str6 == null;
            boolean zIsEmpty6 = TextUtils.isEmpty(str3);
            if ((j10 & j11) != 0) {
                j10 |= z12 ? 512L : 256L;
            }
            if ((j10 & j11) != 0) {
                j10 |= zIsEmpty ? 131072L : 65536L;
            }
            if ((j10 & j11) != 0) {
                j10 |= z18 ? 2097152L : 1048576L;
            }
            if ((j10 & j11) != 0) {
                j10 = zIsEmpty2 ? j10 | j12 : j10 | 16;
            }
            if ((j10 & j11) != 0) {
                j10 |= zIsEmpty5 ? 134217728L : 67108864L;
            }
            if ((j10 & j11) != 0) {
                j10 |= z14 ? 2048L : 1024L;
            }
            int i18 = zIsEmpty ? 8 : 0;
            z15 = !zIsEmpty3;
            z16 = !zIsEmpty4;
            int i19 = zIsEmpty5 ? 4 : 0;
            z17 = !zIsEmpty6;
            if ((j10 & j11) != 0) {
                j10 |= !zIsEmpty3 ? 33554432L : 16777216L;
            }
            if ((j10 & j11) != 0) {
                j10 |= !zIsEmpty4 ? 32768L : 16384L;
            }
            if ((j10 & j11) != 0) {
                j10 |= !zIsEmpty6 ? 8192L : 4096L;
            }
            boolean z19 = z18;
            str7 = str10;
            z10 = z19;
            str8 = str11;
            z11 = zIsEmpty5;
            int i20 = i18;
            str9 = str12;
            i10 = i20;
            i11 = i19;
        } else {
            j11 = 12;
            j14 = 4294967296L;
            j12 = 32;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            z10 = false;
            z11 = false;
            i10 = 0;
            z12 = false;
            z13 = false;
            zIsEmpty = false;
            zIsEmpty2 = false;
            z14 = false;
            z15 = false;
            z16 = false;
            z17 = false;
            i11 = 0;
        }
        long j15 = j10 & j11;
        if (j15 != 0) {
            if (z12) {
                str4 = "#00000000";
            }
            if (z14) {
                str6 = "#00000000";
            }
            if (!z17) {
                z11 = false;
            }
            boolean z20 = z16 ? zIsEmpty2 : false;
            if (z10) {
                str5 = "#00000000";
            }
            if (!z15) {
                zIsEmpty = false;
            }
            if (j15 != 0) {
                j10 |= z11 ? 536870912L : 268435456L;
            }
            if ((j10 & j11) != 0) {
                j10 |= z20 ? 8388608L : 4194304L;
            }
            if ((j10 & j11) != 0) {
                j10 |= zIsEmpty ? 524288L : 262144L;
            }
            i12 = z11 ? 0 : 8;
            i13 = z20 ? 0 : 8;
            i14 = zIsEmpty ? 0 : 8;
        } else {
            str4 = null;
            str5 = null;
            str6 = null;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        boolean zIsEmpty7 = ((j10 & j14) == 0 || list == null) ? false : list.isEmpty();
        long j16 = j10 & j12;
        if (j16 != 0) {
            boolean z21 = (list != null ? list.size() : 0) >= 2;
            if (j16 != 0) {
                j10 |= z21 ? 128L : 64L;
            }
            i15 = z21 ? 4 : 8;
        } else {
            i15 = 0;
        }
        long j17 = j10 & j11;
        if (j17 != 0) {
            if (!zIsEmpty2) {
                i15 = 0;
            }
            if (z13) {
                zIsEmpty7 = true;
            }
            if (j17 != 0) {
                j10 |= zIsEmpty7 ? 2147483648L : 1073741824L;
            }
            i17 = zIsEmpty7 ? 8 : 0;
            i16 = i15;
        } else {
            i16 = 0;
            i17 = 0;
        }
        if ((j10 & j11) != 0) {
            this.f72735X.setVisibility(i11);
            this.f72735X.setBackgroundColor(str6);
            InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f31023k;
            CustomImageView customImageView = this.f72735X;
            EnumC19326a enumC19326a = EnumC19326a.SQUARE_CENTER_CROP;
            EnumC12444i0 enumC12444i0 = EnumC12444i0.CIRCLE;
            C21972G0.m28623n(interfaceC22696w0, customImageView, str9, null, null, false, enumC19326a, enumC12444i0, null, 37, false);
            this.f72736Y.setVisibility(i16);
            this.f72736Y.setBackgroundColor(str5);
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72736Y, str8, null, null, false, enumC19326a, enumC12444i0, null, 37, false);
            this.f72737Z.setVisibility(i10);
            this.f72737Z.setBackgroundColor(str4);
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72737Z, str7, null, null, false, enumC19326a, enumC12444i0, null, 37, false);
            this.f72738a0.setVisibility(i12);
            this.f72738a0.setUserName(str3);
            this.f72739b0.setVisibility(i13);
            this.f72739b0.setUserName(str2);
            this.f72740c0.setVisibility(i14);
            this.f72740c0.setUserName(str);
            this.f72741d0.setVisibility(i17);
        }
        if ((j10 & 8) != 0) {
            CustomImageView customImageView2 = this.f72736Y;
            C22014I8.m28655y(customImageView2, customImageView2.getResources().getDimension(R.dimen.social_badge_diameter) - this.f72736Y.getResources().getDimension(R.dimen.social_badge_overlap));
            CustomImageView customImageView3 = this.f72737Z;
            C22014I8.m28655y(customImageView3, customImageView3.getResources().getDimension(R.dimen.social_badge_diameter) - this.f72737Z.getResources().getDimension(R.dimen.social_badge_overlap));
            Monogram monogram = this.f72739b0;
            C22014I8.m28655y(monogram, monogram.getResources().getDimension(R.dimen.social_badge_diameter) - this.f72739b0.getResources().getDimension(R.dimen.social_badge_overlap));
            Monogram monogram2 = this.f72740c0;
            C22014I8.m28655y(monogram2, monogram2.getResources().getDimension(R.dimen.social_badge_diameter) - this.f72740c0.getResources().getDimension(R.dimen.social_badge_overlap));
        }
        if ((j10 & 9) != 0) {
            ConstraintLayout view = this.f72741d0;
            C19981l.m26525g(view, "view");
            if (num != 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ConstraintLayout.C8835b c8835b = layoutParams instanceof ConstraintLayout.C8835b ? (ConstraintLayout.C8835b) layoutParams : null;
                if (c8835b != null) {
                    c8835b.f30685k = num.intValue();
                    view.setLayoutParams(c8835b);
                }
            }
        }
        if ((j10 & 10) != 0) {
            ConstraintLayout view2 = this.f72741d0;
            C19981l.m26525g(view2, "view");
            if (num2 != null) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ConstraintLayout.C8835b c8835b2 = layoutParams2 instanceof ConstraintLayout.C8835b ? (ConstraintLayout.C8835b) layoutParams2 : null;
                if (c8835b2 != null) {
                    c8835b2.f30687l = num2.intValue();
                    view2.setLayoutParams(c8835b2);
                }
            }
        }
    }

    @Override // p829q8.AbstractC22171Rd
    /* JADX INFO: renamed from: o0 */
    public final void mo28734o0(Integer num) {
        this.f72744g0 = num;
        synchronized (this) {
            this.f72827h0 |= 2;
        }
        notifyPropertyChanged(89);
        m11684b0();
    }

    @Override // p829q8.AbstractC22171Rd
    /* JADX INFO: renamed from: p0 */
    public final void mo28735p0(Integer num) {
        this.f72743f0 = num;
        synchronized (this) {
            this.f72827h0 |= 1;
        }
        notifyPropertyChanged(90);
        m11684b0();
    }

    @Override // p829q8.AbstractC22171Rd
    /* JADX INFO: renamed from: q0 */
    public final void mo28736q0(List<C8544u<String, String, String>> list) {
        this.f72742e0 = list;
        synchronized (this) {
            this.f72827h0 |= 4;
        }
        notifyPropertyChanged(339);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72827h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72827h0 = 8L;
        }
        m11684b0();
    }
}
