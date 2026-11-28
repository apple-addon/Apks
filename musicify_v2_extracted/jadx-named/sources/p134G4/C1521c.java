package p134G4;

import com.apple.android.medialibrary.results.SVMediaError;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import java.io.File;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p151H0.C1852h;
import p196J4.BinderC2721i4;
import p196J4.C2751n4;
import p196J4.C2767q2;
import p438V0.C7017y;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p870s8.C23129k;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p911v6.C23674e;
import p984z0.C25613q;

/* JADX INFO: renamed from: G4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1521c implements InterfaceC8204r, BinderC2721i4.c, InterfaceC0876h, InterfaceC7192b, InterfaceC0873e {
    /* JADX INFO: renamed from: d */
    public static C23309b m2624d(String str, Charset charset, String str2, AbstractC23310c.a aVar) {
        byte[] bytes = str.getBytes(charset);
        C19981l.m26524f(bytes, str2);
        aVar.m29619b(bytes);
        return aVar.m29618a();
    }

    /* JADX INFO: renamed from: e */
    public static void m2625e(int i10, C1852h c1852h, C25613q c25613q, boolean z10, boolean z11) {
        c1852h.invoke(c25613q, Integer.valueOf(i10));
        c25613q.m31917Y(z10);
        c25613q.m31917Y(z11);
    }

    /* JADX INFO: renamed from: f */
    public static void m2626f(long j10, String str, StringBuilder sb2) {
        sb2.append((Object) C7017y.m9476i(j10));
        sb2.append(str);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        synchronized (C23129k.class) {
            try {
                File fileM29430a = C23129k.m29430a("0");
                if (fileM29430a != null && fileM29430a.listFiles() != null) {
                    for (File file : fileM29430a.listFiles()) {
                        if (file.listFiles() != null) {
                            for (File file2 : file.listFiles()) {
                                file2.delete();
                            }
                        }
                        file.delete();
                    }
                    File fileM29430a2 = C23129k.m29430a("1");
                    if (fileM29430a2 != null && fileM29430a2.listFiles() != null) {
                        for (File file3 : fileM29430a2.listFiles()) {
                            file3.delete();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p196J4.BinderC2721i4.c
    /* JADX INFO: renamed from: b */
    public void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List list) {
        c2751n4.mo4101c0(list);
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        return FcmBroadcastProcessor.lambda$startMessagingService$1(abstractC7201k);
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C1522d()};
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        String str;
        C23674e c23674e = (C23674e) obj;
        return (c23674e == null || c23674e.f79165a.code() != SVMediaError.EnumC10513a.NoError || (str = c23674e.f79166b) == null || str.isEmpty()) ? false : true;
    }
}
