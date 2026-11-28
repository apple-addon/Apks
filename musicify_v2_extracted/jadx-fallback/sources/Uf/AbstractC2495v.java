package Uf;

/* JADX INFO: renamed from: Uf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2495v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf.AbstractC2495v.a f22895a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uf.AbstractC2495v.b f22896b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uf.AbstractC2495v.b f22897c = null;

    /* JADX INFO: renamed from: Uf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.AbstractC2495v {
        public static Uf.AbstractC2495v f(int r0) {
                if (r0 >= 0) goto L5
                Uf.v$b r0 = Uf.AbstractC2495v.f22896b
                return r0
            L5:
                if (r0 <= 0) goto La
                Uf.v$b r0 = Uf.AbstractC2495v.f22897c
                return r0
            La:
                Uf.v$a r0 = Uf.AbstractC2495v.f22895a
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final Uf.AbstractC2495v a(int r1, int r2) {
                r0 = this;
                if (r1 >= r2) goto L4
                r0 = -1
                goto L9
            L4:
                if (r1 <= r2) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                Uf.v r0 = f(r0)
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final <T> Uf.AbstractC2495v b(T r1, T r2, java.util.Comparator<T> r3) {
                r0 = this;
                int r0 = r3.compare(r1, r2)
                Uf.v r0 = f(r0)
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final Uf.AbstractC2495v c(boolean r1, boolean r2) {
                r0 = this;
                if (r1 != r2) goto L4
                r0 = 0
                goto L9
            L4:
                if (r1 == 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = -1
            L9:
                Uf.v r0 = f(r0)
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final Uf.AbstractC2495v d(boolean r1, boolean r2) {
                r0 = this;
                if (r2 != r1) goto L4
                r0 = 0
                goto L9
            L4:
                if (r2 == 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = -1
            L9:
                Uf.v r0 = f(r0)
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final int e() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: renamed from: Uf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Uf.AbstractC2495v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f22898d;

        public b(int r1) {
                r0 = this;
                r0.<init>()
                r0.f22898d = r1
                return
        }

        @Override // Uf.AbstractC2495v
        public final Uf.AbstractC2495v a(int r1, int r2) {
                r0 = this;
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final <T> Uf.AbstractC2495v b(T r1, T r2, java.util.Comparator<T> r3) {
                r0 = this;
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final Uf.AbstractC2495v c(boolean r1, boolean r2) {
                r0 = this;
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final Uf.AbstractC2495v d(boolean r1, boolean r2) {
                r0 = this;
                return r0
        }

        @Override // Uf.AbstractC2495v
        public final int e() {
                r0 = this;
                int r0 = r0.f22898d
                return r0
        }
    }

    static {
            Uf.v$a r0 = new Uf.v$a
            r0.<init>()
            Uf.AbstractC2495v.f22895a = r0
            Uf.v$b r0 = new Uf.v$b
            r1 = -1
            r0.<init>(r1)
            Uf.AbstractC2495v.f22896b = r0
            Uf.v$b r0 = new Uf.v$b
            r1 = 1
            r0.<init>(r1)
            Uf.AbstractC2495v.f22897c = r0
            return
    }

    public abstract Uf.AbstractC2495v a(int r1, int r2);

    public abstract <T> Uf.AbstractC2495v b(T r1, T r2, java.util.Comparator<T> r3);

    public abstract Uf.AbstractC2495v c(boolean r1, boolean r2);

    public abstract Uf.AbstractC2495v d(boolean r1, boolean r2);

    public abstract int e();
}
