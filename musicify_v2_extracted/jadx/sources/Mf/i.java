package Mf;

import Rf.B;
import Rf.C;
import Rf.C2020f;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f12494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f12495c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, Ve.l lVar, Context context) {
        super(lVar);
        this.f12494b = context;
        Objects.requireNonNull(pVar);
        this.f12495c = pVar;
    }

    @Override // Rf.C
    public final void b() {
        int length;
        String strEncodeToString;
        Context context = this.f12494b;
        Ve.l lVar = this.f12495c.f12513c;
        B b10 = C2020f.f18272a;
        int i10 = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && applicationInfo.enabled) {
                Signature[] signatureArr = packageInfo.signatures;
                B b11 = C2020f.f18272a;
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
                            String strC = F9.j.c("Play Store package certs are not valid. Found these sha256 certs: [", sb2.toString(), "].");
                            Object[] objArr = new Object[0];
                            b11.getClass();
                            if (!Log.isLoggable("PlayCore", 5)) {
                                break;
                            }
                            B.c(b11.f18247a, strC, objArr);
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
                b11.getClass();
                if (Log.isLoggable("PlayCore", 5)) {
                    B.c(b11.f18247a, "Play Store package is not signed -- possibly self-built package. Could not verify.", objArr2);
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        lVar.d(Integer.valueOf(i10));
    }
}
