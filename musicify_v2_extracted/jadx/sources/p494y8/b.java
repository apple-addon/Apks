package p494y8;

import android.os.Environment;
import android.os.StatFs;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.download.g;
import p080dc.c;
import p202ja.J;
import p379s8.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p379s8.a f85100a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85101a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.SDCARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.APPSPACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f85101a = iArr;
        }
    }

    public b(DownloadService downloadService, p379s8.a aVar) {
        this.f85100a = aVar;
    }

    public final long a() {
        int i10 = a.f85101a[J.c().ordinal()];
        if (i10 == 1) {
            try {
                j.a aVarE = j.e();
                if (aVarE != null) {
                    return aVarE.getFreeSpace();
                }
                return 0L;
            } catch (Exception unused) {
                return 0L;
            }
        }
        if (i10 == 2) {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        }
        if (this.f85100a == null) {
            return Long.MAX_VALUE;
        }
        p494y8.a aVar = new p494y8.a("freeSpace() ERROR invalid storage space");
        aVar.getMessage();
        c.c(aVar);
        return Long.MAX_VALUE;
    }
}
