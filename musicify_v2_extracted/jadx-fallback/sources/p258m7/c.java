package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m7.c.a f65114g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f65115h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile p258m7.h f65120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile p258m7.e f65121f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static android.animation.ValueAnimator a(android.view.View r3, int r4, int r5) {
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r3, r0)
                r0 = 2131362097(0x7f0a0131, float:1.8343965E38)
                java.lang.Object r1 = r3.getTag(r0)
                if (r1 == 0) goto L1b
                boolean r2 = r1 instanceof android.animation.ValueAnimator
                if (r2 == 0) goto L15
                android.animation.ValueAnimator r1 = (android.animation.ValueAnimator) r1
                goto L16
            L15:
                r1 = 0
            L16:
                if (r1 == 0) goto L1b
                r1.cancel()
            L1b:
                int[] r4 = new int[]{r4, r5}
                android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofArgb(r4)
                r1 = 250(0xfa, double:1.235E-321)
                r4.setDuration(r1)
                android.view.animation.DecelerateInterpolator r5 = new android.view.animation.DecelerateInterpolator
                r5.<init>()
                r4.setInterpolator(r5)
                m7.a r5 = new m7.a
                r5.<init>(r3)
                r4.addUpdateListener(r5)
                m7.b r5 = new m7.b
                r5.<init>(r3)
                r4.addListener(r5)
                r3.setTag(r0, r4)
                r4.start()
                return r4
        }

        public static boolean b(int r3, com.apple.android.music.mediaapi.models.internals.Artwork r4) {
                if (r4 == 0) goto Lf
                java.lang.String[] r4 = r4.getTextGradient()
                if (r4 == 0) goto Lf
                java.lang.Object r4 = p042bi.n.S(r4)
                java.lang.String r4 = (java.lang.String) r4
                goto L10
            Lf:
                r4 = 0
            L10:
                r0 = 0
                r1 = 1054615798(0x3edc28f6, float:0.43)
                r2 = 1
                if (r4 == 0) goto L31
                m7.c$a r3 = p258m7.c.f65114g
                r3.getClass()
                com.apple.android.music.utils.F r3 = com.apple.android.music.utils.F.f51085a
                r3.getClass()
                int r3 = com.apple.android.music.utils.F.o(r4)
                float r3 = com.apple.android.music.utils.F.b(r3)
                int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r3 >= 0) goto L2e
                r0 = r2
            L2e:
                r3 = r0 ^ 1
                return r3
            L31:
                m7.c$a r4 = p258m7.c.f65114g
                com.apple.android.music.utils.F r4 = com.apple.android.music.utils.F.f51085a
                r4.getClass()
                float r3 = com.apple.android.music.utils.F.b(r3)
                int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r3 >= 0) goto L41
                return r2
            L41:
                return r0
        }
    }

    static {
            m7.c$a r0 = new m7.c$a
            r0.<init>()
            p258m7.c.f65114g = r0
            java.lang.Class<m7.c> r0 = p258m7.c.class
            java.lang.String r0 = r0.getSimpleName()
            p258m7.c.f65115h = r0
            return
    }

    public c(int r1, int r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f65116a = r1
            r0.f65117b = r2
            r0.f65118c = r3
            r0.f65119d = r4
            return
    }

    public p258m7.d a() {
            r1 = this;
            int[][] r0 = p258m7.d.l
            boolean r1 = r1.d()
            m7.d r1 = m7.d.b.a(r1)
            return r1
    }

    public int b() {
            r0 = this;
            int r0 = r0.f65117b
            return r0
    }

    public final m7.d.a c() {
            r5 = this;
            int r0 = r5.b()
            boolean r1 = r5.d()
            m7.e r2 = r5.f65121f
            if (r2 == 0) goto L1b
            int r3 = r2.f65145a
            if (r3 != r0) goto L15
            boolean r3 = r2.f65146b
            if (r3 != r1) goto L15
            goto L16
        L15:
            r2 = 0
        L16:
            if (r2 == 0) goto L1b
            m7.d$a r5 = r2.f65147c
            return r5
        L1b:
            int[][] r2 = p258m7.d.l
            m7.d r2 = m7.d.b.a(r1)
            boolean r3 = r5.f65119d
            r2.getClass()
            m7.d$a r4 = new m7.d$a
            r4.<init>(r0, r2, r1, r3)
            m7.e r2 = new m7.e
            r2.<init>(r0, r1, r4)
            r5.f65121f = r2
            return r4
    }

    public final boolean d() {
            r4 = this;
            int r0 = r4.b()
            m7.h r1 = r4.f65120e
            r2 = 0
            if (r1 == 0) goto L14
            int r3 = r1.f65154a
            if (r3 != r0) goto Le
            goto Lf
        Le:
            r1 = r2
        Lf:
            if (r1 == 0) goto L14
            boolean r4 = r1.f65155b
            return r4
        L14:
            m7.c$a r1 = p258m7.c.f65114g
            r1.getClass()
            boolean r1 = m7.c.a.b(r0, r2)
            m7.h r2 = new m7.h
            r2.<init>(r0, r1)
            r4.f65120e = r2
            return r1
    }
}
