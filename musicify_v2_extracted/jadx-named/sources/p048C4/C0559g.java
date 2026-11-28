package p048C4;

import android.text.Layout;

/* JADX INFO: renamed from: C4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0559g {

    /* JADX INFO: renamed from: a */
    public String f1880a;

    /* JADX INFO: renamed from: b */
    public int f1881b;

    /* JADX INFO: renamed from: c */
    public boolean f1882c;

    /* JADX INFO: renamed from: d */
    public int f1883d;

    /* JADX INFO: renamed from: e */
    public boolean f1884e;

    /* JADX INFO: renamed from: k */
    public float f1890k;

    /* JADX INFO: renamed from: l */
    public String f1891l;

    /* JADX INFO: renamed from: o */
    public Layout.Alignment f1894o;

    /* JADX INFO: renamed from: p */
    public Layout.Alignment f1895p;

    /* JADX INFO: renamed from: r */
    public C0554b f1897r;

    /* JADX INFO: renamed from: t */
    public String f1899t;

    /* JADX INFO: renamed from: u */
    public String f1900u;

    /* JADX INFO: renamed from: f */
    public int f1885f = -1;

    /* JADX INFO: renamed from: g */
    public int f1886g = -1;

    /* JADX INFO: renamed from: h */
    public int f1887h = -1;

    /* JADX INFO: renamed from: i */
    public int f1888i = -1;

    /* JADX INFO: renamed from: j */
    public int f1889j = -1;

    /* JADX INFO: renamed from: m */
    public int f1892m = -1;

    /* JADX INFO: renamed from: n */
    public int f1893n = -1;

    /* JADX INFO: renamed from: q */
    public int f1896q = -1;

    /* JADX INFO: renamed from: s */
    public float f1898s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public final void m1100a(C0559g c0559g) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c0559g != null) {
            if (!this.f1882c && c0559g.f1882c) {
                this.f1881b = c0559g.f1881b;
                this.f1882c = true;
            }
            if (this.f1887h == -1) {
                this.f1887h = c0559g.f1887h;
            }
            if (this.f1888i == -1) {
                this.f1888i = c0559g.f1888i;
            }
            if (this.f1880a == null && (str = c0559g.f1880a) != null) {
                this.f1880a = str;
            }
            if (this.f1885f == -1) {
                this.f1885f = c0559g.f1885f;
            }
            if (this.f1886g == -1) {
                this.f1886g = c0559g.f1886g;
            }
            if (this.f1893n == -1) {
                this.f1893n = c0559g.f1893n;
            }
            if (this.f1894o == null && (alignment2 = c0559g.f1894o) != null) {
                this.f1894o = alignment2;
            }
            if (this.f1895p == null && (alignment = c0559g.f1895p) != null) {
                this.f1895p = alignment;
            }
            if (this.f1896q == -1) {
                this.f1896q = c0559g.f1896q;
            }
            if (this.f1889j == -1) {
                this.f1889j = c0559g.f1889j;
                this.f1890k = c0559g.f1890k;
            }
            if (this.f1897r == null) {
                this.f1897r = c0559g.f1897r;
            }
            if (this.f1898s == Float.MAX_VALUE) {
                this.f1898s = c0559g.f1898s;
            }
            if (this.f1899t == null) {
                this.f1899t = c0559g.f1899t;
            }
            if (this.f1900u == null) {
                this.f1900u = c0559g.f1900u;
            }
            if (!this.f1884e && c0559g.f1884e) {
                this.f1883d = c0559g.f1883d;
                this.f1884e = true;
            }
            if (this.f1892m != -1 || (i10 = c0559g.f1892m) == -1) {
                return;
            }
            this.f1892m = i10;
        }
    }
}
