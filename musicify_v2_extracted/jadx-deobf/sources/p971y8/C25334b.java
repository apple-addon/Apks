package p971y8;

import android.os.Environment;
import android.os.StatFs;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.DownloadService;
import p603dc.C18088c;
import p712ja.C19383J;
import p870s8.C23119a;
import p870s8.C23128j;

/* JADX INFO: renamed from: y8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25334b {

    /* JADX INFO: renamed from: a */
    public final C23119a f86992a;

    /* JADX INFO: renamed from: y8.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f86993a;

        static {
            int[] iArr = new int[EnumC12368g.values().length];
            try {
                iArr[EnumC12368g.SDCARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12368g.APPSPACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f86993a = iArr;
        }
    }

    public C25334b(DownloadService downloadService, C23119a c23119a) {
        this.f86992a = c23119a;
    }

    /* JADX INFO: renamed from: a */
    public final long m31379a() {
        int i10 = a.f86993a[C19383J.m25687c().ordinal()];
        if (i10 == 1) {
            try {
                C23128j.a aVarM29424e = C23128j.m29424e();
                if (aVarM29424e != null) {
                    return aVarM29424e.getFreeSpace();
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
        if (this.f86992a == null) {
            return Long.MAX_VALUE;
        }
        C25333a c25333a = new C25333a("freeSpace() ERROR invalid storage space");
        c25333a.getMessage();
        C18088c.m24076c(c25333a);
        return Long.MAX_VALUE;
    }
}
