package p207jf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface e extends jf.d.a {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.animation.TypeEvaluator<jf.e.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final jf.e.a f61192b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jf.e.d f61193a;

        static {
                jf.e$a r0 = new jf.e$a
                r0.<init>()
                jf.e.a.f61192b = r0
                return
        }

        public a() {
                r1 = this;
                r1.<init>()
                jf.e$d r0 = new jf.e$d
                r0.<init>()
                r1.f61193a = r0
                return
        }

        @Override // android.animation.TypeEvaluator
        public final jf.e.d evaluate(float r4, jf.e.d r5, jf.e.d r6) {
                r3 = this;
                jf.e$d r5 = (jf.e.d) r5
                jf.e$d r6 = (jf.e.d) r6
                float r0 = r5.f61196a
                float r1 = r6.f61196a
                float r0 = p242la.C5335f0.D(r0, r1, r4)
                float r1 = r5.f61197b
                float r2 = r6.f61197b
                float r1 = p242la.C5335f0.D(r1, r2, r4)
                float r5 = r5.f61198c
                float r6 = r6.f61198c
                float r4 = p242la.C5335f0.D(r5, r6, r4)
                jf.e$d r3 = r3.f61193a
                r3.f61196a = r0
                r3.f61197b = r1
                r3.f61198c = r4
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.util.Property<p207jf.e, jf.e.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final jf.e.b f61194a = null;

        static {
                jf.e$b r0 = new jf.e$b
                java.lang.Class<jf.e$d> r1 = jf.e.d.class
                java.lang.String r2 = "circularReveal"
                r0.<init>(r1, r2)
                jf.e.b.f61194a = r0
                return
        }

        @Override // android.util.Property
        public final jf.e.d get(p207jf.e r1) {
                r0 = this;
                jf.e r1 = (p207jf.e) r1
                jf.e$d r0 = r1.getRevealInfo()
                return r0
        }

        @Override // android.util.Property
        public final void set(p207jf.e r1, jf.e.d r2) {
                r0 = this;
                jf.e r1 = (p207jf.e) r1
                jf.e$d r2 = (jf.e.d) r2
                r1.setRevealInfo(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends android.util.Property<p207jf.e, java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final jf.e.c f61195a = null;

        static {
                jf.e$c r0 = new jf.e$c
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.String r2 = "circularRevealScrimColor"
                r0.<init>(r1, r2)
                jf.e.c.f61195a = r0
                return
        }

        @Override // android.util.Property
        public final java.lang.Integer get(p207jf.e r1) {
                r0 = this;
                jf.e r1 = (p207jf.e) r1
                int r0 = r1.getCircularRevealScrimColor()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(p207jf.e r1, java.lang.Integer r2) {
                r0 = this;
                jf.e r1 = (p207jf.e) r1
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r0 = r2.intValue()
                r1.setCircularRevealScrimColor(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f61196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f61197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f61198c;

        public d() {
                r0 = this;
                r0.<init>()
                return
        }

        public d(float r1, float r2, float r3) {
                r0 = this;
                r0.<init>()
                r0.f61196a = r1
                r0.f61197b = r2
                r0.f61198c = r3
                return
        }

        public d(jf.e.d r3) {
                r2 = this;
                float r0 = r3.f61196a
                float r1 = r3.f61197b
                float r3 = r3.f61198c
                r2.<init>(r0, r1, r3)
                return
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    jf.e.d getRevealInfo();

    void setCircularRevealOverlayDrawable(android.graphics.drawable.Drawable r1);

    void setCircularRevealScrimColor(int r1);

    void setRevealInfo(jf.e.d r1);
}
