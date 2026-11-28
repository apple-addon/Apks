package Z1;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f27580h = new String("FIXED_DIMENSION");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f27581i = new String("WRAP_DIMENSION");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f27582j = new String("SPREAD_DIMENSION");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f27583k = new String("PARENT_DIMENSION");
    public static final String l = new String("PERCENT_DIMENSION");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f27584m = new String("RATIO_DIMENSION");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f27590f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27585a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27586b = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f27587c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27588d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f27589e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27591g = false;

    public c(String str) {
        this.f27590f = str;
    }

    public static c b(int i10) {
        c cVar = new c(f27580h);
        cVar.f27590f = null;
        cVar.f27588d = i10;
        return cVar;
    }

    public static c c(String str) {
        c cVar = new c();
        cVar.f27585a = 0;
        cVar.f27586b = Log.LOG_LEVEL_OFF;
        cVar.f27587c = 1.0f;
        cVar.f27588d = 0;
        cVar.f27589e = null;
        cVar.f27590f = str;
        cVar.f27591g = true;
        return cVar;
    }

    public final void a(p048c2.e eVar, int i10) {
        String str = this.f27589e;
        if (str != null) {
            eVar.O(str);
        }
        String str2 = f27583k;
        String str3 = l;
        String str4 = f27581i;
        int i11 = 1;
        if (i10 == 0) {
            if (this.f27591g) {
                eVar.S(c2.e.b.MATCH_CONSTRAINT);
                String str5 = this.f27590f;
                if (str5 != str4) {
                    i11 = str5 == str3 ? 2 : 0;
                }
                eVar.T(i11, this.f27585a, this.f27586b, this.f27587c);
                return;
            }
            int i12 = this.f27585a;
            if (i12 > 0) {
                if (i12 < 0) {
                    eVar.f36436e0 = 0;
                } else {
                    eVar.f36436e0 = i12;
                }
            }
            int i13 = this.f27586b;
            if (i13 < Integer.MAX_VALUE) {
                eVar.f36404D[0] = i13;
            }
            String str6 = this.f27590f;
            if (str6 == str4) {
                eVar.S(c2.e.b.WRAP_CONTENT);
                return;
            }
            if (str6 == str2) {
                eVar.S(c2.e.b.MATCH_PARENT);
                return;
            } else {
                if (str6 == null) {
                    eVar.S(c2.e.b.FIXED);
                    eVar.W(this.f27588d);
                    return;
                }
                return;
            }
        }
        if (this.f27591g) {
            eVar.U(c2.e.b.MATCH_CONSTRAINT);
            String str7 = this.f27590f;
            if (str7 != str4) {
                i11 = str7 == str3 ? 2 : 0;
            }
            eVar.V(i11, this.f27585a, this.f27586b, this.f27587c);
            return;
        }
        int i14 = this.f27585a;
        if (i14 > 0) {
            if (i14 < 0) {
                eVar.f36438f0 = 0;
            } else {
                eVar.f36438f0 = i14;
            }
        }
        int i15 = this.f27586b;
        if (i15 < Integer.MAX_VALUE) {
            eVar.f36404D[1] = i15;
        }
        String str8 = this.f27590f;
        if (str8 == str4) {
            eVar.U(c2.e.b.WRAP_CONTENT);
            return;
        }
        if (str8 == str2) {
            eVar.U(c2.e.b.MATCH_PARENT);
        } else if (str8 == null) {
            eVar.U(c2.e.b.FIXED);
            eVar.R(this.f27588d);
        }
    }
}
