package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Kc.l.b f10846a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Kc.l.c f10847b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Kc.l.e f10848c = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Kc.l {
        @Override // Kc.l
        public final boolean a() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Kc.l
        public final boolean b() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Kc.l
        public final boolean c(Ic.a r1) {
                r0 = this;
                Ic.a r0 = Ic.a.REMOTE
                if (r1 != r0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean d(boolean r1, Ic.a r2, Ic.c r3) {
                r0 = this;
                Ic.a r0 = Ic.a.RESOURCE_DISK_CACHE
                if (r2 == r0) goto La
                Ic.a r0 = Ic.a.MEMORY_CACHE
                if (r2 == r0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Kc.l {
        @Override // Kc.l
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean b() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean c(Ic.a r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean d(boolean r1, Ic.a r2, Ic.c r3) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends Kc.l {
        @Override // Kc.l
        public final boolean a() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Kc.l
        public final boolean b() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean c(Ic.a r1) {
                r0 = this;
                Ic.a r0 = Ic.a.DATA_DISK_CACHE
                if (r1 == r0) goto La
                Ic.a r0 = Ic.a.MEMORY_CACHE
                if (r1 == r0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean d(boolean r1, Ic.a r2, Ic.c r3) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends Kc.l {
        @Override // Kc.l
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean b() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Kc.l
        public final boolean c(Ic.a r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean d(boolean r1, Ic.a r2, Ic.c r3) {
                r0 = this;
                Ic.a r0 = Ic.a.RESOURCE_DISK_CACHE
                if (r2 == r0) goto La
                Ic.a r0 = Ic.a.MEMORY_CACHE
                if (r2 == r0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends Kc.l {
        @Override // Kc.l
        public final boolean a() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Kc.l
        public final boolean b() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Kc.l
        public final boolean c(Ic.a r1) {
                r0 = this;
                Ic.a r0 = Ic.a.REMOTE
                if (r1 != r0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // Kc.l
        public final boolean d(boolean r1, Ic.a r2, Ic.c r3) {
                r0 = this;
                if (r1 == 0) goto L6
                Ic.a r0 = Ic.a.DATA_DISK_CACHE
                if (r2 == r0) goto La
            L6:
                Ic.a r0 = Ic.a.LOCAL
                if (r2 != r0) goto L10
            La:
                Ic.c r0 = Ic.c.TRANSFORMED
                if (r3 != r0) goto L10
                r0 = 1
                return r0
            L10:
                r0 = 0
                return r0
        }
    }

    static {
            Kc.l$a r0 = new Kc.l$a
            r0.<init>()
            Kc.l$b r0 = new Kc.l$b
            r0.<init>()
            Kc.l.f10846a = r0
            Kc.l$c r0 = new Kc.l$c
            r0.<init>()
            Kc.l.f10847b = r0
            Kc.l$d r0 = new Kc.l$d
            r0.<init>()
            Kc.l$e r0 = new Kc.l$e
            r0.<init>()
            Kc.l.f10848c = r0
            return
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(Ic.a r1);

    public abstract boolean d(boolean r1, Ic.a r2, Ic.c r3);
}
