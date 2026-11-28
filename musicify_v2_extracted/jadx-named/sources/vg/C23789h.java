package vg;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Debug;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: renamed from: vg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23789h {

    /* JADX INFO: renamed from: a */
    public static final char[] f79579a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: vg.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a ARM64;
        public static final a ARMV6;
        public static final a ARMV7;
        public static final a ARMV7S;
        public static final a ARM_UNKNOWN;
        public static final a PPC;
        public static final a PPC64;
        public static final a UNKNOWN;
        public static final a X86_32;
        public static final a X86_64;
        private static final Map<String, a> matcher;

        static {
            a aVar = new a("X86_32", 0);
            X86_32 = aVar;
            a aVar2 = new a("X86_64", 1);
            X86_64 = aVar2;
            a aVar3 = new a("ARM_UNKNOWN", 2);
            ARM_UNKNOWN = aVar3;
            a aVar4 = new a("PPC", 3);
            PPC = aVar4;
            a aVar5 = new a("PPC64", 4);
            PPC64 = aVar5;
            a aVar6 = new a("ARMV6", 5);
            ARMV6 = aVar6;
            a aVar7 = new a("ARMV7", 6);
            ARMV7 = aVar7;
            a aVar8 = new a("UNKNOWN", 7);
            UNKNOWN = aVar8;
            a aVar9 = new a("ARMV7S", 8);
            ARMV7S = aVar9;
            a aVar10 = new a("ARM64", 9);
            ARM64 = aVar10;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10};
            HashMap map = new HashMap(4);
            matcher = map;
            map.put("armeabi-v7a", aVar7);
            map.put("armeabi", aVar6);
            map.put("arm64-v8a", aVar10);
            map.put("x86", aVar);
        }

        public a() {
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static a m30157a() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return UNKNOWN;
            }
            a aVar = matcher.get(str.toLowerCase(Locale.US));
            return aVar == null ? UNKNOWN : aVar;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized long m30147a(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: b */
    public static void m30148b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m30149c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: d */
    public static int m30150d() {
        boolean zM30153g = m30153g();
        ?? r10 = zM30153g;
        if (m30154h()) {
            r10 = (zM30153g ? 1 : 0) | 2;
        }
        return (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) ? r10 | 4 : r10;
    }

    /* JADX INFO: renamed from: e */
    public static int m30151e(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i10 = context.getApplicationContext().getApplicationInfo().icon;
        if (i10 > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i10);
                if ("android".equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    /* JADX INFO: renamed from: f */
    public static String m30152f(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            char[] cArr2 = f79579a;
            cArr[i11] = cArr2[(b10 & 255) >>> 4];
            cArr[i11 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m30153g() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m30154h() {
        boolean zM30153g = m30153g();
        String str = Build.TAGS;
        if ((zM30153g || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM30153g && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static String m30155i(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return m30152f(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m30156j(FileInputStream fileInputStream) {
        Scanner scannerUseDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }
}
