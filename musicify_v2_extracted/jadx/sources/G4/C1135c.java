package G4;

import J4.C1452q2;
import J4.i4;
import J4.n4;
import V0.C2558y;
import Ve.InterfaceC2599b;
import Z3.InterfaceC2806n;
import com.apple.android.medialibrary.results.SVMediaError;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import java.io.File;
import java.nio.charset.Charset;
import java.util.List;
import p506z0.C6994q;

/* JADX INFO: renamed from: G4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1135c implements Z3.r, i4.c, Dh.h, InterfaceC2599b, Dh.e {
    public static p400tb.b d(String str, Charset charset, String str2, tb.c.a aVar) {
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.l.f(bytes, str2);
        aVar.b(bytes);
        return aVar.a();
    }

    public static void e(int i10, H0.h hVar, C6994q c6994q, boolean z10, boolean z11) {
        hVar.invoke(c6994q, Integer.valueOf(i10));
        c6994q.Y(z10);
        c6994q.Y(z11);
    }

    public static void f(long j10, String str, StringBuilder sb2) {
        sb2.append((Object) C2558y.i(j10));
        sb2.append(str);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        synchronized (p379s8.k.class) {
            try {
                File fileA = p379s8.k.a("0");
                if (fileA != null && fileA.listFiles() != null) {
                    for (File file : fileA.listFiles()) {
                        if (file.listFiles() != null) {
                            for (File file2 : file.listFiles()) {
                                file2.delete();
                            }
                        }
                        file.delete();
                    }
                    File fileA2 = p379s8.k.a("1");
                    if (fileA2 != null && fileA2.listFiles() != null) {
                        for (File file3 : fileA2.listFiles()) {
                            file3.delete();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // J4.i4.c
    public void b(n4 n4Var, C1452q2.e eVar, List list) {
        n4Var.c0(list);
    }

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        return FcmBroadcastProcessor.lambda$startMessagingService$1(kVar);
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new C1136d()};
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        String str;
        p434v6.e eVar = (p434v6.e) obj;
        return (eVar == null || eVar.f77408a.code() != SVMediaError.a.NoError || (str = eVar.f77409b) == null || str.isEmpty()) ? false : true;
    }
}
