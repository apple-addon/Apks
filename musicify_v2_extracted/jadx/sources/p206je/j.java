package p206je;

import Ie.c;
import Ie.f;
import Ie.h;
import Re.C1906e;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Arrays;
import p283ne.C5538m;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f61161c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f61162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f61163b;

    public j(Context context) {
        this.f61162a = context.getApplicationContext();
    }

    public static j a(Context context) {
        C5538m.h(context);
        synchronized (j.class) {
            if (f61161c == null) {
                s sVar = z.f61180a;
                synchronized (z.class) {
                    try {
                        if (z.f61184e == null) {
                            z.f61184e = context.getApplicationContext();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                f61161c = new j(context);
            }
        }
        return f61161c;
    }

    @Deprecated
    public static final boolean c(PackageInfo packageInfo, boolean z10) {
        h hVar;
        int i10;
        if (packageInfo != null) {
            if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                h hVar2 = z10 ? y.f61179c : y.f61178b;
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    c cVar = f.f7624b;
                    hVar = h.f7625e;
                } else {
                    c cVar2 = f.f7624b;
                    Object[] objArrCopyOf = new Object[4];
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    int length = signingCertificateHistory.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < length) {
                        byte[] byteArray = signingCertificateHistory[i11].toByteArray();
                        byteArray.getClass();
                        int length2 = objArrCopyOf.length;
                        int i13 = i12 + 1;
                        if (i13 < 0) {
                            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                        }
                        if (i13 <= length2) {
                            i10 = length2;
                        } else {
                            i10 = (length2 >> 1) + length2 + 1;
                            if (i10 < i13) {
                                int iHighestOneBit = Integer.highestOneBit(i12);
                                i10 = iHighestOneBit + iHighestOneBit;
                            }
                            if (i10 < 0) {
                                i10 = Log.LOG_LEVEL_OFF;
                            }
                        }
                        if (i10 > length2) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i10);
                        }
                        objArrCopyOf[i12] = byteArray;
                        i11++;
                        i12 = i13;
                    }
                    hVar = i12 == 0 ? h.f7625e : new h(i12, objArrCopyOf);
                }
                if (hVar.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                f fVarN = hVar.n();
                int size = fVarN.size();
                int i14 = 0;
                while (i14 < size) {
                    byte[] bArr = (byte[]) fVarN.get(i14);
                    c cVarR = hVar2.listIterator(0);
                    do {
                        int i15 = i14 + 1;
                        if (!cVarR.hasNext()) {
                            i14 = i15;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) cVarR.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                if ((z10 ? d(packageInfo, y.f61177a) : d(packageInfo, y.f61177a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static u d(PackageInfo packageInfo, u... uVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        v vVar = new v(packageInfo.signatures[0].toByteArray());
        for (int i10 = 0; i10 < uVarArr.length; i10++) {
            if (uVarArr[i10].equals(vVar)) {
                return uVarArr[i10];
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    public final boolean b(int i10) {
        H hB;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.f61162a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            hB = H.b("no pkgs");
        } else {
            int i11 = 0;
            hB = null;
            while (true) {
                if (i11 >= length) {
                    C5538m.h(hB);
                    break;
                }
                String str = packagesForUid[i11];
                if (str == null) {
                    hB = H.b("null pkg");
                } else if (str.equals(this.f61163b)) {
                    hB = H.f61134c;
                } else {
                    s sVar = z.f61180a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        z.a();
                        boolean zH = z.f61182c.h();
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        if (zH) {
                            boolean zA = i.a(this.f61162a);
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                            try {
                                C5538m.h(z.f61184e);
                                try {
                                    z.a();
                                    C5538m.h(z.f61184e);
                                    try {
                                        C cF0 = z.f61182c.F0(new A(str, zA, false, new b(z.f61184e), false, true, false));
                                        if (cF0.f61124a) {
                                            D1.c.z(cF0.f61127d);
                                            hB = new H(true, null, null);
                                        } else {
                                            String str2 = cF0.f61125b;
                                            PackageManager.NameNotFoundException nameNotFoundException = C1906e.f(cF0.f61126c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                            if (str2 == null) {
                                                str2 = "error checking package certificate";
                                            }
                                            D1.c.z(cF0.f61127d);
                                            C1906e.f(cF0.f61126c);
                                            hB = new H(false, str2, nameNotFoundException);
                                        }
                                    } catch (RemoteException e10) {
                                        hB = H.c("module call", e10);
                                    }
                                } catch (DynamiteModule.a e11) {
                                    hB = H.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                throw th2;
                            }
                        } else {
                            try {
                                PackageInfo packageInfo = this.f61162a.getPackageManager().getPackageInfo(str, 134217792);
                                boolean zA2 = i.a(this.f61162a);
                                if (packageInfo == null) {
                                    hB = H.b("null pkg");
                                } else {
                                    Signature[] signatureArr = packageInfo.signatures;
                                    if (signatureArr == null || signatureArr.length != 1) {
                                        hB = H.b("single cert required");
                                    } else {
                                        v vVar = new v(packageInfo.signatures[0].toByteArray());
                                        String str3 = packageInfo.packageName;
                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                        try {
                                            H hB2 = z.b(str3, vVar, zA2, false);
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                            if (!hB2.f61135a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                hB = hB2;
                                            } else {
                                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                try {
                                                    H hB3 = z.b(str3, vVar, false, true);
                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                    if (hB3.f61135a) {
                                                        hB = H.b("debuggable release cert app rejected");
                                                    } else {
                                                        hB = hB2;
                                                    }
                                                } catch (Throwable th3) {
                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                    throw th3;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                            throw th4;
                                        }
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException e12) {
                                hB = H.c("no pkg ".concat(str), e12);
                            }
                        }
                    } catch (RemoteException | DynamiteModule.a unused) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    } catch (Throwable th5) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th5;
                    }
                    if (hB.f61135a) {
                        this.f61163b = str;
                    }
                }
                if (hB.f61135a) {
                    break;
                }
                i11++;
            }
        }
        if (!hB.f61135a && android.util.Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (hB.f61136b != null) {
                hB.a();
            } else {
                hB.a();
            }
        }
        return hB.f61135a;
    }
}
