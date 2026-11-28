package p252m1;

import W.C0;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.E;
import p308oi.p;
import p506z0.AbstractC7007x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0 f64853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P f64854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f64855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f64856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f64857e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean a();

        b apply();

        boolean b(C0 c10);

        void cancel();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p<E, AbstractC7007x, Unit> {
        public c() {
            super(2);
        }

        @Override // p308oi.p
        public final Unit invoke(E e10, AbstractC7007x abstractC7007x) {
            M0.this.a().f64867b = abstractC7007x;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p<E, p<? super N0, ? super O1.a, ? extends InterfaceC5436b0>, Unit> {
        public d() {
            super(2);
        }

        @Override // p308oi.p
        public final Unit invoke(E e10, p<? super N0, ? super O1.a, ? extends InterfaceC5436b0> pVar) {
            P pA = M0.this.a();
            e10.d(new S(pA, pVar, pA.f64865M));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p<E, M0, Unit> {
        public e() {
            super(2);
        }

        @Override // p308oi.p
        public final Unit invoke(E e10, M0 m10) {
            E e11 = e10;
            P p8 = e11.f66498k0;
            M0 m11 = M0.this;
            if (p8 == null) {
                p8 = new P(e11, m11.f64853a);
                e11.f66498k0 = p8;
            }
            m11.f64854b = p8;
            m11.a().i();
            P pA = m11.a();
            O0 o10 = pA.f64868c;
            O0 o11 = m11.f64853a;
            if (o10 != o11) {
                pA.f64868c = o11;
                pA.j(false);
                E.g0(pA.f64866a, false, 7);
            }
            return Unit.f62964a;
        }
    }

    public M0(O0 o10) {
        this.f64853a = o10;
        this.f64855c = new e();
        this.f64856d = new c();
        this.f64857e = new d();
    }

    public final P a() {
        P p8 = this.f64854b;
        if (p8 != null) {
            return p8;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public M0() {
        this(C5454k0.f64986a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        default long a(int i10) {
            return 0L;
        }

        default int b() {
            return 0;
        }

        void dispose();

        default void c(R4.n nVar) {
        }

        default void d(int i10, long j10) {
        }
    }
}
