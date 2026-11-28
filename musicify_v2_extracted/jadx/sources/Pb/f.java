package Pb;

import Gj.A;
import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static boolean a() {
        String PRODUCT = Build.PRODUCT;
        String str = Build.FINGERPRINT;
        String str2 = Build.BRAND;
        String str3 = Build.DEVICE;
        String str4 = Build.MODEL;
        l.f(PRODUCT, "PRODUCT");
        String lowerCase = PRODUCT.toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        return A.F(lowerCase, "emulator", false) || A.F(lowerCase, "sdk_gcar", false) || A.F(lowerCase, "sdk_gphone64", false);
    }
}
