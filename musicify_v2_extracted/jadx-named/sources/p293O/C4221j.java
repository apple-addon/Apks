package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: O.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", m24904f = "AnchoredDraggable.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4221j extends AbstractC18781i implements InterfaceC21239r<InterfaceC4197b, InterfaceC4190Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC4197b f14222a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4190Y f14223b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14224c;

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC4197b interfaceC4197b, InterfaceC4190Y<Object> interfaceC4190Y, Object obj, Continuation<? super Unit> continuation) {
        C4221j c4221j = new C4221j(4, continuation);
        c4221j.f14222a = interfaceC4197b;
        c4221j.f14223b = interfaceC4190Y;
        c4221j.f14224c = obj;
        return c4221j.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4197b interfaceC4197b = this.f14222a;
        float fMo6361c = this.f14223b.mo6361c(this.f14224c);
        if (!Float.isNaN(fMo6361c)) {
            interfaceC4197b.mo6370a(fMo6361c, 0.0f);
        }
        return Unit.f64582a;
    }
}
