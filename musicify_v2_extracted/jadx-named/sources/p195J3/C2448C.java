package p195J3;

import android.net.Uri;
import com.apple.android.music.model.UrlVariants;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p196J4.BinderC2721i4;
import p196J4.C2751n4;
import p196J4.C2767q2;
import p689i7.C19116a;
import p870s8.C23129k;
import p984z0.C25613q;
import p985z1.C25665X;

/* JADX INFO: renamed from: J3.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2448C implements C0549w.a, BinderC2721i4.c, InterfaceC0875g, InterfaceC0873e {
    /* JADX INFO: renamed from: a */
    public static int m3853a(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m3854c(int i10, int i11, C25665X c25665x) {
        return (c25665x.hashCode() + i10) * i11;
    }

    /* JADX INFO: renamed from: d */
    public static Object m3855d(int i10, C25613q c25613q, boolean z10) {
        c25613q.m31917Y(z10);
        c25613q.mo31810P(i10);
        return c25613q.mo31795A();
    }

    /* JADX INFO: renamed from: e */
    public static String m3856e(Uri uri, String str) {
        return str + uri;
    }

    /* JADX INFO: renamed from: f */
    public static String m3857f(InternalDebugSettingsViewModel internalDebugSettingsViewModel, int i10, String str) {
        String string = internalDebugSettingsViewModel.getApplication().getApplicationContext().getString(i10);
        C19981l.m26524f(string, str);
        return string;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        synchronized (C23129k.class) {
            try {
                File fileM29430a = C23129k.m29430a("0");
                if (fileM29430a != null && fileM29430a.listFiles() != null) {
                    for (File file : fileM29430a.listFiles()) {
                        File fileM25326d = C19116a.m25326d(Long.valueOf(file.getName()).longValue());
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            boolean zM29432c = true;
                            for (File file2 : fileArrListFiles) {
                                try {
                                    zM29432c &= C23129k.m29432c(file2, new File(fileM25326d, file2.getName()));
                                } catch (IOException unused) {
                                }
                            }
                            if (zM29432c) {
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

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        UrlVariants urlVariants = (UrlVariants) obj;
        String shortUrl = urlVariants.getShortUrl();
        return (shortUrl == null || shortUrl.isEmpty()) ? urlVariants.getUrl() : shortUrl;
    }

    @Override // p196J4.BinderC2721i4.c
    /* JADX INFO: renamed from: b */
    public void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List list) {
        c2751n4.mo4101c0(list);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
