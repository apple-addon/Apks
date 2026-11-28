package Ak;

import Nj.C1709l;
import com.apple.android.music.library3.W;
import jk.InterfaceC5166e;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o<ResponseT, ReturnT> extends H<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC5166e.a f670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0954h<jk.F, ResponseT> f671c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<ResponseT, ReturnT> extends o<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC0951e<ResponseT, ReturnT> f672d;

        public a(D d10, InterfaceC5166e.a aVar, InterfaceC0954h<jk.F, ResponseT> interfaceC0954h, InterfaceC0951e<ResponseT, ReturnT> interfaceC0951e) {
            super(d10, aVar, interfaceC0954h);
            this.f672d = interfaceC0951e;
        }

        @Override // Ak.o
        public final Object c(v vVar, Object[] objArr) {
            return this.f672d.b(vVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<ResponseT> extends o<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC0951e<ResponseT, InterfaceC0950d<ResponseT>> f673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f674e;

        public b(D d10, InterfaceC5166e.a aVar, InterfaceC0954h interfaceC0954h, InterfaceC0951e interfaceC0951e, boolean z10) {
            super(d10, aVar, interfaceC0954h);
            this.f673d = interfaceC0951e;
            this.f674e = z10;
        }

        @Override // Ak.o
        public final Object c(v vVar, Object[] objArr) {
            InterfaceC0950d interfaceC0950d = (InterfaceC0950d) this.f673d.b(vVar);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (!this.f674e) {
                    return q.a(interfaceC0950d, continuation);
                }
                kotlin.jvm.internal.l.e(interfaceC0950d, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
                return q.b(interfaceC0950d, continuation);
            } catch (LinkageError | ThreadDeath | VirtualMachineError e10) {
                throw e10;
            } catch (Throwable th2) {
                return q.c(th2, continuation);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<ResponseT> extends o<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC0951e<ResponseT, InterfaceC0950d<ResponseT>> f675d;

        public c(D d10, InterfaceC5166e.a aVar, InterfaceC0954h<jk.F, ResponseT> interfaceC0954h, InterfaceC0951e<ResponseT, InterfaceC0950d<ResponseT>> interfaceC0951e) {
            super(d10, aVar, interfaceC0954h);
            this.f675d = interfaceC0951e;
        }

        @Override // Ak.o
        public final Object c(v vVar, Object[] objArr) throws Throwable {
            InterfaceC0950d interfaceC0950d = (InterfaceC0950d) this.f675d.b(vVar);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                C1709l c1709l = new C1709l(1, W.c(continuation));
                c1709l.s();
                c1709l.u(new r(interfaceC0950d, 0));
                interfaceC0950d.l0(new s(c1709l));
                Object objR = c1709l.r();
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                return objR;
            } catch (Exception e10) {
                return q.c(e10, continuation);
            }
        }
    }

    public o(D d10, InterfaceC5166e.a aVar, InterfaceC0954h<jk.F, ResponseT> interfaceC0954h) {
        this.f669a = d10;
        this.f670b = aVar;
        this.f671c = interfaceC0954h;
    }

    @Override // Ak.H
    public final Object a(Object[] objArr, Object obj) {
        return c(new v(this.f669a, obj, objArr, this.f670b, this.f671c), objArr);
    }

    public abstract Object c(v vVar, Object[] objArr);
}
