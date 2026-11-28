package p338q8;

import Bj.a;
import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.u;
import p186ie.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K3 extends J3 {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final ViewDataBinding.f f70332H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final SparseIntArray f70333I0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f70334G0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(26);
        f70332H0 = fVar;
        fVar.a(0, new String[]{"social_badges", "button_group_play_shuffle_buttons", "button_group_play_shuffle_action_buttons"}, new int[]{15, 17, 18}, new int[]{R.layout.social_badges, R.layout.button_group_play_shuffle_buttons, R.layout.button_group_play_shuffle_action_buttons});
        fVar.a(8, new String[]{"product_header_audio_badges"}, new int[]{16}, new int[]{R.layout.product_header_audio_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70333I0 = sparseIntArray;
        sparseIntArray.put(R.id.cover_art_top, 19);
        sparseIntArray.put(R.id.cover_art_begin, 20);
        sparseIntArray.put(R.id.cover_art_end, 21);
        sparseIntArray.put(R.id.text_begin, 22);
        sparseIntArray.put(R.id.text_end, 23);
        sparseIntArray.put(R.id.artist_row_barrier_top, 24);
        sparseIntArray.put(R.id.artist_row_barrier_bottom, 25);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70334G0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70334G0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70334G0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70334G0 |= 8;
            }
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70334G0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70238o0.g0(c10);
        this.f70223Z.g0(c10);
        this.f70236m0.g0(c10);
        this.f70235l0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (252 == i10) {
            this.f70249z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70334G0 |= 32;
            }
            notifyPropertyChanged(BR.isSelectAllChecked);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70241r0 = (Integer) obj;
            synchronized (this) {
                this.f70334G0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (305 == i10) {
            this.f70247x0 = (String) obj;
            synchronized (this) {
                this.f70334G0 |= 128;
            }
            notifyPropertyChanged(BR.notes);
            b0();
            return true;
        }
        if (7 == i10) {
            this.f70219E0 = (C3348b) obj;
            synchronized (this) {
                this.f70334G0 |= 256;
            }
            notifyPropertyChanged(7);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70244u0 = (String) obj;
            synchronized (this) {
                this.f70334G0 |= 512;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70217C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70334G0 |= 1024;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (460 == i10) {
            this.f70242s0 = (String) obj;
            synchronized (this) {
                this.f70334G0 |= 2048;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (205 == i10) {
            this.f70248y0 = (Boolean) obj;
            synchronized (this) {
                this.f70334G0 |= 4096;
            }
            notifyPropertyChanged(BR.isAddMusicMode);
            b0();
            return true;
        }
        if (94 == i10) {
            this.f70220F0 = (Integer) obj;
            synchronized (this) {
                this.f70334G0 |= 8192;
            }
            notifyPropertyChanged(94);
            b0();
            return true;
        }
        if (32 == i10) {
            this.f70215A0 = (Integer) obj;
            synchronized (this) {
                this.f70334G0 |= 16384;
            }
            notifyPropertyChanged(32);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f70246w0 = (String) obj;
            synchronized (this) {
                this.f70334G0 |= 32768;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70245v0 = (String) obj;
            synchronized (this) {
                this.f70334G0 |= 65536;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70243t0 = (Integer) obj;
            synchronized (this) {
                this.f70334G0 |= 131072;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (211 == i10) {
            this.f70218D0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70334G0 |= 262144;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (339 == i10) {
            this.f70216B0 = (List) obj;
            synchronized (this) {
                this.f70334G0 |= 524288;
            }
            notifyPropertyChanged(339);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(4, h3);
        this.f70240q0 = h3;
        synchronized (this) {
            this.f70334G0 |= 16;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x0201  */
    /* JADX WARN: Code duplicated, block: B:148:0x0204  */
    /* JADX WARN: Code duplicated, block: B:150:0x020b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0214  */
    /* JADX WARN: Code duplicated, block: B:156:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0219  */
    /* JADX WARN: Code duplicated, block: B:159:0x0221  */
    /* JADX WARN: Code duplicated, block: B:162:0x022a  */
    /* JADX WARN: Code duplicated, block: B:164:0x023c A[PHI: r19
      0x023c: PHI (r19v9 long) = (r19v8 long), (r19v18 long) binds: [B:152:0x0210, B:160:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0246 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0249  */
    /* JADX WARN: Code duplicated, block: B:171:0x024e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0259  */
    /* JADX WARN: Code duplicated, block: B:179:0x0282  */
    /* JADX WARN: Code duplicated, block: B:183:0x0292  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:189:0x0301  */
    /* JADX WARN: Code duplicated, block: B:192:0x030f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0342  */
    /* JADX WARN: Code duplicated, block: B:197:0x034d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0358  */
    /* JADX WARN: Code duplicated, block: B:203:0x036f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0373  */
    /* JADX WARN: Code duplicated, block: B:206:0x0380  */
    /* JADX WARN: Code duplicated, block: B:210:0x039c  */
    /* JADX WARN: Code duplicated, block: B:213:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:216:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:218:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:221:0x0409  */
    /* JADX WARN: Code duplicated, block: B:222:0x0411  */
    /* JADX WARN: Code duplicated, block: B:225:0x041c  */
    /* JADX WARN: Code duplicated, block: B:228:0x042c  */
    /* JADX WARN: Code duplicated, block: B:231:0x043c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0449  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c A[PHI: r19
      0x009c: PHI (r19v2 long) = (r19v1 long), (r19v33 long) binds: [B:29:0x0083, B:36:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        String[] strArr;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        Spanned spannedFromHtml;
        long j11;
        Drawable drawableF;
        long j12;
        int i16;
        String str;
        int i17;
        Spanned spanned;
        int i18;
        String str2;
        char c10;
        long j13;
        String str3;
        synchronized (this) {
            j10 = this.f70334G0;
            this.f70334G0 = 0L;
        }
        boolean z17 = this.f70249z0;
        Integer num = this.f70241r0;
        String str4 = this.f70247x0;
        C3348b c3348b = this.f70219E0;
        String str5 = this.f70244u0;
        boolean z18 = this.f70217C0;
        String str6 = this.f70242s0;
        Boolean bool = this.f70248y0;
        Integer num2 = this.f70220F0;
        Integer num3 = this.f70215A0;
        String str7 = this.f70246w0;
        String str8 = this.f70245v0;
        Integer num4 = this.f70243t0;
        boolean z19 = this.f70218D0;
        long j14 = j10;
        List<u<String, String, String>> list = this.f70216B0;
        H<String[]> h3 = this.f70240q0;
        long j15 = j14 & 1048704;
        if (j15 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str4);
            z10 = str4 == null;
            if (j15 != 0) {
                j14 |= zIsEmpty ? 268435456L : 134217728L;
            }
            if ((j14 & 1048704) != 0) {
                j14 |= z10 ? 274877906944L : 137438953472L;
            }
            i10 = zIsEmpty ? 8 : 0;
        } else {
            z10 = false;
            i10 = 0;
        }
        long j16 = j14 & 1050624;
        if (j16 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str6);
            if (j16 != 0) {
                j14 |= zIsEmpty2 ? 16777216L : 8388608L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        long j17 = j14 & 1052672;
        if (j17 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j17 != 0) {
                j14 |= zF0 ? 4398113619968L : 2199056809984L;
            }
            boolean z20 = !zF0;
            int i19 = zF0 ? 8 : 0;
            i13 = zF0 ? 0 : 8;
            i12 = i19;
            z11 = z20;
        } else {
            z11 = false;
            i12 = 0;
            i13 = 0;
        }
        long j18 = j14 & 1081344;
        if (j18 != 0) {
            boolean z21 = str7 == null;
            if (j18 != 0) {
                j14 |= z21 ? 17179869184L : 8589934592L;
            }
            i14 = z21 ? 8 : 0;
        } else {
            i14 = 0;
        }
        long j19 = j14 & 1114112;
        if (j19 != 0) {
            boolean z22 = str8 == null;
            if (j19 != 0) {
                j14 |= z22 ? 4194304L : 2097152L;
            }
            i15 = z22 ? 2 : 1;
        } else {
            i15 = 0;
        }
        long j20 = j14 & 1179664;
        if (j20 != 0) {
            String[] value = h3 != null ? h3.getValue() : null;
            int length = value != null ? value.length : 0;
            z13 = length == 1;
            boolean z23 = length > 1;
            if (j20 != 0) {
                j14 = z13 ? j14 | 1099511627776L : j14 | 549755813888L;
            }
            if ((j14 & 1179664) != 0) {
                j14 |= z23 ? 1073741824L : 536870912L;
            }
            z12 = z23;
            strArr = value;
        } else {
            strArr = null;
            z12 = false;
            z13 = false;
        }
        long j21 = j14 & 1572864;
        if (j21 != 0) {
            z14 = list == null;
            if (j21 != 0) {
                j14 = z14 ? j14 | 4294967296L : j14 | 2147483648L;
            }
        } else {
            z14 = false;
        }
        String str9 = ((j14 & 1099511627776L) == 0 || strArr == null) ? null : (String) ViewDataBinding.r(strArr);
        if ((j14 & 2147483648L) != 0) {
            z15 = z12;
            z16 = (list != null ? list.size() : 0) < 2;
            if ((j14 & 1179664) != 0 || !z15) {
                strArr = null;
            }
            if ((j14 & 1048704) != 0) {
                if (z10) {
                    str3 = "";
                } else {
                    str3 = str4;
                }
                spannedFromHtml = Html.fromHtml(str3);
            } else {
                spannedFromHtml = null;
            }
            j11 = j14 & 1572864;
            if (j11 == 0) {
                drawableF = null;
            } else {
                if (z14) {
                    z16 = true;
                }
                if (j11 != 0) {
                    if (z16) {
                        j13 = 68719476736L;
                    } else {
                        j13 = 34359738368L;
                    }
                    j14 |= j13;
                }
                if (z16) {
                    drawableF = null;
                } else {
                    drawableF = a.f(this.f70227d0.getContext(), R.drawable.ic_asset_chevron);
                }
            }
            j12 = j14;
            i16 = ((j12 & 1179664) > 0L ? 1 : ((j12 & 1179664) == 0L ? 0 : -1));
            if (i16 != 0) {
                if (!z13) {
                    str9 = null;
                }
                str = str9;
            } else {
                str = null;
            }
            if ((j12 & 1056768) != 0) {
                i17 = i16;
                View view = this.f70221X;
                spanned = spannedFromHtml;
                CustomImageView customImageView = this.f70230g0;
                i18 = i14;
                l.g(view, "view");
                if (num2 == null && customImageView != null) {
                    customImageView.addOnLayoutChangeListener(new L5(view, customImageView, num2));
                    view.postDelayed(new p(view, 2), 100L);
                }
                if ((j12 & 1048640) != 0) {
                    T1.m(this.f70222Y, num);
                    this.f70223Z.o0(num);
                    this.f70230g0.setBackground(new ColorDrawable(num.intValue()));
                }
                if ((j12 & 1310720) != 0) {
                    this.f70223Z.q0(Boolean.valueOf(z19));
                    T1.j(this.f70227d0, Boolean.valueOf(z19));
                    this.f70229f0.setDarkBg(z19);
                    T1.p(this.f70231h0, Boolean.valueOf(z19), null, null);
                    T1.j(this.f70231h0, Boolean.valueOf(z19));
                    T1.i(this.f70233j0, Boolean.valueOf(z19));
                    this.f70235l0.q0(Boolean.valueOf(z19));
                    this.f70236m0.p0(Boolean.valueOf(z19));
                }
                if ((j12 & 1064960) != 0) {
                    this.f70223Z.p0(num3);
                }
                if ((j12 & 1310784) != 0) {
                    T1.k(this.f70224a0, Boolean.valueOf(z19), num);
                    T1.k(this.f70226c0, Boolean.valueOf(z19), num);
                    T1.k(this.f70228e0, Boolean.valueOf(z19), num);
                    T1.k(this.f70229f0, Boolean.valueOf(z19), num);
                    T1.l(this.f70234k0, num, Boolean.valueOf(z19));
                }
                if ((j12 & 1114112) != 0) {
                    e.a(this.f70227d0, str8);
                    if (ViewDataBinding.f30553L >= 16) {
                        this.f70227d0.setImportantForAccessibility(i15);
                    }
                }
                if ((j12 & 1052672) != 0) {
                    this.f70227d0.setEnabled(z11);
                    this.f70235l0.f30564d.setVisibility(i12);
                    this.f70237n0.setVisibility(i13);
                }
                if ((j12 & 1572864) != 0) {
                    CustomTextView customTextView = this.f70227d0;
                    if (drawableF != null) {
                        c10 = 0;
                        drawableF.setBounds(0, 0, drawableF.getIntrinsicWidth(), drawableF.getIntrinsicHeight());
                    } else {
                        c10 = 0;
                    }
                    Drawable[] compoundDrawablesRelative = customTextView.getCompoundDrawablesRelative();
                    customTextView.setCompoundDrawablesRelative(compoundDrawablesRelative[c10], compoundDrawablesRelative[1], drawableF, compoundDrawablesRelative[3]);
                    this.f70238o0.q0(list);
                }
                if ((j12 & 1081344) != 0) {
                    e.a(this.f70228e0, str7);
                    this.f70228e0.setVisibility(i18);
                }
                if ((j12 & 1048704) != 0) {
                    e.a(this.f70229f0, spanned);
                    this.f70229f0.setVisibility(i10);
                }
                if ((j12 & 1048576) != 0) {
                    this.f70230g0.setDefaultBackgroundVisible(false);
                    this.f70235l0.r0(false);
                    this.f70235l0.p0(Boolean.FALSE);
                    this.f70236m0.q0(false);
                    this.f70236m0.r0(Boolean.TRUE);
                }
                if (i17 != 0) {
                    G0.m((InterfaceC6171w0) this.f30570k, this.f70230g0, str, null, p199j7.a.BOUNDED_BOX, EnumC3607i0.SQUARE, strArr, num4, null, 0.0f, null);
                }
                if ((j12 & 1049088) != 0) {
                    str2 = str5;
                    e.a(this.f70231h0, str2);
                } else {
                    str2 = str5;
                }
                if ((j12 & 1050112) != 0) {
                    T1.c(this.f70231h0, z18, str2);
                }
                if ((j12 & 1048832) != 0) {
                    this.f70235l0.o0(c3348b);
                }
                if ((j12 & 1048608) != 0) {
                    I2.a.a(this.f70237n0, z17);
                }
                if ((j12 & 1050624) != 0) {
                    this.f70239p0.setVisibility(i11);
                }
                this.f70238o0.m();
                this.f70223Z.m();
                this.f70236m0.m();
                this.f70235l0.m();
            }
            i17 = i16;
            spanned = spannedFromHtml;
            i18 = i14;
            if ((j12 & 1048640) != 0) {
                T1.m(this.f70222Y, num);
                this.f70223Z.o0(num);
                this.f70230g0.setBackground(new ColorDrawable(num.intValue()));
            }
            if ((j12 & 1310720) != 0) {
                this.f70223Z.q0(Boolean.valueOf(z19));
                T1.j(this.f70227d0, Boolean.valueOf(z19));
                this.f70229f0.setDarkBg(z19);
                T1.p(this.f70231h0, Boolean.valueOf(z19), null, null);
                T1.j(this.f70231h0, Boolean.valueOf(z19));
                T1.i(this.f70233j0, Boolean.valueOf(z19));
                this.f70235l0.q0(Boolean.valueOf(z19));
                this.f70236m0.p0(Boolean.valueOf(z19));
            }
            if ((j12 & 1064960) != 0) {
                this.f70223Z.p0(num3);
            }
            if ((j12 & 1310784) != 0) {
                T1.k(this.f70224a0, Boolean.valueOf(z19), num);
                T1.k(this.f70226c0, Boolean.valueOf(z19), num);
                T1.k(this.f70228e0, Boolean.valueOf(z19), num);
                T1.k(this.f70229f0, Boolean.valueOf(z19), num);
                T1.l(this.f70234k0, num, Boolean.valueOf(z19));
            }
            if ((j12 & 1114112) != 0) {
                e.a(this.f70227d0, str8);
                if (ViewDataBinding.f30553L >= 16) {
                    this.f70227d0.setImportantForAccessibility(i15);
                }
            }
            if ((j12 & 1052672) != 0) {
                this.f70227d0.setEnabled(z11);
                this.f70235l0.f30564d.setVisibility(i12);
                this.f70237n0.setVisibility(i13);
            }
            if ((j12 & 1572864) != 0) {
                CustomTextView customTextView2 = this.f70227d0;
                if (drawableF != null) {
                    c10 = 0;
                    drawableF.setBounds(0, 0, drawableF.getIntrinsicWidth(), drawableF.getIntrinsicHeight());
                } else {
                    c10 = 0;
                }
                Drawable[] compoundDrawablesRelative2 = customTextView2.getCompoundDrawablesRelative();
                customTextView2.setCompoundDrawablesRelative(compoundDrawablesRelative2[c10], compoundDrawablesRelative2[1], drawableF, compoundDrawablesRelative2[3]);
                this.f70238o0.q0(list);
            }
            if ((j12 & 1081344) != 0) {
                e.a(this.f70228e0, str7);
                this.f70228e0.setVisibility(i18);
            }
            if ((j12 & 1048704) != 0) {
                e.a(this.f70229f0, spanned);
                this.f70229f0.setVisibility(i10);
            }
            if ((j12 & 1048576) != 0) {
                this.f70230g0.setDefaultBackgroundVisible(false);
                this.f70235l0.r0(false);
                this.f70235l0.p0(Boolean.FALSE);
                this.f70236m0.q0(false);
                this.f70236m0.r0(Boolean.TRUE);
            }
            if (i17 != 0) {
                G0.m((InterfaceC6171w0) this.f30570k, this.f70230g0, str, null, p199j7.a.BOUNDED_BOX, EnumC3607i0.SQUARE, strArr, num4, null, 0.0f, null);
            }
            if ((j12 & 1049088) != 0) {
                str2 = str5;
                e.a(this.f70231h0, str2);
            } else {
                str2 = str5;
            }
            if ((j12 & 1050112) != 0) {
                T1.c(this.f70231h0, z18, str2);
            }
            if ((j12 & 1048832) != 0) {
                this.f70235l0.o0(c3348b);
            }
            if ((j12 & 1048608) != 0) {
                I2.a.a(this.f70237n0, z17);
            }
            if ((j12 & 1050624) != 0) {
                this.f70239p0.setVisibility(i11);
            }
            this.f70238o0.m();
            this.f70223Z.m();
            this.f70236m0.m();
            this.f70235l0.m();
        }
        strArr = strArr;
        z15 = z12;
        if ((j14 & 1179664) != 0) {
            strArr = null;
        } else {
            strArr = null;
        }
        if ((j14 & 1048704) != 0) {
            if (z10) {
                str3 = "";
            } else {
                str3 = str4;
            }
            spannedFromHtml = Html.fromHtml(str3);
        } else {
            spannedFromHtml = null;
        }
        j11 = j14 & 1572864;
        if (j11 == 0) {
            drawableF = null;
        } else {
            if (z14) {
                z16 = true;
            }
            if (j11 != 0) {
                if (z16) {
                    j13 = 68719476736L;
                } else {
                    j13 = 34359738368L;
                }
                j14 |= j13;
            }
            if (z16) {
                drawableF = null;
            } else {
                drawableF = a.f(this.f70227d0.getContext(), R.drawable.ic_asset_chevron);
            }
        }
        j12 = j14;
        i16 = ((j12 & 1179664) > 0L ? 1 : ((j12 & 1179664) == 0L ? 0 : -1));
        if (i16 != 0) {
            if (!z13) {
                str9 = null;
            }
            str = str9;
        } else {
            str = null;
        }
        if ((j12 & 1056768) != 0) {
            i17 = i16;
            View view2 = this.f70221X;
            spanned = spannedFromHtml;
            CustomImageView customImageView2 = this.f70230g0;
            i18 = i14;
            l.g(view2, "view");
            if (num2 == null) {
            }
            if ((j12 & 1048640) != 0) {
                T1.m(this.f70222Y, num);
                this.f70223Z.o0(num);
                this.f70230g0.setBackground(new ColorDrawable(num.intValue()));
            }
            if ((j12 & 1310720) != 0) {
                this.f70223Z.q0(Boolean.valueOf(z19));
                T1.j(this.f70227d0, Boolean.valueOf(z19));
                this.f70229f0.setDarkBg(z19);
                T1.p(this.f70231h0, Boolean.valueOf(z19), null, null);
                T1.j(this.f70231h0, Boolean.valueOf(z19));
                T1.i(this.f70233j0, Boolean.valueOf(z19));
                this.f70235l0.q0(Boolean.valueOf(z19));
                this.f70236m0.p0(Boolean.valueOf(z19));
            }
            if ((j12 & 1064960) != 0) {
                this.f70223Z.p0(num3);
            }
            if ((j12 & 1310784) != 0) {
                T1.k(this.f70224a0, Boolean.valueOf(z19), num);
                T1.k(this.f70226c0, Boolean.valueOf(z19), num);
                T1.k(this.f70228e0, Boolean.valueOf(z19), num);
                T1.k(this.f70229f0, Boolean.valueOf(z19), num);
                T1.l(this.f70234k0, num, Boolean.valueOf(z19));
            }
            if ((j12 & 1114112) != 0) {
                e.a(this.f70227d0, str8);
                if (ViewDataBinding.f30553L >= 16) {
                    this.f70227d0.setImportantForAccessibility(i15);
                }
            }
            if ((j12 & 1052672) != 0) {
                this.f70227d0.setEnabled(z11);
                this.f70235l0.f30564d.setVisibility(i12);
                this.f70237n0.setVisibility(i13);
            }
            if ((j12 & 1572864) != 0) {
                CustomTextView customTextView3 = this.f70227d0;
                if (drawableF != null) {
                    c10 = 0;
                    drawableF.setBounds(0, 0, drawableF.getIntrinsicWidth(), drawableF.getIntrinsicHeight());
                } else {
                    c10 = 0;
                }
                Drawable[] compoundDrawablesRelative3 = customTextView3.getCompoundDrawablesRelative();
                customTextView3.setCompoundDrawablesRelative(compoundDrawablesRelative3[c10], compoundDrawablesRelative3[1], drawableF, compoundDrawablesRelative3[3]);
                this.f70238o0.q0(list);
            }
            if ((j12 & 1081344) != 0) {
                e.a(this.f70228e0, str7);
                this.f70228e0.setVisibility(i18);
            }
            if ((j12 & 1048704) != 0) {
                e.a(this.f70229f0, spanned);
                this.f70229f0.setVisibility(i10);
            }
            if ((j12 & 1048576) != 0) {
                this.f70230g0.setDefaultBackgroundVisible(false);
                this.f70235l0.r0(false);
                this.f70235l0.p0(Boolean.FALSE);
                this.f70236m0.q0(false);
                this.f70236m0.r0(Boolean.TRUE);
            }
            if (i17 != 0) {
                G0.m((InterfaceC6171w0) this.f30570k, this.f70230g0, str, null, p199j7.a.BOUNDED_BOX, EnumC3607i0.SQUARE, strArr, num4, null, 0.0f, null);
            }
            if ((j12 & 1049088) != 0) {
                str2 = str5;
                e.a(this.f70231h0, str2);
            } else {
                str2 = str5;
            }
            if ((j12 & 1050112) != 0) {
                T1.c(this.f70231h0, z18, str2);
            }
            if ((j12 & 1048832) != 0) {
                this.f70235l0.o0(c3348b);
            }
            if ((j12 & 1048608) != 0) {
                I2.a.a(this.f70237n0, z17);
            }
            if ((j12 & 1050624) != 0) {
                this.f70239p0.setVisibility(i11);
            }
            this.f70238o0.m();
            this.f70223Z.m();
            this.f70236m0.m();
            this.f70235l0.m();
        }
        i17 = i16;
        spanned = spannedFromHtml;
        i18 = i14;
        if ((j12 & 1048640) != 0) {
            T1.m(this.f70222Y, num);
            this.f70223Z.o0(num);
            this.f70230g0.setBackground(new ColorDrawable(num.intValue()));
        }
        if ((j12 & 1310720) != 0) {
            this.f70223Z.q0(Boolean.valueOf(z19));
            T1.j(this.f70227d0, Boolean.valueOf(z19));
            this.f70229f0.setDarkBg(z19);
            T1.p(this.f70231h0, Boolean.valueOf(z19), null, null);
            T1.j(this.f70231h0, Boolean.valueOf(z19));
            T1.i(this.f70233j0, Boolean.valueOf(z19));
            this.f70235l0.q0(Boolean.valueOf(z19));
            this.f70236m0.p0(Boolean.valueOf(z19));
        }
        if ((j12 & 1064960) != 0) {
            this.f70223Z.p0(num3);
        }
        if ((j12 & 1310784) != 0) {
            T1.k(this.f70224a0, Boolean.valueOf(z19), num);
            T1.k(this.f70226c0, Boolean.valueOf(z19), num);
            T1.k(this.f70228e0, Boolean.valueOf(z19), num);
            T1.k(this.f70229f0, Boolean.valueOf(z19), num);
            T1.l(this.f70234k0, num, Boolean.valueOf(z19));
        }
        if ((j12 & 1114112) != 0) {
            e.a(this.f70227d0, str8);
            if (ViewDataBinding.f30553L >= 16) {
                this.f70227d0.setImportantForAccessibility(i15);
            }
        }
        if ((j12 & 1052672) != 0) {
            this.f70227d0.setEnabled(z11);
            this.f70235l0.f30564d.setVisibility(i12);
            this.f70237n0.setVisibility(i13);
        }
        if ((j12 & 1572864) != 0) {
            CustomTextView customTextView4 = this.f70227d0;
            if (drawableF != null) {
                c10 = 0;
                drawableF.setBounds(0, 0, drawableF.getIntrinsicWidth(), drawableF.getIntrinsicHeight());
            } else {
                c10 = 0;
            }
            Drawable[] compoundDrawablesRelative4 = customTextView4.getCompoundDrawablesRelative();
            customTextView4.setCompoundDrawablesRelative(compoundDrawablesRelative4[c10], compoundDrawablesRelative4[1], drawableF, compoundDrawablesRelative4[3]);
            this.f70238o0.q0(list);
        }
        if ((j12 & 1081344) != 0) {
            e.a(this.f70228e0, str7);
            this.f70228e0.setVisibility(i18);
        }
        if ((j12 & 1048704) != 0) {
            e.a(this.f70229f0, spanned);
            this.f70229f0.setVisibility(i10);
        }
        if ((j12 & 1048576) != 0) {
            this.f70230g0.setDefaultBackgroundVisible(false);
            this.f70235l0.r0(false);
            this.f70235l0.p0(Boolean.FALSE);
            this.f70236m0.q0(false);
            this.f70236m0.r0(Boolean.TRUE);
        }
        if (i17 != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70230g0, str, null, p199j7.a.BOUNDED_BOX, EnumC3607i0.SQUARE, strArr, num4, null, 0.0f, null);
        }
        if ((j12 & 1049088) != 0) {
            str2 = str5;
            e.a(this.f70231h0, str2);
        } else {
            str2 = str5;
        }
        if ((j12 & 1050112) != 0) {
            T1.c(this.f70231h0, z18, str2);
        }
        if ((j12 & 1048832) != 0) {
            this.f70235l0.o0(c3348b);
        }
        if ((j12 & 1048608) != 0) {
            I2.a.a(this.f70237n0, z17);
        }
        if ((j12 & 1050624) != 0) {
            this.f70239p0.setVisibility(i11);
        }
        this.f70238o0.m();
        this.f70223Z.m();
        this.f70236m0.m();
        this.f70235l0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70334G0 != 0) {
                    return true;
                }
                return this.f70238o0.v() || this.f70223Z.v() || this.f70236m0.v() || this.f70235l0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70334G0 = 1048576L;
        }
        this.f70238o0.x();
        this.f70223Z.x();
        this.f70236m0.x();
        this.f70235l0.x();
        b0();
    }
}
