package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p288nj.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final nj.c.a f66097a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f66098b = 0;

        static {
                nj.c$a r0 = new nj.c$a
                r0.<init>()
                nj.c.a.f66097a = r0
                nj.d$a r0 = p288nj.d.f66100c
                r0.getClass()
                int r1 = p288nj.d.f66108k
                r0.getClass()
                int r2 = p288nj.d.f66106i
                r0.getClass()
                int r0 = p288nj.d.f66107j
                r0 = r0 | r2
                int r0 = ~r0
                r0 = r0 & r1
                nj.c.a.f66098b = r0
                return
        }

        @Override // p288nj.c
        public final int a() {
                r0 = this;
                int r0 = nj.c.a.f66098b
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p288nj.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final nj.c.b f66099a = null;

        static {
                nj.c$b r0 = new nj.c$b
                r0.<init>()
                nj.c.b.f66099a = r0
                return
        }

        @Override // p288nj.c
        public final int a() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a();

    public final java.lang.String toString() {
            r0 = this;
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }
}
