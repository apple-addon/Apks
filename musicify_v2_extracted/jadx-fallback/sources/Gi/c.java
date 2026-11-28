package Gi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Gi.c.a f5508a = null;

        static {
                Gi.c$a r0 = new Gi.c$a
                r0.<init>()
                Gi.c.a.f5508a = r0
                return
        }

        @Override // Gi.c
        public final boolean a(Ei.InterfaceC1072e r1, p388sj.v r2) {
                r0 = this;
                java.lang.String r0 = "classDescriptor"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Gi.c.b f5509a = null;

        static {
                Gi.c$b r0 = new Gi.c$b
                r0.<init>()
                Gi.c.b.f5509a = r0
                return
        }

        @Override // Gi.c
        public final boolean a(Ei.InterfaceC1072e r1, p388sj.v r2) {
                r0 = this;
                java.lang.String r0 = "classDescriptor"
                kotlin.jvm.internal.l.g(r1, r0)
                Fi.g r0 = r2.getAnnotations()
                dj.c r1 = Gi.d.f5510a
                boolean r0 = r0.c0(r1)
                r0 = r0 ^ 1
                return r0
        }
    }

    boolean a(Ei.InterfaceC1072e r1, p388sj.v r2);
}
