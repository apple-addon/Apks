package p228Kf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import p118F9.C1364j;
import p267Me.C3708d;
import p267Me.C3718n;
import p267Me.C3720p;
import p452Ve.C7190F;
import p452Ve.C7204n;

/* JADX INFO: renamed from: Kf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3310p {

    /* JADX INFO: renamed from: d */
    public static final C3708d f11123d = new C3708d("AgeSignalsService");

    /* JADX INFO: renamed from: a */
    public final Handler f11124a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public final Context f11125b;

    /* JADX INFO: renamed from: c */
    public final C3718n f11126c;

    public C3310p(Context context) {
        String strEncodeToString;
        this.f11125b = context;
        C3708d c3708d = C3720p.f12637a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                    if (signatureArr == null || (signatureArr.length) == 0) {
                        c3708d.m5731d("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            byte[] byteArray = signature.toByteArray();
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                messageDigest.update(byteArray);
                                strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                            } catch (NoSuchAlgorithmException unused) {
                                strEncodeToString = "";
                            }
                            arrayList.add(strEncodeToString);
                            if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEncodeToString)) {
                                String str = Build.TAGS;
                                if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEncodeToString)) {
                                }
                            }
                            this.f11126c = new C3718n(context, f11123d, C3302h.f11107a);
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            while (true) {
                                sb2.append((CharSequence) it.next());
                                if (!it.hasNext()) {
                                    break;
                                } else {
                                    sb2.append((CharSequence) ", ");
                                }
                            }
                        }
                        c3708d.m5731d(C1364j.m2297c("Play Store package certs are not valid. Found these sha256 certs: [", sb2.toString(), "]."), new Object[0]);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    c3708d.m5731d("Play Store package is not found.", new Object[0]);
                }
            } else {
                c3708d.m5731d("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            c3708d.m5731d("Play Store package is not found.", new Object[0]);
        }
        this.f11126c = null;
    }

    /* JADX INFO: renamed from: a */
    public static C7190F m5199a(int i10) {
        f11123d.m5728a(Integer.valueOf(i10));
        return C7204n.m9692d(new C3297c(i10));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5200b() {
        try {
            return ((long) this.f11125b.getPackageManager().getPackageInfo("com.android.vending", 0).versionCode) >= 85222500;
        } catch (PackageManager.NameNotFoundException e10) {
            f11123d.m5729b(e10, "Phonesky not found.", new Object[0]);
            return false;
        }
    }
}
