package p025b1;

import F9.g;
import F9.i;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends m implements Iterable<m>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f34950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f34951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f34954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f34955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f34956h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<g> f34957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<m> f34958k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<m>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<m> f34959a;

        public a(k kVar) {
            this.f34959a = kVar.f34958k.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f34959a.hasNext();
        }

        @Override // java.util.Iterator
        public final m next() {
            return this.f34959a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List<? extends g> list, List<? extends m> list2) {
        this.f34949a = str;
        this.f34950b = f10;
        this.f34951c = f11;
        this.f34952d = f12;
        this.f34953e = f13;
        this.f34954f = f14;
        this.f34955g = f15;
        this.f34956h = f16;
        this.f34957j = list;
        this.f34958k = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof k)) {
            k kVar = (k) obj;
            return l.c(this.f34949a, kVar.f34949a) && this.f34950b == kVar.f34950b && this.f34951c == kVar.f34951c && this.f34952d == kVar.f34952d && this.f34953e == kVar.f34953e && this.f34954f == kVar.f34954f && this.f34955g == kVar.f34955g && this.f34956h == kVar.f34956h && l.c(this.f34957j, kVar.f34957j) && l.c(this.f34958k, kVar.f34958k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34958k.hashCode() + i.d(g.b(this.f34956h, g.b(this.f34955g, g.b(this.f34954f, g.b(this.f34953e, g.b(this.f34952d, g.b(this.f34951c, g.b(this.f34950b, this.f34949a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f34957j);
    }

    @Override // java.lang.Iterable
    public final Iterator<m> iterator() {
        return new a(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k() {
        x xVar = x.f36258a;
        int i10 = l.f34960a;
        this("", 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, xVar, xVar);
    }
}
