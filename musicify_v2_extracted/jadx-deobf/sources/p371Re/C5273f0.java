package p371Re;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ne.C20856m;
import p102Ee.C1075g;
import p118F9.C1364j;
import p133G3.C1491f;

/* JADX INFO: renamed from: Re.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5273f0 {

    /* JADX INFO: renamed from: b */
    public static final AtomicReference<String[]> f18052b = new AtomicReference<>();

    /* JADX INFO: renamed from: c */
    public static final AtomicReference<String[]> f18053c = new AtomicReference<>();

    /* JADX INFO: renamed from: d */
    public static final AtomicReference<String[]> f18054d = new AtomicReference<>();

    /* JADX INFO: renamed from: a */
    public final C1075g f18055a;

    public C5273f0(C1075g c1075g) {
        this.f18055a = c1075g;
    }

    /* JADX INFO: renamed from: d */
    public static String m7729d(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        C20856m.m27427h(atomicReference);
        C20856m.m27421b(strArr.length == strArr2.length);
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

    /* JADX INFO: renamed from: a */
    public final String m7730a(C5143G c5143g) {
        String string;
        C1075g c1075g = this.f18055a;
        if (!c1075g.m1793a()) {
            return c5143g.toString();
        }
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(c5143g.f17481c);
        sb2.append(",name=");
        sb2.append(m7732c(c5143g.f17479a));
        sb2.append(",params=");
        C5138F c5138f = c5143g.f17480b;
        if (c5138f == null) {
            string = null;
        } else {
            string = !c1075g.m1793a() ? c5138f.f17460a.toString() : m7731b(c5138f.m7426b0());
        }
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final String m7731b(Bundle bundle) {
        String strM7733e;
        if (bundle == null) {
            return null;
        }
        if (!this.f18055a.m1793a()) {
            return bundle.toString();
        }
        StringBuilder sbM2562c = C1491f.m2562c("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbM2562c.length() != 8) {
                sbM2562c.append(", ");
            }
            sbM2562c.append(m7734f(str));
            sbM2562c.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strM7733e = m7733e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strM7733e = m7733e((Object[]) obj);
            } else {
                strM7733e = obj instanceof ArrayList ? m7733e(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbM2562c.append(strM7733e);
        }
        sbM2562c.append("}]");
        return sbM2562c.toString();
    }

    /* JADX INFO: renamed from: c */
    public final String m7732c(String str) {
        if (str == null) {
            return null;
        }
        return !this.f18055a.m1793a() ? str : m7729d(str, C5130D1.f17441d, C5130D1.f17439b, f18052b);
    }

    /* JADX INFO: renamed from: e */
    public final String m7733e(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbM2562c = C1491f.m2562c("[");
        for (Object obj : objArr) {
            String strM7731b = obj instanceof Bundle ? m7731b((Bundle) obj) : String.valueOf(obj);
            if (strM7731b != null) {
                if (sbM2562c.length() != 1) {
                    sbM2562c.append(", ");
                }
                sbM2562c.append(strM7731b);
            }
        }
        sbM2562c.append("]");
        return sbM2562c.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m7734f(String str) {
        if (str == null) {
            return null;
        }
        return !this.f18055a.m1793a() ? str : m7729d(str, C5120B1.f17405c, C5120B1.f17404b, f18053c);
    }

    /* JADX INFO: renamed from: g */
    public final String m7735g(String str) {
        if (str == null) {
            return null;
        }
        if (this.f18055a.m1793a()) {
            return str.startsWith("_exp_") ? C1364j.m2297c("experiment_id(", str, ")") : m7729d(str, C5140F1.f17464c, C5140F1.f17463b, f18054d);
        }
        return str;
    }
}
