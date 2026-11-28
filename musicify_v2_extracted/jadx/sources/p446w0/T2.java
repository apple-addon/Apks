package p446w0;

import I.C1250l0;
import I.C1251m;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface T2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements T2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78605a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1250l0<Object> f78606b = C1251m.e(0.9f, 700.0f, null, 4);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C1250l0<Object> f78607c = C1251m.e(0.9f, 1400.0f, null, 4);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C1250l0<Object> f78608d = C1251m.e(0.9f, 300.0f, null, 4);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C1250l0<Object> f78609e = C1251m.e(1.0f, 1600.0f, null, 4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C1250l0<Object> f78610f = C1251m.e(1.0f, 3800.0f, null, 4);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final C1250l0<Object> f78611g = C1251m.e(1.0f, 800.0f, null, 4);

        @Override // p446w0.T2
        public final C1250l0 a() {
            C1250l0<Object> c1250l0 = f78607c;
            l.e(c1250l0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>");
            return c1250l0;
        }

        @Override // p446w0.T2
        public final C1250l0 b() {
            C1250l0<Object> c1250l0 = f78609e;
            l.e(c1250l0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>");
            return c1250l0;
        }

        @Override // p446w0.T2
        public final C1250l0 c() {
            C1250l0<Object> c1250l0 = f78608d;
            l.e(c1250l0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>");
            return c1250l0;
        }

        @Override // p446w0.T2
        public final C1250l0 d() {
            C1250l0<Object> c1250l0 = f78611g;
            l.e(c1250l0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>");
            return c1250l0;
        }

        @Override // p446w0.T2
        public final C1250l0 e() {
            C1250l0<Object> c1250l0 = f78610f;
            l.e(c1250l0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>");
            return c1250l0;
        }

        @Override // p446w0.T2
        public final C1250l0 f() {
            C1250l0<Object> c1250l0 = f78606b;
            l.e(c1250l0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>");
            return c1250l0;
        }
    }

    C1250l0 a();

    C1250l0 b();

    C1250l0 c();

    C1250l0 d();

    C1250l0 e();

    C1250l0 f();
}
