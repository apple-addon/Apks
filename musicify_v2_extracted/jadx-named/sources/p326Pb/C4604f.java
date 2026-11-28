package p326Pb;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: Pb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4604f {
    /* JADX INFO: renamed from: a */
    public static boolean m6906a() {
        String PRODUCT = Build.PRODUCT;
        String str = Build.FINGERPRINT;
        String str2 = Build.BRAND;
        String str3 = Build.DEVICE;
        String str4 = Build.MODEL;
        C19981l.m26524f(PRODUCT, "PRODUCT");
        String lowerCase = PRODUCT.toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        return C1708A.m2849F(lowerCase, "emulator", false) || C1708A.m2849F(lowerCase, "sdk_gcar", false) || C1708A.m2849F(lowerCase, "sdk_gphone64", false);
    }
}
