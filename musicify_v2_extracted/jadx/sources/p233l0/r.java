package p233l0;

import Ba.M;
import E1.B;
import E1.C1058q;
import E1.L;
import F9.j;
import G5.e;
import O0.i;
import T0.A;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p024b0.U0;
import p291o1.C5571k;
import p291o1.Y;
import p311p0.p0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/r;", "Lo1/Y;", "Ll0/t;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class r extends Y<C5305t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.Y f63358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f63359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U0 f63360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f63361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f63363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p0 f63364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1058q f63365h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A f63366j;

    public r(E1.Y y10, L l, U0 u9, boolean z10, boolean z11, B b10, p0 p0Var, C1058q c1058q, A a10) {
        this.f63358a = y10;
        this.f63359b = l;
        this.f63360c = u9;
        this.f63361d = z10;
        this.f63362e = z11;
        this.f63363f = b10;
        this.f63364g = p0Var;
        this.f63365h = c1058q;
        this.f63366j = a10;
    }

    @Override // p291o1.Y
    public final i.c a() {
        C5305t c5305t = new C5305t();
        c5305t.f63368Q = this.f63358a;
        c5305t.f63369T = this.f63359b;
        c5305t.f63370U = this.f63360c;
        c5305t.f63371V = this.f63361d;
        c5305t.f63372W = this.f63362e;
        c5305t.f63373X = this.f63363f;
        p0 p0Var = this.f63364g;
        c5305t.f63374Y = p0Var;
        c5305t.f63375Z = this.f63365h;
        c5305t.f63376a0 = this.f63366j;
        p0Var.f67664g = new M(c5305t, 9);
        return c5305t;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C5305t c5305t = (C5305t) cVar;
        boolean z10 = c5305t.f63371V;
        C1058q c1058q = c5305t.f63375Z;
        p0 p0Var = c5305t.f63374Y;
        c5305t.f63368Q = this.f63358a;
        L l = this.f63359b;
        c5305t.f63369T = l;
        c5305t.f63370U = this.f63360c;
        boolean z11 = this.f63361d;
        c5305t.f63371V = z11;
        c5305t.f63373X = this.f63363f;
        p0 p0Var2 = this.f63364g;
        c5305t.f63374Y = p0Var2;
        C1058q c1058q2 = this.f63365h;
        c5305t.f63375Z = c1058q2;
        c5305t.f63376a0 = this.f63366j;
        if (z11 == z10 && z11 == z10 && l.c(c1058q2, c1058q)) {
            if (this.f63362e != c5305t.f63372W || !W.d(l.f3072b)) {
                C5571k.g(c5305t).Q();
            }
        } else {
            C5571k.g(c5305t).Q();
        }
        if (l.c(p0Var2, p0Var)) {
            return;
        }
        p0Var2.f67664g = new e(c5305t, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return l.c(this.f63358a, rVar.f63358a) && l.c(this.f63359b, rVar.f63359b) && l.c(this.f63360c, rVar.f63360c) && this.f63361d == rVar.f63361d && this.f63362e == rVar.f63362e && l.c(this.f63363f, rVar.f63363f) && l.c(this.f63364g, rVar.f63364g) && l.c(this.f63365h, rVar.f63365h) && l.c(this.f63366j, rVar.f63366j);
    }

    public final int hashCode() {
        return this.f63366j.hashCode() + ((this.f63365h.hashCode() + ((this.f63364g.hashCode() + ((this.f63363f.hashCode() + j.b(j.b(j.b((this.f63360c.hashCode() + ((this.f63359b.hashCode() + (this.f63358a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.f63361d), 31, this.f63362e)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f63358a + ", value=" + this.f63359b + ", state=" + this.f63360c + ", readOnly=false, enabled=" + this.f63361d + ", isPassword=" + this.f63362e + ", offsetMapping=" + this.f63363f + ", manager=" + this.f63364g + ", imeOptions=" + this.f63365h + ", focusRequester=" + this.f63366j + ')';
    }
}
