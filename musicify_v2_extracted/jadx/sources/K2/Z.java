package K2;

import Nj.C1722s;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Z<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p308oi.p<T, Continuation<? super T>, Object> f9970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1722s f9971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k0<T> f9972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p108ei.e f9973d;

        public a(p308oi.p transform, C1722s c1722s, k0 k0Var, p108ei.e callerContext) {
            kotlin.jvm.internal.l.g(transform, "transform");
            kotlin.jvm.internal.l.g(callerContext, "callerContext");
            this.f9970a = transform;
            this.f9971b = c1722s;
            this.f9972c = k0Var;
            this.f9973d = callerContext;
        }
    }
}
