package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import p108F.C1202b0;
import p413Tf.AbstractC6466h;
import p413Tf.C6459a;
import p413Tf.C6471m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17295z2 {

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static volatile AbstractC6466h<InterfaceC16933A2> f55378a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6466h<InterfaceC16933A2> m21768a(Context context) {
        AbstractC6466h c6471m;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            try {
                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                c6471m = file.exists() ? new C6471m(file) : C6459a.f21735a;
            } catch (RuntimeException unused) {
                c6471m = C6459a.f21735a;
            }
            AbstractC6466h<InterfaceC16933A2> c6471m2 = c6471m.mo8691b() ? new C6471m<>(m21769b(context, (File) c6471m.mo8690a())) : C6459a.f21735a;
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return c6471m2;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C17260u2 m21769b(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                C1202b0 c1202b0 = new C1202b0();
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String.valueOf(file);
                        context.getPackageName();
                        C17260u2 c17260u2 = new C17260u2(c1202b0);
                        bufferedReader.close();
                        return c17260u2;
                    }
                    String[] strArrSplit = line.split(" ", 3);
                    if (strArrSplit.length == 3) {
                        String str = new String(strArrSplit[0]);
                        String strDecode = Uri.decode(new String(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String str2 = new String(strArrSplit[2]);
                            strDecode2 = Uri.decode(str2);
                            if (strDecode2.length() < 1024 || strDecode2 == str2) {
                                map.put(str2, strDecode2);
                            }
                        }
                        C1202b0 c1202b1 = (C1202b0) c1202b0.get(str);
                        if (c1202b1 == null) {
                            c1202b1 = new C1202b0();
                            c1202b0.put(str, c1202b1);
                        }
                        c1202b1.put(strDecode, strDecode2);
                    }
                    throw new RuntimeException(e);
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
