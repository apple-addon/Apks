package mh;

import ai.C8541r;
import android.renderscript.Allocation;
import android.renderscript.ScriptIntrinsicBlur;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: mh.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$2$2$1", m24904f = "RenderScriptBlurEffect.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C20676Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20679U f67187a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f67188b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20676Q(C20679U c20679u, float f10, Continuation<? super C20676Q> continuation) {
        super(2, continuation);
        this.f67187a = c20679u;
        this.f67188b = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20676Q(this.f67187a, this.f67188b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20676Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C20679U c20679u = this.f67187a;
        if (!c20679u.f67197h) {
            float f10 = this.f67188b;
            if (f10 > 25.0f) {
                f10 = 25.0f;
            }
            ScriptIntrinsicBlur scriptIntrinsicBlur = c20679u.f67192c;
            scriptIntrinsicBlur.setRadius(f10);
            Allocation allocation = c20679u.f67194e;
            scriptIntrinsicBlur.forEach(allocation);
            if (!c20679u.f67197h) {
                allocation.copyTo(c20679u.f67195f);
            }
        }
        return Unit.f64582a;
    }
}
