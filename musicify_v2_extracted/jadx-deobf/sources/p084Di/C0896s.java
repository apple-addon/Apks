package p084Di;

import ai.C8541r;
import android.util.Log;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.cast.C16516D0;
import com.google.android.gms.internal.cast.C16572K0;
import com.google.android.gms.internal.cast.C16771i0;
import ge.C18732b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p017Ah.InterfaceC0136b;
import p066D0.C0732b;
import p085Dj.C0904a;
import p1000zh.InterfaceC25929o;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p183Ic.C2364i;
import p183Ic.InterfaceC2359d;
import p245Lc.C3498g;
import p292Nj.C4111l;
import p452Ve.C7202l;
import p452Ve.InterfaceC7197g;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Di.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0896s implements C0904a.c, InterfaceC2359d, InterfaceC25929o, InterfaceC7197g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2954a;

    /* JADX INFO: renamed from: b */
    public final Object f2955b;

    public /* synthetic */ C0896s(Object obj, int i10) {
        this.f2954a = i10;
        this.f2955b = obj;
    }

    @Override // p1000zh.InterfaceC25929o
    /* JADX INFO: renamed from: a */
    public void mo1545a(InterfaceC0136b interfaceC0136b) {
        ((C4111l) this.f2955b).m6247u(new C0732b(interfaceC0136b, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p183Ic.InterfaceC2359d
    /* JADX INFO: renamed from: c */
    public boolean mo1546c(Object obj, File file, C2364i c2364i) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        C3498g c3498g = (C3498g) this.f2955b;
        byte[] bArr = (byte[]) c3498g.m5425d(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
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
                        c3498g.m5429h(bArr);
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
                        c3498g.m5429h(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                c3498g.m5429h(bArr);
                z10 = true;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused5) {
        }
        return z10;
    }

    @Override // p085Dj.C0904a.c
    /* JADX INFO: renamed from: d */
    public Iterable mo1099d(Object obj) {
        Collection<AbstractC23607z> collectionMo3337b = ((InterfaceC1138e) obj).mo1227i().mo3337b();
        C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo3337b.iterator();
        while (it.hasNext()) {
            InterfaceC1144h interfaceC1144hMo1235d = ((AbstractC23607z) it.next()).mo25157n0().mo1235d();
            InterfaceC1138e interfaceC1138eM1552f = null;
            InterfaceC1144h interfaceC1144hMo1846a = interfaceC1144hMo1235d != null ? interfaceC1144hMo1235d.mo1846a() : null;
            InterfaceC1138e interfaceC1138e = interfaceC1144hMo1846a instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1846a : null;
            if (interfaceC1138e != null && (interfaceC1138eM1552f = ((C0897t) this.f2955b).m1552f(interfaceC1138e)) == null) {
                interfaceC1138eM1552f = interfaceC1138e;
            }
            if (interfaceC1138eM1552f != null) {
                arrayList.add(interfaceC1138eM1552f);
            }
        }
        return arrayList;
    }

    @Override // p1000zh.InterfaceC25929o
    public void onError(Throwable th2) {
        ((C4111l) this.f2955b).resumeWith(C8541r.m11033a(th2));
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        Object obj2 = this.f2955b;
        switch (this.f2954a) {
            case 2:
                ((C4111l) obj2).resumeWith(obj);
                break;
            default:
                C16516D0 c16516d0 = (C16516D0) obj;
                C18732b c18732b = C16771i0.f54596d;
                boolean z10 = false;
                if (c16516d0 != null) {
                    C16572K0 c16572k0 = c16516d0.f54322a.f54407b;
                    C20856m.m27427h(c16572k0);
                    if (c16572k0.f54373a == 1) {
                        z10 = true;
                    }
                }
                ((C7202l) obj2).m9688d(Boolean.valueOf(z10));
                break;
        }
    }

    public C0896s() {
        this.f2954a = 3;
        this.f2955b = new AtomicReference(null);
    }
}
