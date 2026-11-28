package p634f5;

import ai.C8540q;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p292Nj.C4125s;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4123r;
import p625ei.C18311f;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: f5.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18406o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f5.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", m24904f = "RunBlockingUninterruptible.android.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a<T> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f59532a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC18781i f59533b;

        /* JADX INFO: renamed from: f5.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", m24904f = "RunBlockingUninterruptible.android.kt", m24905l = {52}, m24906m = "invokeSuspend")
        public static final class C26217a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f59534a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f59535b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4125s f59536c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC18781i f59537d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26217a(C4125s c4125s, InterfaceC21237p interfaceC21237p, Continuation continuation) {
                super(2, continuation);
                this.f59536c = c4125s;
                this.f59537d = (AbstractC18781i) interfaceC21237p;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26217a c26217a = new C26217a(this.f59536c, this.f59537d, continuation);
                c26217a.f59535b = obj;
                return c26217a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26217a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                InterfaceC4123r interfaceC4123r;
                InterfaceC4123r interfaceC4123r2;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f59534a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f59535b;
                    C4125s c4125s = this.f59536c;
                    ?? r10 = this.f59537d;
                    try {
                        this.f59535b = c4125s;
                        this.f59534a = 1;
                        obj = r10.invoke(interfaceC4052G, this);
                        if (obj == enumC18475a) {
                            return enumC18475a;
                        }
                        interfaceC4123r2 = c4125s;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC4123r = c4125s;
                        obj = C8541r.m11033a(th);
                        interfaceC4123r2 = interfaceC4123r;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4123r = (InterfaceC4123r) this.f59535b;
                    try {
                        C8541r.m11034b(obj);
                        interfaceC4123r2 = interfaceC4123r;
                    } catch (Throwable th3) {
                        th = th3;
                        obj = C8541r.m11033a(th);
                        interfaceC4123r2 = interfaceC4123r;
                    }
                }
                Throwable thM11032a = C8540q.m11032a(obj);
                if (thM11032a == null) {
                    interfaceC4123r2.m6253u(obj);
                } else {
                    interfaceC4123r2.mo6252t(thM11032a);
                }
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: f5.o$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", m24904f = "RunBlockingUninterruptible.android.kt", m24905l = {58}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a */
            public int f59538a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4125s f59539b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C4125s c4125s, Continuation continuation) {
                super(2, continuation);
                this.f59539b = c4125s;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f59539b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Object obj) {
                return ((b) create(interfaceC4052G, (Continuation) obj)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f59538a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                this.f59538a = 1;
                Object objM6278O = this.f59539b.m6278O(this);
                return objM6278O == enumC18475a ? enumC18475a : objM6278O;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59533b = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f59533b, continuation);
            aVar.f59532a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Object obj) {
            return ((a) create(interfaceC4052G, (Continuation) obj)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC18310e.a aVar = ((InterfaceC4052G) this.f59532a).getCoroutineContext().get(InterfaceC18309d.a.f58861a);
            C19981l.m26522d(aVar);
            InterfaceC18309d interfaceC18309d = (InterfaceC18309d) aVar;
            C4125s c4125s = new C4125s();
            C4101g.m6220b(C4110k0.f13810a, interfaceC18309d, EnumC4056I.UNDISPATCHED, new C26217a(c4125s, this.f59533b, null));
            while (!c4125s.mo6136z()) {
                try {
                    return C4101g.m6222d(interfaceC18309d, new b(c4125s, null));
                } catch (InterruptedException unused) {
                }
            }
            return c4125s.m6285Y();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m24568a(InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p) {
        Thread.interrupted();
        return (T) C4101g.m6222d(C18311f.f58862a, new a(interfaceC21237p, null));
    }
}
