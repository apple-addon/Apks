package p559b1;

import bi.C10085x;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1363i;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: b1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9750k extends AbstractC9752m implements Iterable<AbstractC9752m>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final String f35491a;

    /* JADX INFO: renamed from: b */
    public final float f35492b;

    /* JADX INFO: renamed from: c */
    public final float f35493c;

    /* JADX INFO: renamed from: d */
    public final float f35494d;

    /* JADX INFO: renamed from: e */
    public final float f35495e;

    /* JADX INFO: renamed from: f */
    public final float f35496f;

    /* JADX INFO: renamed from: g */
    public final float f35497g;

    /* JADX INFO: renamed from: h */
    public final float f35498h;

    /* JADX INFO: renamed from: j */
    public final List<AbstractC9746g> f35499j;

    /* JADX INFO: renamed from: k */
    public final List<AbstractC9752m> f35500k;

    /* JADX INFO: renamed from: b1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<AbstractC9752m>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<AbstractC9752m> f35501a;

        public a(C9750k c9750k) {
            this.f35501a = c9750k.f35500k.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f35501a.hasNext();
        }

        @Override // java.util.Iterator
        public final AbstractC9752m next() {
            return this.f35501a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9750k(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List<? extends AbstractC9746g> list, List<? extends AbstractC9752m> list2) {
        this.f35491a = str;
        this.f35492b = f10;
        this.f35493c = f11;
        this.f35494d = f12;
        this.f35495e = f13;
        this.f35496f = f14;
        this.f35497g = f15;
        this.f35498h = f16;
        this.f35499j = list;
        this.f35500k = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C9750k)) {
            C9750k c9750k = (C9750k) obj;
            return C19981l.m26521c(this.f35491a, c9750k.f35491a) && this.f35492b == c9750k.f35492b && this.f35493c == c9750k.f35493c && this.f35494d == c9750k.f35494d && this.f35495e == c9750k.f35495e && this.f35496f == c9750k.f35496f && this.f35497g == c9750k.f35497g && this.f35498h == c9750k.f35498h && C19981l.m26521c(this.f35499j, c9750k.f35499j) && C19981l.m26521c(this.f35500k, c9750k.f35500k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f35500k.hashCode() + C1363i.m2293d(C1361g.m2290b(this.f35498h, C1361g.m2290b(this.f35497g, C1361g.m2290b(this.f35496f, C1361g.m2290b(this.f35495e, C1361g.m2290b(this.f35494d, C1361g.m2290b(this.f35493c, C1361g.m2290b(this.f35492b, this.f35491a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f35499j);
    }

    @Override // java.lang.Iterable
    public final Iterator<AbstractC9752m> iterator() {
        return new a(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9750k() {
        C10085x c10085x = C10085x.f36819a;
        int i10 = C9751l.f35502a;
        this("", 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, c10085x, c10085x);
    }
}
