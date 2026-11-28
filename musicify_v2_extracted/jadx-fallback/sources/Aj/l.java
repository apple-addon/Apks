package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends Aj.AbstractC0945c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Aj.l f523a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator, p328pi.a {
        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r0 = this;
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                throw r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }
    }

    static {
            Aj.l r0 = new Aj.l
            r0.<init>()
            Aj.l.f523a = r0
            return
    }

    @Override // Aj.AbstractC0945c
    public final int d() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Aj.AbstractC0945c
    public final void e(int r1, p426uj.U r2) {
            r0 = this;
            java.lang.Void r2 = (java.lang.Void) r2
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // Aj.AbstractC0945c
    public final /* bridge */ /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Aj.AbstractC0945c, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r0 = this;
            Aj.l$a r0 = new Aj.l$a
            r0.<init>()
            return r0
    }
}
