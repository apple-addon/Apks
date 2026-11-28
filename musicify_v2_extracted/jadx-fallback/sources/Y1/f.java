package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Y1.b implements java.lang.Iterable<Y1.d> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.util.Iterator<Y1.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Y1.f f26598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26599b;

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f26599b
                Y1.f r1 = r1.f26598a
                java.util.ArrayList<Y1.c> r1 = r1.f26592e
                int r1 = r1.size()
                if (r0 >= r1) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final Y1.d next() {
                r2 = this;
                Y1.f r0 = r2.f26598a
                java.util.ArrayList<Y1.c> r0 = r0.f26592e
                int r1 = r2.f26599b
                java.lang.Object r0 = r0.get(r1)
                Y1.d r0 = (Y1.d) r0
                int r1 = r2.f26599b
                int r1 = r1 + 1
                r2.f26599b = r1
                return r0
        }
    }

    public final Y1.f S() {
            r0 = this;
            Y1.b r0 = super.y()
            Y1.f r0 = (Y1.f) r0
            return r0
    }

    @Override // Y1.b, Y1.c
    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            Y1.b r0 = super.y()
            Y1.f r0 = (Y1.f) r0
            return r0
    }

    @Override // Y1.b, Y1.c
    public final /* bridge */ /* synthetic */ Y1.c e() {
            r0 = this;
            Y1.f r0 = r0.S()
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Y1.d> iterator() {
            r2 = this;
            Y1.f$a r0 = new Y1.f$a
            r0.<init>()
            r1 = 0
            r0.f26599b = r1
            r0.f26598a = r2
            return r0
    }

    @Override // Y1.b
    public final /* bridge */ /* synthetic */ Y1.b y() {
            r0 = this;
            Y1.f r0 = r0.S()
            return r0
    }
}
