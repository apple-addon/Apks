package E1;

/* JADX INFO: renamed from: E1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1058q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1058q f3147g = new C1058q(false, 0, true, 1, 1, G1.c.f4537c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.c f3153f;

    public C1058q(boolean z10, int i10, boolean z11, int i11, int i12, G1.c cVar) {
        this.f3148a = z10;
        this.f3149b = i10;
        this.f3150c = z11;
        this.f3151d = i11;
        this.f3152e = i12;
        this.f3153f = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1058q)) {
            return false;
        }
        C1058q c1058q = (C1058q) obj;
        if (this.f3148a != c1058q.f3148a) {
            return false;
        }
        if (this.f3149b != c1058q.f3149b || this.f3150c != c1058q.f3150c) {
            return false;
        }
        if (this.f3151d == c1058q.f3151d) {
            if (this.f3152e == c1058q.f3152e) {
                c1058q.getClass();
                return kotlin.jvm.internal.l.c(this.f3153f, c1058q.f3153f);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3153f.f4538a.hashCode() + I.W.a(this.f3152e, I.W.a(this.f3151d, F9.j.b(I.W.a(this.f3149b, Boolean.hashCode(this.f3148a) * 31, 31), 31, this.f3150c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f3148a + ", capitalization=" + ((Object) C1060t.a(this.f3149b)) + ", autoCorrect=" + this.f3150c + ", keyboardType=" + ((Object) C1061u.a(this.f3151d)) + ", imeAction=" + ((Object) C1057p.a(this.f3152e)) + ", platformImeOptions=null, hintLocales=" + this.f3153f + ')';
    }
}
