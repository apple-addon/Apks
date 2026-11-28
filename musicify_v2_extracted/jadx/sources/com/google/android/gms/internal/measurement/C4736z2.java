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

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4736z2 {

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static volatile Tf.h<A2> f53933a;
    }

    public static Tf.h<A2> a(Context context) {
        Tf.h mVar;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            try {
                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                mVar = file.exists() ? new Tf.m(file) : Tf.a.f21469a;
            } catch (RuntimeException unused) {
                mVar = Tf.a.f21469a;
            }
            Tf.h<A2> mVar2 = mVar.b() ? new Tf.m<>(b(context, (File) mVar.a())) : Tf.a.f21469a;
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return mVar2;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th2;
        }
    }

    public static C4701u2 b(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                F.b0 b0Var = new F.b0();
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String.valueOf(file);
                        context.getPackageName();
                        C4701u2 c4701u2 = new C4701u2(b0Var);
                        bufferedReader.close();
                        return c4701u2;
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
                        F.b0 b0Var2 = (F.b0) b0Var.get(str);
                        if (b0Var2 == null) {
                            b0Var2 = new F.b0();
                            b0Var.put(str, b0Var2);
                        }
                        b0Var2.put(strDecode, strDecode2);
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
