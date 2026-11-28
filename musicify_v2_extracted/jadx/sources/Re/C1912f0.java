package Re;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1912f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference<String[]> f17821b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference<String[]> f17822c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference<String[]> f17823d = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ee.g f17824a;

    public C1912f0(Ee.g gVar) {
        this.f17824a = gVar;
    }

    public static String d(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        C5538m.h(atomicReference);
        C5538m.b(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Objects.equals(str, strArr[i10])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i10] == null) {
                            strArr3[i10] = strArr2[i10] + "(" + strArr[i10] + ")";
                        }
                        str2 = strArr3[i10];
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(G g10) {
        String string;
        Ee.g gVar = this.f17824a;
        if (!gVar.a()) {
            return g10.toString();
        }
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(g10.f17261c);
        sb2.append(",name=");
        sb2.append(c(g10.f17259a));
        sb2.append(",params=");
        F f10 = g10.f17260b;
        if (f10 == null) {
            string = null;
        } else {
            string = !gVar.a() ? f10.f17241a.toString() : b(f10.b0());
        }
        sb2.append(string);
        return sb2.toString();
    }

    public final String b(Bundle bundle) {
        String strE;
        if (bundle == null) {
            return null;
        }
        if (!this.f17824a.a()) {
            return bundle.toString();
        }
        StringBuilder sbC = G3.f.c("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbC.length() != 8) {
                sbC.append(", ");
            }
            sbC.append(f(str));
            sbC.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strE = e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strE = e((Object[]) obj);
            } else {
                strE = obj instanceof ArrayList ? e(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbC.append(strE);
        }
        sbC.append("}]");
        return sbC.toString();
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        return !this.f17824a.a() ? str : d(str, D1.f17222d, D1.f17220b, f17821b);
    }

    public final String e(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbC = G3.f.c("[");
        for (Object obj : objArr) {
            String strB = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (strB != null) {
                if (sbC.length() != 1) {
                    sbC.append(", ");
                }
                sbC.append(strB);
            }
        }
        sbC.append("]");
        return sbC.toString();
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        return !this.f17824a.a() ? str : d(str, B1.f17186c, B1.f17185b, f17822c);
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (this.f17824a.a()) {
            return str.startsWith("_exp_") ? F9.j.c("experiment_id(", str, ")") : d(str, F1.f17245c, F1.f17244b, f17823d);
        }
        return str;
    }
}
