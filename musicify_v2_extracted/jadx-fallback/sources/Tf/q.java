package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tf.c.m f21500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Tf.q.c f21501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21502c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Tf.q.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f21503a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f21503a = r1
                return
        }

        @Override // Tf.q.c
        public final java.util.Iterator a(Tf.q r2, java.lang.CharSequence r3) {
                r1 = this;
                Tf.p r0 = new Tf.p
                r0.<init>(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends Tf.b<java.lang.String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.CharSequence f21504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tf.c.m f21505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f21507f;

        public b(Tf.q r2, java.lang.CharSequence r3) {
                r1 = this;
                r1.<init>()
                Tf.b$b r0 = Tf.b.EnumC0224b.NOT_READY
                r1.f21470a = r0
                r0 = 0
                r1.f21506e = r0
                Tf.c$m r0 = r2.f21500a
                r1.f21505d = r0
                int r2 = r2.f21502c
                r1.f21507f = r2
                r1.f21504c = r3
                return
        }

        public abstract int a(int r1);

        public abstract int b(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        java.util.Iterator<java.lang.String> a(Tf.q r1, java.lang.CharSequence r2);
    }

    public q(Tf.q.c r2) {
            r1 = this;
            Tf.c$m r0 = Tf.c.m.f21485b
            r1.<init>()
            r1.f21501b = r2
            r1.f21500a = r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1.f21502c = r2
            return
    }

    public static Tf.q a(java.lang.String r4) {
            int r0 = r4.length()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            java.lang.String r3 = "The separator may not be the empty string."
            F3.m.m(r3, r0)
            int r0 = r4.length()
            if (r0 != r2) goto L2a
            char r4 = r4.charAt(r1)
            Tf.c$f r0 = new Tf.c$f
            r0.<init>(r4)
            Tf.q r4 = new Tf.q
            Tf.o r1 = new Tf.o
            r1.<init>(r0)
            r4.<init>(r1)
            return r4
        L2a:
            Tf.q r0 = new Tf.q
            Tf.q$a r1 = new Tf.q$a
            r1.<init>(r4)
            r0.<init>(r1)
            return r0
    }

    public final java.util.List<java.lang.String> b(java.lang.CharSequence r3) {
            r2 = this;
            r3.getClass()
            Tf.q$c r0 = r2.f21501b
            java.util.Iterator r2 = r0.a(r2, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        Le:
            r0 = r2
            Tf.b r0 = (Tf.b) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r0 = r0.next()
            java.lang.String r0 = (java.lang.String) r0
            r3.add(r0)
            goto Le
        L21:
            java.util.List r2 = java.util.Collections.unmodifiableList(r3)
            return r2
    }
}
