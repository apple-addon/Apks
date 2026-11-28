package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends M0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M0.C1640b f11884a;

        public a(M0.C1640b r1) {
                r0 = this;
                r0.<init>()
                r0.f11884a = r1
                return
        }

        @Override // M0.i
        public final void a() {
                r0 = this;
                M0.b r0 = r0.f11884a
                r0.c()
                M0.h r0 = new M0.h
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends M0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final M0.i.b f11885a = null;

        static {
                M0.i$b r0 = new M0.i$b
                r0.<init>()
                M0.i.b.f11885a = r0
                return
        }

        @Override // M0.i
        public final void a() {
                r0 = this;
                return
        }
    }

    public i() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void a();
}
