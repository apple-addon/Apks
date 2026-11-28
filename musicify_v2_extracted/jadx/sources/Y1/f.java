package Y1;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b implements Iterable<d> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Iterator<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f26598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26599b;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f26599b < this.f26598a.f26592e.size();
        }

        @Override // java.util.Iterator
        public final d next() {
            d dVar = (d) this.f26598a.f26592e.get(this.f26599b);
            this.f26599b++;
            return dVar;
        }
    }

    @Override // Y1.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final f clone() {
        return (f) super.clone();
    }

    @Override // Y1.b, Y1.c
    public final Object clone() throws CloneNotSupportedException {
        return (f) super.clone();
    }

    @Override // java.lang.Iterable
    public final Iterator<d> iterator() {
        a aVar = new a();
        aVar.f26599b = 0;
        aVar.f26598a = this;
        return aVar;
    }
}
