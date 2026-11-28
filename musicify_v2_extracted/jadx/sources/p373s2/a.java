package p373s2;

import android.os.Build;
import java.util.HashMap;
import kotlin.Pair;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75175a;

    public a() {
        int i10;
        HashMap mapR = H.r(new Pair("robolectric-BrandX/ProductX/Device30:11", 30), new Pair("robolectric-BrandX/ProductX/Device31:12", 31), new Pair("OPPO/CPH2025EEA/OP4BA2L1:12", 30), new Pair("OPPO/CPH2207EEA/OP4F0BL1:12", 30), new Pair("OPPO/PENM00/OP4EC1:11", 30), new Pair("OnePlus/OnePlus7TTMO/OnePlus7TTMO:11", 30), new Pair("OnePlus/OnePlus8_BETA/OnePlus8:11", 30), new Pair("Xiaomi/umi_global/umi:11", 30), new Pair("realme/RMX2085/RMX2085L1:11", 30), new Pair("samsung/c1qsqw/c1q:12", 30), new Pair("samsung/o1quew/o1q:12", 30), new Pair("samsung/r0quew/r0q:12", 30), new Pair("samsung/r0sxxx/r0s:12", 30));
        int i11 = Build.VERSION.SDK_INT >= 31 ? Build.VERSION.MEDIA_PERFORMANCE_CLASS : 0;
        if (i11 >= 30) {
            i10 = i11;
        } else {
            Integer num = (Integer) mapR.get(Build.BRAND + '/' + Build.PRODUCT + '/' + Build.DEVICE + ':' + Build.VERSION.RELEASE);
            int iIntValue = (num == null ? 0 : num).intValue();
            i10 = iIntValue >= 30 ? iIntValue : 0;
        }
        this.f75175a = i10;
    }

    @Override // p373s2.b
    public final int a() {
        return this.f75175a;
    }
}
