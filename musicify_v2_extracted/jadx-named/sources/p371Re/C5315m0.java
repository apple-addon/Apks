package p371Re;

import android.text.TextUtils;
import android.util.Log;
import ne.C20856m;

/* JADX INFO: renamed from: Re.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5315m0 extends AbstractC5382x1 {

    /* JADX INFO: renamed from: H */
    public final C5327o0 f18220H;

    /* JADX INFO: renamed from: c */
    public char f18221c;

    /* JADX INFO: renamed from: d */
    public long f18222d;

    /* JADX INFO: renamed from: e */
    public String f18223e;

    /* JADX INFO: renamed from: f */
    public final C5327o0 f18224f;

    /* JADX INFO: renamed from: g */
    public final C5327o0 f18225g;

    /* JADX INFO: renamed from: h */
    public final C5327o0 f18226h;

    /* JADX INFO: renamed from: j */
    public final C5327o0 f18227j;

    /* JADX INFO: renamed from: k */
    public final C5327o0 f18228k;

    /* JADX INFO: renamed from: l */
    public final C5327o0 f18229l;

    /* JADX INFO: renamed from: x */
    public final C5327o0 f18230x;

    /* JADX INFO: renamed from: y */
    public final C5327o0 f18231y;

    public C5315m0(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18221c = (char) 0;
        this.f18222d = -1L;
        this.f18224f = new C5327o0(this, 6, false, false);
        this.f18225g = new C5327o0(this, 6, true, false);
        this.f18226h = new C5327o0(this, 6, false, true);
        this.f18227j = new C5327o0(this, 5, false, false);
        this.f18228k = new C5327o0(this, 5, true, false);
        this.f18229l = new C5327o0(this, 5, false, true);
        this.f18230x = new C5327o0(this, 4, false, false);
        this.f18231y = new C5327o0(this, 3, false, false);
        this.f18220H = new C5327o0(this, 2, false, false);
    }

    /* JADX INFO: renamed from: m */
    public static C5321n0 m7789m(String str) {
        if (str == null) {
            return null;
        }
        return new C5321n0(str);
    }

    /* JADX INFO: renamed from: n */
    public static String m7790n(Object obj, boolean z10) {
        int iLastIndexOf;
        String className;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z10) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof C5321n0) {
                return ((C5321n0) obj).f18242a;
            }
            return z10 ? "-" : String.valueOf(obj);
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z10 ? th2.getClass().getName() : th2.toString());
        String canonicalName = C5198R0.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: o */
    public static String m7791o(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strM7790n = m7790n(obj, z10);
        String strM7790n2 = m7790n(obj2, z10);
        String strM7790n3 = m7790n(obj3, z10);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strM7790n)) {
            sb2.append(str2);
            sb2.append(strM7790n);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strM7790n2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strM7790n2);
        }
        if (!TextUtils.isEmpty(strM7790n3)) {
            sb2.append(str3);
            sb2.append(strM7790n3);
        }
        return sb2.toString();
    }

    @Override // p371Re.AbstractC5382x1
    /* JADX INFO: renamed from: l */
    public final boolean mo7410l() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7792p(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && m7793q(i10)) {
            Log.println(i10, m7798v(), m7791o(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        C20856m.m27427h(str);
        C5184O0 c5184o0 = this.f18376a.f17829k;
        if (c5184o0 == null) {
            Log.println(6, m7798v(), "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!c5184o0.f18443b) {
            Log.println(6, m7798v(), "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 >= 9) {
            i10 = 8;
        }
        c5184o0.m7526r(new RunnableC5309l0(this, i10, str, obj, obj2, obj3));
    }

    /* JADX INFO: renamed from: q */
    public final boolean m7793q(int i10) {
        return Log.isLoggable(m7798v(), i10);
    }

    /* JADX INFO: renamed from: r */
    public final C5327o0 m7794r() {
        return this.f18231y;
    }

    /* JADX INFO: renamed from: s */
    public final C5327o0 m7795s() {
        return this.f18224f;
    }

    /* JADX INFO: renamed from: t */
    public final C5327o0 m7796t() {
        return this.f18220H;
    }

    /* JADX INFO: renamed from: u */
    public final C5327o0 m7797u() {
        return this.f18227j;
    }

    /* JADX INFO: renamed from: v */
    public final String m7798v() {
        String str;
        synchronized (this) {
            try {
                if (this.f18223e == null) {
                    String str2 = this.f18376a.f17817d;
                    if (str2 == null) {
                        str2 = "FA";
                    }
                    this.f18223e = str2;
                }
                C20856m.m27427h(this.f18223e);
                str = this.f18223e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
