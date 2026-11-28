package V;

import android.content.ContentResolver;
import android.content.Context;
import com.apple.android.music.library3.X0;
import com.google.android.gms.internal.measurement.C4611h2;
import com.google.android.gms.internal.measurement.C4618i2;
import com.google.android.gms.internal.measurement.C4632k2;
import com.google.android.gms.internal.measurement.C4639l2;
import com.google.android.gms.internal.measurement.C4653n2;
import com.google.android.gms.internal.measurement.C4667p2;
import com.google.android.gms.internal.measurement.C4722x2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Set;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.InterfaceC5584t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f23050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f23051b;

    /* JADX WARN: Multi-variable type inference failed */
    public P(int[] iArr, int[] iArr2) {
        this.f23050a = iArr;
        this.f23051b = iArr2;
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
    public static void a(p291o1.E e10) {
        if (e10.f66506s0 > 0) {
            if (e10.f66496j0.f66532d == o1.E.d.Idle && !e10.C() && !e10.D() && !e10.f66507t0 && e10.h()) {
                O0.i.c cVar = e10.f66494i0.f66680f;
                if ((cVar.f14370d & 256) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14369c & 256) != 0) {
                            ?? B10 = cVar;
                            ?? cVar2 = 0;
                            while (B10 != 0) {
                                if (B10 instanceof InterfaceC5584t) {
                                    InterfaceC5584t interfaceC5584t = (InterfaceC5584t) B10;
                                    interfaceC5584t.m(C5571k.e(interfaceC5584t, 256));
                                } else if ((B10.f14369c & 256) != 0 && (B10 instanceof AbstractC5575m)) {
                                    O0.i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & 256) != 0) {
                                            i10++;
                                            cVar2 = cVar2;
                                            if (i10 == 1) {
                                                B10 = cVar3;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar2.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14372f;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar2);
                            }
                        }
                        if ((cVar.f14370d & 256) == 0) {
                            break;
                        } else {
                            cVar = cVar.f14372f;
                        }
                    }
                }
            }
            e10.f66505r0 = false;
            B0.c<p291o1.E> cVarK = e10.K();
            p291o1.E[] eArr = cVarK.f755a;
            int i11 = cVarK.f757c;
            for (int i12 = 0; i12 < i11; i12++) {
                a(eArr[i12]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ff A[Catch: all -> 0x003e, DONT_GENERATE, TryCatch #3 {all -> 0x003e, blocks: (B:5:0x0016, B:7:0x001c, B:13:0x006b, B:15:0x0076, B:18:0x0081, B:20:0x0083, B:22:0x0088, B:24:0x0090, B:26:0x0094, B:27:0x0096, B:28:0x00a4, B:30:0x00aa, B:31:0x00d2, B:33:0x00d8, B:35:0x00e0, B:36:0x00e3, B:37:0x00e8, B:38:0x00ea, B:40:0x00f2, B:43:0x00fd, B:45:0x00ff, B:47:0x0101, B:48:0x0104, B:10:0x0041, B:12:0x0049), top: B:79:0x0016 }] */
    public Object b() {
        C4722x2 c4722x2 = (C4722x2) this.f23050a;
        String str = (String) this.f23051b;
        Context context = c4722x2.f53926a;
        context.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        C4632k2 c4632k2 = C4618i2.f53781a;
        if (contentResolver == null) {
            c4632k2.getClass();
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (c4632k2) {
            try {
                if (c4632k2.f53795b == null) {
                    c4632k2.f53794a.set(false);
                    c4632k2.f53795b = new HashMap<>(16, 1.0f);
                    c4632k2.f53800g = new Object();
                    contentResolver.registerContentObserver(C4611h2.f53768a, true, new C4653n2(c4632k2));
                } else if (c4632k2.f53794a.getAndSet(false)) {
                    c4632k2.f53795b.clear();
                    c4632k2.f53796c.clear();
                    c4632k2.f53797d.clear();
                    c4632k2.f53798e.clear();
                    c4632k2.f53799f.clear();
                    c4632k2.f53800g = new Object();
                    c4632k2.f53801h = false;
                }
                Object obj = c4632k2.f53800g;
                String str2 = null;
                if (c4632k2.f53795b.containsKey(str)) {
                    String str3 = c4632k2.f53795b.get(str);
                    return str3 != null ? str3 : null;
                }
                for (String str4 : c4632k2.f53802i) {
                    if (str.startsWith(str4)) {
                        if (!c4632k2.f53801h) {
                            String[] strArr = c4632k2.f53802i;
                            try {
                                C4639l2 c4639l2 = c4632k2.f53803j;
                                X0 x10 = new X0();
                                c4639l2.getClass();
                                HashMap<String, String> mapB = C4639l2.b(contentResolver, strArr, x10);
                                if (!mapB.isEmpty()) {
                                    Set<String> setKeySet = mapB.keySet();
                                    setKeySet.removeAll(c4632k2.f53796c.keySet());
                                    setKeySet.removeAll(c4632k2.f53797d.keySet());
                                    setKeySet.removeAll(c4632k2.f53798e.keySet());
                                    setKeySet.removeAll(c4632k2.f53799f.keySet());
                                }
                                if (!mapB.isEmpty()) {
                                    if (c4632k2.f53795b.isEmpty()) {
                                        c4632k2.f53795b = mapB;
                                    } else {
                                        c4632k2.f53795b.putAll(mapB);
                                    }
                                }
                                c4632k2.f53801h = true;
                            } catch (C4667p2 unused) {
                            }
                            if (c4632k2.f53795b.containsKey(str)) {
                                String str5 = c4632k2.f53795b.get(str);
                                str2 = str5 != null ? str5 : null;
                            }
                        }
                        return str2;
                    }
                }
                try {
                    c4632k2.f53803j.getClass();
                    String strA = C4639l2.a(contentResolver, str);
                    if (strA != null && strA.equals(null)) {
                        strA = null;
                    }
                    synchronized (c4632k2) {
                        try {
                            if (obj == c4632k2.f53800g) {
                                c4632k2.f53795b.put(str, strA);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (strA != null) {
                        return strA;
                    }
                    return null;
                } catch (C4667p2 unused2) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
