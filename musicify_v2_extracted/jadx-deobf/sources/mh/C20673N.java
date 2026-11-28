package mh;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p292Nj.InterfaceC4052G;
import p438V0.InterfaceC6963I;
import p498Y0.C7880e;
import p786o1.C21004i;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;

/* JADX INFO: renamed from: mh.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "dev.chrisbanes.haze.RenderScriptBlurEffect$drawEffect$2$1", m24904f = "RenderScriptBlurEffect.kt", m24905l = {90}, m24906m = "invokeSuspend")
public final class C20673N extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f67169a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20672M f67170b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7880e f67171c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19961C f67172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20673N(C20672M c20672m, C7880e c7880e, C19961C c19961c, Continuation<? super C20673N> continuation) {
        super(2, continuation);
        this.f67170b = c20672m;
        this.f67171c = c7880e;
        this.f67172d = c19961c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20673N(this.f67170b, this.f67171c, this.f67172d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20673N) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f67169a;
        C7880e c7880e = this.f67171c;
        C20672M c20672m = this.f67170b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            float f10 = this.f67172d.f64584a;
            this.f67169a = 1;
            if (C20672M.m27230c(c20672m, c7880e, f10, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C20672M.a aVar = C20672M.f67160h;
        c20672m.getClass();
        ((InterfaceC6963I) C21004i.m27763a(c20672m.f67162a, C21471o0.f69650g)).mo8264a(c7880e);
        return Unit.f64582a;
    }
}
