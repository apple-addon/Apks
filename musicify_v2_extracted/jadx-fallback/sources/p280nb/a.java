package p280nb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f65803a = 0;

    /* JADX INFO: renamed from: nb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0778a extends java.lang.Enum<p280nb.a.EnumC0778a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p280nb.a.EnumC0778a[] $VALUES = null;
        public static final p280nb.a.EnumC0778a Authenticating = null;
        public static final p280nb.a.EnumC0778a Completed = null;
        public static final p280nb.a.EnumC0778a NotStarted = null;

        static {
                nb.a$a r0 = new nb.a$a
                java.lang.String r1 = "NotStarted"
                r2 = 0
                r0.<init>(r1, r2)
                p280nb.a.EnumC0778a.NotStarted = r0
                nb.a$a r1 = new nb.a$a
                java.lang.String r2 = "Authenticating"
                r3 = 1
                r1.<init>(r2, r3)
                p280nb.a.EnumC0778a.Authenticating = r1
                nb.a$a r2 = new nb.a$a
                java.lang.String r3 = "Completed"
                r4 = 2
                r2.<init>(r3, r4)
                p280nb.a.EnumC0778a.Completed = r2
                nb.a$a[] r0 = new p280nb.a.EnumC0778a[]{r0, r1, r2}
                p280nb.a.EnumC0778a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p280nb.a.EnumC0778a.$ENTRIES = r0
                return
        }

        public EnumC0778a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p280nb.a.EnumC0778a valueOf(java.lang.String r1) {
                java.lang.Class<nb.a$a> r0 = p280nb.a.EnumC0778a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                nb.a$a r1 = (p280nb.a.EnumC0778a) r1
                return r1
        }

        public static p280nb.a.EnumC0778a[] values() {
                nb.a$a[] r0 = p280nb.a.EnumC0778a.$VALUES
                java.lang.Object r0 = r0.clone()
                nb.a$a[] r0 = (p280nb.a.EnumC0778a[]) r0
                return r0
        }
    }

    public abstract java.lang.String a(java.lang.String r1);

    public abstract void b(p280nb.a.EnumC0778a r1);

    public abstract void c(p496yb.a r1, android.os.Bundle r2, com.apple.android.music.library3.T0 r3);

    public abstract void d(p496yb.c r1, p308oi.l<? super p496yb.d, kotlin.Unit> r2);

    public abstract java.lang.Object e(p150gi.c r1);

    public final java.lang.Object f(p496yb.a r4, android.os.Bundle r5, p150gi.c r6) {
            r3 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r6)
            r1 = 1
            r0.<init>(r1, r6)
            r0.s()
            Ei.L r6 = new Ei.L
            r2 = 2
            r6.<init>(r0, r2)
            r0.u(r6)
            com.apple.android.music.library3.T0 r6 = new com.apple.android.music.library3.T0
            r6.<init>(r0, r1)
            r3.c(r4, r5, r6)
            java.lang.Object r3 = r0.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }

    public final java.lang.Object g(p496yb.c r3, p150gi.c r4) {
            r2 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            nb.b r4 = p280nb.b.f65804a
            r0.u(r4)
            Vi.E r4 = new Vi.E
            r4.<init>(r0, r1)
            r2.d(r3, r4)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }
}
