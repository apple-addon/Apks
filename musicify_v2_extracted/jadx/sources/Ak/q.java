package Ak;

import Nj.C1709l;
import Nj.Y;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0950d<T> f679a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0950d<T> interfaceC0950d) {
            super(1);
            this.f679a = interfaceC0950d;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            this.f679a.cancel();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC0952f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1709l f680a;

        public b(C1709l c1709l) {
            this.f680a = c1709l;
        }

        @Override // Ak.InterfaceC0952f
        public final void c(InterfaceC0950d<T> call, Throwable th2) {
            kotlin.jvm.internal.l.g(call, "call");
            this.f680a.resumeWith(p020ai.r.a(th2));
        }

        @Override // Ak.InterfaceC0952f
        public final void g(InterfaceC0950d<T> call, E<T> e10) {
            kotlin.jvm.internal.l.g(call, "call");
            boolean zC = e10.f622a.c();
            C1709l c1709l = this.f680a;
            if (!zC) {
                c1709l.resumeWith(p020ai.r.a(new n(e10)));
                return;
            }
            T t9 = e10.f623b;
            if (t9 != null) {
                c1709l.resumeWith(t9);
                return;
            }
            Object objCast = p.class.cast(call.u().f61282e.get(p.class));
            kotlin.jvm.internal.l.d(objCast);
            c1709l.resumeWith(p020ai.r.a(new p020ai.i("Response from " + A8.b.class.getName() + '.' + ((p) objCast).f677b.getName() + " was null but response body type was declared as non-null")));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0950d<T> f681a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0950d<T> interfaceC0950d) {
            super(1);
            this.f681a = interfaceC0950d;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            this.f681a.cancel();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements InterfaceC0952f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1709l f682a;

        public d(C1709l c1709l) {
            this.f682a = c1709l;
        }

        @Override // Ak.InterfaceC0952f
        public final void c(InterfaceC0950d<T> call, Throwable th2) {
            kotlin.jvm.internal.l.g(call, "call");
            this.f682a.resumeWith(p020ai.r.a(th2));
        }

        @Override // Ak.InterfaceC0952f
        public final void g(InterfaceC0950d<T> call, E<T> e10) {
            kotlin.jvm.internal.l.g(call, "call");
            boolean zC = e10.f622a.c();
            C1709l c1709l = this.f682a;
            if (zC) {
                c1709l.resumeWith(e10.f623b);
            } else {
                c1709l.resumeWith(p020ai.r.a(new n(e10)));
            }
        }
    }

    public static final <T> Object a(InterfaceC0950d<T> interfaceC0950d, Continuation<? super T> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        c1709l.u(new a(interfaceC0950d));
        interfaceC0950d.l0(new b(c1709l));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static final <T> Object b(InterfaceC0950d<T> interfaceC0950d, Continuation<? super T> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        c1709l.u(new c(interfaceC0950d));
        interfaceC0950d.l0(new d(c1709l));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final p129fi.a c(Throwable th2, Continuation continuation) {
        t tVar;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i10 = tVar.f687b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f687b = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        } else {
            tVar = new t(continuation);
        }
        Object obj = tVar.f686a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = tVar.f687b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            throw new p020ai.h();
        }
        p020ai.r.b(obj);
        tVar.f687b = 1;
        Y.f13596a.c0(tVar.getContext(), new u(tVar, th2));
        return aVar;
    }
}
