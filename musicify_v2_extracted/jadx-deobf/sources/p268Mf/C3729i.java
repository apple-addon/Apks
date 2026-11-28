package p268Mf;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import p118F9.C1364j;
import p372Rf.AbstractRunnableC5397C;
import p372Rf.C5396B;
import p372Rf.C5407f;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3729i extends AbstractRunnableC5397C {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f12647b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3736p f12648c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3729i(C3736p c3736p, C7202l c7202l, Context context) {
        super(c7202l);
        this.f12647b = context;
        Objects.requireNonNull(c3736p);
        this.f12648c = c3736p;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        int length;
        String strEncodeToString;
        Context context = this.f12647b;
        C7202l c7202l = this.f12648c.f12666c;
        C5396B c5396b = C5407f.f18509a;
        int i10 = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && applicationInfo.enabled) {
                Signature[] signatureArr = packageInfo.signatures;
                C5396B c5396b2 = C5407f.f18509a;
                if (signatureArr != null && (length = signatureArr.length) != 0) {
                    ArrayList arrayList = new ArrayList();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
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
                            String strM2297c = C1364j.m2297c("Play Store package certs are not valid. Found these sha256 certs: [", sb2.toString(), "].");
                            Object[] objArr = new Object[0];
                            c5396b2.getClass();
                            if (!Log.isLoggable("PlayCore", 5)) {
                                break;
                            }
                            C5396B.m8024c(c5396b2.f18483a, strM2297c, objArr);
                            break;
                        }
                        byte[] byteArray = signatureArr[i11].toByteArray();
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
                                i11++;
                            }
                        }
                        i10 = packageInfo.versionCode;
                        break;
                    }
                }
                Object[] objArr2 = new Object[0];
                c5396b2.getClass();
                if (Log.isLoggable("PlayCore", 5)) {
                    C5396B.m8024c(c5396b2.f18483a, "Play Store package is not signed -- possibly self-built package. Could not verify.", objArr2);
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        c7202l.m9688d(Integer.valueOf(i10));
    }
}
