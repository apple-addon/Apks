package J3;

import C3.C1004w;
import J4.C1452q2;
import J4.i4;
import J4.n4;
import android.net.Uri;
import com.apple.android.music.model.UrlVariants;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import java.io.File;
import java.io.IOException;
import java.util.List;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements C1004w.a, i4.c, Dh.g, Dh.e {
    public static int a(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    public static int c(int i10, int i11, p507z1.X x10) {
        return (x10.hashCode() + i10) * i11;
    }

    public static Object d(int i10, C6994q c6994q, boolean z10) {
        c6994q.Y(z10);
        c6994q.P(i10);
        return c6994q.A();
    }

    public static String e(Uri uri, String str) {
        return str + uri;
    }

    public static String f(InternalDebugSettingsViewModel internalDebugSettingsViewModel, int i10, String str) {
        String string = internalDebugSettingsViewModel.getApplication().getApplicationContext().getString(i10);
        kotlin.jvm.internal.l.f(string, str);
        return string;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        synchronized (p379s8.k.class) {
            try {
                File fileA = p379s8.k.a("0");
                if (fileA != null && fileA.listFiles() != null) {
                    for (File file : fileA.listFiles()) {
                        File fileD = p179i7.a.d(Long.valueOf(file.getName()).longValue());
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            boolean zC = true;
                            for (File file2 : fileArrListFiles) {
                                try {
                                    zC &= p379s8.k.c(file2, new File(fileD, file2.getName()));
                                } catch (IOException unused) {
                                }
                            }
                            if (zC) {
                                file.delete();
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        UrlVariants urlVariants = (UrlVariants) obj;
        String shortUrl = urlVariants.getShortUrl();
        return (shortUrl == null || shortUrl.isEmpty()) ? urlVariants.getUrl() : shortUrl;
    }

    @Override // J4.i4.c
    public void b(n4 n4Var, C1452q2.e eVar, List list) {
        n4Var.c0(list);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
