package p292Nj;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p436Uj.C6868C;
import p436Uj.C6881h;
import p436Uj.C6894u;
import p496Xj.C7858c;
import p625ei.C18311f;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4101g {
    /* JADX INFO: renamed from: a */
    public static C4068O m6219a(InterfaceC4052G interfaceC4052G, InterfaceC18310e interfaceC18310e, EnumC4056I enumC4056I, InterfaceC21237p interfaceC21237p, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC18310e = C18311f.f58862a;
        }
        if ((i10 & 2) != 0) {
            enumC4056I = EnumC4056I.DEFAULT;
        }
        InterfaceC18310e interfaceC18310eM6119b = C4040A.m6119b(interfaceC4052G, interfaceC18310e);
        enumC4056I.getClass();
        C4068O c4140z0 = enumC4056I == EnumC4056I.LAZY ? new C4140z0(interfaceC18310eM6119b, interfaceC21237p) : new C4068O(interfaceC18310eM6119b, true);
        c4140z0.m6201B0(enumC4056I, c4140z0, interfaceC21237p);
        return c4140z0;
    }

    /* JADX INFO: renamed from: b */
    public static final C4059J0 m6220b(InterfaceC4052G interfaceC4052G, InterfaceC18310e interfaceC18310e, EnumC4056I enumC4056I, InterfaceC21237p interfaceC21237p) {
        InterfaceC18310e interfaceC18310eM6119b = C4040A.m6119b(interfaceC4052G, interfaceC18310e);
        enumC4056I.getClass();
        C4059J0 c4041a0 = enumC4056I == EnumC4056I.LAZY ? new C4041A0(interfaceC18310eM6119b, interfaceC21237p) : new C4059J0(interfaceC18310eM6119b, true);
        c4041a0.m6201B0(enumC4056I, c4041a0, interfaceC21237p);
        return c4041a0;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C4059J0 m6221c(InterfaceC4052G interfaceC4052G, InterfaceC18310e interfaceC18310e, EnumC4056I enumC4056I, InterfaceC21237p interfaceC21237p, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC18310e = C18311f.f58862a;
        }
        if ((i10 & 2) != 0) {
            enumC4056I = EnumC4056I.DEFAULT;
        }
        return m6220b(interfaceC4052G, interfaceC18310e, enumC4056I, interfaceC21237p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final <T> T m6222d(InterfaceC18310e interfaceC18310e, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p) throws Throwable {
        AbstractC4098e0 abstractC4098e0M6172a;
        InterfaceC18310e interfaceC18310eM6118a;
        long jMo6210L0;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC18309d.a aVar = InterfaceC18309d.a.f58861a;
        InterfaceC18309d interfaceC18309d = (InterfaceC18309d) interfaceC18310e.get(aVar);
        C18311f c18311f = C18311f.f58862a;
        if (interfaceC18309d == null) {
            abstractC4098e0M6172a = C4067N0.m6172a();
            interfaceC18310eM6118a = C4040A.m6118a(c18311f, interfaceC18310e.plus(abstractC4098e0M6172a), true);
            C7858c c7858c = C4087Y.f13770a;
            if (interfaceC18310eM6118a != c7858c && interfaceC18310eM6118a.get(aVar) == null) {
                interfaceC18310eM6118a = interfaceC18310eM6118a.plus(c7858c);
            }
        } else {
            if (interfaceC18309d instanceof AbstractC4098e0) {
            }
            abstractC4098e0M6172a = C4067N0.f13748a.get();
            interfaceC18310eM6118a = C4040A.m6118a(c18311f, interfaceC18310e, true);
            C7858c c7858c2 = C4087Y.f13770a;
            if (interfaceC18310eM6118a != c7858c2 && interfaceC18310eM6118a.get(aVar) == null) {
                interfaceC18310eM6118a = interfaceC18310eM6118a.plus(c7858c2);
            }
        }
        C4097e c4097e = new C4097e(interfaceC18310eM6118a, threadCurrentThread, abstractC4098e0M6172a);
        c4097e.m6201B0(EnumC4056I.DEFAULT, c4097e, interfaceC21237p);
        AbstractC4098e0 abstractC4098e0 = c4097e.f13789e;
        if (abstractC4098e0 != null) {
            int i10 = AbstractC4098e0.f13790e;
            abstractC4098e0.m6209D0(false);
        }
        while (true) {
            if (abstractC4098e0 != null) {
                try {
                    jMo6210L0 = abstractC4098e0.mo6210L0();
                } catch (Throwable th2) {
                    if (abstractC4098e0 != null) {
                        int i11 = AbstractC4098e0.f13790e;
                        abstractC4098e0.m6212z0(false);
                    }
                    throw th2;
                }
            } else {
                jMo6210L0 = Long.MAX_VALUE;
            }
            if (c4097e.mo6136z()) {
                break;
            }
            LockSupport.parkNanos(c4097e, jMo6210L0);
            if (Thread.interrupted()) {
                c4097e.m6279P(new InterruptedException());
            }
        }
        if (abstractC4098e0 != null) {
            int i12 = AbstractC4098e0.f13790e;
            abstractC4098e0.m6212z0(false);
        }
        T t9 = (T) C4138y0.m6305a(C4136x0.f13840a.get(c4097e));
        C4129u c4129u = t9 instanceof C4129u ? (C4129u) t9 : null;
        if (c4129u == null) {
            return t9;
        }
        throw c4129u.f13836a;
    }

    /* JADX INFO: renamed from: f */
    public static final <T> Object m6224f(InterfaceC18310e interfaceC18310e, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p, Continuation<? super T> continuation) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        Object objM6305a;
        InterfaceC18310e context = continuation.getContext();
        InterfaceC18310e interfaceC18310ePlus = !((Boolean) interfaceC18310e.fold(Boolean.FALSE, new C4135x(0))).booleanValue() ? context.plus(interfaceC18310e) : C4040A.m6118a(context, interfaceC18310e, false);
        C4130u0.m6265i(interfaceC18310ePlus);
        if (interfaceC18310ePlus == context) {
            C6894u c6894u = new C6894u(continuation, interfaceC18310ePlus);
            objM6305a = C1865a.m3096l(c6894u, true, c6894u, interfaceC21237p);
        } else {
            InterfaceC18309d.a aVar = InterfaceC18309d.a.f58861a;
            if (C19981l.m26521c(interfaceC18310ePlus.get(aVar), context.get(aVar))) {
                C4080U0 c4080u0 = new C4080U0(continuation, interfaceC18310ePlus);
                InterfaceC18310e interfaceC18310e2 = c4080u0.f13773c;
                Object objM9239c = C6868C.m9239c(interfaceC18310e2, null);
                try {
                    Object objM3096l = C1865a.m3096l(c4080u0, true, c4080u0, interfaceC21237p);
                    C6868C.m9237a(interfaceC18310e2, objM9239c);
                    objM6305a = objM3096l;
                } catch (Throwable th2) {
                    C6868C.m9237a(interfaceC18310e2, objM9239c);
                    throw th2;
                }
            } else {
                C4081V c4081v = new C4081V(continuation, interfaceC18310ePlus);
                try {
                    C6881h.m9249a(Unit.f64582a, C12957W.m16698c(C12957W.m16697b(c4081v, c4081v, interfaceC21237p)));
                    do {
                        atomicIntegerFieldUpdater = C4081V.f13764e;
                        int i10 = atomicIntegerFieldUpdater.get(c4081v);
                        if (i10 != 0) {
                            if (i10 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objM6305a = C4138y0.m6305a(C4136x0.f13840a.get(c4081v));
                            if (objM6305a instanceof C4129u) {
                                throw ((C4129u) objM6305a).f13836a;
                            }
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(c4081v, 0, 1));
                    objM6305a = EnumC18475a.COROUTINE_SUSPENDED;
                } catch (Throwable th3) {
                    th = th3;
                    if (th instanceof C4079U) {
                        th = ((C4079U) th).f13762a;
                    }
                    c4081v.resumeWith(C8541r.m11033a(th));
                    throw th;
                }
            }
        }
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6305a;
    }
}
