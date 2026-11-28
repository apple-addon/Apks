package p437V;

import android.content.ContentResolver;
import android.content.Context;
import com.apple.android.music.library3.C12960X0;
import com.google.android.gms.internal.measurement.C17169h2;
import com.google.android.gms.internal.measurement.C17176i2;
import com.google.android.gms.internal.measurement.C17190k2;
import com.google.android.gms.internal.measurement.C17197l2;
import com.google.android.gms.internal.measurement.C17211n2;
import com.google.android.gms.internal.measurement.C17225p2;
import com.google.android.gms.internal.measurement.C17281x2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Set;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C21008k;
import p786o1.InterfaceC21026t;

/* JADX INFO: renamed from: V.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6915P {

    /* JADX INFO: renamed from: a */
    public Object f23345a;

    /* JADX INFO: renamed from: b */
    public Serializable f23346b;

    /* JADX WARN: Multi-variable type inference failed */
    public C6915P(int[] iArr, int[] iArr2) {
        this.f23345a = iArr;
        this.f23346b = iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX INFO: renamed from: a */
    public static void m9305a(C20956E c20956e) {
        if (c20956e.f68176s0 > 0) {
            if (c20956e.f68165j0.f68202d == C20956E.d.Idle && !c20956e.m27558C() && !c20956e.m27559D() && !c20956e.f68177t0 && c20956e.mo27015h()) {
                InterfaceC4280i.c cVar = c20956e.f68163i0.f68354f;
                if ((cVar.f14552d & 256) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & 256) != 0) {
                            ?? M27765b = cVar;
                            ?? c0212c = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC21026t) {
                                    InterfaceC21026t interfaceC21026t = (InterfaceC21026t) M27765b;
                                    interfaceC21026t.mo4792m(C21008k.m27768e(interfaceC21026t, 256));
                                } else if ((M27765b.f14551c & 256) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 256) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        if ((cVar.f14552d & 256) == 0) {
                            break;
                        } else {
                            cVar = cVar.f14554f;
                        }
                    }
                }
            }
            c20956e.f68175r0 = false;
            C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i11 = c0212cM27566K.f734c;
            for (int i12 = 0; i12 < i11; i12++) {
                m9305a(c20956eArr[i12]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ff A[Catch: all -> 0x003e, DONT_GENERATE, TryCatch #3 {all -> 0x003e, blocks: (B:5:0x0016, B:7:0x001c, B:13:0x006b, B:15:0x0076, B:18:0x0081, B:20:0x0083, B:22:0x0088, B:24:0x0090, B:26:0x0094, B:27:0x0096, B:28:0x00a4, B:30:0x00aa, B:31:0x00d2, B:33:0x00d8, B:35:0x00e0, B:36:0x00e3, B:37:0x00e8, B:38:0x00ea, B:40:0x00f2, B:43:0x00fd, B:45:0x00ff, B:47:0x0101, B:48:0x0104, B:10:0x0041, B:12:0x0049), top: B:79:0x0016 }] */
    /* JADX INFO: renamed from: b */
    public Object m9306b() {
        C17281x2 c17281x2 = (C17281x2) this.f23345a;
        String str = (String) this.f23346b;
        Context context = c17281x2.f55371a;
        context.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        C17190k2 c17190k2 = C17176i2.f55225a;
        if (contentResolver == null) {
            c17190k2.getClass();
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (c17190k2) {
            try {
                if (c17190k2.f55239b == null) {
                    c17190k2.f55238a.set(false);
                    c17190k2.f55239b = new HashMap<>(16, 1.0f);
                    c17190k2.f55244g = new Object();
                    contentResolver.registerContentObserver(C17169h2.f55212a, true, new C17211n2(c17190k2));
                } else if (c17190k2.f55238a.getAndSet(false)) {
                    c17190k2.f55239b.clear();
                    c17190k2.f55240c.clear();
                    c17190k2.f55241d.clear();
                    c17190k2.f55242e.clear();
                    c17190k2.f55243f.clear();
                    c17190k2.f55244g = new Object();
                    c17190k2.f55245h = false;
                }
                Object obj = c17190k2.f55244g;
                String str2 = null;
                if (c17190k2.f55239b.containsKey(str)) {
                    String str3 = c17190k2.f55239b.get(str);
                    return str3 != null ? str3 : null;
                }
                for (String str4 : c17190k2.f55246i) {
                    if (str.startsWith(str4)) {
                        if (!c17190k2.f55245h) {
                            String[] strArr = c17190k2.f55246i;
                            try {
                                C17197l2 c17197l2 = c17190k2.f55247j;
                                C12960X0 c12960x0 = new C12960X0();
                                c17197l2.getClass();
                                HashMap<String, String> mapM21586b = C17197l2.m21586b(contentResolver, strArr, c12960x0);
                                if (!mapM21586b.isEmpty()) {
                                    Set<String> setKeySet = mapM21586b.keySet();
                                    setKeySet.removeAll(c17190k2.f55240c.keySet());
                                    setKeySet.removeAll(c17190k2.f55241d.keySet());
                                    setKeySet.removeAll(c17190k2.f55242e.keySet());
                                    setKeySet.removeAll(c17190k2.f55243f.keySet());
                                }
                                if (!mapM21586b.isEmpty()) {
                                    if (c17190k2.f55239b.isEmpty()) {
                                        c17190k2.f55239b = mapM21586b;
                                    } else {
                                        c17190k2.f55239b.putAll(mapM21586b);
                                    }
                                }
                                c17190k2.f55245h = true;
                            } catch (C17225p2 unused) {
                            }
                            if (c17190k2.f55239b.containsKey(str)) {
                                String str5 = c17190k2.f55239b.get(str);
                                str2 = str5 != null ? str5 : null;
                            }
                        }
                        return str2;
                    }
                }
                try {
                    c17190k2.f55247j.getClass();
                    String strM21585a = C17197l2.m21585a(contentResolver, str);
                    if (strM21585a != null && strM21585a.equals(null)) {
                        strM21585a = null;
                    }
                    synchronized (c17190k2) {
                        try {
                            if (obj == c17190k2.f55244g) {
                                c17190k2.f55239b.put(str, strM21585a);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (strM21585a != null) {
                        return strM21585a;
                    }
                    return null;
                } catch (C17225p2 unused2) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
