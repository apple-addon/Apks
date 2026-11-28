package p736kd;

import com.fasterxml.jackson.core.AbstractC16306j;
import com.fasterxml.jackson.core.C16301e;
import com.fasterxml.jackson.core.C16305i;
import java.util.HashSet;
import p118F9.C1364j;

/* JADX INFO: renamed from: kd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19917c extends AbstractC16306j {

    /* JADX INFO: renamed from: c */
    public final C19917c f64444c;

    /* JADX INFO: renamed from: d */
    public C19915a f64445d;

    /* JADX INFO: renamed from: e */
    public C19917c f64446e;

    /* JADX INFO: renamed from: f */
    public String f64447f;

    /* JADX INFO: renamed from: g */
    public Object f64448g;

    /* JADX INFO: renamed from: h */
    public boolean f64449h;

    public C19917c(int i10, C19917c c19917c, C19915a c19915a) {
        this.f53891a = i10;
        this.f64444c = c19917c;
        this.f64445d = c19915a;
        this.f53892b = -1;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16306j
    /* JADX INFO: renamed from: a */
    public final String mo648a() {
        return this.f64447f;
    }

    /* JADX INFO: renamed from: c */
    public final C19917c m26359c() {
        C19917c c19917c = this.f64446e;
        if (c19917c == null) {
            C19915a c19915a = this.f64445d;
            C19917c c19917c2 = new C19917c(2, this, c19915a != null ? new C19915a(c19915a.f64434a) : null);
            this.f64446e = c19917c2;
            return c19917c2;
        }
        c19917c.f53891a = 2;
        c19917c.f53892b = -1;
        c19917c.f64447f = null;
        c19917c.f64449h = false;
        c19917c.f64448g = null;
        C19915a c19915a2 = c19917c.f64445d;
        if (c19915a2 != null) {
            c19915a2.f64435b = null;
            c19915a2.f64436c = null;
            c19915a2.f64437d = null;
        }
        return c19917c;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX INFO: renamed from: d */
    public final int m26360d(String str) throws C16305i {
        boolean z10;
        if (this.f53891a != 2 || this.f64449h) {
            return 4;
        }
        this.f64449h = true;
        this.f64447f = str;
        C19915a c19915a = this.f64445d;
        if (c19915a != null) {
            String str2 = c19915a.f64435b;
            if (str2 == null) {
                c19915a.f64435b = str;
            } else {
                if (str.equals(str2)) {
                    z10 = true;
                } else {
                    String str3 = c19915a.f64436c;
                    if (str3 == null) {
                        c19915a.f64436c = str;
                    } else if (str.equals(str3)) {
                        z10 = true;
                    } else {
                        if (c19915a.f64437d == null) {
                            HashSet<String> hashSet = new HashSet<>(16);
                            c19915a.f64437d = hashSet;
                            hashSet.add(c19915a.f64435b);
                            c19915a.f64437d.add(c19915a.f64436c);
                        }
                        z10 = !c19915a.f64437d.add(str);
                    }
                }
                if (z10) {
                    throw new C16301e(c19915a.f64434a, C1364j.m2297c("Duplicate field '", str, "'"));
                }
            }
            z10 = false;
            if (z10) {
                throw new C16301e(c19915a.f64434a, C1364j.m2297c("Duplicate field '", str, "'"));
            }
        }
        return this.f53892b < 0 ? 0 : 1;
    }

    /* JADX INFO: renamed from: e */
    public final int m26361e() {
        int i10 = this.f53891a;
        if (i10 == 2) {
            if (!this.f64449h) {
                return 5;
            }
            this.f64449h = false;
            this.f53892b++;
            return 2;
        }
        if (i10 == 1) {
            int i11 = this.f53892b;
            this.f53892b = i11 + 1;
            if (i11 >= 0) {
                return 1;
            }
        } else {
            int i12 = this.f53892b + 1;
            this.f53892b = i12;
            if (i12 != 0) {
                return 3;
            }
        }
        return 0;
    }
}
