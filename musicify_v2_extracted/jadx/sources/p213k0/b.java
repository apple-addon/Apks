package p213k0;

import F9.h;
import Gj.w;
import Nj.C1727u0;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<C7015c.d<C7015c.a>> f61736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<C7015c.d<C7015c.a>> f61737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f61738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f61739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f61740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Pair<g, W> f61741f;

    public b() {
        throw null;
    }

    public b(CharSequence charSequence, long j10, W w, Pair pair, List list, List list2, int i10) {
        w = (i10 & 4) != 0 ? null : w;
        pair = (i10 & 8) != 0 ? null : pair;
        list = (i10 & 16) != 0 ? null : list;
        list2 = (i10 & 32) != 0 ? null : list2;
        this.f61736a = list;
        this.f61737b = list2;
        this.f61738c = charSequence instanceof b ? ((b) charSequence).f61738c : charSequence;
        this.f61739d = C1727u0.h(charSequence.length(), j10);
        this.f61740e = w != null ? new W(C1727u0.h(charSequence.length(), w.f86329a)) : null;
        this.f61741f = pair != null ? Pair.copy$default(pair, null, new W(C1727u0.h(charSequence.length(), ((W) pair.getSecond()).f86329a)), 1, null) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f61738c.charAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return W.c(this.f61739d, bVar.f61739d) && l.c(this.f61740e, bVar.f61740e) && l.c(this.f61741f, bVar.f61741f) && l.c(this.f61736a, bVar.f61736a) && w.v(this.f61738c, bVar.f61738c);
    }

    public final int hashCode() {
        int iHashCode = this.f61738c.hashCode() * 31;
        int i10 = W.f86328c;
        int iB = h.b(iHashCode, 31, this.f61739d);
        W w = this.f61740e;
        int iHashCode2 = (iB + (w != null ? Long.hashCode(w.f86329a) : 0)) * 31;
        Pair<g, W> pair = this.f61741f;
        int iHashCode3 = (iHashCode2 + (pair != null ? pair.hashCode() : 0)) * 31;
        List<C7015c.d<C7015c.a>> list = this.f61736a;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f61738c.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f61738c.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f61738c.toString();
    }
}
