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
import p786o1.C21024s;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25519E1;

/* JADX INFO: renamed from: mh.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "dev.chrisbanes.haze.RenderScriptBlurEffect$drawEffect$2$2", m24904f = "RenderScriptBlurEffect.kt", m24905l = {96}, m24906m = "invokeSuspend")
public final class C20674O extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f67173a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20672M f67174b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7880e f67175c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19961C f67176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20674O(C20672M c20672m, C7880e c7880e, C19961C c19961c, Continuation<? super C20674O> continuation) {
        super(2, continuation);
        this.f67174b = c20672m;
        this.f67175c = c7880e;
        this.f67176d = c19961c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20674O(this.f67174b, this.f67175c, this.f67176d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20674O) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f67173a;
        C7880e c7880e = this.f67175c;
        C20672M c20672m = this.f67174b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            float f10 = this.f67176d.f64584a;
            this.f67173a = 1;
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
        C25519E1 c25519e1 = C21471o0.f69650g;
        C20692k c20692k = c20672m.f67162a;
        ((InterfaceC6963I) C21004i.m27763a(c20692k, c25519e1)).mo8264a(c7880e);
        if (c20672m.f67167f) {
            C21024s.m27795a(c20692k);
        }
        return Unit.f64582a;
    }
}
