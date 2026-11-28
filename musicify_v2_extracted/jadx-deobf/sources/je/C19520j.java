package je;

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
import ne.C20856m;
import p067D1.C0748c;
import p185Ie.AbstractC2387f;
import p185Ie.C2384c;
import p185Ie.C2389h;
import p371Re.C5266e;
import ve.BinderC23744b;

/* JADX INFO: renamed from: je.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19520j {

    /* JADX INFO: renamed from: c */
    public static C19520j f62750c;

    /* JADX INFO: renamed from: a */
    public final Context f62751a;

    /* JADX INFO: renamed from: b */
    public volatile String f62752b;

    public C19520j(Context context) {
        this.f62751a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C19520j m25893a(Context context) {
        C20856m.m27427h(context);
        synchronized (C19520j.class) {
            if (f62750c == null) {
                BinderC19529s binderC19529s = C19536z.f62769a;
                synchronized (C19536z.class) {
                    try {
                        if (C19536z.f62773e == null) {
                            C19536z.f62773e = context.getApplicationContext();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                f62750c = new C19520j(context);
            }
        }
        return f62750c;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static final boolean m25894c(PackageInfo packageInfo, boolean z10) {
        C2389h c2389h;
        int i10;
        if (packageInfo != null) {
            if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                C2389h c2389h2 = z10 ? C19535y.f62768c : C19535y.f62767b;
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    C2384c c2384c = AbstractC2387f.f7705b;
                    c2389h = C2389h.f7706e;
                } else {
                    C2384c c2384c2 = AbstractC2387f.f7705b;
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
                    c2389h = i12 == 0 ? C2389h.f7706e : new C2389h(i12, objArrCopyOf);
                }
                if (c2389h.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                AbstractC2387f abstractC2387fMo3757n = c2389h.mo3757n();
                int size = abstractC2387fMo3757n.size();
                int i14 = 0;
                while (i14 < size) {
                    byte[] bArr = (byte[]) abstractC2387fMo3757n.get(i14);
                    C2384c c2384cM3759r = c2389h2.listIterator(0);
                    do {
                        int i15 = i14 + 1;
                        if (!c2384cM3759r.hasNext()) {
                            i14 = i15;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) c2384cM3759r.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                if ((z10 ? m25895d(packageInfo, C19535y.f62766a) : m25895d(packageInfo, C19535y.f62766a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractBinderC19531u m25895d(PackageInfo packageInfo, AbstractBinderC19531u... abstractBinderC19531uArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        BinderC19532v binderC19532v = new BinderC19532v(packageInfo.signatures[0].toByteArray());
        for (int i10 = 0; i10 < abstractBinderC19531uArr.length; i10++) {
            if (abstractBinderC19531uArr[i10].equals(binderC19532v)) {
                return abstractBinderC19531uArr[i10];
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    /* JADX INFO: renamed from: b */
    public final boolean m25896b(int i10) {
        C19510H c19510hM25878b;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.f62751a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            c19510hM25878b = C19510H.m25878b("no pkgs");
        } else {
            int i11 = 0;
            c19510hM25878b = null;
            while (true) {
                if (i11 >= length) {
                    C20856m.m27427h(c19510hM25878b);
                    break;
                }
                String str = packagesForUid[i11];
                if (str == null) {
                    c19510hM25878b = C19510H.m25878b("null pkg");
                } else if (str.equals(this.f62752b)) {
                    c19510hM25878b = C19510H.f62723c;
                } else {
                    BinderC19529s binderC19529s = C19536z.f62769a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        C19536z.m25902a();
                        boolean zMo27391h = C19536z.f62771c.mo27391h();
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        if (zMo27391h) {
                            boolean zM25891a = C19519i.m25891a(this.f62751a);
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                            try {
                                C20856m.m27427h(C19536z.f62773e);
                                try {
                                    C19536z.m25902a();
                                    C20856m.m27427h(C19536z.f62773e);
                                    try {
                                        C19505C c19505cMo27390F0 = C19536z.f62771c.mo27390F0(new C19503A(str, zM25891a, false, new BinderC23744b(C19536z.f62773e), false, true, false));
                                        if (c19505cMo27390F0.f62713a) {
                                            C0748c.m1385z(c19505cMo27390F0.f62716d);
                                            c19510hM25878b = new C19510H(true, null, null);
                                        } else {
                                            String str2 = c19505cMo27390F0.f62714b;
                                            PackageManager.NameNotFoundException nameNotFoundException = C5266e.m7721f(c19505cMo27390F0.f62715c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                            if (str2 == null) {
                                                str2 = "error checking package certificate";
                                            }
                                            C0748c.m1385z(c19505cMo27390F0.f62716d);
                                            C5266e.m7721f(c19505cMo27390F0.f62715c);
                                            c19510hM25878b = new C19510H(false, str2, nameNotFoundException);
                                        }
                                    } catch (RemoteException e10) {
                                        c19510hM25878b = C19510H.m25879c("module call", e10);
                                    }
                                } catch (DynamiteModule.C16482a e11) {
                                    c19510hM25878b = C19510H.m25879c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                throw th2;
                            }
                        } else {
                            try {
                                PackageInfo packageInfo = this.f62751a.getPackageManager().getPackageInfo(str, 134217792);
                                boolean zM25891a2 = C19519i.m25891a(this.f62751a);
                                if (packageInfo == null) {
                                    c19510hM25878b = C19510H.m25878b("null pkg");
                                } else {
                                    Signature[] signatureArr = packageInfo.signatures;
                                    if (signatureArr == null || signatureArr.length != 1) {
                                        c19510hM25878b = C19510H.m25878b("single cert required");
                                    } else {
                                        BinderC19532v binderC19532v = new BinderC19532v(packageInfo.signatures[0].toByteArray());
                                        String str3 = packageInfo.packageName;
                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                        try {
                                            C19510H c19510hM25903b = C19536z.m25903b(str3, binderC19532v, zM25891a2, false);
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                            if (!c19510hM25903b.f62724a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                c19510hM25878b = c19510hM25903b;
                                            } else {
                                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                try {
                                                    C19510H c19510hM25903b2 = C19536z.m25903b(str3, binderC19532v, false, true);
                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                    if (c19510hM25903b2.f62724a) {
                                                        c19510hM25878b = C19510H.m25878b("debuggable release cert app rejected");
                                                    } else {
                                                        c19510hM25878b = c19510hM25903b;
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
                                c19510hM25878b = C19510H.m25879c("no pkg ".concat(str), e12);
                            }
                        }
                    } catch (RemoteException | DynamiteModule.C16482a unused) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    } catch (Throwable th5) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th5;
                    }
                    if (c19510hM25878b.f62724a) {
                        this.f62752b = str;
                    }
                }
                if (c19510hM25878b.f62724a) {
                    break;
                }
                i11++;
            }
        }
        if (!c19510hM25878b.f62724a && android.util.Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (c19510hM25878b.f62725b != null) {
                c19510hM25878b.mo25877a();
            } else {
                c19510hM25878b.mo25877a();
            }
        }
        return c19510hM25878b.f62724a;
    }
}
