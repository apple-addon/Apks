package p519Z1;

import com.google.android.exoplayer2.util.Log;
import p573c2.C10111e;

/* JADX INFO: renamed from: Z1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8044c {

    /* JADX INFO: renamed from: h */
    public static final String f27970h = new String("FIXED_DIMENSION");

    /* JADX INFO: renamed from: i */
    public static final String f27971i = new String("WRAP_DIMENSION");

    /* JADX INFO: renamed from: j */
    public static final String f27972j = new String("SPREAD_DIMENSION");

    /* JADX INFO: renamed from: k */
    public static final String f27973k = new String("PARENT_DIMENSION");

    /* JADX INFO: renamed from: l */
    public static final String f27974l = new String("PERCENT_DIMENSION");

    /* JADX INFO: renamed from: m */
    public static final String f27975m = new String("RATIO_DIMENSION");

    /* JADX INFO: renamed from: f */
    public String f27981f;

    /* JADX INFO: renamed from: a */
    public int f27976a = 0;

    /* JADX INFO: renamed from: b */
    public int f27977b = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: c */
    public float f27978c = 1.0f;

    /* JADX INFO: renamed from: d */
    public int f27979d = 0;

    /* JADX INFO: renamed from: e */
    public String f27980e = null;

    /* JADX INFO: renamed from: g */
    public boolean f27982g = false;

    public C8044c(String str) {
        this.f27981f = str;
    }

    /* JADX INFO: renamed from: b */
    public static C8044c m10589b(int i10) {
        C8044c c8044c = new C8044c(f27970h);
        c8044c.f27981f = null;
        c8044c.f27979d = i10;
        return c8044c;
    }

    /* JADX INFO: renamed from: c */
    public static C8044c m10590c(String str) {
        C8044c c8044c = new C8044c();
        c8044c.f27976a = 0;
        c8044c.f27977b = Log.LOG_LEVEL_OFF;
        c8044c.f27978c = 1.0f;
        c8044c.f27979d = 0;
        c8044c.f27980e = null;
        c8044c.f27981f = str;
        c8044c.f27982g = true;
        return c8044c;
    }

    /* JADX INFO: renamed from: a */
    public final void m10591a(C10111e c10111e, int i10) {
        String str = this.f27980e;
        if (str != null) {
            c10111e.m14527O(str);
        }
        String str2 = f27973k;
        String str3 = f27974l;
        String str4 = f27971i;
        int i11 = 1;
        if (i10 == 0) {
            if (this.f27982g) {
                c10111e.m14531S(C10111e.b.MATCH_CONSTRAINT);
                String str5 = this.f27981f;
                if (str5 != str4) {
                    i11 = str5 == str3 ? 2 : 0;
                }
                c10111e.m14532T(i11, this.f27976a, this.f27977b, this.f27978c);
                return;
            }
            int i12 = this.f27976a;
            if (i12 > 0) {
                if (i12 < 0) {
                    c10111e.f37001e0 = 0;
                } else {
                    c10111e.f37001e0 = i12;
                }
            }
            int i13 = this.f27977b;
            if (i13 < Integer.MAX_VALUE) {
                c10111e.f36969D[0] = i13;
            }
            String str6 = this.f27981f;
            if (str6 == str4) {
                c10111e.m14531S(C10111e.b.WRAP_CONTENT);
                return;
            }
            if (str6 == str2) {
                c10111e.m14531S(C10111e.b.MATCH_PARENT);
                return;
            } else {
                if (str6 == null) {
                    c10111e.m14531S(C10111e.b.FIXED);
                    c10111e.m14535W(this.f27979d);
                    return;
                }
                return;
            }
        }
        if (this.f27982g) {
            c10111e.m14533U(C10111e.b.MATCH_CONSTRAINT);
            String str7 = this.f27981f;
            if (str7 != str4) {
                i11 = str7 == str3 ? 2 : 0;
            }
            c10111e.m14534V(i11, this.f27976a, this.f27977b, this.f27978c);
            return;
        }
        int i14 = this.f27976a;
        if (i14 > 0) {
            if (i14 < 0) {
                c10111e.f37003f0 = 0;
            } else {
                c10111e.f37003f0 = i14;
            }
        }
        int i15 = this.f27977b;
        if (i15 < Integer.MAX_VALUE) {
            c10111e.f36969D[1] = i15;
        }
        String str8 = this.f27981f;
        if (str8 == str4) {
            c10111e.m14533U(C10111e.b.WRAP_CONTENT);
            return;
        }
        if (str8 == str2) {
            c10111e.m14533U(C10111e.b.MATCH_PARENT);
        } else if (str8 == null) {
            c10111e.m14533U(C10111e.b.FIXED);
            c10111e.m14530R(this.f27979d);
        }
    }
}
