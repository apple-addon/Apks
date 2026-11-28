package p020Ak;

import ai.C8531h;
import ai.C8532i;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p008A8.InterfaceC0091b;
import p292Nj.C4087Y;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ak.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0199q {

    /* JADX INFO: renamed from: Ak.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0186d<T> f656a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0186d<T> interfaceC0186d) {
            super(1);
            this.f656a = interfaceC0186d;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            this.f656a.cancel();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: Ak.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC0188f<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4111l f657a;

        public b(C4111l c4111l) {
            this.f657a = c4111l;
        }

        @Override // p020Ak.InterfaceC0188f
        /* JADX INFO: renamed from: c */
        public final void mo231c(InterfaceC0186d<T> call, Throwable th2) {
            C19981l.m26525g(call, "call");
            this.f657a.resumeWith(C8541r.m11033a(th2));
        }

        @Override // p020Ak.InterfaceC0188f
        /* JADX INFO: renamed from: g */
        public final void mo234g(InterfaceC0186d<T> call, C0176E<T> c0176e) {
            C19981l.m26525g(call, "call");
            boolean zM25975c = c0176e.f599a.m25975c();
            C4111l c4111l = this.f657a;
            if (!zM25975c) {
                c4111l.resumeWith(C8541r.m11033a(new C0196n(c0176e)));
                return;
            }
            T t9 = c0176e.f600b;
            if (t9 != null) {
                c4111l.resumeWith(t9);
                return;
            }
            Object objCast = C0198p.class.cast(call.mo379u().f62871e.get(C0198p.class));
            C19981l.m26522d(objCast);
            c4111l.resumeWith(C8541r.m11033a(new C8532i("Response from " + InterfaceC0091b.class.getName() + '.' + ((C0198p) objCast).f654b.getName() + " was null but response body type was declared as non-null")));
        }
    }

    /* JADX INFO: renamed from: Ak.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0186d<T> f658a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0186d<T> interfaceC0186d) {
            super(1);
            this.f658a = interfaceC0186d;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            this.f658a.cancel();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: Ak.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements InterfaceC0188f<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4111l f659a;

        public d(C4111l c4111l) {
            this.f659a = c4111l;
        }

        @Override // p020Ak.InterfaceC0188f
        /* JADX INFO: renamed from: c */
        public final void mo231c(InterfaceC0186d<T> call, Throwable th2) {
            C19981l.m26525g(call, "call");
            this.f659a.resumeWith(C8541r.m11033a(th2));
        }

        @Override // p020Ak.InterfaceC0188f
        /* JADX INFO: renamed from: g */
        public final void mo234g(InterfaceC0186d<T> call, C0176E<T> c0176e) {
            C19981l.m26525g(call, "call");
            boolean zM25975c = c0176e.f599a.m25975c();
            C4111l c4111l = this.f659a;
            if (zM25975c) {
                c4111l.resumeWith(c0176e.f600b);
            } else {
                c4111l.resumeWith(C8541r.m11033a(new C0196n(c0176e)));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Object m385a(InterfaceC0186d<T> interfaceC0186d, Continuation<? super T> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c4111l.m6247u(new a(interfaceC0186d));
        interfaceC0186d.mo378l0(new b(c4111l));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m386b(InterfaceC0186d<T> interfaceC0186d, Continuation<? super T> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c4111l.m6247u(new c(interfaceC0186d));
        interfaceC0186d.mo378l0(new d(c4111l));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final EnumC18475a m387c(Throwable th2, Continuation continuation) {
        C0202t c0202t;
        if (continuation instanceof C0202t) {
            c0202t = (C0202t) continuation;
            int i10 = c0202t.f664b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0202t.f664b = i10 - Integer.MIN_VALUE;
            } else {
                c0202t = new C0202t(continuation);
            }
        } else {
            c0202t = new C0202t(continuation);
        }
        Object obj = c0202t.f663a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0202t.f664b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            throw new C8531h();
        }
        C8541r.m11034b(obj);
        c0202t.f664b = 1;
        C4087Y.f13770a.mo6124c0(c0202t.getContext(), new RunnableC0203u(c0202t, th2));
        return enumC18475a;
    }
}
