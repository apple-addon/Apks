package p338q8;

import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Lc extends Kc {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final SparseIntArray f70446t0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f70447s0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70446t0 = sparseIntArray;
        sparseIntArray.put(R.id.expandable_space, 10);
        sparseIntArray.put(R.id.showcase_card, 11);
        sparseIntArray.put(R.id.showcase_panel, 12);
        sparseIntArray.put(R.id.start_guideline, 13);
        sparseIntArray.put(R.id.end_guideline, 14);
        sparseIntArray.put(R.id.bottom_guideline, 15);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (460 == i10) {
            this.f70373n0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 1;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f70368i0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 2;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (165 == i10) {
            this.f70375p0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 4;
            }
            notifyPropertyChanged(BR.heroOverlayDesc);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70370k0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 8;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (166 == i10) {
            this.f70374o0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 16;
            }
            notifyPropertyChanged(BR.heroOverlayTitle);
            b0();
            return true;
        }
        if (433 == i10) {
            this.f70377r0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 32;
            }
            notifyPropertyChanged(BR.thumbnailBGColor);
            b0();
            return true;
        }
        if (163 == i10) {
            this.f70372m0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 64;
            }
            notifyPropertyChanged(BR.heroBGColor);
            b0();
            return true;
        }
        if (434 == i10) {
            this.f70376q0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 128;
            }
            notifyPropertyChanged(BR.thumbnailImageUrl);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70369j0 = (String) obj;
            synchronized (this) {
                this.f70447s0 |= 256;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (164 != i10) {
            return false;
        }
        this.f70371l0 = (String) obj;
        synchronized (this) {
            this.f70447s0 |= 512;
        }
        notifyPropertyChanged(BR.heroImageUrl);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    /* JADX WARN: Code duplicated, block: B:102:0x014e  */
    /* JADX WARN: Code duplicated, block: B:103:0x015a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0161  */
    /* JADX WARN: Code duplicated, block: B:108:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x016d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0170  */
    /* JADX WARN: Code duplicated, block: B:111:0x0173 A[PHI: r15
      0x0173: PHI (r15v4 boolean) = (r15v3 boolean), (r15v16 boolean) binds: [B:105:0x015f, B:107:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x017e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0188  */
    /* JADX WARN: Code duplicated, block: B:120:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0195  */
    /* JADX WARN: Code duplicated, block: B:124:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x019a  */
    /* JADX WARN: Code duplicated, block: B:126:0x019d  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:130:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01de  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:159:0x0205  */
    /* JADX WARN: Code duplicated, block: B:162:0x0213  */
    /* JADX WARN: Code duplicated, block: B:165:0x0237  */
    /* JADX WARN: Code duplicated, block: B:168:0x0247  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041 A[PHI: r2
      0x0041: PHI (r2v1 long) = (r2v0 long), (r2v39 long) binds: [B:7:0x0028, B:14:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x0259  */
    /* JADX WARN: Code duplicated, block: B:174:0x0264  */
    /* JADX WARN: Code duplicated, block: B:177:0x0276  */
    /* JADX WARN: Code duplicated, block: B:178:0x0299  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0128  */
    /* JADX WARN: Code duplicated, block: B:91:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0130  */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Code duplicated, block: B:95:0x0137  */
    /* JADX WARN: Code duplicated, block: B:96:0x013a  */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        boolean zIsEmpty;
        int i12;
        boolean zIsEmpty2;
        int i13;
        long j11;
        long j12;
        boolean z10;
        long j13;
        int iP;
        boolean z11;
        long j14;
        int i14;
        boolean zIsEmpty3;
        long j15;
        String strJ;
        long j16;
        long j17;
        long j18;
        int i15;
        long j19;
        String str;
        long j20;
        long j21;
        boolean z12;
        long j22;
        synchronized (this) {
            j10 = this.f70447s0;
            this.f70447s0 = 0L;
        }
        String str2 = this.f70373n0;
        String str3 = this.f70368i0;
        String str4 = this.f70375p0;
        String str5 = this.f70370k0;
        String str6 = this.f70374o0;
        String str7 = this.f70377r0;
        String str8 = this.f70372m0;
        String str9 = this.f70376q0;
        String str10 = this.f70369j0;
        String str11 = this.f70371l0;
        long j23 = j10 & 1025;
        if (j23 != 0) {
            boolean zIsEmpty4 = TextUtils.isEmpty(str2);
            if (j23 != 0) {
                j10 |= zIsEmpty4 ? 65536L : 32768L;
            }
            if (zIsEmpty4) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j24 = j10 & 1028;
        if (j24 != 0) {
            zIsEmpty = TextUtils.isEmpty(str4);
            if (j24 != 0) {
                j10 = zIsEmpty ? j10 | 67108864 : j10 | 33554432;
            }
            i11 = zIsEmpty ? 8 : 0;
        } else {
            i11 = 0;
            zIsEmpty = false;
        }
        long j25 = j10 & 1032;
        if (j25 != 0) {
            boolean zIsEmpty5 = TextUtils.isEmpty(str5);
            if (j25 != 0) {
                j10 |= zIsEmpty5 ? 268435456L : 134217728L;
            }
            i12 = zIsEmpty5 ? 8 : 0;
        } else {
            i12 = 0;
        }
        long j26 = j10 & 1172;
        if (j26 != 0) {
            zIsEmpty2 = TextUtils.isEmpty(str6);
            if (j26 != 0) {
                j10 = zIsEmpty2 ? j10 | 4096 : j10 | 2048;
            }
            if ((j10 & 1040) != 0) {
                j10 |= zIsEmpty2 ? 4194304L : 2097152L;
            }
            if ((j10 & 1040) != 0) {
                i13 = zIsEmpty2 ? 8 : 0;
            }
            j11 = j10 & 1056;
            j12 = j10;
            if (j11 != 0) {
                if (F.o(str7) != -1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j11 != 0) {
                    if (z12) {
                        j22 = 1048576;
                    } else {
                        j22 = 524288;
                    }
                    j12 |= j22;
                }
                z10 = z12;
                j10 = j12;
            } else {
                z10 = false;
            }
            j13 = j10 & 1088;
            if (j13 != 0) {
                iP = F.o(str8);
                z11 = iP != -1;
                if (j13 != 0) {
                    if (z11) {
                        j21 = 16777216;
                    } else {
                        j21 = 8388608;
                    }
                    j10 |= j21;
                }
            } else {
                iP = 0;
                z11 = false;
            }
            j14 = j10 & 1152;
            if (j14 != 0) {
                zIsEmpty3 = TextUtils.isEmpty(str9);
                if (j14 != 0) {
                    if (zIsEmpty3) {
                        j10 |= 16384;
                    } else {
                        j10 |= 8192;
                    }
                }
                if (zIsEmpty3) {
                    i14 = 8;
                } else {
                    i14 = 0;
                }
            } else {
                i14 = 0;
                zIsEmpty3 = false;
            }
            j15 = j10;
            if ((j10 & 1056) != 0) {
                strJ = null;
            } else if (z10) {
                strJ = str7;
            } else {
                strJ = F.j(ViewDataBinding.p(this.f70365f0, R.color.artwork_background_color));
            }
            if ((j15 & 4096) != 0) {
                zIsEmpty = TextUtils.isEmpty(str4);
                if ((j15 & 1028) != 0) {
                    j16 = j15;
                } else if (zIsEmpty) {
                    j16 = j15 | 67108864;
                } else {
                    j16 = j15 | 33554432;
                }
            } else {
                j16 = j15;
            }
            if ((j16 & 1088) != 0) {
                iP = 0;
            } else if (!z11) {
                iP = ViewDataBinding.p(this.f70358Y, R.color.artwork_background_color);
            }
            j17 = j16 & 1172;
            if (j17 != 0) {
                if (!zIsEmpty2) {
                    zIsEmpty = false;
                }
                if (j17 != 0) {
                    if (zIsEmpty) {
                        j16 |= 1073741824;
                    } else {
                        j16 |= 536870912;
                    }
                }
            } else {
                zIsEmpty = false;
            }
            if ((j16 & 1073741824) != 0) {
                zIsEmpty3 = TextUtils.isEmpty(str9);
                if ((j16 & 1152) != 0) {
                    if (zIsEmpty3) {
                        j16 |= 16384;
                    } else {
                        j16 |= 8192;
                    }
                }
            }
            j18 = j16 & 1172;
            if (j18 != 0) {
                if (!zIsEmpty) {
                    zIsEmpty3 = false;
                }
                if (j18 != 0) {
                    if (zIsEmpty3) {
                        j20 = 262144;
                    } else {
                        j20 = 131072;
                    }
                    j16 |= j20;
                }
                i15 = zIsEmpty3 ? 8 : 0;
            } else {
                i15 = 0;
            }
            j19 = j16;
            if ((j19 & 1026) != 0) {
                e.a(this.f70357X, str3);
            }
            if ((j19 & 1088) != 0) {
                this.f70358Y.setBackground(new ColorDrawable(iP));
            }
            if ((j19 & 1024) != 0) {
                this.f70358Y.setDefaultBackgroundVisible(false);
            }
            if ((j19 & 1536) != 0) {
                G0.m((InterfaceC6171w0) this.f30570k, this.f70358Y, str11, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
            }
            if ((j19 & 1028) != 0) {
                e.a(this.f70359Z, str4);
                this.f70359Z.setVisibility(i11);
            }
            if ((j19 & 1040) != 0) {
                e.a(this.f70360a0, str6);
                this.f70360a0.setVisibility(i13);
            }
            if ((j19 & 1172) != 0) {
                this.f70361b0.setVisibility(i15);
            }
            if ((j19 & 1032) != 0) {
                e.a(this.f70364e0, str5);
                this.f70364e0.setVisibility(i12);
            }
            if ((j19 & 1152) != 0) {
                this.f70365f0.setVisibility(i14);
                str = str10;
                G0.m((InterfaceC6171w0) this.f30570k, this.f70365f0, str9, null, null, null, null, null, null, 0.0f, null);
            } else {
                str = str10;
            }
            if ((j19 & 1056) != 0) {
                this.f70365f0.setBackgroundColor(strJ);
            }
            if ((j19 & 1280) != 0) {
                e.a(this.f70366g0, str);
            }
            if ((j19 & 1025) != 0) {
                this.f70367h0.setVisibility(i10);
            }
        }
        zIsEmpty2 = false;
        i13 = 0;
        j11 = j10 & 1056;
        j12 = j10;
        if (j11 != 0) {
            if (F.o(str7) != -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (j11 != 0) {
                if (z12) {
                    j22 = 1048576;
                } else {
                    j22 = 524288;
                }
                j12 |= j22;
            }
            z10 = z12;
            j10 = j12;
        } else {
            z10 = false;
        }
        j13 = j10 & 1088;
        if (j13 != 0) {
            iP = F.o(str8);
            if (iP != -1) {
            }
            if (j13 != 0) {
                if (z11) {
                    j21 = 16777216;
                } else {
                    j21 = 8388608;
                }
                j10 |= j21;
            }
        } else {
            iP = 0;
            z11 = false;
        }
        j14 = j10 & 1152;
        if (j14 != 0) {
            zIsEmpty3 = TextUtils.isEmpty(str9);
            if (j14 != 0) {
                if (zIsEmpty3) {
                    j10 |= 16384;
                } else {
                    j10 |= 8192;
                }
            }
            if (zIsEmpty3) {
                i14 = 8;
            } else {
                i14 = 0;
            }
        } else {
            i14 = 0;
            zIsEmpty3 = false;
        }
        j15 = j10;
        if ((j10 & 1056) != 0) {
            strJ = null;
        } else if (z10) {
            strJ = str7;
        } else {
            strJ = F.j(ViewDataBinding.p(this.f70365f0, R.color.artwork_background_color));
        }
        if ((j15 & 4096) != 0) {
            zIsEmpty = TextUtils.isEmpty(str4);
            if ((j15 & 1028) != 0) {
                j16 = j15;
            } else if (zIsEmpty) {
                j16 = j15 | 67108864;
            } else {
                j16 = j15 | 33554432;
            }
        } else {
            j16 = j15;
        }
        if ((j16 & 1088) != 0) {
            iP = 0;
        } else if (!z11) {
            iP = ViewDataBinding.p(this.f70358Y, R.color.artwork_background_color);
        }
        j17 = j16 & 1172;
        if (j17 != 0) {
            if (!zIsEmpty2) {
                zIsEmpty = false;
            }
            if (j17 != 0) {
                if (zIsEmpty) {
                    j16 |= 1073741824;
                } else {
                    j16 |= 536870912;
                }
            }
        } else {
            zIsEmpty = false;
        }
        if ((j16 & 1073741824) != 0) {
            zIsEmpty3 = TextUtils.isEmpty(str9);
            if ((j16 & 1152) != 0) {
                if (zIsEmpty3) {
                    j16 |= 16384;
                } else {
                    j16 |= 8192;
                }
            }
        }
        j18 = j16 & 1172;
        if (j18 != 0) {
            if (!zIsEmpty) {
                zIsEmpty3 = false;
            }
            if (j18 != 0) {
                if (zIsEmpty3) {
                    j20 = 262144;
                } else {
                    j20 = 131072;
                }
                j16 |= j20;
            }
            i15 = zIsEmpty3 ? 8 : 0;
        } else {
            i15 = 0;
        }
        j19 = j16;
        if ((j19 & 1026) != 0) {
            e.a(this.f70357X, str3);
        }
        if ((j19 & 1088) != 0) {
            this.f70358Y.setBackground(new ColorDrawable(iP));
        }
        if ((j19 & 1024) != 0) {
            this.f70358Y.setDefaultBackgroundVisible(false);
        }
        if ((j19 & 1536) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70358Y, str11, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if ((j19 & 1028) != 0) {
            e.a(this.f70359Z, str4);
            this.f70359Z.setVisibility(i11);
        }
        if ((j19 & 1040) != 0) {
            e.a(this.f70360a0, str6);
            this.f70360a0.setVisibility(i13);
        }
        if ((j19 & 1172) != 0) {
            this.f70361b0.setVisibility(i15);
        }
        if ((j19 & 1032) != 0) {
            e.a(this.f70364e0, str5);
            this.f70364e0.setVisibility(i12);
        }
        if ((j19 & 1152) != 0) {
            this.f70365f0.setVisibility(i14);
            str = str10;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70365f0, str9, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str10;
        }
        if ((j19 & 1056) != 0) {
            this.f70365f0.setBackgroundColor(strJ);
        }
        if ((j19 & 1280) != 0) {
            e.a(this.f70366g0, str);
        }
        if ((j19 & 1025) != 0) {
            this.f70367h0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70447s0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70447s0 = 1024L;
        }
        b0();
    }
}
