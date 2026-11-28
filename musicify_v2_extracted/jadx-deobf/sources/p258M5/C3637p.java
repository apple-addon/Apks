package p258M5;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p399T1.C6265c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: M5.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.ListenableFutureKt$launchFuture$1$2", m24904f = "ListenableFuture.kt", m24905l = {42}, m24906m = "invokeSuspend")
public final class C3637p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f12429a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f12430b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f12431c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6265c.a<Object> f12432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3637p(InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<Object>, ? extends Object> interfaceC21237p, C6265c.a<Object> aVar, Continuation<? super C3637p> continuation) {
        super(2, continuation);
        this.f12431c = (AbstractC18781i) interfaceC21237p;
        this.f12432d = aVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3637p c3637p = new C3637p(this.f12431c, this.f12432d, continuation);
        c3637p.f12430b = obj;
        return c3637p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3637p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f12429a;
        C6265c.a<Object> aVar = this.f12432d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f12430b;
                ?? r10 = this.f12431c;
                this.f12429a = 1;
                obj = r10.invoke(interfaceC4052G, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            aVar.m8605a(obj);
        } catch (CancellationException unused) {
            aVar.m8606b();
        } catch (Throwable th2) {
            aVar.m8607c(th2);
        }
        return Unit.f64582a;
    }
}
