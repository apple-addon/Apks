package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p482xh.C6870o<T> f83967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p482xh.W<T>, kotlin.Unit> f83968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O1.c f83969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet f83970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.A0 f83971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.A0 f83972f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.Q<T> f83973a;

        public a(p482xh.Q<T> r1) {
                r0 = this;
                r0.f83973a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Float invoke() {
                r1 = this;
                xh.Q<T> r1 = r1.f83973a
                z0.A0 r0 = r1.f83971e
                int r0 = r0.p()
                float r0 = (float) r0
                xh.o<T> r1 = r1.f83967a
                z0.z0 r1 = r1.f84075j
                float r1 = r1.a()
                float r0 = r0 - r1
                java.lang.Float r1 = java.lang.Float.valueOf(r0)
                return r1
        }
    }

    public Q(p482xh.C6870o<T> r2, p308oi.l<? super p482xh.W<T>, kotlin.Unit> r3, O1.c r4) {
            r1 = this;
            java.lang.String r0 = "draggableState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "defineValues"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "density"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f83967a = r2
            r1.f83968b = r3
            r1.f83969c = r4
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.f83970d = r2
            z0.A0 r2 = new z0.A0
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2.<init>(r3)
            r1.f83971e = r2
            z0.A0 r2 = new z0.A0
            r2.<init>(r3)
            r1.f83972f = r2
            xh.Q$a r2 = new xh.Q$a
            r2.<init>(r1)
            C4.f.f(r2)
            return
    }

    public static java.lang.Object a(p482xh.Q r1, com.apple.android.music.ui.modal.EnumC4126u0 r2, p150gi.i r3) {
            xh.o<T> r0 = r1.f83967a
            z0.z0 r0 = r0.f84076k
            float r0 = r0.a()
            xh.o<T> r1 = r1.f83967a
            java.lang.Object r1 = com.google.android.gms.internal.measurement.C4609h0.c(r1, r2, r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L13
            return r1
        L13:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final T b() {
            r0 = this;
            xh.o<T> r0 = r0.f83967a
            z0.C0 r0 = r0.f84072g
            java.lang.Object r0 = r0.getValue()
            return r0
    }
}
