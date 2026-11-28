package p822q0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p253M0.C3584q;
import p292Nj.InterfaceC4052G;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.C4705g;
import p335Q.C4706h;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.DefaultButtonElevation$elevation$1$1", m24904f = "Button.kt", m24905l = {504}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21839z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f71049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f71050b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3584q<InterfaceC4708j> f71051c;

    /* JADX INFO: renamed from: q0.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3584q<InterfaceC4708j> f71052a;

        public a(C3584q<InterfaceC4708j> c3584q) {
            this.f71052a = c3584q;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
            boolean z10 = interfaceC4708j instanceof C4705g;
            C3584q<InterfaceC4708j> c3584q = this.f71052a;
            if (z10) {
                c3584q.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof C4706h) {
                c3584q.remove(((C4706h) interfaceC4708j).f15763a);
            } else if (interfaceC4708j instanceof C4702d) {
                c3584q.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof C4703e) {
                c3584q.remove(((C4703e) interfaceC4708j).f15757a);
            } else if (interfaceC4708j instanceof InterfaceC4711m.b) {
                c3584q.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof InterfaceC4711m.c) {
                c3584q.remove(((InterfaceC4711m.c) interfaceC4708j).f15772a);
            } else if (interfaceC4708j instanceof InterfaceC4711m.a) {
                c3584q.remove(((InterfaceC4711m.a) interfaceC4708j).f15770a);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21839z(InterfaceC4709k interfaceC4709k, C3584q c3584q, Continuation continuation) {
        super(2, continuation);
        this.f71050b = interfaceC4709k;
        this.f71051c = c3584q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21839z(this.f71050b, this.f71051c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21839z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f71049a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4881o0 c4881o0Mo6987c = this.f71050b.mo6987c();
            a aVar = new a(this.f71051c);
            this.f71049a = 1;
            c4881o0Mo6987c.getClass();
            if (C4881o0.m7109l(c4881o0Mo6987c, aVar, this) == enumC18475a) {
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
