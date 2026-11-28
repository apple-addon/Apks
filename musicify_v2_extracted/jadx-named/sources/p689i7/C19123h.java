package p689i7;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: i7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19123h {

    /* JADX INFO: renamed from: b */
    public static C19123h f61281b;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f61282a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: i7.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<C19124i> {
        @Override // java.util.Comparator
        public final int compare(C19124i c19124i, C19124i c19124i2) {
            return c19124i2.f61283a - c19124i.f61283a;
        }
    }

    static {
        new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static File m25355a(int i10, int i11, String str) {
        File file = C19116a.f61246a;
        int i12 = 0;
        long jLongValue = 0;
        if (str != null) {
            int iIndexOf = str.indexOf(":") + 1;
            if (str.substring(0, iIndexOf).equals("offline:")) {
                try {
                    jLongValue = Long.valueOf(str.substring(iIndexOf, str.length())).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (!C19116a.m25331i(jLongValue)) {
            return null;
        }
        File[] fileArrListFiles = C19116a.m25326d(jLongValue).listFiles();
        HashMap map = new HashMap();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return null;
        }
        C19124i c19124i = new C19124i();
        c19124i.f61283a = i10;
        c19124i.f61284b = i11;
        int length = fileArrListFiles.length;
        C19124i[] c19124iArr = new C19124i[length];
        for (int i13 = 0; i13 < length; i13++) {
            C19124i c19124i2 = new C19124i();
            C19116a.m25334l(c19124i2, fileArrListFiles[i13].getName());
            c19124iArr[i13] = c19124i2;
            map.put(c19124i2, fileArrListFiles[i13]);
        }
        Arrays.sort(c19124iArr, new a());
        C19124i c19124i3 = c19124iArr[0];
        while (i12 < length) {
            C19124i c19124i4 = c19124iArr[i12];
            if (c19124i4.f61283a <= i10) {
                break;
            }
            i12++;
            c19124i3 = c19124i4;
        }
        return (File) map.get(c19124i3);
    }

    /* JADX INFO: renamed from: b */
    public static C19123h m25356b() {
        if (f61281b == null) {
            synchronized (C19123h.class) {
                try {
                    if (f61281b == null) {
                        f61281b = new C19123h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f61281b;
    }
}
