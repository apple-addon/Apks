package p499Y1;

import java.util.Iterator;

/* JADX INFO: renamed from: Y1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7893f extends C7889b implements Iterable<C7891d> {

    /* JADX INFO: renamed from: Y1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Iterator<C7891d> {

        /* JADX INFO: renamed from: a */
        public C7893f f26956a;

        /* JADX INFO: renamed from: b */
        public int f26957b;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f26957b < this.f26956a.f26950e.size();
        }

        @Override // java.util.Iterator
        public final C7891d next() {
            C7891d c7891d = (C7891d) this.f26956a.f26950e.get(this.f26957b);
            this.f26957b++;
            return c7891d;
        }
    }

    @Override // p499Y1.C7889b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C7893f clone() {
        return (C7893f) super.clone();
    }

    @Override // p499Y1.C7889b, p499Y1.C7890c
    /* JADX INFO: renamed from: clone */
    public final Object mo10357e() throws CloneNotSupportedException {
        return (C7893f) super.clone();
    }

    @Override // java.lang.Iterable
    public final Iterator<C7891d> iterator() {
        a aVar = new a();
        aVar.f26957b = 0;
        aVar.f26956a = this;
        return aVar;
    }
}
