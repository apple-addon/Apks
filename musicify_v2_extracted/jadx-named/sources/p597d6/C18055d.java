package p597d6;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p292Nj.InterfaceC4052G;
import p483X5.C7663b;
import p483X5.InterfaceC7664c;
import p577c6.AbstractC10141g;
import p577c6.C10147m;
import p688i6.C19102g;
import p688i6.C19106k;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: d6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor$execute$executeResult$1", m24904f = "EngineInterceptor.kt", m24905l = {131}, m24906m = "invokeSuspend")
public final class C18055d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C18052a.a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f58111a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18052a f58112b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F<AbstractC10141g> f58113c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<C7663b> f58114d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19102g f58115e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f58116f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C19964F<C19106k> f58117g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC7664c f58118h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18055d(C18052a c18052a, C19964F<AbstractC10141g> c19964f, C19964F<C7663b> c19964f2, C19102g c19102g, Object obj, C19964F<C19106k> c19964f3, InterfaceC7664c interfaceC7664c, Continuation<? super C18055d> continuation) {
        super(2, continuation);
        this.f58112b = c18052a;
        this.f58113c = c19964f;
        this.f58114d = c19964f2;
        this.f58115e = c19102g;
        this.f58116f = obj;
        this.f58117g = c19964f3;
        this.f58118h = interfaceC7664c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18055d(this.f58112b, this.f58113c, this.f58114d, this.f58115e, this.f58116f, this.f58117g, this.f58118h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C18052a.a> continuation) {
        return ((C18055d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f58111a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C10147m c10147m = (C10147m) this.f58113c.f64587a;
        C7663b c7663b = this.f58114d.f64587a;
        C19106k c19106k = this.f58117g.f64587a;
        this.f58111a = 1;
        Object objM24066b = C18052a.m24066b(this.f58112b, c10147m, c7663b, this.f58115e, this.f58116f, c19106k, this.f58118h, this);
        return objM24066b == enumC18475a ? enumC18475a : objM24066b;
    }
}
