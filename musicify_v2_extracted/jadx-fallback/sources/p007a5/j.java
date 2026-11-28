package p007a5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"NewApi", "ClassVerificationFailure"})
public class j extends p007a5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.adservices.measurement.MeasurementManager f28771a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", f = "MeasurementManagerImplCommon.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f28772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p007a5.j f28773b;

        public a(p007a5.j r1, p007a5.k r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f28773b = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                a5.j$a r0 = new a5.j$a
                r1 = 0
                a5.j r2 = r2.f28773b
                r0.<init>(r2, r1, r4)
                r0.f28772a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                a5.j$a r0 = (a5.j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r0.invokeSuspend(r1)
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f28772a
                Nj.G r1 = (Nj.G) r1
                r1 = 0
                throw r1
        }
    }

    public j(android.adservices.measurement.MeasurementManager r2) {
            r1 = this;
            java.lang.String r0 = "mMeasurementManager"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f28771a = r2
            return
    }

    public static java.lang.Object f(p007a5.j r1, p007a5.a r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            Nj.l r2 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r0 = 1
            r2.<init>(r0, r3)
            r2.s()
            android.adservices.measurement.MeasurementManager r1 = r1.f28771a
            r1 = 0
            throw r1
    }

    public static java.lang.Object g(p007a5.j r2, kotlin.coroutines.Continuation<? super java.lang.Integer> r3) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            android.adservices.measurement.MeasurementManager r2 = r2.f28771a
            a5.i r3 = new a5.i
            r3.<init>()
            r2.e r1 = new r2.e
            r1.<init>(r0)
            p007a5.g.b(r2, r3, r1)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static java.lang.Object h(p007a5.j r2, p007a5.k r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            a5.j$a r0 = new a5.j$a
            r1 = 0
            r0.<init>(r2, r3, r1)
            java.lang.Object r2 = Nj.H.e(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static java.lang.Object i(p007a5.j r2, android.net.Uri r3, android.view.InputEvent r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r5)
            r1 = 1
            r0.<init>(r1, r5)
            r0.s()
            android.adservices.measurement.MeasurementManager r2 = r2.f28771a
            a5.i r5 = new a5.i
            r5.<init>()
            r2.e r1 = new r2.e
            r1.<init>(r0)
            p007a5.h.b(r2, r3, r4, r5, r1)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L25
            return r2
        L25:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static java.lang.Object j(p007a5.j r2, android.net.Uri r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            android.adservices.measurement.MeasurementManager r2 = r2.f28771a
            a5.i r4 = new a5.i
            r4.<init>()
            r2.e r1 = new r2.e
            r1.<init>(r0)
            p007a5.f.b(r2, r3, r4, r1)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L25
            return r2
        L25:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static java.lang.Object l(p007a5.j r1, p007a5.l r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            Nj.l r2 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r0 = 1
            r2.<init>(r0, r3)
            r2.s()
            android.adservices.measurement.MeasurementManager r1 = r1.f28771a
            r1 = 0
            throw r1
    }

    public static java.lang.Object n(p007a5.j r1, p007a5.m r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            Nj.l r2 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r0 = 1
            r2.<init>(r0, r3)
            r2.s()
            android.adservices.measurement.MeasurementManager r1 = r1.f28771a
            r1 = 0
            throw r1
    }

    @Override // p007a5.c
    public java.lang.Object a(kotlin.coroutines.Continuation<? super java.lang.Integer> r1) {
            r0 = this;
            java.lang.Object r0 = g(r0, r1)
            return r0
    }

    @Override // p007a5.c
    public java.lang.Object b(p007a5.k r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = h(r0, r1, r2)
            return r0
    }

    @Override // p007a5.c
    public java.lang.Object c(android.net.Uri r1, android.view.InputEvent r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            java.lang.Object r0 = i(r0, r1, r2, r3)
            return r0
    }

    @Override // p007a5.c
    public java.lang.Object d(android.net.Uri r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = j(r0, r1, r2)
            return r0
    }

    public java.lang.Object e(p007a5.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = f(r0, r1, r2)
            return r0
    }

    public java.lang.Object k(p007a5.l r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = l(r0, r1, r2)
            return r0
    }

    public java.lang.Object m(p007a5.m r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r0 = n(r0, r1, r2)
            return r0
    }
}
