package Di;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Nj.C1709l;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.cast.C4417i0;
import com.google.android.gms.internal.cast.D0;
import com.google.android.gms.internal.cast.K0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p146ge.C4993b;
import p283ne.C5538m;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Dj.a.c, Ic.d, p522zh.o, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2952b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f2951a = i10;
        this.f2952b = obj;
    }

    @Override // p522zh.o
    public void a(Ah.b bVar) {
        ((C1709l) this.f2952b).u(new D0.b(bVar, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // Ic.d
    public boolean c(Object obj, File file, Ic.i iVar) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        Lc.g gVar = (Lc.g) this.f2952b;
        byte[] bArr = (byte[]) gVar.d(C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
        boolean z10 = false;
        ?? r10 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i10 = inputStream.read(bArr);
                        r10 = -1;
                        if (i10 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i10);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        Log.isLoggable("StreamEncoder", 3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        gVar.h(bArr);
                        r10 = fileOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = fileOutputStream2;
                        if (r10 != 0) {
                            try {
                                r10.close();
                            } catch (IOException unused3) {
                            }
                        }
                        gVar.h(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                gVar.h(bArr);
                z10 = true;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused5) {
        }
        return z10;
    }

    @Override // Dj.a.c
    public Iterable d(Object obj) {
        Collection<AbstractC6333z> collectionB = ((InterfaceC1072e) obj).i().b();
        kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            InterfaceC1075h interfaceC1075hD = ((AbstractC6333z) it.next()).n0().d();
            InterfaceC1072e interfaceC1072eF = null;
            InterfaceC1075h interfaceC1075hA = interfaceC1075hD != null ? interfaceC1075hD.a() : null;
            InterfaceC1072e interfaceC1072e = interfaceC1075hA instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hA : null;
            if (interfaceC1072e != null && (interfaceC1072eF = ((t) this.f2952b).f(interfaceC1072e)) == null) {
                interfaceC1072eF = interfaceC1072e;
            }
            if (interfaceC1072eF != null) {
                arrayList.add(interfaceC1072eF);
            }
        }
        return arrayList;
    }

    @Override // p522zh.o
    public void onError(Throwable th2) {
        ((C1709l) this.f2952b).resumeWith(p020ai.r.a(th2));
    }

    @Override // p522zh.o, Ve.g
    public void onSuccess(Object obj) {
        Object obj2 = this.f2952b;
        switch (this.f2951a) {
            case 2:
                ((C1709l) obj2).resumeWith(obj);
                break;
            default:
                D0 d10 = (D0) obj;
                C4993b c4993b = C4417i0.f53157d;
                boolean z10 = false;
                if (d10 != null) {
                    K0 k10 = d10.f52886a.f52971b;
                    C5538m.h(k10);
                    if (k10.f52937a == 1) {
                        z10 = true;
                    }
                }
                ((Ve.l) obj2).d(Boolean.valueOf(z10));
                break;
        }
    }

    public s() {
        this.f2951a = 3;
        this.f2952b = new AtomicReference(null);
    }
}
