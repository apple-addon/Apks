package p179i7;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h f59713b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f59714a = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<i> {
        @Override // java.util.Comparator
        public final int compare(i iVar, i iVar2) {
            return iVar2.f59715a - iVar.f59715a;
        }
    }

    static {
        new HashMap();
    }

    public static File a(int i10, int i11, String str) {
        File file = p179i7.a.f59678a;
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
        if (!p179i7.a.i(jLongValue)) {
            return null;
        }
        File[] fileArrListFiles = p179i7.a.d(jLongValue).listFiles();
        HashMap map = new HashMap();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return null;
        }
        i iVar = new i();
        iVar.f59715a = i10;
        iVar.f59716b = i11;
        int length = fileArrListFiles.length;
        i[] iVarArr = new i[length];
        for (int i13 = 0; i13 < length; i13++) {
            i iVar2 = new i();
            p179i7.a.l(iVar2, fileArrListFiles[i13].getName());
            iVarArr[i13] = iVar2;
            map.put(iVar2, fileArrListFiles[i13]);
        }
        Arrays.sort(iVarArr, new a());
        i iVar3 = iVarArr[0];
        while (i12 < length) {
            i iVar4 = iVarArr[i12];
            if (iVar4.f59715a <= i10) {
                break;
            }
            i12++;
            iVar3 = iVar4;
        }
        return (File) map.get(iVar3);
    }

    public static h b() {
        if (f59713b == null) {
            synchronized (h.class) {
                try {
                    if (f59713b == null) {
                        f59713b = new h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f59713b;
    }
}
