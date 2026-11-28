package p507z1;

import D1.f;
import F9.i;
import F9.j;
import I.W;
import J3.C;
import K1.o;
import O1.a;
import O1.c;
import O1.n;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f86303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f86304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C7015c.d<A>> f86305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f86307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f86309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f86310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f.a f86311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f86312j;

    public P() {
        throw null;
    }

    public P(C7015c c7015c, X x10, List list, int i10, boolean z10, int i11, c cVar, n nVar, f.a aVar, long j10) {
        this.f86303a = c7015c;
        this.f86304b = x10;
        this.f86305c = list;
        this.f86306d = i10;
        this.f86307e = z10;
        this.f86308f = i11;
        this.f86309g = cVar;
        this.f86310h = nVar;
        this.f86311i = aVar;
        this.f86312j = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p8 = (P) obj;
        return l.c(this.f86303a, p8.f86303a) && l.c(this.f86304b, p8.f86304b) && l.c(this.f86305c, p8.f86305c) && this.f86306d == p8.f86306d && this.f86307e == p8.f86307e && this.f86308f == p8.f86308f && l.c(this.f86309g, p8.f86309g) && this.f86310h == p8.f86310h && l.c(this.f86311i, p8.f86311i) && a.b(this.f86312j, p8.f86312j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f86312j) + ((this.f86311i.hashCode() + ((this.f86310h.hashCode() + ((this.f86309g.hashCode() + W.a(this.f86308f, j.b((i.d(C.c(this.f86303a.hashCode() * 31, 31, this.f86304b), 31, this.f86305c) + this.f86306d) * 31, 31, this.f86307e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f86303a) + ", style=" + this.f86304b + ", placeholders=" + this.f86305c + ", maxLines=" + this.f86306d + ", softWrap=" + this.f86307e + ", overflow=" + ((Object) o.a(this.f86308f)) + ", density=" + this.f86309g + ", layoutDirection=" + this.f86310h + ", fontFamilyResolver=" + this.f86311i + ", constraints=" + ((Object) a.k(this.f86312j)) + ')';
    }
}
