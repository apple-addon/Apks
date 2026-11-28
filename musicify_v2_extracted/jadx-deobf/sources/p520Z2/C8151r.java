package p520Z2;

import ai.C8531h;
import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p151H0.C1852h;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4107j;
import p334Pj.InterfaceC4694t;
import p480X2.InterfaceC7615r;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Z2.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1", m24904f = "AppWidgetUtils.kt", m24905l = {C13449BR.isLive}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8151r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28270a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28271b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC8116f0 f28272c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f28273d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC7615r f28274e;

    /* JADX INFO: renamed from: Z2.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$1", m24904f = "AppWidgetUtils.kt", m24905l = {C13449BR.isLive}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f28275a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC8116f0 f28276b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f28277c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC7615r f28278d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC8116f0 abstractC8116f0, Context context, InterfaceC7615r interfaceC7615r, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28276b = abstractC8116f0;
            this.f28277c = context;
            this.f28278d = interfaceC7615r;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28276b, this.f28277c, this.f28278d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28275a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f28275a = 1;
                if (this.f28276b.mo10643e(this.f28277c, this.f28278d, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Z2.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8061G {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AtomicReference<InterfaceC4107j<?>> f28279a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4694t<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>> f28280b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AtomicReference<InterfaceC4107j<?>> atomicReference, InterfaceC4694t<? super InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>> interfaceC4694t) {
            this.f28279a = atomicReference;
            this.f28280b = interfaceC4694t;
        }

        @Override // p625ei.InterfaceC18310e
        public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
            return interfaceC21237p.invoke(r10, this);
        }

        @Override // p625ei.InterfaceC18310e
        public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
            return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p520Z2.InterfaceC8061G
        /* JADX INFO: renamed from: k */
        public final EnumC18475a mo10615k(C1852h c1852h, AbstractC18775c abstractC18775c) {
            C8157t c8157t;
            if (abstractC18775c instanceof C8157t) {
                c8157t = (C8157t) abstractC18775c;
                int i10 = c8157t.f28299e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c8157t.f28299e = i10 - Integer.MIN_VALUE;
                } else {
                    c8157t = new C8157t(this, abstractC18775c);
                }
            } else {
                c8157t = new C8157t(this, abstractC18775c);
            }
            Object obj = c8157t.f28297c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c8157t.f28299e;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c8157t.f28295a = c1852h;
                AtomicReference<InterfaceC4107j<?>> atomicReference = this.f28279a;
                InterfaceC4694t<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>> interfaceC4694t = this.f28280b;
                c8157t.f28296b = interfaceC4694t;
                c8157t.f28299e = 1;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(c8157t));
                c4111l.m6245s();
                c4111l.m6247u(new C8154s(interfaceC4694t));
                InterfaceC4107j<?> andSet = atomicReference.getAndSet(c4111l);
                if (andSet != null) {
                    andSet.mo6231q(null);
                }
                interfaceC4694t.mo6950e(c1852h);
                if (c4111l.m6244r() == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }

        @Override // p625ei.InterfaceC18310e
        public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
            return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
        }

        @Override // p625ei.InterfaceC18310e
        public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
            return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8151r(AbstractC8116f0 abstractC8116f0, Context context, InterfaceC7615r interfaceC7615r, Continuation<? super C8151r> continuation) {
        super(2, continuation);
        this.f28272c = abstractC8116f0;
        this.f28273d = context;
        this.f28274e = interfaceC7615r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8151r c8151r = new C8151r(this.f28272c, this.f28273d, this.f28274e, continuation);
        c8151r.f28271b = obj;
        return c8151r;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C8151r) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28270a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            b bVar = new b(new AtomicReference(null), (InterfaceC4694t) this.f28271b);
            a aVar = new a(this.f28272c, this.f28273d, this.f28274e, null);
            this.f28270a = 1;
            if (C4101g.m6224f(bVar, aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
