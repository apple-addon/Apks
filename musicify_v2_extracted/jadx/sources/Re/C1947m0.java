package Re;

import android.text.TextUtils;
import android.util.Log;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1947m0 extends AbstractC2002x1 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C1957o0 f17987H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f17988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1957o0 f17991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1957o0 f17992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1957o0 f17993h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1957o0 f17994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1957o0 f17995k;
    public final C1957o0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C1957o0 f17996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C1957o0 f17997y;

    public C1947m0(R0 r10) {
        super(r10);
        this.f17988c = (char) 0;
        this.f17989d = -1L;
        this.f17991f = new C1957o0(this, 6, false, false);
        this.f17992g = new C1957o0(this, 6, true, false);
        this.f17993h = new C1957o0(this, 6, false, true);
        this.f17994j = new C1957o0(this, 5, false, false);
        this.f17995k = new C1957o0(this, 5, true, false);
        this.l = new C1957o0(this, 5, false, true);
        this.f17996x = new C1957o0(this, 4, false, false);
        this.f17997y = new C1957o0(this, 3, false, false);
        this.f17987H = new C1957o0(this, 2, false, false);
    }

    public static C1952n0 m(String str) {
        if (str == null) {
            return null;
        }
        return new C1952n0(str);
    }

    public static String n(Object obj, boolean z10) {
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
            if (obj instanceof C1952n0) {
                return ((C1952n0) obj).f18008a;
            }
            return z10 ? "-" : String.valueOf(obj);
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z10 ? th2.getClass().getName() : th2.toString());
        String canonicalName = R0.class.getCanonicalName();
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

    public static String o(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strN = n(obj, z10);
        String strN2 = n(obj2, z10);
        String strN3 = n(obj3, z10);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strN)) {
            sb2.append(str2);
            sb2.append(strN);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strN2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strN2);
        }
        if (!TextUtils.isEmpty(strN3)) {
            sb2.append(str3);
            sb2.append(strN3);
        }
        return sb2.toString();
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
        return false;
    }

    public final void p(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && q(i10)) {
            Log.println(i10, v(), o(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        C5538m.h(str);
        O0 o10 = this.f18141a.f17601k;
        if (o10 == null) {
            Log.println(6, v(), "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!o10.f18207b) {
            Log.println(6, v(), "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 >= 9) {
            i10 = 8;
        }
        o10.r(new RunnableC1942l0(this, i10, str, obj, obj2, obj3));
    }

    public final boolean q(int i10) {
        return Log.isLoggable(v(), i10);
    }

    public final C1957o0 r() {
        return this.f17997y;
    }

    public final C1957o0 s() {
        return this.f17991f;
    }

    public final C1957o0 t() {
        return this.f17987H;
    }

    public final C1957o0 u() {
        return this.f17994j;
    }

    public final String v() {
        String str;
        synchronized (this) {
            try {
                if (this.f17990e == null) {
                    String str2 = this.f18141a.f17589d;
                    if (str2 == null) {
                        str2 = "FA";
                    }
                    this.f17990e = str2;
                }
                C5538m.h(this.f17990e);
                str = this.f17990e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
