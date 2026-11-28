package p020Ak;

import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p721jk.AbstractC19577F;
import p721jk.InterfaceC19584e;

/* JADX INFO: renamed from: Ak.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0197o<ResponseT, ReturnT> extends AbstractC0179H<ReturnT> {

    /* JADX INFO: renamed from: a */
    public final C0175D f646a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19584e.a f647b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0190h<AbstractC19577F, ResponseT> f648c;

    /* JADX INFO: renamed from: Ak.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<ResponseT, ReturnT> extends AbstractC0197o<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC0187e<ResponseT, ReturnT> f649d;

        public a(C0175D c0175d, InterfaceC19584e.a aVar, InterfaceC0190h<AbstractC19577F, ResponseT> interfaceC0190h, InterfaceC0187e<ResponseT, ReturnT> interfaceC0187e) {
            super(c0175d, aVar, interfaceC0190h);
            this.f649d = interfaceC0187e;
        }

        @Override // p020Ak.AbstractC0197o
        /* JADX INFO: renamed from: c */
        public final Object mo384c(C0204v c0204v, Object[] objArr) {
            return this.f649d.mo381b(c0204v);
        }
    }

    /* JADX INFO: renamed from: Ak.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<ResponseT> extends AbstractC0197o<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC0187e<ResponseT, InterfaceC0186d<ResponseT>> f650d;

        /* JADX INFO: renamed from: e */
        public final boolean f651e;

        public b(C0175D c0175d, InterfaceC19584e.a aVar, InterfaceC0190h interfaceC0190h, InterfaceC0187e interfaceC0187e, boolean z10) {
            super(c0175d, aVar, interfaceC0190h);
            this.f650d = interfaceC0187e;
            this.f651e = z10;
        }

        @Override // p020Ak.AbstractC0197o
        /* JADX INFO: renamed from: c */
        public final Object mo384c(C0204v c0204v, Object[] objArr) {
            InterfaceC0186d interfaceC0186d = (InterfaceC0186d) this.f650d.mo381b(c0204v);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (!this.f651e) {
                    return C0199q.m385a(interfaceC0186d, continuation);
                }
                C19981l.m26523e(interfaceC0186d, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
                return C0199q.m386b(interfaceC0186d, continuation);
            } catch (LinkageError | ThreadDeath | VirtualMachineError e10) {
                throw e10;
            } catch (Throwable th2) {
                return C0199q.m387c(th2, continuation);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<ResponseT> extends AbstractC0197o<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        public final InterfaceC0187e<ResponseT, InterfaceC0186d<ResponseT>> f652d;

        public c(C0175D c0175d, InterfaceC19584e.a aVar, InterfaceC0190h<AbstractC19577F, ResponseT> interfaceC0190h, InterfaceC0187e<ResponseT, InterfaceC0186d<ResponseT>> interfaceC0187e) {
            super(c0175d, aVar, interfaceC0190h);
            this.f652d = interfaceC0187e;
        }

        @Override // p020Ak.AbstractC0197o
        /* JADX INFO: renamed from: c */
        public final Object mo384c(C0204v c0204v, Object[] objArr) throws Throwable {
            InterfaceC0186d interfaceC0186d = (InterfaceC0186d) this.f652d.mo381b(c0204v);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
                c4111l.m6245s();
                c4111l.m6247u(new C0200r(interfaceC0186d, 0));
                interfaceC0186d.mo378l0(new C0201s(c4111l));
                Object objM6244r = c4111l.m6244r();
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                return objM6244r;
            } catch (Exception e10) {
                return C0199q.m387c(e10, continuation);
            }
        }
    }

    public AbstractC0197o(C0175D c0175d, InterfaceC19584e.a aVar, InterfaceC0190h<AbstractC19577F, ResponseT> interfaceC0190h) {
        this.f646a = c0175d;
        this.f647b = aVar;
        this.f648c = interfaceC0190h;
    }

    @Override // p020Ak.AbstractC0179H
    /* JADX INFO: renamed from: a */
    public final Object mo356a(Object[] objArr, Object obj) {
        return mo384c(new C0204v(this.f646a, obj, objArr, this.f647b, this.f648c), objArr);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo384c(C0204v c0204v, Object[] objArr);
}
