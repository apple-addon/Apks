package C4;

import android.text.Layout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1889e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1895k;
    public String l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f1898o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f1899p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f1901r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f1903t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f1904u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1890f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1891g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1892h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1893i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1894j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1896m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1897n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1900q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1902s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f1887c && gVar.f1887c) {
                this.f1886b = gVar.f1886b;
                this.f1887c = true;
            }
            if (this.f1892h == -1) {
                this.f1892h = gVar.f1892h;
            }
            if (this.f1893i == -1) {
                this.f1893i = gVar.f1893i;
            }
            if (this.f1885a == null && (str = gVar.f1885a) != null) {
                this.f1885a = str;
            }
            if (this.f1890f == -1) {
                this.f1890f = gVar.f1890f;
            }
            if (this.f1891g == -1) {
                this.f1891g = gVar.f1891g;
            }
            if (this.f1897n == -1) {
                this.f1897n = gVar.f1897n;
            }
            if (this.f1898o == null && (alignment2 = gVar.f1898o) != null) {
                this.f1898o = alignment2;
            }
            if (this.f1899p == null && (alignment = gVar.f1899p) != null) {
                this.f1899p = alignment;
            }
            if (this.f1900q == -1) {
                this.f1900q = gVar.f1900q;
            }
            if (this.f1894j == -1) {
                this.f1894j = gVar.f1894j;
                this.f1895k = gVar.f1895k;
            }
            if (this.f1901r == null) {
                this.f1901r = gVar.f1901r;
            }
            if (this.f1902s == Float.MAX_VALUE) {
                this.f1902s = gVar.f1902s;
            }
            if (this.f1903t == null) {
                this.f1903t = gVar.f1903t;
            }
            if (this.f1904u == null) {
                this.f1904u = gVar.f1904u;
            }
            if (!this.f1889e && gVar.f1889e) {
                this.f1888d = gVar.f1888d;
                this.f1889e = true;
            }
            if (this.f1896m != -1 || (i10 = gVar.f1896m) == -1) {
                return;
            }
            this.f1896m = i10;
        }
    }
}
